/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.poi.ss.usermodel.Cell
 *  org.apache.poi.ss.usermodel.CellStyle
 *  org.apache.poi.ss.usermodel.Font
 *  org.apache.poi.ss.usermodel.Row
 *  org.apache.poi.ss.usermodel.Sheet
 *  org.apache.poi.ss.util.CellRangeAddress
 *  org.apache.poi.xssf.usermodel.XSSFWorkbook
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatRequest;
import com.example.be.application.dto.ai.LegalAiChatResponse;
import com.example.be.application.dto.ai.LegalAiConversationResponse;
import com.example.be.application.dto.ai.LegalAiMessageResponse;
import com.example.be.application.service.PermissionChecker;
import com.example.be.application.usecase.ai.AiPermissionGuard;
import com.example.be.application.usecase.ai.LegalAiAttachmentExtractor;
import com.example.be.application.usecase.ai.LegalAiCitationBuilder;
import com.example.be.application.usecase.ai.LegalAiConfigPolicy;
import com.example.be.application.usecase.ai.LegalAiContextBuilder;
import com.example.be.application.usecase.ai.LegalAiConversationMemory;
import com.example.be.application.usecase.ai.LegalAiDocumentCitationBuilder;
import com.example.be.application.usecase.ai.LegalAiProgressListener;
import com.example.be.application.usecase.ai.LegalAiProgressMetrics;
import com.example.be.application.usecase.ai.LegalAiPromptBuilder;
import com.example.be.application.usecase.ai.LegalAiRetrievalPipeline;
import com.example.be.application.usecase.ai.LegalAiSourceCodec;
import com.example.be.application.usecase.ai.query.LegalAiQueryAnalyzer;
import com.example.be.application.usecase.ai.query.LegalAiQueryContextualizer;
import com.example.be.application.usecase.ai.query.LegalAiQueryPlan;
import com.example.be.domain.entity.User;
import com.example.be.infrastructure.ai.ShopAiClient;
import com.example.be.infrastructure.persistence.entity.LegalAiConversationJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalAiMessageJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalAiRunJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiConversationRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiMessageRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiRunRepository;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class LegalAiUseCase {
    private static final Logger log = LoggerFactory.getLogger(LegalAiUseCase.class);
    private static final ZoneId SESSION_ZONE = ZoneId.of("Asia/Ho_Chi_Minh");
    private static final DateTimeFormatter SESSION_CODE_FORMAT = DateTimeFormatter.ofPattern("ss_mm_HH_dd_MM_yy");
    private static final Set<String> AI_ALLOWED_ROLES = Set.of("SUPER_ADMIN", "ADMIN", "MANAGER_LAWYER", "PARTNER", "LAWYER", "INTERN_LAWYER", "TRAINEE");
    private final SpringDataLegalAiConversationRepository conversationRepository;
    private final SpringDataLegalAiMessageRepository messageRepository;
    private final SpringDataLegalAiRunRepository runRepository;
    private final PermissionChecker permissionChecker;
    private final LegalAiPromptBuilder promptBuilder;
    private final LegalAiContextBuilder contextBuilder;
    private final LegalAiRetrievalPipeline retrievalPipeline;
    private final LegalAiCitationBuilder citationBuilder;
    private final LegalAiDocumentCitationBuilder documentCitationBuilder;
    private final LegalAiSourceCodec sourceCodec;
    private final LegalAiConversationMemory conversationMemory;
    private final AiPermissionGuard permissionGuard;
    private final LegalAiQueryAnalyzer queryAnalyzer;
    private final LegalAiQueryContextualizer queryContextualizer = new LegalAiQueryContextualizer();
    private final LegalAiAttachmentExtractor attachmentExtractor;
    private final ShopAiClient aiClient;
    private final LegalAiConfigPolicy configPolicy;

    public LegalAiUseCase(SpringDataLegalAiConversationRepository conversationRepository, SpringDataLegalAiMessageRepository messageRepository, SpringDataLegalAiRunRepository runRepository, PermissionChecker permissionChecker, LegalAiPromptBuilder promptBuilder, LegalAiContextBuilder contextBuilder, LegalAiRetrievalPipeline retrievalPipeline, LegalAiCitationBuilder citationBuilder, LegalAiDocumentCitationBuilder documentCitationBuilder, LegalAiSourceCodec sourceCodec, LegalAiConversationMemory conversationMemory, AiPermissionGuard permissionGuard, LegalAiQueryAnalyzer queryAnalyzer, LegalAiAttachmentExtractor attachmentExtractor, ShopAiClient aiClient, LegalAiConfigPolicy configPolicy) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.runRepository = runRepository;
        this.permissionChecker = permissionChecker;
        this.promptBuilder = promptBuilder;
        this.contextBuilder = contextBuilder;
        this.retrievalPipeline = retrievalPipeline;
        this.citationBuilder = citationBuilder;
        this.documentCitationBuilder = documentCitationBuilder;
        this.sourceCodec = sourceCodec;
        this.conversationMemory = conversationMemory;
        this.permissionGuard = permissionGuard;
        this.queryAnalyzer = queryAnalyzer;
        this.attachmentExtractor = attachmentExtractor;
        this.aiClient = aiClient;
        this.configPolicy = configPolicy;
    }

    @Transactional
    public LegalAiChatResponse chat(User user, LegalAiChatRequest request, List<MultipartFile> files) {
        return this.chat(user, request, files, LegalAiProgressListener.NONE);
    }

    @Transactional
    public LegalAiChatResponse chat(User user, LegalAiChatRequest request, List<MultipartFile> files, LegalAiProgressListener progress) {
        ShopAiClient.AiResult aiResult;
        this.requireUse(user);
        LegalAiProgressListener progressListener = progress == null ? LegalAiProgressListener.NONE : progress;
        LegalAiConversationJpaEntity conversation = this.getOrCreateConversation(user, request);
        Long scopedCaseId = this.permissionGuard.resolveCaseId(conversation.getCaseId(), request.getCaseId(), user);
        if (conversation.getCaseId() == null && scopedCaseId != null) {
            conversation.setCaseId(scopedCaseId);
            conversation = (LegalAiConversationJpaEntity)this.conversationRepository.save(conversation);
        }
        List<LegalAiMessageJpaEntity> recent = this.messageRepository.findByConversationIdAndArchivedFalseOrderByCreatedAtAsc(conversation.getId());
        LegalAiConversationMemory.MemoryState memoryState = this.conversationMemory.prepare(conversation, recent);
        conversation = memoryState.conversation();
        recent = memoryState.recentMessages();
        String userText = request.getMessage() == null ? "" : request.getMessage().trim();
        boolean hasDocuments = request.getDocumentIds() != null && !request.getDocumentIds().isEmpty();
        LegalAiQueryPlan queryPlan = this.queryAnalyzer.analyze(userText, hasDocuments);
        progressListener.onProgress(new LegalAiProgressListener.ProgressEvent("analyzed", Map.of("intent", queryPlan.intent().name(), "needsRag", queryPlan.needsRag())));
        String contextualizedQuery = this.queryContextualizer.contextualize(userText, recent);
        String retrievalQuery = queryPlan.retrievalQuery(contextualizedQuery);
        String attachmentContext = this.saveAttachments(conversation.getId(), files);
        String caseContext = this.contextBuilder.buildCaseContext(scopedCaseId, user);
        progressListener.onProgress(new LegalAiProgressListener.ProgressEvent("retrieving", Map.of("needsRag", queryPlan.needsRag())));
        Object documentContext = this.retrievalPipeline.retrieve(queryPlan, request.getDocumentIds(), retrievalQuery, scopedCaseId, user);
        if (!attachmentContext.isBlank()) {
            documentContext = (String)(documentContext == null ? "" : documentContext) + "\n" + attachmentContext;
        }
        List<LegalAiChatResponse.LegalAiSourceResponse> documentSources = this.documentCitationBuilder.build((String)documentContext);
        LegalAiCitationBuilder.PreparedContext preparedCitations = this.citationBuilder.prepare((String)documentContext);
        LegalAiProgressMetrics progressMetrics = LegalAiProgressMetrics.from(preparedCitations.citations());
        progressListener.onProgress(new LegalAiProgressListener.ProgressEvent("retrieved", Map.of("documentCount", progressMetrics.documentCount(), "chunkCount", progressMetrics.selectedChunkCount())));
        progressListener.onProgress(new LegalAiProgressListener.ProgressEvent("reranked", Map.of("selectedCount", progressMetrics.selectedChunkCount())));
        documentContext = preparedCitations.promptContext();
        log.info("[AI_CHAT] conversation_id={} intent={} sub_queries={} document_context_chars={} has_law_rag={}", new Object[]{conversation.getId(), queryPlan.intent(), queryPlan.subQueries().size(), documentContext == null ? 0 : ((String)documentContext).length(), documentContext != null && ((String)documentContext).contains("[PUBLIC LAW CORPUS - PAGEINDEX TREE SEARCH]")});
        if (userText.isBlank() && !attachmentContext.isBlank()) {
            userText = "Ph\u00e2n t\u00edch c\u00e1c t\u1ec7p \u0111\u00e3 t\u1ea3i l\u00ean.";
        }
        LegalAiMessageJpaEntity userMessage = LegalAiMessageJpaEntity.builder().conversationId(conversation.getId()).role("USER").content(userText).contentType(files == null || files.isEmpty() ? "TEXT" : "TEXT_WITH_ATTACHMENTS").build();
        this.messageRepository.save(userMessage);
        List<ShopAiClient.AiMessage> promptMessages = this.promptBuilder.buildChatMessages(conversation.getMode(), this.configPolicy.allowedConfig(user, request.getAiConfig()), conversation.getSummary(), recent, caseContext, (String)documentContext, userText);
        progressListener.onProgress(new LegalAiProgressListener.ProgressEvent("generating", Map.of()));
        try {
            aiResult = this.aiClient.chat(promptMessages);
        }
        catch (Exception e) {
            this.saveRun(conversation.getId(), "SHOPAIKEY", this.aiClient.getModel(), promptMessages.toString(), null, null, "ERROR", e.getMessage());
            throw e;
        }
        LegalAiCitationBuilder.AnswerReferences answerReferences = this.citationBuilder.parseAnswerReferences(aiResult.getAnswer());
        String answer = answerReferences.answer();
        List<LegalAiChatResponse.LegalAiCitationResponse> citations = this.citationBuilder.usedByAnswer(preparedCitations.citations(), answer);
        if (citations.isEmpty() && !preparedCitations.citations().isEmpty()) {
            citations = preparedCitations.citations().stream().limit(3L).toList();
        }
        ArrayList<LegalAiChatResponse.LegalAiSourceResponse> webSources = new ArrayList<LegalAiChatResponse.LegalAiSourceResponse>(this.citationBuilder.fromProviderSources(aiResult.getSources(), aiResult.getProvider()));
        webSources.addAll(answerReferences.sources());
        List<LegalAiChatResponse.LegalAiSourceResponse> sources = this.citationBuilder.selectSources(this.citationBuilder.toSources(citations), documentSources, webSources);
        LegalAiMessageJpaEntity assistantMessage = LegalAiMessageJpaEntity.builder().conversationId(conversation.getId()).role("ASSISTANT").content(answer).contentType("TEXT").sourcesJson(this.sourceCodec.encode(sources)).build();
        this.messageRepository.save(assistantMessage);
        GeneratedFileFormat generatedFileFormat = this.requestedFileFormat(userText);
        if (generatedFileFormat != GeneratedFileFormat.NONE) {
            String extension = generatedFileFormat == GeneratedFileFormat.EXCEL ? ".xlsx" : ".docx";
            String contentType = generatedFileFormat == GeneratedFileFormat.EXCEL ? "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" : "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            String generatedFileName = this.sessionCode(conversation) + "_AI" + extension;
            this.messageRepository.save(LegalAiMessageJpaEntity.builder().conversationId(conversation.getId()).role("ASSISTANT_ATTACHMENT").content("T\u1ec7p do AI t\u1ea1o: " + generatedFileName).contentType(contentType).fileName(generatedFileName).ocrText(answer).build());
        }
        this.saveRun(conversation.getId(), aiResult.getProvider(), aiResult.getModel(), aiResult.getRequestJson(), aiResult.getResponseJson(), aiResult.getAnswer(), "SUCCESS", null);
        if (conversation.getTitle() == null || conversation.getTitle().isBlank()) {
            conversation.setTitle(this.promptBuilder.titleFrom(userText));
        }
        conversation = (LegalAiConversationJpaEntity)this.conversationRepository.save(conversation);
        log.info("[AI_CHAT] conversation_id={} provider={} model={} sources={}", new Object[]{conversation.getId(), aiResult.getProvider(), aiResult.getModel(), sources.size()});
        LegalAiChatResponse response = LegalAiChatResponse.builder().conversationId(conversation.getId()).sessionCode(this.sessionCode(conversation)).answer(answer).provider(aiResult.getProvider()).model(aiResult.getModel()).mode(conversation.getMode()).sources(sources).citations(citations).messages(this.toMessageResponses(this.messageRepository.findByConversationIdOrderByCreatedAtAsc(conversation.getId()))).updatedAt(conversation.getUpdatedAt()).build();
        progressListener.onProgress(new LegalAiProgressListener.ProgressEvent("completed", Map.of("response", response)));
        return response;
    }

    public List<LegalAiConversationResponse> listConversations(User user) {
        this.requireUse(user);
        return this.conversationRepository.findTop30ByUserIdOrderByUpdatedAtDesc(user.getId()).stream().map(this::toConversationResponse).toList();
    }

    @Transactional
    public LegalAiConversationResponse createConversation(User user) {
        this.requireUse(user);
        LegalAiConversationJpaEntity conversation = (LegalAiConversationJpaEntity)this.conversationRepository.saveAndFlush(LegalAiConversationJpaEntity.builder().userId(user.getId()).mode("LEGAL_ADVICE").status("ACTIVE").build());
        return this.toConversationResponse(conversation);
    }

    public List<LegalAiMessageResponse> listMessages(User user, Long conversationId) {
        this.requireUse(user);
        LegalAiConversationJpaEntity conversation = this.conversationRepository.findByIdAndUserId(conversationId, user.getId()).orElseThrow(() -> new IllegalArgumentException("Kh\u00f4ng t\u00ecm th\u1ea5y \u0111o\u1ea1n chat #" + conversationId));
        return this.toMessageResponses(this.messageRepository.findByConversationIdOrderByCreatedAtAsc(conversation.getId()));
    }

    public MessageDownload downloadConversation(User user, Long conversationId) {
        this.requireUse(user);
        LegalAiConversationJpaEntity conversation = this.conversationRepository.findByIdAndUserId(conversationId, user.getId()).orElseThrow(() -> new IllegalArgumentException("Conversation not found: " + conversationId));
        List<LegalAiMessageJpaEntity> messages = this.messageRepository.findByConversationIdOrderByCreatedAtAsc(conversation.getId());
        if (messages.isEmpty()) {
            throw new IllegalArgumentException("Conversation has no messages");
        }
        return new MessageDownload(this.sessionCode(conversation) + ".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", this.createConversationDocx(conversation, messages));
    }

    public MessageDownload downloadMessage(User user, Long messageId) {
        this.requireUse(user);
        LegalAiMessageJpaEntity message = (LegalAiMessageJpaEntity)this.messageRepository.findById(messageId).orElseThrow(() -> new IllegalArgumentException("Message not found: " + messageId));
        this.conversationRepository.findByIdAndUserId(message.getConversationId(), user.getId()).orElseThrow(() -> new IllegalArgumentException("Message does not belong to the current user"));
        if ("ASSISTANT_ATTACHMENT".equals(message.getRole())) {
            String source;
            String fileName = this.safeFileName(message.getFileName(), "ai-generated-" + messageId + ".docx");
            String string = source = message.getOcrText() == null ? "" : message.getOcrText();
            if (fileName.toLowerCase().endsWith(".xlsx")) {
                return new MessageDownload(fileName, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", this.createAnswerXlsx(source));
            }
            return new MessageDownload(fileName, "application/vnd.openxmlformats-officedocument.wordprocessingml.document", this.createAnswerDocx(source));
        }
        if ("USER_ATTACHMENT".equals(message.getRole())) {
            if (message.getFilePath() == null || message.getFilePath().isBlank()) {
                throw new IllegalArgumentException("Attachment path is empty");
            }
            try {
                Path path = Path.of(message.getFilePath(), new String[0]);
                if (!Files.isRegularFile(path, new LinkOption[0])) {
                    throw new IllegalArgumentException("Attachment no longer exists");
                }
                String fileName = this.safeFileName(message.getFileName(), "attachment-" + messageId);
                String contentType = message.getContentType();
                if (contentType == null || contentType.isBlank() || "FILE".equals(contentType) || "IMAGE".equals(contentType)) {
                    contentType = Files.probeContentType(path);
                }
                return new MessageDownload(fileName, contentType == null ? "application/octet-stream" : contentType, Files.readAllBytes(path));
            }
            catch (IOException e) {
                throw new IllegalStateException("Cannot read chat attachment", e);
            }
        }
        if (!"ASSISTANT".equals(message.getRole())) {
            throw new IllegalArgumentException("Only AI answers and attachments can be downloaded");
        }
        return new MessageDownload("legal-ai-answer-" + messageId + ".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", this.createAnswerDocx(message.getContent()));
    }

    @Transactional
    public void deleteConversation(User user, Long conversationId) {
        this.requireUse(user);
        LegalAiConversationJpaEntity conversation = this.conversationRepository.findByIdAndUserId(conversationId, user.getId()).orElseThrow(() -> new IllegalArgumentException("Kh\u00f4ng t\u00ecm th\u1ea5y \u0111o\u1ea1n chat #" + conversationId));
        this.runRepository.deleteByConversationId(conversation.getId());
        this.messageRepository.deleteByConversationId(conversation.getId());
        this.conversationRepository.delete(conversation);
    }

    private LegalAiConversationJpaEntity getOrCreateConversation(User user, LegalAiChatRequest request) {
        if (request.getConversationId() != null) {
            return this.conversationRepository.findByIdAndUserId(request.getConversationId(), user.getId()).orElseThrow(() -> new IllegalArgumentException("Kh\u00f4ng t\u00ecm th\u1ea5y \u0111o\u1ea1n chat #" + request.getConversationId()));
        }
        return (LegalAiConversationJpaEntity)this.conversationRepository.save(LegalAiConversationJpaEntity.builder().userId(user.getId()).caseId(request.getCaseId()).mode(request.getMode() == null || request.getMode().isBlank() ? "LEGAL_ADVICE" : request.getMode()).title(this.promptBuilder.titleFrom(request.getMessage())).status("ACTIVE").build());
    }

    private String saveAttachments(Long conversationId, List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            return "";
        }
        StringBuilder context = new StringBuilder();
        context.append("[T\u1ec6P NG\u01af\u1edcI D\u00d9NG T\u1ea2I L\u00caN]\n");
        for (MultipartFile file : files) {
            if (file == null || file.isEmpty()) continue;
            try {
                LegalAiAttachmentExtractor.AttachmentData data = this.attachmentExtractor.saveAndExtract(file);
                this.messageRepository.save(LegalAiMessageJpaEntity.builder().conversationId(conversationId).role("USER_ATTACHMENT").content("T\u1ec7p \u0111\u00ednh k\u00e8m: " + data.fileName()).contentType(data.contentType() == null || !data.contentType().startsWith("image/") ? "FILE" : "IMAGE").fileName(data.fileName()).filePath(data.filePath()).ocrText(data.extractedText()).build());
                context.append("- ").append(data.fileName()).append(" (").append(data.contentType() == null ? "unknown" : data.contentType()).append(")\n");
                if (data.extractedText() != null && !data.extractedText().isBlank()) {
                    context.append("  N\u1ed9i dung tr\u00edch xu\u1ea5t:\n").append(this.limit(data.extractedText(), 4000)).append("\n");
                    continue;
                }
                context.append("  Ch\u01b0a c\u00f3 text tr\u00edch xu\u1ea5t. N\u1ebfu l\u00e0 PDF scan ho\u1eb7c \u1ea3nh, c\u1ea7n OCR \u0111\u1ec3 ph\u00e2n t\u00edch s\u00e2u.\n");
            }
            catch (IOException e) {
                context.append("- Kh\u00f4ng l\u01b0u \u0111\u01b0\u1ee3c t\u1ec7p ").append(file.getOriginalFilename()).append(": ").append(e.getMessage()).append("\n");
            }
        }
        return context.toString();
    }

    private void saveRun(Long conversationId, String provider, String model, String requestJson, String responseJson, String outputText, String status, String error) {
        this.runRepository.save(LegalAiRunJpaEntity.builder().conversationId(conversationId).provider(provider).model(model).requestJson(requestJson).responseJson(responseJson).outputText(outputText).status(status).errorMessage(error).build());
    }

    private void requireUse(User user) {
        if (user != null && user.getRole() != null && AI_ALLOWED_ROLES.contains(user.getRole().getCode())) {
            return;
        }
        this.permissionChecker.requirePermission(user, "ai.assistant.use");
    }

    private LegalAiConversationResponse toConversationResponse(LegalAiConversationJpaEntity c) {
        return LegalAiConversationResponse.builder().id(c.getId()).sessionCode(this.sessionCode(c)).caseId(c.getCaseId()).title(c.getTitle()).mode(c.getMode()).status(c.getStatus()).createdAt(c.getCreatedAt()).updatedAt(c.getUpdatedAt()).build();
    }

    private String sessionCode(LegalAiConversationJpaEntity conversation) {
        OffsetDateTime createdAt = conversation.getCreatedAt() == null ? OffsetDateTime.now(SESSION_ZONE) : conversation.getCreatedAt();
        return createdAt.atZoneSameInstant(SESSION_ZONE).format(SESSION_CODE_FORMAT) + "_" + conversation.getId();
    }

    private List<LegalAiMessageResponse> toMessageResponses(List<LegalAiMessageJpaEntity> messages) {
        return messages.stream().sorted(Comparator.comparing(LegalAiMessageJpaEntity::getCreatedAt, Comparator.nullsLast(Comparator.naturalOrder()))).map(m -> LegalAiMessageResponse.builder().id(m.getId()).role(m.getRole()).content(m.getContent()).contentType(m.getContentType()).fileName(m.getFileName()).downloadUrl(this.downloadUrl((LegalAiMessageJpaEntity)m)).sources(this.sourceCodec.decode(m.getSourcesJson())).createdAt(m.getCreatedAt()).build()).toList();
    }

    private String downloadUrl(LegalAiMessageJpaEntity message) {
        if (message.getId() == null) {
            return null;
        }
        return switch (message.getRole()) {
            case "ASSISTANT", "USER_ATTACHMENT", "ASSISTANT_ATTACHMENT" -> "/ai/messages/" + message.getId() + "/download";
            default -> null;
        };
    }

    private GeneratedFileFormat requestedFileFormat(String request) {
        if (request == null || request.isBlank()) {
            return GeneratedFileFormat.NONE;
        }
        String value = request.toLowerCase();
        boolean asksForFile = value.matches("(?s).*(file|t\u1ec7p|word|docx|excel|xlsx|b\u1ea3ng t\u00ednh|spreadsheet|t\u1ea3i xu\u1ed1ng|download|\u6587\u4ef6|\u4e0b\u8f09|\u8a66\u7b97\u8868).*");
        boolean asksToCreate = value.matches("(?s).*(t\u1ea1o|so\u1ea1n|l\u1eadp|l\u00e0m|xu\u1ea5t|g\u1eedi|tr\u1ea3|cho t\u00f4i|cung c\u1ea5p|generate|create|export|give me|send me|\u751f\u6210|\u5efa\u7acb|\u88fd\u4f5c|\u532f\u51fa|\u7d66\u6211).*");
        if (!asksForFile || !asksToCreate) {
            return GeneratedFileFormat.NONE;
        }
        if (value.matches("(?s).*(excel|xlsx|b\u1ea3ng t\u00ednh|spreadsheet|\u8a66\u7b97\u8868).*")) {
            return GeneratedFileFormat.EXCEL;
        }
        if (value.matches("(?s).*(word|docx|v\u0103n b\u1ea3n|\u0111\u01a1n|h\u1ee3p \u0111\u1ed3ng|bi\u00ean b\u1ea3n|c\u00f4ng v\u0103n|\u5831\u544a|\u5408\u7d04|\u6587\u4ef6).*")) {
            return GeneratedFileFormat.WORD;
        }
        if (value.matches("(?s).*(b\u1ea3ng|danh s\u00e1ch|th\u1ed1ng k\u00ea|c\u1ed9t|h\u00e0ng|table|list|statistics).*")) {
            return GeneratedFileFormat.EXCEL;
        }
        return GeneratedFileFormat.WORD;
    }

    private byte[] createAnswerDocx(String content) {
        try {
            WordprocessingMLPackage pkg = WordprocessingMLPackage.createPackage();
            MainDocumentPart main = pkg.getMainDocumentPart();
            main.addStyledParagraphOfText("Title", "LEGAL PROTECH - AI LEGAL ASSISTANT");
            main.addParagraphOfText("");
            this.appendWordContent(main, content);
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            pkg.save((OutputStream)output);
            return output.toByteArray();
        }
        catch (Exception e) {
            throw new IllegalStateException("Cannot export AI answer to Word", e);
        }
    }

    /*
     * Enabled aggressive exception aggregation
     */
    private byte[] createAnswerXlsx(String content) {
        try (XSSFWorkbook workbook = new XSSFWorkbook();){
            byte[] byArray;
            try (ByteArrayOutputStream output = new ByteArrayOutputStream();){
                Sheet sheet = workbook.createSheet("D\u1eef li\u1ec7u AI");
                CellStyle headerStyle = workbook.createCellStyle();
                Font headerFont = workbook.createFont();
                headerFont.setBold(true);
                headerStyle.setFont(headerFont);
                headerStyle.setWrapText(true);
                List<String[]> rows = this.markdownTableRows(content);
                if (rows.isEmpty()) {
                    rows.add(new String[]{"N\u1ed9i dung"});
                    for (String line : (content == null ? "" : content).split("\\R")) {
                        if (line.isBlank()) continue;
                        rows.add(new String[]{this.cleanSpreadsheetText(line)});
                    }
                }
                int maxColumns = 1;
                for (int rowIndex = 0; rowIndex < rows.size(); ++rowIndex) {
                    String[] values = rows.get(rowIndex);
                    maxColumns = Math.max(maxColumns, values.length);
                    Row row = sheet.createRow(rowIndex);
                    for (int columnIndex = 0; columnIndex < values.length; ++columnIndex) {
                        Cell cell = row.createCell(columnIndex);
                        cell.setCellValue(this.limitSpreadsheetCell(values[columnIndex]));
                        if (rowIndex != 0) continue;
                        cell.setCellStyle(headerStyle);
                    }
                }
                sheet.createFreezePane(0, 1);
                sheet.setAutoFilter(new CellRangeAddress(0, 0, 0, maxColumns - 1));
                for (int columnIndex = 0; columnIndex < maxColumns; ++columnIndex) {
                    sheet.autoSizeColumn(columnIndex);
                    sheet.setColumnWidth(columnIndex, Math.min(sheet.getColumnWidth(columnIndex) + 768, 15360));
                }
                workbook.write((OutputStream)output);
                byArray = output.toByteArray();
            }
            return byArray;
        }
        catch (Exception e) {
            throw new IllegalStateException("Cannot export AI answer to Excel", e);
        }
    }

    private List<String[]> markdownTableRows(String content) {
        ArrayList<String[]> rows = new ArrayList<String[]>();
        for (String rawLine : (content == null ? "" : content).split("\\R")) {
            String line = rawLine.trim();
            if (line.chars().filter(ch -> ch == 124).count() < 2L) continue;
            if (line.startsWith("|")) {
                line = line.substring(1);
            }
            if (line.endsWith("|")) {
                line = line.substring(0, line.length() - 1);
            }
            String[] cells = line.split("\\|", -1);
            boolean separator = true;
            for (String cell : cells) {
                if (cell.trim().matches(":?-{3,}:?")) continue;
                separator = false;
                break;
            }
            if (separator) continue;
            for (int i = 0; i < cells.length; ++i) {
                cells[i] = this.cleanSpreadsheetText(cells[i]);
            }
            rows.add(cells);
        }
        return rows;
    }

    private String cleanSpreadsheetText(String value) {
        return value == null ? "" : value.trim().replace("**", "").replace("__", "").replace("`", "");
    }

    private String limitSpreadsheetCell(String value) {
        String cleaned = this.cleanSpreadsheetText(value);
        return cleaned.length() <= Short.MAX_VALUE ? cleaned : cleaned.substring(0, Short.MAX_VALUE);
    }

    private byte[] createConversationDocx(LegalAiConversationJpaEntity conversation, List<LegalAiMessageJpaEntity> messages) {
        try {
            WordprocessingMLPackage pkg = WordprocessingMLPackage.createPackage();
            MainDocumentPart main = pkg.getMainDocumentPart();
            main.addStyledParagraphOfText("Title", "LEGAL PROTECH - AI LEGAL ASSISTANT");
            main.addParagraphOfText("Session ID: " + this.sessionCode(conversation));
            main.addStyledParagraphOfText("Heading1", (String)(conversation.getTitle() == null || conversation.getTitle().isBlank() ? "AI conversation #" + conversation.getId() : conversation.getTitle()));
            for (LegalAiMessageJpaEntity message : messages) {
                String role = switch (message.getRole()) {
                    case "ASSISTANT" -> "Lotus Legal AI";
                    case "ASSISTANT_ATTACHMENT" -> "AI generated file";
                    case "USER_ATTACHMENT" -> "User attachment";
                    default -> "User";
                };
                main.addStyledParagraphOfText("Heading2", role);
                if (("USER_ATTACHMENT".equals(message.getRole()) || "ASSISTANT_ATTACHMENT".equals(message.getRole())) && message.getFileName() != null && !message.getFileName().isBlank()) {
                    main.addParagraphOfText("File: " + message.getFileName());
                    continue;
                }
                this.appendWordContent(main, message.getContent());
            }
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            pkg.save((OutputStream)output);
            return output.toByteArray();
        }
        catch (Exception e) {
            throw new IllegalStateException("Cannot export AI conversation to Word", e);
        }
    }

    private void appendWordContent(MainDocumentPart main, String content) {
        for (String rawLine : (content == null ? "" : content).split("\\R", -1)) {
            String line = rawLine.trim();
            if (line.isEmpty()) {
                main.addParagraphOfText("");
                continue;
            }
            if (line.startsWith("### ")) {
                main.addStyledParagraphOfText("Heading3", line.substring(4));
                continue;
            }
            if (line.startsWith("## ")) {
                main.addStyledParagraphOfText("Heading2", line.substring(3));
                continue;
            }
            if (line.startsWith("# ")) {
                main.addStyledParagraphOfText("Heading1", line.substring(2));
                continue;
            }
            main.addParagraphOfText(line.replaceAll("^[-*]\\s+", "- ").replace("**", ""));
        }
    }

    private String safeFileName(String value, String fallback) {
        String name = value == null || value.isBlank() ? fallback : value;
        return name.replaceAll("[\\r\\n\\\\/:*?\"<>|]", "_");
    }

    private String limit(String value, int max) {
        if (value == null) {
            return "";
        }
        return value.length() <= max ? value : value.substring(0, max) + "...";
    }

    private static enum GeneratedFileFormat {
        NONE,
        WORD,
        EXCEL;

    }

    public record MessageDownload(String fileName, String contentType, byte[] data) {
    }
}
