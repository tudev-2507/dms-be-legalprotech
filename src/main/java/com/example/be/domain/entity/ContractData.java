/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import lombok.Generated;

public class ContractData {
    private Long id;
    private Long contractId;
    private String dataJson;

    @Generated
    public static ContractDataBuilder builder() {
        return new ContractDataBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getContractId() {
        return this.contractId;
    }

    @Generated
    public String getDataJson() {
        return this.dataJson;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }

    @Generated
    public void setDataJson(String dataJson) {
        this.dataJson = dataJson;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ContractData)) {
            return false;
        }
        ContractData other = (ContractData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$contractId = this.getContractId();
        Long other$contractId = other.getContractId();
        if (this$contractId == null ? other$contractId != null : !((Object)this$contractId).equals(other$contractId)) {
            return false;
        }
        String this$dataJson = this.getDataJson();
        String other$dataJson = other.getDataJson();
        return !(this$dataJson == null ? other$dataJson != null : !this$dataJson.equals(other$dataJson));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractData;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $contractId = this.getContractId();
        result = result * 59 + ($contractId == null ? 43 : ((Object)$contractId).hashCode());
        String $dataJson = this.getDataJson();
        result = result * 59 + ($dataJson == null ? 43 : $dataJson.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractData(id=" + this.getId() + ", contractId=" + this.getContractId() + ", dataJson=" + this.getDataJson() + ")";
    }

    @Generated
    public ContractData() {
    }

    @Generated
    public ContractData(Long id, Long contractId, String dataJson) {
        this.id = id;
        this.contractId = contractId;
        this.dataJson = dataJson;
    }

    @Generated
    public static class ContractDataBuilder {
        @Generated
        private Long id;
        @Generated
        private Long contractId;
        @Generated
        private String dataJson;

        @Generated
        ContractDataBuilder() {
        }

        @Generated
        public ContractDataBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractDataBuilder contractId(Long contractId) {
            this.contractId = contractId;
            return this;
        }

        @Generated
        public ContractDataBuilder dataJson(String dataJson) {
            this.dataJson = dataJson;
            return this;
        }

        @Generated
        public ContractData build() {
            return new ContractData(this.id, this.contractId, this.dataJson);
        }

        @Generated
        public String toString() {
            return "ContractData.ContractDataBuilder(id=" + this.id + ", contractId=" + this.contractId + ", dataJson=" + this.dataJson + ")";
        }
    }
}

