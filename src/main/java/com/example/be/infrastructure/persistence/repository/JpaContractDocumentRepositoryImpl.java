/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.ContractDocument;
import com.example.be.domain.repository.ContractDocumentRepository;
import com.example.be.infrastructure.persistence.entity.ContractDocumentJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataContractDocumentRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class JpaContractDocumentRepositoryImpl
implements ContractDocumentRepository {
    private final SpringDataContractDocumentRepository repo;

    public JpaContractDocumentRepositoryImpl(SpringDataContractDocumentRepository repo) {
        this.repo = repo;
    }

    private ContractDocument toDomain(ContractDocumentJpaEntity e) {
        return ContractDocument.builder().id(e.getId()).sha256(e.getSha256()).fileName(e.getFileName()).contentType(e.getContentType()).fileSize(e.getFileSize()).status(e.getStatus()).maskedText(e.getMaskedText()).flags(e.getFlags() == null || e.getFlags().isEmpty() ? List.of() : Arrays.asList(e.getFlags().split("\n"))).riskScore(e.getRiskScore()).riskLabel(e.getRiskLabel()).analysisJson(e.getAnalysisJson()).ownerId(e.getOwnerId()).legalCaseId(e.getLegalCaseId()).legalCaseTitle(e.getLegalCaseTitle()).folderName(e.getFolderName()).originalFilePath(e.getOriginalFilePath()).pageIndexDocId(e.getPageIndexDocId()).pageIndexStatus(e.getPageIndexStatus()).pageIndexError(e.getPageIndexError()).pageIndexMetaJson(e.getPageIndexMetaJson()).pageIndexIndexedAt(e.getPageIndexIndexedAt()).createdAt(e.getCreatedAt()).build();
    }

    @Override
    public ContractDocument save(ContractDocument d) {
        ContractDocumentJpaEntity e = ContractDocumentJpaEntity.builder().id(d.getId()).sha256(d.getSha256()).fileName(d.getFileName()).contentType(d.getContentType()).fileSize(d.getFileSize()).status(d.getStatus()).maskedText(d.getMaskedText()).flags(d.getFlags() == null ? null : String.join((CharSequence)"\n", d.getFlags())).riskScore(d.getRiskScore()).riskLabel(d.getRiskLabel()).analysisJson(d.getAnalysisJson()).ownerId(d.getOwnerId()).legalCaseId(d.getLegalCaseId()).legalCaseTitle(d.getLegalCaseTitle()).folderName(d.getFolderName()).originalFilePath(d.getOriginalFilePath()).pageIndexDocId(d.getPageIndexDocId()).pageIndexStatus(d.getPageIndexStatus()).pageIndexError(d.getPageIndexError()).pageIndexMetaJson(d.getPageIndexMetaJson()).pageIndexIndexedAt(d.getPageIndexIndexedAt()).build();
        return this.toDomain((ContractDocumentJpaEntity)this.repo.save(e));
    }

    @Override
    public List<ContractDocument> findAllRecent() {
        return this.repo.findAllByOrderByCreatedAtDesc().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<ContractDocument> findById(Long id) {
        return this.repo.findById(id).map(this::toDomain);
    }
}

