/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.TemplateStatus;
import com.example.be.infrastructure.persistence.entity.ContractTemplateJpaEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataContractTemplateRepository
extends JpaRepository<ContractTemplateJpaEntity, Long> {
    public List<ContractTemplateJpaEntity> findByStatus(TemplateStatus var1);

    public Optional<ContractTemplateJpaEntity> findByCodeAndVersion(String var1, int var2);

    public Optional<ContractTemplateJpaEntity> findByCodeAndStatus(String var1, TemplateStatus var2);

    @Query(value="select coalesce(max(t.version), 0) from ContractTemplateJpaEntity t where t.code = :code")
    public int findMaxVersionByCode(@Param(value="code") String var1);
}

