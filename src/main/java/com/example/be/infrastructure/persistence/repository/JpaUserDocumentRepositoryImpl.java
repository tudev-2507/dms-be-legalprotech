/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.UserDocument;
import com.example.be.domain.repository.UserDocumentRepository;
import com.example.be.infrastructure.persistence.entity.UserDocumentJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataUserDocumentRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class JpaUserDocumentRepositoryImpl
implements UserDocumentRepository {
    private final SpringDataUserDocumentRepository repo;

    public JpaUserDocumentRepositoryImpl(SpringDataUserDocumentRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDocument save(UserDocument d) {
        UserDocumentJpaEntity saved = (UserDocumentJpaEntity)this.repo.save(UserDocumentJpaEntity.builder().id(d.getId()).userId(d.getUserId()).docType(d.getDocType()).fileName(d.getFileName()).contentType(d.getContentType()).fileSize(d.getFileSize()).data(d.getData()).build());
        return UserDocument.builder().id(saved.getId()).userId(saved.getUserId()).docType(saved.getDocType()).fileName(saved.getFileName()).contentType(saved.getContentType()).fileSize(saved.getFileSize()).createdAt(saved.getCreatedAt()).build();
    }

    @Override
    public List<UserDocument> findMetaByUserId(Long userId) {
        return this.repo.findByUserIdOrderByCreatedAtDesc(userId).stream().map(v -> UserDocument.builder().id(v.getId()).userId(v.getUserId()).docType(v.getDocType()).fileName(v.getFileName()).contentType(v.getContentType()).fileSize(v.getFileSize()).createdAt(v.getCreatedAt()).build()).collect(Collectors.toList());
    }

    @Override
    public Optional<UserDocument> findById(Long id) {
        return this.repo.findById(id).map(e -> UserDocument.builder().id(e.getId()).userId(e.getUserId()).docType(e.getDocType()).fileName(e.getFileName()).contentType(e.getContentType()).fileSize(e.getFileSize()).data(e.getData()).createdAt(e.getCreatedAt()).build());
    }
}

