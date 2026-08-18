/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.time.OffsetDateTime;
import lombok.Generated;

public class CaseFileResponse {
    private Long id;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String folderName;
    private String driveWebViewLink;
    private String uploadedByName;
    private OffsetDateTime createdAt;

    @Generated
    public static CaseFileResponseBuilder builder() {
        return new CaseFileResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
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
    public String getFolderName() {
        return this.folderName;
    }

    @Generated
    public String getDriveWebViewLink() {
        return this.driveWebViewLink;
    }

    @Generated
    public String getUploadedByName() {
        return this.uploadedByName;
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
    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    @Generated
    public void setDriveWebViewLink(String driveWebViewLink) {
        this.driveWebViewLink = driveWebViewLink;
    }

    @Generated
    public void setUploadedByName(String uploadedByName) {
        this.uploadedByName = uploadedByName;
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
        if (!(o instanceof CaseFileResponse)) {
            return false;
        }
        CaseFileResponse other = (CaseFileResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$fileSize = this.getFileSize();
        Long other$fileSize = other.getFileSize();
        if (this$fileSize == null ? other$fileSize != null : !((Object)this$fileSize).equals(other$fileSize)) {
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
        String this$folderName = this.getFolderName();
        String other$folderName = other.getFolderName();
        if (this$folderName == null ? other$folderName != null : !this$folderName.equals(other$folderName)) {
            return false;
        }
        String this$driveWebViewLink = this.getDriveWebViewLink();
        String other$driveWebViewLink = other.getDriveWebViewLink();
        if (this$driveWebViewLink == null ? other$driveWebViewLink != null : !this$driveWebViewLink.equals(other$driveWebViewLink)) {
            return false;
        }
        String this$uploadedByName = this.getUploadedByName();
        String other$uploadedByName = other.getUploadedByName();
        if (this$uploadedByName == null ? other$uploadedByName != null : !this$uploadedByName.equals(other$uploadedByName)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CaseFileResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $fileSize = this.getFileSize();
        result = result * 59 + ($fileSize == null ? 43 : ((Object)$fileSize).hashCode());
        String $fileName = this.getFileName();
        result = result * 59 + ($fileName == null ? 43 : $fileName.hashCode());
        String $contentType = this.getContentType();
        result = result * 59 + ($contentType == null ? 43 : $contentType.hashCode());
        String $folderName = this.getFolderName();
        result = result * 59 + ($folderName == null ? 43 : $folderName.hashCode());
        String $driveWebViewLink = this.getDriveWebViewLink();
        result = result * 59 + ($driveWebViewLink == null ? 43 : $driveWebViewLink.hashCode());
        String $uploadedByName = this.getUploadedByName();
        result = result * 59 + ($uploadedByName == null ? 43 : $uploadedByName.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CaseFileResponse(id=" + this.getId() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", folderName=" + this.getFolderName() + ", driveWebViewLink=" + this.getDriveWebViewLink() + ", uploadedByName=" + this.getUploadedByName() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public CaseFileResponse() {
    }

    @Generated
    public CaseFileResponse(Long id, String fileName, String contentType, Long fileSize, String folderName, String driveWebViewLink, String uploadedByName, OffsetDateTime createdAt) {
        this.id = id;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.folderName = folderName;
        this.driveWebViewLink = driveWebViewLink;
        this.uploadedByName = uploadedByName;
        this.createdAt = createdAt;
    }

    @Generated
    public static class CaseFileResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String fileName;
        @Generated
        private String contentType;
        @Generated
        private Long fileSize;
        @Generated
        private String folderName;
        @Generated
        private String driveWebViewLink;
        @Generated
        private String uploadedByName;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        CaseFileResponseBuilder() {
        }

        @Generated
        public CaseFileResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder folderName(String folderName) {
            this.folderName = folderName;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder driveWebViewLink(String driveWebViewLink) {
            this.driveWebViewLink = driveWebViewLink;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder uploadedByName(String uploadedByName) {
            this.uploadedByName = uploadedByName;
            return this;
        }

        @Generated
        public CaseFileResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public CaseFileResponse build() {
            return new CaseFileResponse(this.id, this.fileName, this.contentType, this.fileSize, this.folderName, this.driveWebViewLink, this.uploadedByName, this.createdAt);
        }

        @Generated
        public String toString() {
            return "CaseFileResponse.CaseFileResponseBuilder(id=" + this.id + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", folderName=" + this.folderName + ", driveWebViewLink=" + this.driveWebViewLink + ", uploadedByName=" + this.uploadedByName + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

