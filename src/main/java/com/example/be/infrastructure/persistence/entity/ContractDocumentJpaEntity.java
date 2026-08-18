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
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name="contract_documents", indexes={@Index(name="idx_cdoc_owner", columnList="ownerId")})
public class ContractDocumentJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(length=64)
    private String sha256;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String status;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String maskedText;
    @Lob
    @Column(columnDefinition="TEXT")
    private String flags;
    private Integer riskScore;
    private String riskLabel;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String analysisJson;
    private Long ownerId;
    private Long legalCaseId;
    private String legalCaseTitle;
    private String folderName;
    @Column(length=1024)
    private String originalFilePath;
    @Column(length=128)
    private String pageIndexDocId;
    @Column(length=32)
    private String pageIndexStatus;
    @Lob
    @Column(columnDefinition="TEXT")
    private String pageIndexError;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String pageIndexMetaJson;
    private OffsetDateTime pageIndexIndexedAt;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;

    @Generated
    public static ContractDocumentJpaEntityBuilder builder() {
        return new ContractDocumentJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getSha256() {
        return this.sha256;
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
    public String getStatus() {
        return this.status;
    }

    @Generated
    public String getMaskedText() {
        return this.maskedText;
    }

    @Generated
    public String getFlags() {
        return this.flags;
    }

    @Generated
    public Integer getRiskScore() {
        return this.riskScore;
    }

    @Generated
    public String getRiskLabel() {
        return this.riskLabel;
    }

    @Generated
    public String getAnalysisJson() {
        return this.analysisJson;
    }

    @Generated
    public Long getOwnerId() {
        return this.ownerId;
    }

    @Generated
    public Long getLegalCaseId() {
        return this.legalCaseId;
    }

    @Generated
    public String getLegalCaseTitle() {
        return this.legalCaseTitle;
    }

    @Generated
    public String getFolderName() {
        return this.folderName;
    }

    @Generated
    public String getOriginalFilePath() {
        return this.originalFilePath;
    }

    @Generated
    public String getPageIndexDocId() {
        return this.pageIndexDocId;
    }

    @Generated
    public String getPageIndexStatus() {
        return this.pageIndexStatus;
    }

    @Generated
    public String getPageIndexError() {
        return this.pageIndexError;
    }

    @Generated
    public String getPageIndexMetaJson() {
        return this.pageIndexMetaJson;
    }

    @Generated
    public OffsetDateTime getPageIndexIndexedAt() {
        return this.pageIndexIndexedAt;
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
    public void setSha256(String sha256) {
        this.sha256 = sha256;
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
    public void setStatus(String status) {
        this.status = status;
    }

    @Generated
    public void setMaskedText(String maskedText) {
        this.maskedText = maskedText;
    }

    @Generated
    public void setFlags(String flags) {
        this.flags = flags;
    }

    @Generated
    public void setRiskScore(Integer riskScore) {
        this.riskScore = riskScore;
    }

    @Generated
    public void setRiskLabel(String riskLabel) {
        this.riskLabel = riskLabel;
    }

    @Generated
    public void setAnalysisJson(String analysisJson) {
        this.analysisJson = analysisJson;
    }

    @Generated
    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    @Generated
    public void setLegalCaseId(Long legalCaseId) {
        this.legalCaseId = legalCaseId;
    }

    @Generated
    public void setLegalCaseTitle(String legalCaseTitle) {
        this.legalCaseTitle = legalCaseTitle;
    }

    @Generated
    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    @Generated
    public void setOriginalFilePath(String originalFilePath) {
        this.originalFilePath = originalFilePath;
    }

    @Generated
    public void setPageIndexDocId(String pageIndexDocId) {
        this.pageIndexDocId = pageIndexDocId;
    }

    @Generated
    public void setPageIndexStatus(String pageIndexStatus) {
        this.pageIndexStatus = pageIndexStatus;
    }

    @Generated
    public void setPageIndexError(String pageIndexError) {
        this.pageIndexError = pageIndexError;
    }

    @Generated
    public void setPageIndexMetaJson(String pageIndexMetaJson) {
        this.pageIndexMetaJson = pageIndexMetaJson;
    }

    @Generated
    public void setPageIndexIndexedAt(OffsetDateTime pageIndexIndexedAt) {
        this.pageIndexIndexedAt = pageIndexIndexedAt;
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
        if (!(o instanceof ContractDocumentJpaEntity)) {
            return false;
        }
        ContractDocumentJpaEntity other = (ContractDocumentJpaEntity)o;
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
        Integer this$riskScore = this.getRiskScore();
        Integer other$riskScore = other.getRiskScore();
        if (this$riskScore == null ? other$riskScore != null : !((Object)this$riskScore).equals(other$riskScore)) {
            return false;
        }
        Long this$ownerId = this.getOwnerId();
        Long other$ownerId = other.getOwnerId();
        if (this$ownerId == null ? other$ownerId != null : !((Object)this$ownerId).equals(other$ownerId)) {
            return false;
        }
        Long this$legalCaseId = this.getLegalCaseId();
        Long other$legalCaseId = other.getLegalCaseId();
        if (this$legalCaseId == null ? other$legalCaseId != null : !((Object)this$legalCaseId).equals(other$legalCaseId)) {
            return false;
        }
        String this$sha256 = this.getSha256();
        String other$sha256 = other.getSha256();
        if (this$sha256 == null ? other$sha256 != null : !this$sha256.equals(other$sha256)) {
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
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$maskedText = this.getMaskedText();
        String other$maskedText = other.getMaskedText();
        if (this$maskedText == null ? other$maskedText != null : !this$maskedText.equals(other$maskedText)) {
            return false;
        }
        String this$flags = this.getFlags();
        String other$flags = other.getFlags();
        if (this$flags == null ? other$flags != null : !this$flags.equals(other$flags)) {
            return false;
        }
        String this$riskLabel = this.getRiskLabel();
        String other$riskLabel = other.getRiskLabel();
        if (this$riskLabel == null ? other$riskLabel != null : !this$riskLabel.equals(other$riskLabel)) {
            return false;
        }
        String this$analysisJson = this.getAnalysisJson();
        String other$analysisJson = other.getAnalysisJson();
        if (this$analysisJson == null ? other$analysisJson != null : !this$analysisJson.equals(other$analysisJson)) {
            return false;
        }
        String this$legalCaseTitle = this.getLegalCaseTitle();
        String other$legalCaseTitle = other.getLegalCaseTitle();
        if (this$legalCaseTitle == null ? other$legalCaseTitle != null : !this$legalCaseTitle.equals(other$legalCaseTitle)) {
            return false;
        }
        String this$folderName = this.getFolderName();
        String other$folderName = other.getFolderName();
        if (this$folderName == null ? other$folderName != null : !this$folderName.equals(other$folderName)) {
            return false;
        }
        String this$originalFilePath = this.getOriginalFilePath();
        String other$originalFilePath = other.getOriginalFilePath();
        if (this$originalFilePath == null ? other$originalFilePath != null : !this$originalFilePath.equals(other$originalFilePath)) {
            return false;
        }
        String this$pageIndexDocId = this.getPageIndexDocId();
        String other$pageIndexDocId = other.getPageIndexDocId();
        if (this$pageIndexDocId == null ? other$pageIndexDocId != null : !this$pageIndexDocId.equals(other$pageIndexDocId)) {
            return false;
        }
        String this$pageIndexStatus = this.getPageIndexStatus();
        String other$pageIndexStatus = other.getPageIndexStatus();
        if (this$pageIndexStatus == null ? other$pageIndexStatus != null : !this$pageIndexStatus.equals(other$pageIndexStatus)) {
            return false;
        }
        String this$pageIndexError = this.getPageIndexError();
        String other$pageIndexError = other.getPageIndexError();
        if (this$pageIndexError == null ? other$pageIndexError != null : !this$pageIndexError.equals(other$pageIndexError)) {
            return false;
        }
        String this$pageIndexMetaJson = this.getPageIndexMetaJson();
        String other$pageIndexMetaJson = other.getPageIndexMetaJson();
        if (this$pageIndexMetaJson == null ? other$pageIndexMetaJson != null : !this$pageIndexMetaJson.equals(other$pageIndexMetaJson)) {
            return false;
        }
        OffsetDateTime this$pageIndexIndexedAt = this.getPageIndexIndexedAt();
        OffsetDateTime other$pageIndexIndexedAt = other.getPageIndexIndexedAt();
        if (this$pageIndexIndexedAt == null ? other$pageIndexIndexedAt != null : !((Object)this$pageIndexIndexedAt).equals(other$pageIndexIndexedAt)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractDocumentJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $fileSize = this.getFileSize();
        result = result * 59 + ($fileSize == null ? 43 : ((Object)$fileSize).hashCode());
        Integer $riskScore = this.getRiskScore();
        result = result * 59 + ($riskScore == null ? 43 : ((Object)$riskScore).hashCode());
        Long $ownerId = this.getOwnerId();
        result = result * 59 + ($ownerId == null ? 43 : ((Object)$ownerId).hashCode());
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        String $sha256 = this.getSha256();
        result = result * 59 + ($sha256 == null ? 43 : $sha256.hashCode());
        String $fileName = this.getFileName();
        result = result * 59 + ($fileName == null ? 43 : $fileName.hashCode());
        String $contentType = this.getContentType();
        result = result * 59 + ($contentType == null ? 43 : $contentType.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $maskedText = this.getMaskedText();
        result = result * 59 + ($maskedText == null ? 43 : $maskedText.hashCode());
        String $flags = this.getFlags();
        result = result * 59 + ($flags == null ? 43 : $flags.hashCode());
        String $riskLabel = this.getRiskLabel();
        result = result * 59 + ($riskLabel == null ? 43 : $riskLabel.hashCode());
        String $analysisJson = this.getAnalysisJson();
        result = result * 59 + ($analysisJson == null ? 43 : $analysisJson.hashCode());
        String $legalCaseTitle = this.getLegalCaseTitle();
        result = result * 59 + ($legalCaseTitle == null ? 43 : $legalCaseTitle.hashCode());
        String $folderName = this.getFolderName();
        result = result * 59 + ($folderName == null ? 43 : $folderName.hashCode());
        String $originalFilePath = this.getOriginalFilePath();
        result = result * 59 + ($originalFilePath == null ? 43 : $originalFilePath.hashCode());
        String $pageIndexDocId = this.getPageIndexDocId();
        result = result * 59 + ($pageIndexDocId == null ? 43 : $pageIndexDocId.hashCode());
        String $pageIndexStatus = this.getPageIndexStatus();
        result = result * 59 + ($pageIndexStatus == null ? 43 : $pageIndexStatus.hashCode());
        String $pageIndexError = this.getPageIndexError();
        result = result * 59 + ($pageIndexError == null ? 43 : $pageIndexError.hashCode());
        String $pageIndexMetaJson = this.getPageIndexMetaJson();
        result = result * 59 + ($pageIndexMetaJson == null ? 43 : $pageIndexMetaJson.hashCode());
        OffsetDateTime $pageIndexIndexedAt = this.getPageIndexIndexedAt();
        result = result * 59 + ($pageIndexIndexedAt == null ? 43 : ((Object)$pageIndexIndexedAt).hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractDocumentJpaEntity(id=" + this.getId() + ", sha256=" + this.getSha256() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", status=" + this.getStatus() + ", maskedText=" + this.getMaskedText() + ", flags=" + this.getFlags() + ", riskScore=" + this.getRiskScore() + ", riskLabel=" + this.getRiskLabel() + ", analysisJson=" + this.getAnalysisJson() + ", ownerId=" + this.getOwnerId() + ", legalCaseId=" + this.getLegalCaseId() + ", legalCaseTitle=" + this.getLegalCaseTitle() + ", folderName=" + this.getFolderName() + ", originalFilePath=" + this.getOriginalFilePath() + ", pageIndexDocId=" + this.getPageIndexDocId() + ", pageIndexStatus=" + this.getPageIndexStatus() + ", pageIndexError=" + this.getPageIndexError() + ", pageIndexMetaJson=" + this.getPageIndexMetaJson() + ", pageIndexIndexedAt=" + String.valueOf(this.getPageIndexIndexedAt()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public ContractDocumentJpaEntity() {
    }

    @Generated
    public ContractDocumentJpaEntity(Long id, String sha256, String fileName, String contentType, Long fileSize, String status, String maskedText, String flags, Integer riskScore, String riskLabel, String analysisJson, Long ownerId, Long legalCaseId, String legalCaseTitle, String folderName, String originalFilePath, String pageIndexDocId, String pageIndexStatus, String pageIndexError, String pageIndexMetaJson, OffsetDateTime pageIndexIndexedAt, OffsetDateTime createdAt) {
        this.id = id;
        this.sha256 = sha256;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.status = status;
        this.maskedText = maskedText;
        this.flags = flags;
        this.riskScore = riskScore;
        this.riskLabel = riskLabel;
        this.analysisJson = analysisJson;
        this.ownerId = ownerId;
        this.legalCaseId = legalCaseId;
        this.legalCaseTitle = legalCaseTitle;
        this.folderName = folderName;
        this.originalFilePath = originalFilePath;
        this.pageIndexDocId = pageIndexDocId;
        this.pageIndexStatus = pageIndexStatus;
        this.pageIndexError = pageIndexError;
        this.pageIndexMetaJson = pageIndexMetaJson;
        this.pageIndexIndexedAt = pageIndexIndexedAt;
        this.createdAt = createdAt;
    }

    @Generated
    public static class ContractDocumentJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private String sha256;
        @Generated
        private String fileName;
        @Generated
        private String contentType;
        @Generated
        private Long fileSize;
        @Generated
        private String status;
        @Generated
        private String maskedText;
        @Generated
        private String flags;
        @Generated
        private Integer riskScore;
        @Generated
        private String riskLabel;
        @Generated
        private String analysisJson;
        @Generated
        private Long ownerId;
        @Generated
        private Long legalCaseId;
        @Generated
        private String legalCaseTitle;
        @Generated
        private String folderName;
        @Generated
        private String originalFilePath;
        @Generated
        private String pageIndexDocId;
        @Generated
        private String pageIndexStatus;
        @Generated
        private String pageIndexError;
        @Generated
        private String pageIndexMetaJson;
        @Generated
        private OffsetDateTime pageIndexIndexedAt;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractDocumentJpaEntityBuilder() {
        }

        @Generated
        public ContractDocumentJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder sha256(String sha256) {
            this.sha256 = sha256;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder maskedText(String maskedText) {
            this.maskedText = maskedText;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder flags(String flags) {
            this.flags = flags;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder riskScore(Integer riskScore) {
            this.riskScore = riskScore;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder riskLabel(String riskLabel) {
            this.riskLabel = riskLabel;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder analysisJson(String analysisJson) {
            this.analysisJson = analysisJson;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder ownerId(Long ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder legalCaseTitle(String legalCaseTitle) {
            this.legalCaseTitle = legalCaseTitle;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder folderName(String folderName) {
            this.folderName = folderName;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder originalFilePath(String originalFilePath) {
            this.originalFilePath = originalFilePath;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder pageIndexDocId(String pageIndexDocId) {
            this.pageIndexDocId = pageIndexDocId;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder pageIndexStatus(String pageIndexStatus) {
            this.pageIndexStatus = pageIndexStatus;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder pageIndexError(String pageIndexError) {
            this.pageIndexError = pageIndexError;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder pageIndexMetaJson(String pageIndexMetaJson) {
            this.pageIndexMetaJson = pageIndexMetaJson;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder pageIndexIndexedAt(OffsetDateTime pageIndexIndexedAt) {
            this.pageIndexIndexedAt = pageIndexIndexedAt;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractDocumentJpaEntity build() {
            return new ContractDocumentJpaEntity(this.id, this.sha256, this.fileName, this.contentType, this.fileSize, this.status, this.maskedText, this.flags, this.riskScore, this.riskLabel, this.analysisJson, this.ownerId, this.legalCaseId, this.legalCaseTitle, this.folderName, this.originalFilePath, this.pageIndexDocId, this.pageIndexStatus, this.pageIndexError, this.pageIndexMetaJson, this.pageIndexIndexedAt, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractDocumentJpaEntity.ContractDocumentJpaEntityBuilder(id=" + this.id + ", sha256=" + this.sha256 + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", status=" + this.status + ", maskedText=" + this.maskedText + ", flags=" + this.flags + ", riskScore=" + this.riskScore + ", riskLabel=" + this.riskLabel + ", analysisJson=" + this.analysisJson + ", ownerId=" + this.ownerId + ", legalCaseId=" + this.legalCaseId + ", legalCaseTitle=" + this.legalCaseTitle + ", folderName=" + this.folderName + ", originalFilePath=" + this.originalFilePath + ", pageIndexDocId=" + this.pageIndexDocId + ", pageIndexStatus=" + this.pageIndexStatus + ", pageIndexError=" + this.pageIndexError + ", pageIndexMetaJson=" + this.pageIndexMetaJson + ", pageIndexIndexedAt=" + String.valueOf(this.pageIndexIndexedAt) + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

