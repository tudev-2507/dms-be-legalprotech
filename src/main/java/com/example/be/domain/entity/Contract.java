/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import com.example.be.domain.entity.ContractStatus;
import java.time.OffsetDateTime;
import lombok.Generated;

public class Contract {
    private Long id;
    private String contractNo;
    private Long templateId;
    private Integer templateVersion;
    private Long legalCaseId;
    private ContractStatus status;
    private Long createdBy;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @Generated
    public static ContractBuilder builder() {
        return new ContractBuilder();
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
    public ContractStatus getStatus() {
        return this.status;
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
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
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
    public void setStatus(ContractStatus status) {
        this.status = status;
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
    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Contract)) {
            return false;
        }
        Contract other = (Contract)o;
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
        ContractStatus this$status = this.getStatus();
        ContractStatus other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)((Object)this$status)).equals((Object)other$status)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        OffsetDateTime this$updatedAt = this.getUpdatedAt();
        OffsetDateTime other$updatedAt = other.getUpdatedAt();
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Contract;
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
        ContractStatus $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)((Object)$status)).hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "Contract(id=" + this.getId() + ", contractNo=" + this.getContractNo() + ", templateId=" + this.getTemplateId() + ", templateVersion=" + this.getTemplateVersion() + ", legalCaseId=" + this.getLegalCaseId() + ", status=" + String.valueOf((Object)this.getStatus()) + ", createdBy=" + this.getCreatedBy() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public Contract() {
    }

    @Generated
    public Contract(Long id, String contractNo, Long templateId, Integer templateVersion, Long legalCaseId, ContractStatus status, Long createdBy, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.contractNo = contractNo;
        this.templateId = templateId;
        this.templateVersion = templateVersion;
        this.legalCaseId = legalCaseId;
        this.status = status;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class ContractBuilder {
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
        private ContractStatus status;
        @Generated
        private Long createdBy;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        ContractBuilder() {
        }

        @Generated
        public ContractBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractBuilder contractNo(String contractNo) {
            this.contractNo = contractNo;
            return this;
        }

        @Generated
        public ContractBuilder templateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }

        @Generated
        public ContractBuilder templateVersion(Integer templateVersion) {
            this.templateVersion = templateVersion;
            return this;
        }

        @Generated
        public ContractBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ContractBuilder status(ContractStatus status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractBuilder createdBy(Long createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public ContractBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public Contract build() {
            return new Contract(this.id, this.contractNo, this.templateId, this.templateVersion, this.legalCaseId, this.status, this.createdBy, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "Contract.ContractBuilder(id=" + this.id + ", contractNo=" + this.contractNo + ", templateId=" + this.templateId + ", templateVersion=" + this.templateVersion + ", legalCaseId=" + this.legalCaseId + ", status=" + String.valueOf((Object)this.status) + ", createdBy=" + this.createdBy + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

