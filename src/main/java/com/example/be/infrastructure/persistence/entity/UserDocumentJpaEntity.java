/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Index
 *  jakarta.persistence.Lob
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.Arrays;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name="user_documents", indexes={@Index(name="idx_userdoc_user", columnList="userId")})
public class UserDocumentJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long userId;
    private String docType;
    private String fileName;
    private String contentType;
    private Long fileSize;
    @Lob
    @Column(columnDefinition="LONGBLOB")
    private byte[] data;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;

    @Generated
    public static UserDocumentJpaEntityBuilder builder() {
        return new UserDocumentJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getUserId() {
        return this.userId;
    }

    @Generated
    public String getDocType() {
        return this.docType;
    }

    @Generated
    public String getFileName() {
        return this.fileName;
    }

    @Generated
    public String getContentType() {
        return this.contentType;
    }

    @Generated
    public Long getFileSize() {
        return this.fileSize;
    }

    @Generated
    public byte[] getData() {
        return this.data;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Generated
    public void setDocType(String docType) {
        this.docType = docType;
    }

    @Generated
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @Generated
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Generated
    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    @Generated
    public void setData(byte[] data) {
        this.data = data;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UserDocumentJpaEntity)) {
            return false;
        }
        UserDocumentJpaEntity other = (UserDocumentJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$userId = this.getUserId();
        Long other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !((Object)this$userId).equals(other$userId)) {
            return false;
        }
        Long this$fileSize = this.getFileSize();
        Long other$fileSize = other.getFileSize();
        if (this$fileSize == null ? other$fileSize != null : !((Object)this$fileSize).equals(other$fileSize)) {
            return false;
        }
        String this$docType = this.getDocType();
        String other$docType = other.getDocType();
        if (this$docType == null ? other$docType != null : !this$docType.equals(other$docType)) {
            return false;
        }
        String this$fileName = this.getFileName();
        String other$fileName = other.getFileName();
        if (this$fileName == null ? other$fileName != null : !this$fileName.equals(other$fileName)) {
            return false;
        }
        String this$contentType = this.getContentType();
        String other$contentType = other.getContentType();
        if (this$contentType == null ? other$contentType != null : !this$contentType.equals(other$contentType)) {
            return false;
        }
        if (!Arrays.equals(this.getData(), other.getData())) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UserDocumentJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : ((Object)$userId).hashCode());
        Long $fileSize = this.getFileSize();
        result = result * 59 + ($fileSize == null ? 43 : ((Object)$fileSize).hashCode());
        String $docType = this.getDocType();
        result = result * 59 + ($docType == null ? 43 : $docType.hashCode());
        String $fileName = this.getFileName();
        result = result * 59 + ($fileName == null ? 43 : $fileName.hashCode());
        String $contentType = this.getContentType();
        result = result * 59 + ($contentType == null ? 43 : $contentType.hashCode());
        result = result * 59 + Arrays.hashCode(this.getData());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UserDocumentJpaEntity(id=" + this.getId() + ", userId=" + this.getUserId() + ", docType=" + this.getDocType() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", data=" + Arrays.toString(this.getData()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public UserDocumentJpaEntity() {
    }

    @Generated
    public UserDocumentJpaEntity(Long id, Long userId, String docType, String fileName, String contentType, Long fileSize, byte[] data, OffsetDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.docType = docType;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.data = data;
        this.createdAt = createdAt;
    }

    @Generated
    public static class UserDocumentJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private Long userId;
        @Generated
        private String docType;
        @Generated
        private String fileName;
        @Generated
        private String contentType;
        @Generated
        private Long fileSize;
        @Generated
        private byte[] data;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        UserDocumentJpaEntityBuilder() {
        }

        @Generated
        public UserDocumentJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder docType(String docType) {
            this.docType = docType;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder data(byte[] data) {
            this.data = data;
            return this;
        }

        @Generated
        public UserDocumentJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public UserDocumentJpaEntity build() {
            return new UserDocumentJpaEntity(this.id, this.userId, this.docType, this.fileName, this.contentType, this.fileSize, this.data, this.createdAt);
        }

        @Generated
        public String toString() {
            return "UserDocumentJpaEntity.UserDocumentJpaEntityBuilder(id=" + this.id + ", userId=" + this.userId + ", docType=" + this.docType + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", data=" + Arrays.toString(this.data) + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

