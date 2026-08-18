/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.contract;

import java.time.OffsetDateTime;
import lombok.Generated;

public class ContractListItemResponse {
    private Long id;
    private String contractNo;
    private Long templateId;
    private String templateName;
    private Long legalCaseId;
    private String status;
    private Long createdBy;
    private String creatorName;
    private OffsetDateTime createdAt;

    @Generated
    ContractListItemResponse(Long id, String contractNo, Long templateId, String templateName, Long legalCaseId, String status, Long createdBy, String creatorName, OffsetDateTime createdAt) {
        this.id = id;
        this.contractNo = contractNo;
        this.templateId = templateId;
        this.templateName = templateName;
        this.legalCaseId = legalCaseId;
        this.status = status;
        this.createdBy = createdBy;
        this.creatorName = creatorName;
        this.createdAt = createdAt;
    }

    @Generated
    public static ContractListItemResponseBuilder builder() {
        return new ContractListItemResponseBuilder();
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
    public String getTemplateName() {
        return this.templateName;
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
    public Long getCreatedBy() {
        return this.createdBy;
    }

    @Generated
    public String getCreatorName() {
        return this.creatorName;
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
    public void setTemplateName(String templateName) {
        this.templateName = templateName;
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
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    @Generated
    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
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
        if (!(o instanceof ContractListItemResponse)) {
            return false;
        }
        ContractListItemResponse other = (ContractListItemResponse)o;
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
        String this$templateName = this.getTemplateName();
        String other$templateName = other.getTemplateName();
        if (this$templateName == null ? other$templateName != null : !this$templateName.equals(other$templateName)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$creatorName = this.getCreatorName();
        String other$creatorName = other.getCreatorName();
        if (this$creatorName == null ? other$creatorName != null : !this$creatorName.equals(other$creatorName)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractListItemResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $templateId = this.getTemplateId();
        result = result * 59 + ($templateId == null ? 43 : ((Object)$templateId).hashCode());
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        Long $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : ((Object)$createdBy).hashCode());
        String $contractNo = this.getContractNo();
        result = result * 59 + ($contractNo == null ? 43 : $contractNo.hashCode());
        String $templateName = this.getTemplateName();
        result = result * 59 + ($templateName == null ? 43 : $templateName.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $creatorName = this.getCreatorName();
        result = result * 59 + ($creatorName == null ? 43 : $creatorName.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractListItemResponse(id=" + this.getId() + ", contractNo=" + this.getContractNo() + ", templateId=" + this.getTemplateId() + ", templateName=" + this.getTemplateName() + ", legalCaseId=" + this.getLegalCaseId() + ", status=" + this.getStatus() + ", createdBy=" + this.getCreatedBy() + ", creatorName=" + this.getCreatorName() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public static class ContractListItemResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String contractNo;
        @Generated
        private Long templateId;
        @Generated
        private String templateName;
        @Generated
        private Long legalCaseId;
        @Generated
        private String status;
        @Generated
        private Long createdBy;
        @Generated
        private String creatorName;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractListItemResponseBuilder() {
        }

        @Generated
        public ContractListItemResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder contractNo(String contractNo) {
            this.contractNo = contractNo;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder templateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder createdBy(Long createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder creatorName(String creatorName) {
            this.creatorName = creatorName;
            return this;
        }

        @Generated
        public ContractListItemResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractListItemResponse build() {
            return new ContractListItemResponse(this.id, this.contractNo, this.templateId, this.templateName, this.legalCaseId, this.status, this.createdBy, this.creatorName, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractListItemResponse.ContractListItemResponseBuilder(id=" + this.id + ", contractNo=" + this.contractNo + ", templateId=" + this.templateId + ", templateName=" + this.templateName + ", legalCaseId=" + this.legalCaseId + ", status=" + this.status + ", createdBy=" + this.createdBy + ", creatorName=" + this.creatorName + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

