/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Service
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.CaseFileResponse;
import com.example.be.application.service.CaseAccessPolicy;
import com.example.be.domain.entity.CaseFile;
import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.CaseFileRepository;
import com.example.be.infrastructure.storage.GoogleDriveOriginalStorage;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CaseFileUseCase {
    private static final Set<String> BLOCKED_EXTENSIONS = Set.of("exe", "com", "bat", "cmd", "msi", "scr", "jar", "js", "jse", "vbs", "ps1", "sh", "html", "htm", "svg");
    private final CaseFileRepository caseFileRepository;
    private final GoogleDriveOriginalStorage driveStorage;
    private final CaseAccessPolicy caseAccessPolicy;
    @Value(value="${app.case-files.max-bytes:52428800}")
    private long maxFileBytes = 0x3200000L;

    public CaseFileUseCase(CaseFileRepository caseFileRepository, GoogleDriveOriginalStorage driveStorage, CaseAccessPolicy caseAccessPolicy) {
        this.caseFileRepository = caseFileRepository;
        this.driveStorage = driveStorage;
        this.caseAccessPolicy = caseAccessPolicy;
    }

    public CaseFileResponse upload(Long caseId, MultipartFile file, User currentUser) throws IOException {
        return this.upload(caseId, file, currentUser, null);
    }

    public CaseFileResponse upload(Long caseId, MultipartFile file, User currentUser, String folderName) throws IOException {
        this.caseAccessPolicy.requireAccess(caseId, currentUser);
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("T\u1ec7p r\u1ed7ng ho\u1eb7c kh\u00f4ng h\u1ee3p l\u1ec7.");
        }
        if (file.getSize() < 0L || file.getSize() > this.maxFileBytes) {
            throw new IllegalArgumentException("T\u1ec7p v\u01b0\u1ee3t qu\u00e1 dung l\u01b0\u1ee3ng cho ph\u00e9p.");
        }
        String name = this.safeFileName(file.getOriginalFilename());
        this.rejectActiveContent(name);
        byte[] data = file.getBytes();
        if ((long)data.length > this.maxFileBytes) {
            throw new IllegalArgumentException("T\u1ec7p v\u01b0\u1ee3t qu\u00e1 dung l\u01b0\u1ee3ng cho ph\u00e9p.");
        }
        GoogleDriveOriginalStorage.StoredFile stored = this.driveStorage.store(name, file.getContentType(), data, this.sha256(data));
        CaseFile toSave = CaseFile.builder().legalCaseId(caseId).fileName(name).contentType(file.getContentType()).fileSize(file.getSize()).folderName(this.cleanFolder(folderName)).data(null).driveFileId(stored.fileId()).driveWebViewLink(stored.webViewLink()).uploadedById(currentUser != null ? currentUser.getId() : null).uploadedByName(currentUser != null ? currentUser.getFullName() : null).build();
        return this.toResponse(this.caseFileRepository.save(toSave));
    }

    public List<CaseFileResponse> list(Long caseId, User currentUser) {
        this.caseAccessPolicy.requireAccess(caseId, currentUser);
        return this.caseFileRepository.findMetaByCaseId(caseId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public CaseFile download(Long caseId, Long fileId, User currentUser) {
        this.caseAccessPolicy.requireAccess(caseId, currentUser);
        CaseFile f = this.caseFileRepository.findById(fileId).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y t\u1ec7p."));
        if (f.getLegalCaseId() == null || !f.getLegalCaseId().equals(caseId)) {
            throw new RuntimeException("T\u1ec7p kh\u00f4ng thu\u1ed9c v\u1ee5 vi\u1ec7c n\u00e0y.");
        }
        if (f.getDriveFileId() != null && !f.getDriveFileId().isBlank()) {
            try {
                f.setData(this.driveStorage.load(f.getDriveFileId()));
            }
            catch (IOException e) {
                throw new RuntimeException("Cannot download file from Google Drive", e);
            }
        }
        return f;
    }

    public void delete(Long caseId, Long fileId, User currentUser) {
        boolean isUploader;
        LegalCase legalCase = this.caseAccessPolicy.requireAccess(caseId, currentUser);
        CaseFile f = this.caseFileRepository.findById(fileId).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y t\u1ec7p."));
        if (f.getLegalCaseId() == null || !f.getLegalCaseId().equals(caseId)) {
            throw new RuntimeException("T\u1ec7p kh\u00f4ng thu\u1ed9c v\u1ee5 vi\u1ec7c n\u00e0y.");
        }
        boolean bl = isUploader = currentUser != null && currentUser.getId() != null && currentUser.getId().equals(f.getUploadedById());
        if (!isUploader) {
            this.caseAccessPolicy.requireManageAccess(legalCase, currentUser);
        }
        if (f.getDriveFileId() != null && !f.getDriveFileId().isBlank()) {
            try {
                this.driveStorage.delete(f.getDriveFileId());
            }
            catch (IOException e) {
                throw new RuntimeException("Cannot delete file from Google Drive", e);
            }
        }
        this.caseFileRepository.deleteById(fileId);
    }

    private CaseFileResponse toResponse(CaseFile f) {
        return CaseFileResponse.builder().id(f.getId()).fileName(f.getFileName()).contentType(f.getContentType()).fileSize(f.getFileSize()).folderName(f.getFolderName()).driveWebViewLink(f.getDriveWebViewLink()).uploadedByName(f.getUploadedByName()).createdAt(f.getCreatedAt()).build();
    }

    private String sha256(byte[] data) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data));
        }
        catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }

    private String cleanFolder(String folderName) {
        String v = folderName == null ? "" : folderName.trim();
        return v.isBlank() ? "T\u00e0i li\u1ec7u h\u1ee3p \u0111\u1ed3ng" : v;
    }

    private String safeFileName(String originalName) {
        String normalized = originalName == null ? "" : originalName.replace('\\', '/');
        String fileName = normalized.substring(normalized.lastIndexOf(47) + 1).trim();
        if (fileName.isBlank() || fileName.equals(".") || fileName.equals("..")) {
            return "tep-khong-ten";
        }
        return fileName.length() <= 255 ? fileName : fileName.substring(fileName.length() - 255);
    }

    private void rejectActiveContent(String fileName) {
        String extension;
        int dot = fileName.lastIndexOf(46);
        String string = extension = dot < 0 ? "" : fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
        if (BLOCKED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("\u0110\u1ecbnh d\u1ea1ng t\u1ec7p kh\u00f4ng \u0111\u01b0\u1ee3c ph\u00e9p.");
        }
    }
}

