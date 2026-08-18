/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.ContractJpaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataContractRepository
extends JpaRepository<ContractJpaEntity, Long> {
    public boolean existsByContractNo(String var1);

    public List<ContractJpaEntity> findAllByOrderByCreatedAtDesc();

    public List<ContractJpaEntity> findByLegalCase_IdOrderByCreatedAtDesc(Long var1);

    public List<ContractJpaEntity> findByTemplate_IdOrderByCreatedAtDesc(Long var1);

    public List<ContractJpaEntity> findByLegalCase_IdAndTemplate_IdOrderByCreatedAtDesc(Long var1, Long var2);
}

