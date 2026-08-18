/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.UserDocumentJpaEntity;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataUserDocumentRepository
extends JpaRepository<UserDocumentJpaEntity, Long> {
    public List<MetaView> findByUserIdOrderByCreatedAtDesc(Long var1);

    public static interface MetaView {
        public Long getId();

        public Long getUserId();

        public String getDocType();

        public String getFileName();

        public String getContentType();

        public Long getFileSize();

        public OffsetDateTime getCreatedAt();
    }
}

