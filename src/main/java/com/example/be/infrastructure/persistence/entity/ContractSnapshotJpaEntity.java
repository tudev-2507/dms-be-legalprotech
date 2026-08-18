/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import com.example.be.infrastructure.persistence.entity.ContractJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name="contract_snapshots")
public class ContractSnapshotJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="contract_id", nullable=false)
    private ContractJpaEntity contract;
    @Column(name="rendered_html", columnDefinition="TEXT")
    private String renderedHtml;
    @Column(name="docx_path")
    private String docxPath;
    @Column(name="pdf_path")
    private String pdfPath;
    @CreationTimestamp
    @Column(name="created_at", updatable=false)
    private OffsetDateTime createdAt;

    @Generated
    public static ContractSnapshotJpaEntityBuilder builder() {
        return new ContractSnapshotJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public ContractJpaEntity getContract() {
        return this.contract;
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
    public void setContract(ContractJpaEntity contract) {
        this.contract = contract;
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
    public ContractSnapshotJpaEntity() {
    }

    @Generated
    public ContractSnapshotJpaEntity(Long id, ContractJpaEntity contract, String renderedHtml, String docxPath, String pdfPath, OffsetDateTime createdAt) {
        this.id = id;
        this.contract = contract;
        this.renderedHtml = renderedHtml;
        this.docxPath = docxPath;
        this.pdfPath = pdfPath;
        this.createdAt = createdAt;
    }

    @Generated
    public static class ContractSnapshotJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private ContractJpaEntity contract;
        @Generated
        private String renderedHtml;
        @Generated
        private String docxPath;
        @Generated
        private String pdfPath;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ContractSnapshotJpaEntityBuilder() {
        }

        @Generated
        public ContractSnapshotJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractSnapshotJpaEntityBuilder contract(ContractJpaEntity contract) {
            this.contract = contract;
            return this;
        }

        @Generated
        public ContractSnapshotJpaEntityBuilder renderedHtml(String renderedHtml) {
            this.renderedHtml = renderedHtml;
            return this;
        }

        @Generated
        public ContractSnapshotJpaEntityBuilder docxPath(String docxPath) {
            this.docxPath = docxPath;
            return this;
        }

        @Generated
        public ContractSnapshotJpaEntityBuilder pdfPath(String pdfPath) {
            this.pdfPath = pdfPath;
            return this;
        }

        @Generated
        public ContractSnapshotJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractSnapshotJpaEntity build() {
            return new ContractSnapshotJpaEntity(this.id, this.contract, this.renderedHtml, this.docxPath, this.pdfPath, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ContractSnapshotJpaEntity.ContractSnapshotJpaEntityBuilder(id=" + this.id + ", contract=" + String.valueOf(this.contract) + ", renderedHtml=" + this.renderedHtml + ", docxPath=" + this.docxPath + ", pdfPath=" + this.pdfPath + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

