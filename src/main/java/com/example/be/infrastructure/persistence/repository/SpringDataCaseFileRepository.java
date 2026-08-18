/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.CaseFileJpaEntity;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataCaseFileRepository
extends JpaRepository<CaseFileJpaEntity, Long> {
    public List<CaseFileMetaView> findByLegalCaseIdOrderByCreatedAtDesc(Long var1);

    public static interface CaseFileMetaView {
        public Long getId();

        public Long getLegalCaseId();

        public String getFileName();

        public String getContentType();

        public Long getFileSize();

        public String getFolderName();

        public String getDriveFileId();

        public String getDriveWebViewLink();

        public Long getUploadedById();

        public String getUploadedByName();

        public OffsetDateTime getCreatedAt();
    }
}

