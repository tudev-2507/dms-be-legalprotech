/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import java.time.OffsetDateTime;
import lombok.Generated;

public class ContractSnapshot {
    private Long id;
    private Long contractId;
    private String renderedHtml;
    private String docxPath;
    private String pdfPath;
    private OffsetDateTime createdAt;

    @Generated
    public static ContractSnapshotBuilder builder() {
        return new ContractSnapshotBuilder();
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
    public String getRenderedHtml() {
        return this.renderedHtml;
    }

    @Generated
    public String getDocxPath() {
        return this.docxPath;
    }

    @Generated
    public String getPdfPath() {
        return this.pdfPath;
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
    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }

    @Generated
    public void setRenderedHtml(String renderedHtml) {
        this.renderedHtml = renderedHtml;
    }

    @Generated
    public void setDocxPath(String docxPath) {
        this.docxPath = docxPath;
    }

    @Generated
    public void setPdfPath(String pdfPath) {
        this.pdfPath = pdfPath;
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
        if (!(o instanceof ContractSnapshot)) {
            return false;
        }
        ContractSnapshot other = (ContractSnapshot)o;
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
        String this$renderedHtml = this.getRenderedHtml();
        String other$renderedHtml = other.getRenderedHtml();
        if (this$renderedHtml == null ? other$renderedHtml != null : !this$renderedHtml.equals(other$renderedHtml)) {
            return false;
        }
        String this$docxPath = this.getDocxPath();
        String other$docxPath = other.getDocxPath();
        if (this$docxPath == null ? other$docxPath != null : !this$docxPath.equals(other$docxPath)) {
            return false;
        }
        String this$pdfPath = this.getPdfPath();
        String other$pdfPath = other.getPdfPath();
        if (this$pdfPath == null ? other$pdfPath != null : !this$pdfPath.equals(other$pdfPath)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractSnapshot;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $contractId = this.getContractId();
        result = result * 59 + ($contractId == null ? 43 : ((Object)$contractId).hashCode());
        String $renderedHtml = this.getRenderedHtml();
        result = result * 59 + ($renderedHtml == null ? 43 : $renderedHtml.hashCode());
        String $docxPath = this.getDocxPath();
        result = result * 59 + ($docxPath == null ? 43 : $docxPath.hashCode());
        String $pdfPath = this.getPdfPath();
        result = result * 59 + ($pdfPath == null ? 43 : $pdfPath.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractSnapshot(id=" + this.getId() + ", contractId=" + this.getContractId() + ", renderedHtml=" + this.getRenderedHtml() + ", docxPath=" + this.getDocxPath() + ", pdfPath=" + this.getPdfPath() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public ContractSnapshot() {
    }

    @Generated
    public ContractSnapshot(Long id, Long contractId, String renderedHtml, String docxPath, String pdfPath, OffsetDateTime createdAt) {
        this.id = id;
        this.contractId = contractId;
        this.renderedHtml = renderedHtml;
        this.docxPath = docxPath;
        this.pdfPath = pdfPath;
        this.createdAt = createdAt;
    }

    @Generated
    public static class ContractSnapshotBuilder {
        @Generated
        private Long id;
        @Generated
        private Long contractId;
        @Generated
        private String renderedHtml;
        @Generated
        private String docxPath;
        @Generated
        private String pdfPath;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractSnapshotBuilder() {
        }

        @Generated
        public ContractSnapshotBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractSnapshotBuilder contractId(Long contractId) {
            this.contractId = contractId;
            return this;
        }

        @Generated
        public ContractSnapshotBuilder renderedHtml(String renderedHtml) {
            this.renderedHtml = renderedHtml;
            return this;
        }

        @Generated
        public ContractSnapshotBuilder docxPath(String docxPath) {
            this.docxPath = docxPath;
            return this;
        }

        @Generated
        public ContractSnapshotBuilder pdfPath(String pdfPath) {
            this.pdfPath = pdfPath;
            return this;
        }

        @Generated
        public ContractSnapshotBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractSnapshot build() {
            return new ContractSnapshot(this.id, this.contractId, this.renderedHtml, this.docxPath, this.pdfPath, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractSnapshot.ContractSnapshotBuilder(id=" + this.id + ", contractId=" + this.contractId + ", renderedHtml=" + this.renderedHtml + ", docxPath=" + this.docxPath + ", pdfPath=" + this.pdfPath + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

