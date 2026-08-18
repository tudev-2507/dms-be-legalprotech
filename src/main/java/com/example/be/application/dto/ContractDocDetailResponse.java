/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.time.OffsetDateTime;
import java.util.List;
import lombok.Generated;

public class ContractDocDetailResponse {
    private Long id;
    private String sha256;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String status;
    private String maskedText;
    private List<String> flags;
    private Integer riskScore;
    private String riskLabel;
    private String analysisJson;
    private Long legalCaseId;
    private String legalCaseTitle;
    private String folderName;
    private String originalFilePath;
    private String pageIndexDocId;
    private String pageIndexStatus;
    private String pageIndexError;
    private OffsetDateTime pageIndexIndexedAt;
    private OffsetDateTime createdAt;

    @Generated
    public static ContractDocDetailResponseBuilder builder() {
        return new ContractDocDetailResponseBuilder();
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
    public List<String> getFlags() {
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
    public void setFlags(List<String> flags) {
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
        if (!(o instanceof ContractDocDetailResponse)) {
            return false;
        }
        ContractDocDetailResponse other = (ContractDocDetailResponse)o;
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
        List<String> this$flags = this.getFlags();
        List<String> other$flags = other.getFlags();
        if (this$flags == null ? other$flags != null : !((Object)this$flags).equals(other$flags)) {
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
        return other instanceof ContractDocDetailResponse;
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
        List<String> $flags = this.getFlags();
        result = result * 59 + ($flags == null ? 43 : ((Object)$flags).hashCode());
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
        OffsetDateTime $pageIndexIndexedAt = this.getPageIndexIndexedAt();
        result = result * 59 + ($pageIndexIndexedAt == null ? 43 : ((Object)$pageIndexIndexedAt).hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractDocDetailResponse(id=" + this.getId() + ", sha256=" + this.getSha256() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", status=" + this.getStatus() + ", maskedText=" + this.getMaskedText() + ", flags=" + String.valueOf(this.getFlags()) + ", riskScore=" + this.getRiskScore() + ", riskLabel=" + this.getRiskLabel() + ", analysisJson=" + this.getAnalysisJson() + ", legalCaseId=" + this.getLegalCaseId() + ", legalCaseTitle=" + this.getLegalCaseTitle() + ", folderName=" + this.getFolderName() + ", originalFilePath=" + this.getOriginalFilePath() + ", pageIndexDocId=" + this.getPageIndexDocId() + ", pageIndexStatus=" + this.getPageIndexStatus() + ", pageIndexError=" + this.getPageIndexError() + ", pageIndexIndexedAt=" + String.valueOf(this.getPageIndexIndexedAt()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public ContractDocDetailResponse(Long id, String sha256, String fileName, String contentType, Long fileSize, String status, String maskedText, List<String> flags, Integer riskScore, String riskLabel, String analysisJson, Long legalCaseId, String legalCaseTitle, String folderName, String originalFilePath, String pageIndexDocId, String pageIndexStatus, String pageIndexError, OffsetDateTime pageIndexIndexedAt, OffsetDateTime createdAt) {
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
        this.legalCaseId = legalCaseId;
        this.legalCaseTitle = legalCaseTitle;
        this.folderName = folderName;
        this.originalFilePath = originalFilePath;
        this.pageIndexDocId = pageIndexDocId;
        this.pageIndexStatus = pageIndexStatus;
        this.pageIndexError = pageIndexError;
        this.pageIndexIndexedAt = pageIndexIndexedAt;
        this.createdAt = createdAt;
    }

    @Generated
    public ContractDocDetailResponse() {
    }

    @Generated
    public static class ContractDocDetailResponseBuilder {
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
        private List<String> flags;
        @Generated
        private Integer riskScore;
        @Generated
        private String riskLabel;
        @Generated
        private String analysisJson;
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
        private OffsetDateTime pageIndexIndexedAt;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractDocDetailResponseBuilder() {
        }

        @Generated
        public ContractDocDetailResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder sha256(String sha256) {
            this.sha256 = sha256;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder maskedText(String maskedText) {
            this.maskedText = maskedText;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder flags(List<String> flags) {
            this.flags = flags;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder riskScore(Integer riskScore) {
            this.riskScore = riskScore;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder riskLabel(String riskLabel) {
            this.riskLabel = riskLabel;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder analysisJson(String analysisJson) {
            this.analysisJson = analysisJson;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder legalCaseTitle(String legalCaseTitle) {
            this.legalCaseTitle = legalCaseTitle;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder folderName(String folderName) {
            this.folderName = folderName;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder originalFilePath(String originalFilePath) {
            this.originalFilePath = originalFilePath;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder pageIndexDocId(String pageIndexDocId) {
            this.pageIndexDocId = pageIndexDocId;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder pageIndexStatus(String pageIndexStatus) {
            this.pageIndexStatus = pageIndexStatus;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder pageIndexError(String pageIndexError) {
            this.pageIndexError = pageIndexError;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder pageIndexIndexedAt(OffsetDateTime pageIndexIndexedAt) {
            this.pageIndexIndexedAt = pageIndexIndexedAt;
            return this;
        }

        @Generated
        public ContractDocDetailResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractDocDetailResponse build() {
            return new ContractDocDetailResponse(this.id, this.sha256, this.fileName, this.contentType, this.fileSize, this.status, this.maskedText, this.flags, this.riskScore, this.riskLabel, this.analysisJson, this.legalCaseId, this.legalCaseTitle, this.folderName, this.originalFilePath, this.pageIndexDocId, this.pageIndexStatus, this.pageIndexError, this.pageIndexIndexedAt, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractDocDetailResponse.ContractDocDetailResponseBuilder(id=" + this.id + ", sha256=" + this.sha256 + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", status=" + this.status + ", maskedText=" + this.maskedText + ", flags=" + String.valueOf(this.flags) + ", riskScore=" + this.riskScore + ", riskLabel=" + this.riskLabel + ", analysisJson=" + this.analysisJson + ", legalCaseId=" + this.legalCaseId + ", legalCaseTitle=" + this.legalCaseTitle + ", folderName=" + this.folderName + ", originalFilePath=" + this.originalFilePath + ", pageIndexDocId=" + this.pageIndexDocId + ", pageIndexStatus=" + this.pageIndexStatus + ", pageIndexError=" + this.pageIndexError + ", pageIndexIndexedAt=" + String.valueOf(this.pageIndexIndexedAt) + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

