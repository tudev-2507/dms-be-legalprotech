/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.contract;

import com.example.be.application.dto.contract.ContractDownloadUrlDto;
import java.time.OffsetDateTime;
import java.util.Map;
import lombok.Generated;

public class ContractResponse {
    private Long id;
    private String contractNo;
    private Long templateId;
    private Integer templateVersion;
    private Long legalCaseId;
    private String status;
    private ContractDownloadUrlDto downloadUrl;
    private String renderedHtml;
    private Map<String, String> data;
    private Long createdBy;
    private OffsetDateTime createdAt;

    @Generated
    ContractResponse(Long id, String contractNo, Long templateId, Integer templateVersion, Long legalCaseId, String status, ContractDownloadUrlDto downloadUrl, String renderedHtml, Map<String, String> data, Long createdBy, OffsetDateTime createdAt) {
        this.id = id;
        this.contractNo = contractNo;
        this.templateId = templateId;
        this.templateVersion = templateVersion;
        this.legalCaseId = legalCaseId;
        this.status = status;
        this.downloadUrl = downloadUrl;
        this.renderedHtml = renderedHtml;
        this.data = data;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    @Generated
    public static ContractResponseBuilder builder() {
        return new ContractResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getContractNo() {
        return this.contractNo;
    }

    @Generated
    public Long getTemplateId() {
        return this.templateId;
    }

    @Generated
    public Integer getTemplateVersion() {
        return this.templateVersion;
    }

    @Generated
    public Long getLegalCaseId() {
        return this.legalCaseId;
    }

    @Generated
    public String getStatus() {
        return this.status;
    }

    @Generated
    public ContractDownloadUrlDto getDownloadUrl() {
        return this.downloadUrl;
    }

    @Generated
    public String getRenderedHtml() {
        return this.renderedHtml;
    }

    @Generated
    public Map<String, String> getData() {
        return this.data;
    }

    @Generated
    public Long getCreatedBy() {
        return this.createdBy;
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
    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }

    @Generated
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    @Generated
    public void setTemplateVersion(Integer templateVersion) {
        this.templateVersion = templateVersion;
    }

    @Generated
    public void setLegalCaseId(Long legalCaseId) {
        this.legalCaseId = legalCaseId;
    }

    @Generated
    public void setStatus(String status) {
        this.status = status;
    }

    @Generated
    public void setDownloadUrl(ContractDownloadUrlDto downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    @Generated
    public void setRenderedHtml(String renderedHtml) {
        this.renderedHtml = renderedHtml;
    }

    @Generated
    public void setData(Map<String, String> data) {
        this.data = data;
    }

    @Generated
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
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
        if (!(o instanceof ContractResponse)) {
            return false;
        }
        ContractResponse other = (ContractResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$templateId = this.getTemplateId();
        Long other$templateId = other.getTemplateId();
        if (this$templateId == null ? other$templateId != null : !((Object)this$templateId).equals(other$templateId)) {
            return false;
        }
        Integer this$templateVersion = this.getTemplateVersion();
        Integer other$templateVersion = other.getTemplateVersion();
        if (this$templateVersion == null ? other$templateVersion != null : !((Object)this$templateVersion).equals(other$templateVersion)) {
            return false;
        }
        Long this$legalCaseId = this.getLegalCaseId();
        Long other$legalCaseId = other.getLegalCaseId();
        if (this$legalCaseId == null ? other$legalCaseId != null : !((Object)this$legalCaseId).equals(other$legalCaseId)) {
            return false;
        }
        Long this$createdBy = this.getCreatedBy();
        Long other$createdBy = other.getCreatedBy();
        if (this$createdBy == null ? other$createdBy != null : !((Object)this$createdBy).equals(other$createdBy)) {
            return false;
        }
        String this$contractNo = this.getContractNo();
        String other$contractNo = other.getContractNo();
        if (this$contractNo == null ? other$contractNo != null : !this$contractNo.equals(other$contractNo)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        ContractDownloadUrlDto this$downloadUrl = this.getDownloadUrl();
        ContractDownloadUrlDto other$downloadUrl = other.getDownloadUrl();
        if (this$downloadUrl == null ? other$downloadUrl != null : !((Object)this$downloadUrl).equals(other$downloadUrl)) {
            return false;
        }
        String this$renderedHtml = this.getRenderedHtml();
        String other$renderedHtml = other.getRenderedHtml();
        if (this$renderedHtml == null ? other$renderedHtml != null : !this$renderedHtml.equals(other$renderedHtml)) {
            return false;
        }
        Map<String, String> this$data = this.getData();
        Map<String, String> other$data = other.getData();
        if (this$data == null ? other$data != null : !((Object)this$data).equals(other$data)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $templateId = this.getTemplateId();
        result = result * 59 + ($templateId == null ? 43 : ((Object)$templateId).hashCode());
        Integer $templateVersion = this.getTemplateVersion();
        result = result * 59 + ($templateVersion == null ? 43 : ((Object)$templateVersion).hashCode());
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        Long $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : ((Object)$createdBy).hashCode());
        String $contractNo = this.getContractNo();
        result = result * 59 + ($contractNo == null ? 43 : $contractNo.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        ContractDownloadUrlDto $downloadUrl = this.getDownloadUrl();
        result = result * 59 + ($downloadUrl == null ? 43 : ((Object)$downloadUrl).hashCode());
        String $renderedHtml = this.getRenderedHtml();
        result = result * 59 + ($renderedHtml == null ? 43 : $renderedHtml.hashCode());
        Map<String, String> $data = this.getData();
        result = result * 59 + ($data == null ? 43 : ((Object)$data).hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractResponse(id=" + this.getId() + ", contractNo=" + this.getContractNo() + ", templateId=" + this.getTemplateId() + ", templateVersion=" + this.getTemplateVersion() + ", legalCaseId=" + this.getLegalCaseId() + ", status=" + this.getStatus() + ", downloadUrl=" + String.valueOf(this.getDownloadUrl()) + ", renderedHtml=" + this.getRenderedHtml() + ", data=" + String.valueOf(this.getData()) + ", createdBy=" + this.getCreatedBy() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public static class ContractResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String contractNo;
        @Generated
        private Long templateId;
        @Generated
        private Integer templateVersion;
        @Generated
        private Long legalCaseId;
        @Generated
        private String status;
        @Generated
        private ContractDownloadUrlDto downloadUrl;
        @Generated
        private String renderedHtml;
        @Generated
        private Map<String, String> data;
        @Generated
        private Long createdBy;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractResponseBuilder() {
        }

        @Generated
        public ContractResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractResponseBuilder contractNo(String contractNo) {
            this.contractNo = contractNo;
            return this;
        }

        @Generated
        public ContractResponseBuilder templateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }

        @Generated
        public ContractResponseBuilder templateVersion(Integer templateVersion) {
            this.templateVersion = templateVersion;
            return this;
        }

        @Generated
        public ContractResponseBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ContractResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractResponseBuilder downloadUrl(ContractDownloadUrlDto downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }

        @Generated
        public ContractResponseBuilder renderedHtml(String renderedHtml) {
            this.renderedHtml = renderedHtml;
            return this;
        }

        @Generated
        public ContractResponseBuilder data(Map<String, String> data) {
            this.data = data;
            return this;
        }

        @Generated
        public ContractResponseBuilder createdBy(Long createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public ContractResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractResponse build() {
            return new ContractResponse(this.id, this.contractNo, this.templateId, this.templateVersion, this.legalCaseId, this.status, this.downloadUrl, this.renderedHtml, this.data, this.createdBy, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractResponse.ContractResponseBuilder(id=" + this.id + ", contractNo=" + this.contractNo + ", templateId=" + this.templateId + ", templateVersion=" + this.templateVersion + ", legalCaseId=" + this.legalCaseId + ", status=" + this.status + ", downloadUrl=" + String.valueOf(this.downloadUrl) + ", renderedHtml=" + this.renderedHtml + ", data=" + String.valueOf(this.data) + ", createdBy=" + this.createdBy + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

