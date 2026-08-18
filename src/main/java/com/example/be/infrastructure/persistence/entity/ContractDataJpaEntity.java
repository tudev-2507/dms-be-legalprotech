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
 *  jakarta.persistence.OneToOne
 *  jakarta.persistence.Table
 *  lombok.Generated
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Generated;

@Entity
@Table(name="contract_data")
public class ContractDataJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @OneToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="contract_id", unique=true, nullable=false)
    private ContractJpaEntity contract;
    @Column(name="data_json", columnDefinition="TEXT", nullable=false)
    private String dataJson;

    @Generated
    public static ContractDataJpaEntityBuilder builder() {
        return new ContractDataJpaEntityBuilder();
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
    public String getDataJson() {
        return this.dataJson;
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
    public void setDataJson(String dataJson) {
        this.dataJson = dataJson;
    }

    @Generated
    public ContractDataJpaEntity() {
    }

    @Generated
    public ContractDataJpaEntity(Long id, ContractJpaEntity contract, String dataJson) {
        this.id = id;
        this.contract = contract;
        this.dataJson = dataJson;
    }

    @Generated
    public static class ContractDataJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private ContractJpaEntity contract;
        @Generated
        private String dataJson;

        @Generated
        ContractDataJpaEntityBuilder() {
        }

        @Generated
        public ContractDataJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractDataJpaEntityBuilder contract(ContractJpaEntity contract) {
            this.contract = contract;
            return this;
        }

        @Generated
        public ContractDataJpaEntityBuilder dataJson(String dataJson) {
            this.dataJson = dataJson;
            return this;
        }

        @Generated
        public ContractDataJpaEntity build() {
            return new ContractDataJpaEntity(this.id, this.contract, this.dataJson);
        }

        @Generated
        public String toString() {
            return "ContractDataJpaEntity.ContractDataJpaEntityBuilder(id=" + this.id + ", contract=" + String.valueOf(this.contract) + ", dataJson=" + this.dataJson + ")";
        }
    }
}

