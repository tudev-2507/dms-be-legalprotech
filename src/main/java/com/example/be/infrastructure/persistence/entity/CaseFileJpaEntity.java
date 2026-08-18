/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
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
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.Arrays;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name="case_files")
public class CaseFileJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name="legal_case_id", nullable=false)
    private Long legalCaseId;
    @Column(nullable=false)
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String folderName;
    @Lob
    @Column(columnDefinition="LONGBLOB")
    private byte[] data;
    @Column(name="drive_file_id", length=128)
    private String driveFileId;
    @Column(name="drive_web_view_link", length=512)
    private String driveWebViewLink;
    private Long uploadedById;
    private String uploadedByName;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;

    @Generated
    public static CaseFileJpaEntityBuilder builder() {
        return new CaseFileJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getLegalCaseId() {
        return this.legalCaseId;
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
    public byte[] getData() {
        return this.data;
    }

    @Generated
    public String getDriveFileId() {
        return this.driveFileId;
    }

    @Generated
    public String getDriveWebViewLink() {
        return this.driveWebViewLink;
    }

    @Generated
    public Long getUploadedById() {
        return this.uploadedById;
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
    public void setLegalCaseId(Long legalCaseId) {
        this.legalCaseId = legalCaseId;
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
    public void setData(byte[] data) {
        this.data = data;
    }

    @Generated
    public void setDriveFileId(String driveFileId) {
        this.driveFileId = driveFileId;
    }

    @Generated
    public void setDriveWebViewLink(String driveWebViewLink) {
        this.driveWebViewLink = driveWebViewLink;
    }

    @Generated
    public void setUploadedById(Long uploadedById) {
        this.uploadedById = uploadedById;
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
        if (!(o instanceof CaseFileJpaEntity)) {
            return false;
        }
        CaseFileJpaEntity other = (CaseFileJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$legalCaseId = this.getLegalCaseId();
        Long other$legalCaseId = other.getLegalCaseId();
        if (this$legalCaseId == null ? other$legalCaseId != null : !((Object)this$legalCaseId).equals(other$legalCaseId)) {
            return false;
        }
        Long this$fileSize = this.getFileSize();
        Long other$fileSize = other.getFileSize();
        if (this$fileSize == null ? other$fileSize != null : !((Object)this$fileSize).equals(other$fileSize)) {
            return false;
        }
        Long this$uploadedById = this.getUploadedById();
        Long other$uploadedById = other.getUploadedById();
        if (this$uploadedById == null ? other$uploadedById != null : !((Object)this$uploadedById).equals(other$uploadedById)) {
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
        if (!Arrays.equals(this.getData(), other.getData())) {
            return false;
        }
        String this$driveFileId = this.getDriveFileId();
        String other$driveFileId = other.getDriveFileId();
        if (this$driveFileId == null ? other$driveFileId != null : !this$driveFileId.equals(other$driveFileId)) {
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
        return other instanceof CaseFileJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        Long $fileSize = this.getFileSize();
        result = result * 59 + ($fileSize == null ? 43 : ((Object)$fileSize).hashCode());
        Long $uploadedById = this.getUploadedById();
        result = result * 59 + ($uploadedById == null ? 43 : ((Object)$uploadedById).hashCode());
        String $fileName = this.getFileName();
        result = result * 59 + ($fileName == null ? 43 : $fileName.hashCode());
        String $contentType = this.getContentType();
        result = result * 59 + ($contentType == null ? 43 : $contentType.hashCode());
        String $folderName = this.getFolderName();
        result = result * 59 + ($folderName == null ? 43 : $folderName.hashCode());
        result = result * 59 + Arrays.hashCode(this.getData());
        String $driveFileId = this.getDriveFileId();
        result = result * 59 + ($driveFileId == null ? 43 : $driveFileId.hashCode());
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
        return "CaseFileJpaEntity(id=" + this.getId() + ", legalCaseId=" + this.getLegalCaseId() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", folderName=" + this.getFolderName() + ", data=" + Arrays.toString(this.getData()) + ", driveFileId=" + this.getDriveFileId() + ", driveWebViewLink=" + this.getDriveWebViewLink() + ", uploadedById=" + this.getUploadedById() + ", uploadedByName=" + this.getUploadedByName() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public CaseFileJpaEntity() {
    }

    @Generated
    public CaseFileJpaEntity(Long id, Long legalCaseId, String fileName, String contentType, Long fileSize, String folderName, byte[] data, String driveFileId, String driveWebViewLink, Long uploadedById, String uploadedByName, OffsetDateTime createdAt) {
        this.id = id;
        this.legalCaseId = legalCaseId;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.folderName = folderName;
        this.data = data;
        this.driveFileId = driveFileId;
        this.driveWebViewLink = driveWebViewLink;
        this.uploadedById = uploadedById;
        this.uploadedByName = uploadedByName;
        this.createdAt = createdAt;
    }

    @Generated
    public static class CaseFileJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private Long legalCaseId;
        @Generated
        private String fileName;
        @Generated
        private String contentType;
        @Generated
        private Long fileSize;
        @Generated
        private String folderName;
        @Generated
        private byte[] data;
        @Generated
        private String driveFileId;
        @Generated
        private String driveWebViewLink;
        @Generated
        private Long uploadedById;
        @Generated
        private String uploadedByName;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        CaseFileJpaEntityBuilder() {
        }

        @Generated
        public CaseFileJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder folderName(String folderName) {
            this.folderName = folderName;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder data(byte[] data) {
            this.data = data;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder driveFileId(String driveFileId) {
            this.driveFileId = driveFileId;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder driveWebViewLink(String driveWebViewLink) {
            this.driveWebViewLink = driveWebViewLink;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder uploadedById(Long uploadedById) {
            this.uploadedById = uploadedById;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder uploadedByName(String uploadedByName) {
            this.uploadedByName = uploadedByName;
            return this;
        }

        @Generated
        public CaseFileJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public CaseFileJpaEntity build() {
            return new CaseFileJpaEntity(this.id, this.legalCaseId, this.fileName, this.contentType, this.fileSize, this.folderName, this.data, this.driveFileId, this.driveWebViewLink, this.uploadedById, this.uploadedByName, this.createdAt);
        }

        @Generated
        public String toString() {
            return "CaseFileJpaEntity.CaseFileJpaEntityBuilder(id=" + this.id + ", legalCaseId=" + this.legalCaseId + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", folderName=" + this.folderName + ", data=" + Arrays.toString(this.data) + ", driveFileId=" + this.driveFileId + ", driveWebViewLink=" + this.driveWebViewLink + ", uploadedById=" + this.uploadedById + ", uploadedByName=" + this.uploadedByName + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

