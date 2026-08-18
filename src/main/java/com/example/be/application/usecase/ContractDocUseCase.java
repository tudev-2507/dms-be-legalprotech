/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.apache.poi.ss.usermodel.CellStyle
 *  org.apache.poi.ss.usermodel.Row
 *  org.apache.poi.ss.usermodel.Sheet
 *  org.apache.poi.xssf.usermodel.XSSFWorkbook
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Service
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.ContractDocDetailResponse;
import com.example.be.application.dto.ContractDocResponse;
import com.example.be.application.dto.PipelineResult;
import com.example.be.application.service.CaseAccessPolicy;
import com.example.be.application.usecase.ai.LegalAiPageIndexSourceClient;
import com.example.be.domain.entity.CaseFile;
import com.example.be.domain.entity.ContractDocument;
import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import com.example.be.domain.exception.ResourceNotFoundException;
import com.example.be.domain.repository.CaseFileRepository;
import com.example.be.domain.repository.ContractDocumentRepository;
import com.example.be.domain.repository.LegalCaseRepository;
import com.example.be.infrastructure.ai.ShopAiClient;
import com.example.be.infrastructure.pipeline.PipelineClient;
import com.example.be.infrastructure.storage.GoogleDriveOriginalStorage;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.text.Normalizer;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ContractDocUseCase {
    private static final Set<String> CONTRACT_EXTENSIONS = Set.of("pdf", "doc", "docx", "txt", "rtf", "png", "jpg", "jpeg", "tif", "tiff");
    private final ContractDocumentRepository repo;
    private final PipelineClient pipeline;
    private final ShopAiClient aiClient;
    private final LegalCaseRepository legalCaseRepository;
    private final CaseFileRepository caseFileRepository;
    private final LegalAiPageIndexSourceClient pageIndexSourceClient;
    private final GoogleDriveOriginalStorage driveStorage;
    private final CaseAccessPolicy caseAccessPolicy;
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Value(value="${app.ai.pageindex.masked-storage-dir:./storage/pageindex-masked}")
    private String pageIndexMaskedStorageDir;
    @Value(value="${app.contract.max-upload-bytes:52428800}")
    private long maxUploadBytes = 0x3200000L;
    private static final Pattern MONEY_NUMBER_PATTERN = Pattern.compile("(?<![\\[\\w])(?:[$\u20ac\u00a3\u00a5]\\s*)?\\d[\\d.,]*(?![\\]\\w])");

    public ContractDocUseCase(ContractDocumentRepository repo, PipelineClient pipeline, ShopAiClient aiClient, LegalCaseRepository legalCaseRepository, CaseFileRepository caseFileRepository, LegalAiPageIndexSourceClient pageIndexSourceClient, GoogleDriveOriginalStorage driveStorage, CaseAccessPolicy caseAccessPolicy) {
        this.repo = repo;
        this.pipeline = pipeline;
        this.aiClient = aiClient;
        this.legalCaseRepository = legalCaseRepository;
        this.caseFileRepository = caseFileRepository;
        this.pageIndexSourceClient = pageIndexSourceClient;
        this.driveStorage = driveStorage;
        this.caseAccessPolicy = caseAccessPolicy;
    }

    public Object analyze(Long id, User currentUser) {
        ContractDocument d = this.findAuthorizedDocForWrite(id, currentUser);
        String hardened = this.hardMaskText(d.getMaskedText());
        if (hardened != null && !hardened.equals(d.getMaskedText())) {
            d.setMaskedText(hardened);
            ArrayList<String> flags = d.getFlags() == null ? new ArrayList<String>() : new ArrayList<String>(d.getFlags());
            flags.add("Hard masking refreshed before AI analysis.");
            d.setFlags(flags);
            this.repo.save(d);
        }
        Object a = this.analyzeMaskedText(d);
        a = this.localizeAnalysisIfNeeded(d, a);
        try {
            d.setAnalysisJson(this.objectMapper.writeValueAsString(a));
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (a instanceof Map) {
            Object lb;
            Map m = (Map)a;
            Object sc = m.get("score");
            if (sc instanceof Number) {
                Number n = (Number)sc;
                d.setRiskScore(n.intValue());
            }
            if ((lb = m.get("label")) != null) {
                d.setRiskLabel(String.valueOf(lb));
            }
        }
        this.repo.save(d);
        return a;
    }

    public ContractDocResponse upload(MultipartFile file, boolean ocr, Long ownerId, User currentUser, Long legalCaseId, String folderName) throws IOException {
        if (legalCaseId == null) {
            throw new IllegalArgumentException("Ph\u1ea3i ch\u1ecdn v\u1ee5 vi\u1ec7c tr\u01b0\u1edbc khi t\u1ea3i t\u00e0i li\u1ec7u.");
        }
        LegalCase legalCase = this.caseAccessPolicy.requireAccess(legalCaseId, currentUser);
        this.validateUpload(file);
        String cleanFolder = this.cleanFolder(folderName);
        byte[] data = file.getBytes();
        if ((long)data.length > this.maxUploadBytes) {
            throw new IllegalArgumentException("T\u00e0i li\u1ec7u v\u01b0\u1ee3t qu\u00e1 dung l\u01b0\u1ee3ng cho ph\u00e9p.");
        }
        String sha = ContractDocUseCase.sha256(data);
        PipelineResult r = this.pipeline.process(data, file.getOriginalFilename(), sha, ocr);
        this.applyHardMask(r);
        GoogleDriveOriginalStorage.StoredFile originalFile = this.driveStorage.store(file.getOriginalFilename(), file.getContentType(), data, sha);
        ContractDocument doc = ContractDocument.builder().sha256(r.getSha256() != null ? r.getSha256() : sha).fileName(file.getOriginalFilename()).contentType(file.getContentType()).fileSize(Long.valueOf(data.length)).status("REVIEW").maskedText(r.getMaskedText()).flags(r.getFlags()).ownerId(ownerId).legalCaseId(legalCaseId).legalCaseTitle(this.caseTitle(legalCase)).folderName(cleanFolder).originalFilePath("gdrive:" + originalFile.fileId()).pageIndexStatus(r.getMaskedText() == null || r.getMaskedText().isBlank() ? "SKIPPED" : "PENDING").build();
        doc = this.repo.save(doc);
        doc = this.indexWithPageIndex(doc);
        ContractDocResponse saved = this.toResp(doc);
        this.saveIntoCaseFolder(file, data, currentUser, legalCaseId, cleanFolder, originalFile);
        return saved;
    }

    private void validateUpload(MultipartFile file) {
        String extension;
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("T\u00e0i li\u1ec7u r\u1ed7ng ho\u1eb7c kh\u00f4ng h\u1ee3p l\u1ec7.");
        }
        if (file.getSize() < 0L || file.getSize() > this.maxUploadBytes) {
            throw new IllegalArgumentException("T\u00e0i li\u1ec7u v\u01b0\u1ee3t qu\u00e1 dung l\u01b0\u1ee3ng cho ph\u00e9p.");
        }
        String name = file.getOriginalFilename();
        String normalized = name == null ? "" : name.replace('\\', '/');
        String fileName = normalized.substring(normalized.lastIndexOf(47) + 1).trim();
        int dot = fileName.lastIndexOf(46);
        String string = extension = dot < 0 ? "" : fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
        if (fileName.isBlank() || !CONTRACT_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("\u0110\u1ecbnh d\u1ea1ng t\u00e0i li\u1ec7u kh\u00f4ng \u0111\u01b0\u1ee3c h\u1ed7 tr\u1ee3.");
        }
    }

    public List<ContractDocResponse> list(User currentUser) {
        return this.repo.findAllRecent().stream().filter(document -> this.canAccessDocument((ContractDocument)document, currentUser)).map(this::toResp).collect(Collectors.toList());
    }

    public ContractDocDetailResponse get(Long id, User currentUser) {
        ContractDocument d = this.findAuthorizedDoc(id, currentUser);
        return ContractDocDetailResponse.builder().id(d.getId()).sha256(d.getSha256()).fileName(d.getFileName()).contentType(d.getContentType()).fileSize(d.getFileSize()).status(d.getStatus()).maskedText(d.getMaskedText()).flags(d.getFlags()).riskScore(d.getRiskScore()).riskLabel(d.getRiskLabel()).analysisJson(d.getAnalysisJson()).legalCaseId(d.getLegalCaseId()).legalCaseTitle(d.getLegalCaseTitle()).folderName(d.getFolderName()).originalFilePath(d.getOriginalFilePath()).pageIndexDocId(d.getPageIndexDocId()).pageIndexStatus(d.getPageIndexStatus()).pageIndexError(d.getPageIndexError()).pageIndexIndexedAt(d.getPageIndexIndexedAt()).createdAt(d.getCreatedAt()).build();
    }

    private ContractDocument indexWithPageIndex(ContractDocument doc) {
        if (doc.getMaskedText() == null || doc.getMaskedText().isBlank()) {
            return doc;
        }
        try {
            Path path = this.savePageIndexMaskedText(doc);
            Optional<LegalAiPageIndexSourceClient.IndexResult> result = this.pageIndexSourceClient.indexFile(path);
            if (result.isPresent()) {
                doc.setPageIndexDocId(result.get().docId());
                doc.setPageIndexMetaJson(result.get().rawJson());
                doc.setPageIndexStatus("INDEXED");
                doc.setPageIndexError(null);
                doc.setPageIndexIndexedAt(OffsetDateTime.now());
            } else {
                doc.setPageIndexStatus("FALLBACK_TEXT");
                doc.setPageIndexError("PageIndex source bridge is not available or indexing failed; legal AI will use maskedText fallback.");
            }
        }
        catch (Exception e) {
            doc.setPageIndexStatus("ERROR");
            doc.setPageIndexError(e.getMessage());
        }
        return this.repo.save(doc);
    }

    private Path savePageIndexMaskedText(ContractDocument doc) throws IOException {
        Path dir = Path.of(this.pageIndexMaskedStorageDir, new String[0]).toAbsolutePath().normalize();
        Files.createDirectories(dir, new FileAttribute[0]);
        String sha = doc.getSha256() == null || doc.getSha256().isBlank() ? "document-" + doc.getId() : doc.getSha256();
        Path target = dir.resolve(sha + ".md").normalize();
        if (!target.startsWith(dir)) {
            throw new IllegalStateException("Invalid PageIndex masked storage path.");
        }
        String title = doc.getFileName() == null || doc.getFileName().isBlank() ? sha : doc.getFileName();
        String normalizedBody = this.normalizeLegalHeadingsForPageIndex(doc.getMaskedText());
        String text = "# %s\n\n## Masked document text\n\n%s\n".formatted(title, normalizedBody);
        Files.writeString(target, (CharSequence)text, StandardCharsets.UTF_8, new OpenOption[0]);
        return target;
    }

    private String normalizeLegalHeadingsForPageIndex(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }
        StringBuilder out = new StringBuilder();
        for (String rawLine : text.split("\\R", -1)) {
            String line = rawLine.strip();
            if (line.isBlank()) {
                out.append('\n');
                continue;
            }
            String key = this.normalized(line).toUpperCase(Locale.ROOT);
            if (key.matches("^PHAN\\s+[A-Z0-9IVXLCDM]+\\b.*")) {
                out.append("# ").append(line).append('\n');
                continue;
            }
            if (key.matches("^CHUONG\\s+[A-Z0-9IVXLCDM]+\\b.*")) {
                out.append("## ").append(line).append('\n');
                continue;
            }
            if (key.matches("^MUC\\s+\\d+\\b.*")) {
                out.append("### ").append(line).append('\n');
                continue;
            }
            if (key.matches("^DIEU\\s+\\d+[A-Z]?\\b.*")) {
                out.append("#### ").append(line).append('\n');
                continue;
            }
            if (key.matches("^(\\d+|[A-Z])[\\.)]\\s+.*")) {
                out.append("##### ").append(line).append('\n');
                continue;
            }
            out.append(rawLine).append('\n');
        }
        return out.toString().strip();
    }

    private void saveIntoCaseFolder(MultipartFile file, byte[] data, User currentUser, Long legalCaseId, String folderName, GoogleDriveOriginalStorage.StoredFile originalFile) {
        String name = file.getOriginalFilename();
        CaseFile caseFile = CaseFile.builder().legalCaseId(legalCaseId).fileName(name != null && !name.isBlank() ? name : "contract-document").contentType(file.getContentType()).fileSize(Long.valueOf(data.length)).folderName(folderName).data(null).driveFileId(originalFile.fileId()).driveWebViewLink(originalFile.webViewLink()).uploadedById(currentUser != null ? currentUser.getId() : null).uploadedByName(currentUser != null ? currentUser.getFullName() : null).build();
        this.caseFileRepository.save(caseFile);
    }

    private String cleanFolder(String folderName) {
        String v = folderName == null ? "" : folderName.trim();
        return v.isBlank() ? "T\u00e0i li\u1ec7u h\u1ee3p \u0111\u1ed3ng" : v;
    }

    private String caseTitle(LegalCase legalCase) {
        if (legalCase == null) {
            return "";
        }
        if (legalCase.getTitle() != null && !legalCase.getTitle().isBlank()) {
            return legalCase.getTitle();
        }
        if (legalCase.getGeneratedTitle() != null && !legalCase.getGeneratedTitle().isBlank()) {
            return legalCase.getGeneratedTitle();
        }
        return "V\u1ee5 vi\u1ec7c #" + legalCase.getId();
    }

    /*
     * Enabled aggressive exception aggregation
     */
    public byte[] exportExcel(Long id, User currentUser) {
        ContractDocument d = this.findAuthorizedDoc(id, currentUser);
        try (XSSFWorkbook wb = new XSSFWorkbook();){
            byte[] byArray;
            try (ByteArrayOutputStream out = new ByteArrayOutputStream();){
                CellStyle wrap = wb.createCellStyle();
                wrap.setWrapText(true);
                Sheet meta = wb.createSheet("Metadata");
                this.writePair(meta, 0, "ID", d.getId());
                this.writePair(meta, 1, "File name", d.getFileName());
                this.writePair(meta, 2, "SHA256", d.getSha256());
                this.writePair(meta, 3, "Content type", d.getContentType());
                this.writePair(meta, 4, "File size", d.getFileSize());
                this.writePair(meta, 5, "Status", d.getStatus());
                this.writePair(meta, 6, "Risk score", d.getRiskScore());
                this.writePair(meta, 7, "Risk label", d.getRiskLabel());
                this.writePair(meta, 8, "Created at", d.getCreatedAt());
                meta.autoSizeColumn(0);
                meta.setColumnWidth(1, 18000);
                Sheet masked = wb.createSheet("Masked text");
                masked.createRow(0).createCell(0).setCellValue("Masked text");
                Row maskedBody = masked.createRow(1);
                maskedBody.createCell(0).setCellValue(d.getMaskedText() == null ? "" : d.getMaskedText());
                maskedBody.getCell(0).setCellStyle(wrap);
                masked.setColumnWidth(0, 30000);
                Sheet flags = wb.createSheet("Flags");
                flags.createRow(0).createCell(0).setCellValue("Flag");
                List<Object> fs = d.getFlags() == null ? List.of() : d.getFlags();
                for (int i = 0; i < fs.size(); ++i) {
                    flags.createRow(i + 1).createCell(0).setCellValue((String)fs.get(i));
                }
                flags.setColumnWidth(0, 24000);
                Sheet analysis = wb.createSheet("Analysis JSON");
                analysis.createRow(0).createCell(0).setCellValue("Analysis JSON");
                Row analysisBody = analysis.createRow(1);
                analysisBody.createCell(0).setCellValue(d.getAnalysisJson() == null ? "" : d.getAnalysisJson());
                analysisBody.getCell(0).setCellStyle(wrap);
                analysis.setColumnWidth(0, 30000);
                wb.write((OutputStream)out);
                byArray = out.toByteArray();
            }
            return byArray;
        }
        catch (IOException e) {
            throw new IllegalStateException("Cannot export Excel for contract document #" + id, e);
        }
    }

    private void writePair(Sheet sheet, int rowIndex, String key, Object value) {
        Row row = sheet.createRow(rowIndex);
        row.createCell(0).setCellValue(key);
        row.createCell(1).setCellValue(value == null ? "" : String.valueOf(value));
    }

    private ContractDocument findAuthorizedDoc(Long id, User currentUser) {
        ContractDocument document = this.repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Kh\u00f4ng t\u00ecm th\u1ea5y t\u00e0i li\u1ec7u #" + id));
        this.requireDocumentAccess(document, currentUser);
        return document;
    }

    private ContractDocument findAuthorizedDocForWrite(Long id, User currentUser) {
        ContractDocument document = this.repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Kh\u00f4ng t\u00ecm th\u1ea5y t\u00e0i li\u1ec7u #" + id));
        this.requireDocumentWriteAccess(document, currentUser);
        return document;
    }

    private boolean canAccessDocument(ContractDocument document, User currentUser) {
        try {
            this.requireDocumentAccess(document, currentUser);
            return true;
        }
        catch (ForbiddenException | ResourceNotFoundException ignored) {
            return false;
        }
    }

    private void requireDocumentAccess(ContractDocument document, User currentUser) {
        if (currentUser == null || currentUser.getId() == null) {
            throw new ForbiddenException("Y\u00eau c\u1ea7u \u0111\u0103ng nh\u1eadp.");
        }
        if (this.caseAccessPolicy.isPrivileged(currentUser) || document.getOwnerId() != null && document.getOwnerId().equals(currentUser.getId())) {
            return;
        }
        if (document.getLegalCaseId() != null) {
            this.caseAccessPolicy.requireAccess(document.getLegalCaseId(), currentUser);
            return;
        }
        throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp t\u00e0i li\u1ec7u n\u00e0y.");
    }

    private void requireDocumentWriteAccess(ContractDocument document, User currentUser) {
        if (currentUser == null || currentUser.getId() == null) {
            throw new ForbiddenException("Y\u00eau c\u1ea7u \u0111\u0103ng nh\u1eadp.");
        }
        if (this.caseAccessPolicy.isPrivileged(currentUser) || document.getOwnerId() != null && document.getOwnerId().equals(currentUser.getId())) {
            return;
        }
        if (document.getLegalCaseId() != null) {
            LegalCase legalCase = this.legalCaseRepository.findById(document.getLegalCaseId()).orElseThrow(() -> new ResourceNotFoundException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
            this.caseAccessPolicy.requireManageAccess(legalCase, currentUser);
            return;
        }
        throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n thay \u0111\u1ed5i t\u00e0i li\u1ec7u n\u00e0y.");
    }

    public Object suggest(Long id, User currentUser) {
        ContractDocument d = this.findAuthorizedDoc(id, currentUser);
        Object remote = this.pipeline.suggest(d.getSha256());
        ArrayList<Map<String, String>> suggestions = new ArrayList<Map<String, String>>();
        this.addRemoteSuggestions(suggestions, remote);
        suggestions.addAll(this.extractHardSuggestions(d.getMaskedText()));
        return Map.of("suggestions", this.dedupeSuggestions(suggestions));
    }

    public Object getDictionary(Long id, User currentUser) {
        return this.pipeline.getRule(this.findAuthorizedDoc(id, currentUser).getSha256());
    }

    public void putDictionary(Long id, Object rule, User currentUser) {
        if (rule == null) {
            throw new IllegalArgumentException("T\u1eeb \u0111i\u1ec3n masking kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng.");
        }
        this.pipeline.putRule(this.findAuthorizedDocForWrite(id, currentUser).getSha256(), rule);
    }

    public ContractDocDetailResponse remask(Long id, User currentUser) {
        ContractDocument d = this.findAuthorizedDocForWrite(id, currentUser);
        PipelineResult r = this.pipeline.remask(d.getSha256());
        this.applyHardMask(r);
        d.setMaskedText(r.getMaskedText());
        d.setFlags(r.getFlags());
        this.repo.save(d);
        return this.get(id, currentUser);
    }

    private void addRemoteSuggestions(List<Map<String, String>> out, Object remote) {
        if (remote instanceof Map) {
            Map map = (Map)remote;
            Object items = map.get("suggestions");
            if (items == null) {
                items = map.get("data");
            }
            this.addRemoteSuggestions(out, items);
            return;
        }
        if (remote instanceof List) {
            List list = (List)remote;
            for (Object item : list) {
                if (item instanceof String) {
                    String s = (String)item;
                    this.addSuggestion(out, s, "person");
                    continue;
                }
                if (!(item instanceof Map)) continue;
                Map m = (Map)item;
                Object text = this.firstNonNull(m.get("text"), m.get("value"), m.get("name"), m.get("entity"), m.get("label"));
                Object type = this.firstNonNull(m.get("type"), m.get("kind"), m.get("entity_type"));
                this.addSuggestion(out, text == null ? null : String.valueOf(text), this.normalizeSuggestionType(type == null ? null : String.valueOf(type)));
            }
        }
    }

    private Object firstNonNull(Object ... values) {
        for (Object v : values) {
            if (v == null) continue;
            return v;
        }
        return null;
    }

    private List<Map<String, String>> extractHardSuggestions(String text) {
        ArrayList<Map<String, String>> out = new ArrayList<Map<String, String>>();
        if (text == null || text.isBlank()) {
            return out;
        }
        String[] lines = text.split("\\R", -1);
        String pendingType = null;
        for (String line : lines) {
            String type = this.hardMaskType(line);
            if (type != null) {
                String value = this.valueAfterColon(line);
                if (this.shouldSuggestValue(value)) {
                    this.addSuggestion(out, value, this.normalizeSuggestionType(type));
                    continue;
                }
                pendingType = this.normalizeSuggestionType(type);
                continue;
            }
            if (pendingType != null && this.shouldSuggestValue(line)) {
                this.addSuggestion(out, this.valueAfterColon(line) != null ? this.valueAfterColon(line) : line, pendingType);
                pendingType = null;
                continue;
            }
            pendingType = null;
            if (!this.isCompanyLine(line)) continue;
            this.addSuggestion(out, line, "company");
        }
        return this.dedupeSuggestions(out);
    }

    private boolean shouldSuggestValue(String value) {
        if (value == null) {
            return false;
        }
        String v = value.trim();
        if (v.isBlank() || v.contains("[[")) {
            return false;
        }
        String key = this.normalized(v);
        return key.length() >= 3;
    }

    private void addSuggestion(List<Map<String, String>> out, String text, String type) {
        if (!this.shouldSuggestValue(text)) {
            return;
        }
        LinkedHashMap<String, String> item = new LinkedHashMap<String, String>();
        item.put("text", text.trim().replaceAll("\\s+", " "));
        item.put("type", this.normalizeSuggestionType(type));
        out.add(item);
    }

    private List<Map<String, String>> dedupeSuggestions(List<Map<String, String>> input) {
        LinkedHashMap<String, Map<String, String>> seen = new LinkedHashMap<String, Map<String, String>>();
        for (Map<String, String> item : input) {
            String key;
            String text = item.get("text");
            if (!this.shouldSuggestValue(text) || (key = this.normalized(text).replaceAll("[^a-z0-9\\p{IsHan}]+", "")).isBlank()) continue;
            seen.putIfAbsent(key, item);
        }
        return new ArrayList<Map<String, String>>(seen.values());
    }

    private String normalizeSuggestionType(String type) {
        String t = this.normalized(type);
        if (t.contains("company") || t.contains("cong ty") || t.contains("organization")) {
            return "company";
        }
        if (t.contains("addr") || t.contains("dia chi")) {
            return "address";
        }
        if (t.contains("phone") || t.contains("dien thoai")) {
            return "phone";
        }
        if (t.contains("tax")) {
            return "other";
        }
        if (t.contains("position") || t.contains("chuc vu")) {
            return "other";
        }
        if (t.contains("third")) {
            return "third_party";
        }
        return "person";
    }

    private void applyHardMask(PipelineResult r) {
        if (r == null || r.getMaskedText() == null || r.getMaskedText().isBlank()) {
            return;
        }
        String before = r.getMaskedText();
        String after = this.hardMaskText(before);
        if (!after.equals(before)) {
            r.setMaskedText(after);
            ArrayList<String> flags = r.getFlags() == null ? new ArrayList<String>() : new ArrayList<String>(r.getFlags());
            flags.add("Hard masking applied for party identity/contact fields and table money columns.");
            r.setFlags(flags);
        }
    }

    private String hardMaskText(String text) {
        if (text == null || text.isBlank()) {
            return text;
        }
        text = this.hardMaskMoneyTables(text);
        String[] lines = text.split("\\R", -1);
        StringBuilder out = new StringBuilder(text.length());
        int[] counters = new int[7];
        String pendingType = null;
        for (int i = 0; i < lines.length; ++i) {
            String line = lines[i];
            String type = this.hardMaskType(line);
            Object masked = line;
            if (type != null) {
                String value = this.valueAfterColon(line);
                if (value != null && this.shouldMaskValue(value)) {
                    masked = this.prefixThroughColon(line) + this.nextHardToken(type, counters);
                    pendingType = null;
                } else if (this.isCompanyLine(line)) {
                    masked = this.nextHardToken("COMPANY", counters);
                    pendingType = null;
                } else {
                    pendingType = type;
                }
            } else if (this.isCompanyLine(line)) {
                masked = this.nextHardToken("COMPANY", counters);
                pendingType = null;
            } else if (pendingType != null && this.shouldMaskPendingLine(line)) {
                String prefix = this.prefixThroughColon(line);
                masked = prefix + this.nextHardToken(pendingType, counters);
                pendingType = null;
            } else if (!line.isBlank()) {
                pendingType = null;
            }
            if (i > 0) {
                out.append(System.lineSeparator());
            }
            out.append((String)masked);
        }
        return out.toString();
    }

    private String hardMaskMoneyTables(String text) {
        String[] lines = text.split("\\R", -1);
        StringBuilder out = new StringBuilder(text.length());
        TableMoneyState state = null;
        int[] moneyCounter = new int[]{0};
        for (int i = 0; i < lines.length; ++i) {
            String line = lines[i];
            ParsedRow row = this.parseTableRow(line);
            String next = line;
            if (row != null && this.isMoneyHeader(row.cells())) {
                Set<Integer> cols = this.moneyColumns(row.cells());
                if (!cols.isEmpty()) {
                    state = new TableMoneyState(row.delimiter(), cols);
                }
            } else if (state != null && row != null && state.matches(row)) {
                next = this.maskMoneyCells(row, state.moneyColumns(), moneyCounter);
            } else if (line.isBlank() || row == null) {
                state = null;
            }
            if (i > 0) {
                out.append(System.lineSeparator());
            }
            out.append(next);
        }
        return out.toString();
    }

    private ParsedRow parseTableRow(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }
        if (line.contains("|")) {
            return ParsedRow.of(line, "\\|", "|");
        }
        if (line.contains("\t")) {
            return ParsedRow.of(line, "\\t", "\t");
        }
        Matcher m = Pattern.compile("\\s{2,}").matcher(line);
        if (m.find()) {
            return ParsedRow.of(line, "\\s{2,}", "  ");
        }
        return null;
    }

    private boolean isMoneyHeader(List<String> cells) {
        return !this.moneyColumns(cells).isEmpty();
    }

    private Set<Integer> moneyColumns(List<String> cells) {
        HashSet<Integer> out = new HashSet<Integer>();
        for (int i = 0; i < cells.size(); ++i) {
            if (!this.isMoneyHeaderCell(cells.get(i))) continue;
            out.add(i);
        }
        return out;
    }

    private boolean isMoneyHeaderCell(String cell) {
        String key = this.normalized(cell);
        if (key.isBlank()) {
            return false;
        }
        boolean blocked = key.equals("stt") || key.equals("no") || key.equals("no.") || key.equals("sl") || key.contains("so luong") || key.equals("qty") || key.equals("quantity") || key.equals("dvt") || key.contains("don vi tinh") || key.equals("unit") || cell.contains("\u5e8f\u865f") || cell.contains("\u5e8f\u53f7") || cell.contains("\u6578\u91cf") || cell.contains("\u6570\u91cf") || cell.contains("\u55ae\u4f4d") || cell.contains("\u5355\u4f4d");
        boolean money = key.contains("don gia") || key.contains("thanh tien") || key.contains("so tien") || key.contains("unit price") || key.contains("amount") || key.contains("subtotal") || key.contains("total amount") || key.contains("line total") || key.contains("usd") || key.contains("vnd") || key.contains("twd") || key.contains("eur") || key.contains("rmb") || key.contains("cny") || cell.contains("\u55ae\u50f9") || cell.contains("\u5355\u4ef7") || cell.contains("\u91d1\u984d") || cell.contains("\u91d1\u989d") || cell.contains("\u7f8e\u5143") || cell.contains("\u53f0\u5e63") || cell.contains("\u7e3d\u50f9") || cell.contains("\u603b\u4ef7") || cell.contains("$") || cell.contains("\u20ac") || cell.contains("\u00a3") || cell.contains("\u00a5");
        return money && !blocked;
    }

    private String maskMoneyCells(ParsedRow row, Set<Integer> moneyColumns, int[] moneyCounter) {
        ArrayList<String> cells = new ArrayList<String>(row.cells());
        boolean changed = false;
        for (Integer col : moneyColumns) {
            String cell;
            if (col == null || col < 0 || col >= cells.size() || (cell = (String)cells.get(col)) == null || cell.contains("[[")) continue;
            Matcher matcher = MONEY_NUMBER_PATTERN.matcher(cell);
            StringBuffer sb = new StringBuffer();
            boolean cellChanged = false;
            while (matcher.find()) {
                String raw = matcher.group();
                if (!raw.matches(".*\\d.*")) continue;
                moneyCounter[0] = moneyCounter[0] + 1;
                matcher.appendReplacement(sb, Matcher.quoteReplacement("[[MONEY_HARD_" + moneyCounter[0] + "]]"));
                cellChanged = true;
            }
            matcher.appendTail(sb);
            if (!cellChanged) continue;
            cells.set(col, sb.toString());
            changed = true;
        }
        return changed ? row.join(cells) : row.original();
    }

    private Object analyzeMaskedText(ContractDocument d) {
        try {
            String langInstruction = this.looksTraditionalChinese(d.getMaskedText()) ? "Return all human-readable values in Taiwan Traditional Chinese (zh-TW)." : "Return human-readable values in Vietnamese unless the source contract is clearly another language.";
            String system = "You are a legal contract risk-analysis engine.\nReturn only valid JSON. Do not wrap in markdown.\nNever reveal or infer masked placeholders. Keep placeholders such as [[MONEY_HARD_1]], [[COMPANY_HARD_1]], [[PERSON_HARD_1]] exactly as written.\nUse this schema:\n{\n  \"score\": number,\n  \"label\": \"LOW|MEDIUM|HIGH|CRITICAL\",\n  \"summary\": string,\n  \"confidence\": number,\n  \"score_breakdown\": {\"financial\": number, \"operational\": number, \"legal\": number},\n  \"findings\": [{\"level\": string, \"title\": string, \"why\": string, \"quote\": string, \"recommendation\": string}],\n  \"missing_clauses\": [{\"clause\": string, \"risk\": string, \"recommendation\": string}],\n  \"negotiation\": [{\"point\": string, \"current\": string, \"suggested\": string}]\n}\n";
            String user = langInstruction + "\nAnalyze this masked contract text:\n\n" + (d.getMaskedText() == null ? "" : d.getMaskedText());
            ShopAiClient.AiResult result = this.aiClient.chat(List.of(new ShopAiClient.AiMessage("system", system), new ShopAiClient.AiMessage("user", user)));
            return this.objectMapper.readValue(this.extractJson(result.getAnswer()), Object.class);
        }
        catch (Exception e) {
            LinkedHashMap<String, Object> fallback = new LinkedHashMap<String, Object>();
            fallback.put("score", 50);
            fallback.put("label", "MEDIUM");
            fallback.put("summary", "AI analysis failed after local hard-masking: " + e.getMessage());
            fallback.put("confidence", 0);
            fallback.put("score_breakdown", Map.of("financial", 0, "operational", 0, "legal", 0));
            fallback.put("findings", List.of());
            fallback.put("missing_clauses", List.of());
            fallback.put("negotiation", List.of());
            return fallback;
        }
    }

    private String hardMaskType(String line) {
        String key = this.normalized(line);
        if (key.contains("dai dien") || line.contains("\u6cd5\u5b9a\u4ee3\u8868\u4eba")) {
            return "PERSON";
        }
        if (key.contains("chuc vu") || line.contains("\u8077\u7a31")) {
            return "POSITION";
        }
        if (key.contains("dia chi") || line.contains("\u5730\u5740") || line.contains("\u4f4f\u6240")) {
            return "ADDR";
        }
        if (key.contains("ma so thue") || key.contains("mst") || line.contains("\u7a05\u865f")) {
            return "TAXID";
        }
        if (key.contains("dien thoai") || key.contains("phone") || line.contains("\u96fb\u8a71")) {
            return "PHONE";
        }
        return null;
    }

    private boolean isCompanyLine(String line) {
        if (line == null || line.contains("[[")) {
            return false;
        }
        String key = this.normalized(line);
        return key.contains("cong ty") || key.contains("tnhh") || key.contains("limited") || key.contains("company") || key.contains("mtv") || line.contains("\u516c\u53f8") || line.contains("\u6709\u9650");
    }

    private String normalized(String value) {
        if (value == null) {
            return "";
        }
        String n = Normalizer.normalize(value, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return n.toLowerCase(Locale.ROOT);
    }

    private String valueAfterColon(String line) {
        int p = this.colonIndex(line);
        if (p < 0 || p + 1 >= line.length()) {
            return null;
        }
        return line.substring(p + 1).trim();
    }

    private String prefixThroughColon(String line) {
        int p = this.colonIndex(line);
        return p >= 0 ? line.substring(0, p + 1) + " " : "";
    }

    private int colonIndex(String line) {
        int a = line.indexOf(58);
        int b = line.indexOf(65306);
        if (a < 0) {
            return b;
        }
        if (b < 0) {
            return a;
        }
        return Math.min(a, b);
    }

    private boolean shouldMaskValue(String value) {
        if (value == null) {
            return false;
        }
        String v = value.trim();
        return !v.isBlank() && !v.contains("[[");
    }

    private boolean shouldMaskPendingLine(String line) {
        if (line == null) {
            return false;
        }
        String v = this.valueAfterColon(line);
        if (v != null) {
            return this.shouldMaskValue(v);
        }
        String trimmed = line.trim();
        return !trimmed.isBlank() && !trimmed.contains("[[") && this.hardMaskType(trimmed) == null;
    }

    private String nextHardToken(String type, int[] counters) {
        int idx = "COMPANY".equals(type) ? 0 : ("PERSON".equals(type) ? 1 : ("POSITION".equals(type) ? 2 : ("ADDR".equals(type) ? 3 : ("TAXID".equals(type) ? 4 : ("PHONE".equals(type) ? 5 : 6)))));
        int n = idx;
        counters[n] = counters[n] + 1;
        return "[[" + type + "_HARD_" + counters[idx] + "]]";
    }

    private Object localizeAnalysisIfNeeded(ContractDocument doc, Object analysis) {
        if (!this.looksTraditionalChinese(doc.getMaskedText())) {
            return analysis;
        }
        try {
            String json = this.objectMapper.writeValueAsString(analysis);
            if (this.looksTraditionalChinese(json) && !this.looksMostlyVietnamese(json)) {
                return analysis;
            }
            String system = "You are a legal contract-analysis localization engine for Taiwan Traditional Chinese.\nReturn only valid JSON.\nPreserve the exact JSON object structure, keys, arrays, numbers, booleans, nulls, IDs, dates, citations, masked tokens and contract references.\nTranslate every human-readable Vietnamese/English text value into Taiwan Traditional Chinese (zh-TW).\nDo not translate JSON keys, enum-like codes, masked placeholders, file names, URLs, dates or numeric values.\nIf a key name ends with _vi, keep the key name unchanged but translate its value to zh-TW.\nUse legal wording natural for Taiwan users.\n";
            String user = "Contract source language detected: Traditional Chinese / Taiwan.\nLocalize this risk-analysis JSON to Taiwan Traditional Chinese while preserving schema:\n\n" + json;
            ShopAiClient.AiResult result = this.aiClient.chat(List.of(new ShopAiClient.AiMessage("system", system), new ShopAiClient.AiMessage("user", user)));
            return this.objectMapper.readValue(this.extractJson(result.getAnswer()), Object.class);
        }
        catch (Exception e) {
            return analysis;
        }
    }

    private boolean looksTraditionalChinese(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        int cjk = 0;
        int traditionalHints = 0;
        for (int i = 0; i < value.length(); ++i) {
            char ch = value.charAt(i);
            if (ch >= '\u4e00' && ch <= '\u9fff') {
                ++cjk;
            }
            if ("\u81fa\u7063\u570b\u8207\u70ba\u61c9\u6703\u95dc\u689d\u7d04\u96d9\u8ce0\u511f\u7c3d\u8b49\u64da\u5be9\u8b70\u8cac\u6b0a\u7fa9\u52d9".indexOf(ch) < 0) continue;
            ++traditionalHints;
        }
        return cjk >= 12 || traditionalHints >= 3;
    }

    private boolean looksMostlyVietnamese(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        int vi = 0;
        String marks = "\u0103\u00e2\u0111\u00ea\u00f4\u01a1\u01b0\u00e1\u00e0\u1ea3\u00e3\u1ea1\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7\u00ed\u00ec\u1ec9\u0129\u1ecb\u00f3\u00f2\u1ecf\u00f5\u1ecd\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u1edb\u1edd\u1edf\u1ee1\u1ee3\u00fa\u00f9\u1ee7\u0169\u1ee5\u1ee9\u1eeb\u1eed\u1eef\u1ef1\u00fd\u1ef3\u1ef7\u1ef9\u1ef5";
        String lower = value.toLowerCase();
        for (int i = 0; i < lower.length(); ++i) {
            if (marks.indexOf(lower.charAt(i)) < 0) continue;
            ++vi;
        }
        return vi >= 8;
    }

    private String extractJson(String text) {
        if (text == null) {
            return "{}";
        }
        String s = text.trim();
        if (s.startsWith("```")) {
            s = s.replaceFirst("^```(?:json)?\\s*", "").replaceFirst("\\s*```$", "").trim();
        }
        int obj = s.indexOf(123);
        int arr = s.indexOf(91);
        int start = obj < 0 ? arr : (arr < 0 ? obj : Math.min(obj, arr));
        if (start > 0) {
            s = s.substring(start).trim();
        }
        return s;
    }

    private ContractDocResponse toResp(ContractDocument d) {
        return ContractDocResponse.builder().id(d.getId()).sha256(d.getSha256()).fileName(d.getFileName()).contentType(d.getContentType()).fileSize(d.getFileSize()).status(d.getStatus()).flagsCount(d.getFlags() == null ? 0 : d.getFlags().size()).riskScore(d.getRiskScore()).riskLabel(d.getRiskLabel()).analyzed(d.getAnalysisJson() != null && !d.getAnalysisJson().isEmpty()).legalCaseId(d.getLegalCaseId()).legalCaseTitle(d.getLegalCaseTitle()).folderName(d.getFolderName()).pageIndexDocId(d.getPageIndexDocId()).pageIndexStatus(d.getPageIndexStatus()).createdAt(d.getCreatedAt()).build();
    }

    private static String sha256(byte[] data) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(data);
            StringBuilder sb = new StringBuilder();
            for (byte b : h) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private record ParsedRow(String original, String delimiter, List<String> cells) {
        static ParsedRow of(String line, String splitRegex, String delimiter) {
            String[] arr = line.split(splitRegex, -1);
            ArrayList<String> cells = new ArrayList<String>();
            for (String item : arr) {
                cells.add(item);
            }
            return new ParsedRow(line, delimiter, cells);
        }

        String join(List<String> newCells) {
            if ("  ".equals(this.delimiter)) {
                return String.join((CharSequence)"  ", newCells);
            }
            return String.join((CharSequence)this.delimiter, newCells);
        }
    }

    private record TableMoneyState(String delimiter, Set<Integer> moneyColumns) {
        boolean matches(ParsedRow row) {
            return row != null && this.delimiter.equals(row.delimiter());
        }
    }
}

