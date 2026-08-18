/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import com.example.be.domain.entity.ContractStatus;
import com.example.be.infrastructure.persistence.entity.ContractTemplateJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalCaseJpaEntity;
import com.example.be.infrastructure.persistence.entity.UserJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="contracts")
public class ContractJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name="contract_no", unique=true, nullable=false)
    private String contractNo;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="template_id", nullable=false)
    private ContractTemplateJpaEntity template;
    @Column(name="template_version", nullable=false)
    private Integer templateVersion;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="legal_case_id")
    private LegalCaseJpaEntity legalCase;
    @Enumerated(value=EnumType.STRING)
    @Column(nullable=false)
    private ContractStatus status;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="created_by", nullable=false)
    private UserJpaEntity createdBy;
    @CreationTimestamp
    @Column(name="created_at", updatable=false)
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    @Column(name="updated_at")
    private OffsetDateTime updatedAt;

    @Generated
    public static ContractJpaEntityBuilder builder() {
        return new ContractJpaEntityBuilder();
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
    public ContractTemplateJpaEntity getTemplate() {
        return this.template;
    }

    @Generated
    public Integer getTemplateVersion() {
        return this.templateVersion;
    }

    @Generated
    public LegalCaseJpaEntity getLegalCase() {
        return this.legalCase;
    }

    @Generated
    public ContractStatus getStatus() {
        return this.status;
    }

    @Generated
    public UserJpaEntity getCreatedBy() {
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
    public void setTemplate(ContractTemplateJpaEntity template) {
        this.template = template;
    }

    @Generated
    public void setTemplateVersion(Integer templateVersion) {
        this.templateVersion = templateVersion;
    }

    @Generated
    public void setLegalCase(LegalCaseJpaEntity legalCase) {
        this.legalCase = legalCase;
    }

    @Generated
    public void setStatus(ContractStatus status) {
        this.status = status;
    }

    @Generated
    public void setCreatedBy(UserJpaEntity createdBy) {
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
    public ContractJpaEntity() {
    }

    @Generated
    public ContractJpaEntity(Long id, String contractNo, ContractTemplateJpaEntity template, Integer templateVersion, LegalCaseJpaEntity legalCase, ContractStatus status, UserJpaEntity createdBy, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.contractNo = contractNo;
        this.template = template;
        this.templateVersion = templateVersion;
        this.legalCase = legalCase;
        this.status = status;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class ContractJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private String contractNo;
        @Generated
        private ContractTemplateJpaEntity template;
        @Generated
        private Integer templateVersion;
        @Generated
        private LegalCaseJpaEntity legalCase;
        @Generated
        private ContractStatus status;
        @Generated
        private UserJpaEntity createdBy;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        ContractJpaEntityBuilder() {
        }

        @Generated
        public ContractJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder contractNo(String contractNo) {
            this.contractNo = contractNo;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder template(ContractTemplateJpaEntity template) {
            this.template = template;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder templateVersion(Integer templateVersion) {
            this.templateVersion = templateVersion;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder legalCase(LegalCaseJpaEntity legalCase) {
            this.legalCase = legalCase;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder status(ContractStatus status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder createdBy(UserJpaEntity createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public ContractJpaEntity build() {
            return new ContractJpaEntity(this.id, this.contractNo, this.template, this.templateVersion, this.legalCase, this.status, this.createdBy, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "ContractJpaEntity.ContractJpaEntityBuilder(id=" + this.id + ", contractNo=" + this.contractNo + ", template=" + String.valueOf(this.template) + ", templateVersion=" + this.templateVersion + ", legalCase=" + String.valueOf(this.legalCase) + ", status=" + String.valueOf((Object)this.status) + ", createdBy=" + String.valueOf(this.createdBy) + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

