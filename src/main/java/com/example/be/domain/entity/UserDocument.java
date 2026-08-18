/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import java.time.OffsetDateTime;
import java.util.Arrays;
import lombok.Generated;

public class UserDocument {
    private Long id;
    private Long userId;
    private String docType;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private byte[] data;
    private OffsetDateTime createdAt;

    @Generated
    public static UserDocumentBuilder builder() {
        return new UserDocumentBuilder();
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
        if (!(o instanceof UserDocument)) {
            return false;
        }
        UserDocument other = (UserDocument)o;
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
        return other instanceof UserDocument;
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
        return "UserDocument(id=" + this.getId() + ", userId=" + this.getUserId() + ", docType=" + this.getDocType() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", data=" + Arrays.toString(this.getData()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public UserDocument() {
    }

    @Generated
    public UserDocument(Long id, Long userId, String docType, String fileName, String contentType, Long fileSize, byte[] data, OffsetDateTime createdAt) {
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
    public static class UserDocumentBuilder {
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
        UserDocumentBuilder() {
        }

        @Generated
        public UserDocumentBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public UserDocumentBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public UserDocumentBuilder docType(String docType) {
            this.docType = docType;
            return this;
        }

        @Generated
        public UserDocumentBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public UserDocumentBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public UserDocumentBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public UserDocumentBuilder data(byte[] data) {
            this.data = data;
            return this;
        }

        @Generated
        public UserDocumentBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public UserDocument build() {
            return new UserDocument(this.id, this.userId, this.docType, this.fileName, this.contentType, this.fileSize, this.data, this.createdAt);
        }

        @Generated
        public String toString() {
            return "UserDocument.UserDocumentBuilder(id=" + this.id + ", userId=" + this.userId + ", docType=" + this.docType + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", data=" + Arrays.toString(this.data) + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

