/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.time.OffsetDateTime;
import lombok.Generated;

public class ContractDocResponse {
    private Long id;
    private String sha256;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String status;
    private int flagsCount;
    private Integer riskScore;
    private String riskLabel;
    private boolean analyzed;
    private Long legalCaseId;
    private String legalCaseTitle;
    private String folderName;
    private String pageIndexDocId;
    private String pageIndexStatus;
    private OffsetDateTime createdAt;

    @Generated
    public static ContractDocResponseBuilder builder() {
        return new ContractDocResponseBuilder();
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
    public int getFlagsCount() {
        return this.flagsCount;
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
    public boolean isAnalyzed() {
        return this.analyzed;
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
    public String getPageIndexDocId() {
        return this.pageIndexDocId;
    }

    @Generated
    public String getPageIndexStatus() {
        return this.pageIndexStatus;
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
    public void setFlagsCount(int flagsCount) {
        this.flagsCount = flagsCount;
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
    public void setAnalyzed(boolean analyzed) {
        this.analyzed = analyzed;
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
    public void setPageIndexDocId(String pageIndexDocId) {
        this.pageIndexDocId = pageIndexDocId;
    }

    @Generated
    public void setPageIndexStatus(String pageIndexStatus) {
        this.pageIndexStatus = pageIndexStatus;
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
        if (!(o instanceof ContractDocResponse)) {
            return false;
        }
        ContractDocResponse other = (ContractDocResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getFlagsCount() != other.getFlagsCount()) {
            return false;
        }
        if (this.isAnalyzed() != other.isAnalyzed()) {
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
        String this$riskLabel = this.getRiskLabel();
        String other$riskLabel = other.getRiskLabel();
        if (this$riskLabel == null ? other$riskLabel != null : !this$riskLabel.equals(other$riskLabel)) {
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
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractDocResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getFlagsCount();
        result = result * 59 + (this.isAnalyzed() ? 79 : 97);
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
        String $riskLabel = this.getRiskLabel();
        result = result * 59 + ($riskLabel == null ? 43 : $riskLabel.hashCode());
        String $legalCaseTitle = this.getLegalCaseTitle();
        result = result * 59 + ($legalCaseTitle == null ? 43 : $legalCaseTitle.hashCode());
        String $folderName = this.getFolderName();
        result = result * 59 + ($folderName == null ? 43 : $folderName.hashCode());
        String $pageIndexDocId = this.getPageIndexDocId();
        result = result * 59 + ($pageIndexDocId == null ? 43 : $pageIndexDocId.hashCode());
        String $pageIndexStatus = this.getPageIndexStatus();
        result = result * 59 + ($pageIndexStatus == null ? 43 : $pageIndexStatus.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractDocResponse(id=" + this.getId() + ", sha256=" + this.getSha256() + ", fileName=" + this.getFileName() + ", contentType=" + this.getContentType() + ", fileSize=" + this.getFileSize() + ", status=" + this.getStatus() + ", flagsCount=" + this.getFlagsCount() + ", riskScore=" + this.getRiskScore() + ", riskLabel=" + this.getRiskLabel() + ", analyzed=" + this.isAnalyzed() + ", legalCaseId=" + this.getLegalCaseId() + ", legalCaseTitle=" + this.getLegalCaseTitle() + ", folderName=" + this.getFolderName() + ", pageIndexDocId=" + this.getPageIndexDocId() + ", pageIndexStatus=" + this.getPageIndexStatus() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public ContractDocResponse(Long id, String sha256, String fileName, String contentType, Long fileSize, String status, int flagsCount, Integer riskScore, String riskLabel, boolean analyzed, Long legalCaseId, String legalCaseTitle, String folderName, String pageIndexDocId, String pageIndexStatus, OffsetDateTime createdAt) {
        this.id = id;
        this.sha256 = sha256;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.status = status;
        this.flagsCount = flagsCount;
        this.riskScore = riskScore;
        this.riskLabel = riskLabel;
        this.analyzed = analyzed;
        this.legalCaseId = legalCaseId;
        this.legalCaseTitle = legalCaseTitle;
        this.folderName = folderName;
        this.pageIndexDocId = pageIndexDocId;
        this.pageIndexStatus = pageIndexStatus;
        this.createdAt = createdAt;
    }

    @Generated
    public ContractDocResponse() {
    }

    @Generated
    public static class ContractDocResponseBuilder {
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
        private int flagsCount;
        @Generated
        private Integer riskScore;
        @Generated
        private String riskLabel;
        @Generated
        private boolean analyzed;
        @Generated
        private Long legalCaseId;
        @Generated
        private String legalCaseTitle;
        @Generated
        private String folderName;
        @Generated
        private String pageIndexDocId;
        @Generated
        private String pageIndexStatus;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractDocResponseBuilder() {
        }

        @Generated
        public ContractDocResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder sha256(String sha256) {
            this.sha256 = sha256;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder fileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder flagsCount(int flagsCount) {
            this.flagsCount = flagsCount;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder riskScore(Integer riskScore) {
            this.riskScore = riskScore;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder riskLabel(String riskLabel) {
            this.riskLabel = riskLabel;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder analyzed(boolean analyzed) {
            this.analyzed = analyzed;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder legalCaseTitle(String legalCaseTitle) {
            this.legalCaseTitle = legalCaseTitle;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder folderName(String folderName) {
            this.folderName = folderName;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder pageIndexDocId(String pageIndexDocId) {
            this.pageIndexDocId = pageIndexDocId;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder pageIndexStatus(String pageIndexStatus) {
            this.pageIndexStatus = pageIndexStatus;
            return this;
        }

        @Generated
        public ContractDocResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractDocResponse build() {
            return new ContractDocResponse(this.id, this.sha256, this.fileName, this.contentType, this.fileSize, this.status, this.flagsCount, this.riskScore, this.riskLabel, this.analyzed, this.legalCaseId, this.legalCaseTitle, this.folderName, this.pageIndexDocId, this.pageIndexStatus, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractDocResponse.ContractDocResponseBuilder(id=" + this.id + ", sha256=" + this.sha256 + ", fileName=" + this.fileName + ", contentType=" + this.contentType + ", fileSize=" + this.fileSize + ", status=" + this.status + ", flagsCount=" + this.flagsCount + ", riskScore=" + this.riskScore + ", riskLabel=" + this.riskLabel + ", analyzed=" + this.analyzed + ", legalCaseId=" + this.legalCaseId + ", legalCaseTitle=" + this.legalCaseTitle + ", folderName=" + this.folderName + ", pageIndexDocId=" + this.pageIndexDocId + ", pageIndexStatus=" + this.pageIndexStatus + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

