/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.CaseFile;
import com.example.be.domain.repository.CaseFileRepository;
import com.example.be.infrastructure.persistence.entity.CaseFileJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataCaseFileRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class JpaCaseFileRepositoryImpl
implements CaseFileRepository {
    private final SpringDataCaseFileRepository springDataRepository;

    public JpaCaseFileRepositoryImpl(SpringDataCaseFileRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public CaseFile save(CaseFile file) {
        CaseFileJpaEntity entity = CaseFileJpaEntity.builder().id(file.getId()).legalCaseId(file.getLegalCaseId()).fileName(file.getFileName()).contentType(file.getContentType()).fileSize(file.getFileSize()).folderName(file.getFolderName()).data(file.getData()).driveFileId(file.getDriveFileId()).driveWebViewLink(file.getDriveWebViewLink()).uploadedById(file.getUploadedById()).uploadedByName(file.getUploadedByName()).build();
        CaseFileJpaEntity saved = (CaseFileJpaEntity)this.springDataRepository.save(entity);
        return CaseFile.builder().id(saved.getId()).legalCaseId(saved.getLegalCaseId()).fileName(saved.getFileName()).contentType(saved.getContentType()).fileSize(saved.getFileSize()).folderName(saved.getFolderName()).driveFileId(saved.getDriveFileId()).driveWebViewLink(saved.getDriveWebViewLink()).uploadedById(saved.getUploadedById()).uploadedByName(saved.getUploadedByName()).createdAt(saved.getCreatedAt()).build();
    }

    @Override
    public Optional<CaseFile> findById(Long id) {
        return this.springDataRepository.findById(id).map(e -> CaseFile.builder().id(e.getId()).legalCaseId(e.getLegalCaseId()).fileName(e.getFileName()).contentType(e.getContentType()).fileSize(e.getFileSize()).folderName(e.getFolderName()).data(e.getData()).driveFileId(e.getDriveFileId()).driveWebViewLink(e.getDriveWebViewLink()).uploadedById(e.getUploadedById()).uploadedByName(e.getUploadedByName()).createdAt(e.getCreatedAt()).build());
    }

    @Override
    public List<CaseFile> findMetaByCaseId(Long caseId) {
        return this.springDataRepository.findByLegalCaseIdOrderByCreatedAtDesc(caseId).stream().map(v -> CaseFile.builder().id(v.getId()).legalCaseId(v.getLegalCaseId()).fileName(v.getFileName()).contentType(v.getContentType()).fileSize(v.getFileSize()).folderName(v.getFolderName()).driveFileId(v.getDriveFileId()).driveWebViewLink(v.getDriveWebViewLink()).uploadedById(v.getUploadedById()).uploadedByName(v.getUploadedByName()).createdAt(v.getCreatedAt()).build()).collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        this.springDataRepository.deleteById(id);
    }
}

