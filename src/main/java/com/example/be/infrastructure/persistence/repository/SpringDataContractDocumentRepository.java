/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.ContractDocumentJpaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataContractDocumentRepository
extends JpaRepository<ContractDocumentJpaEntity, Long> {
    public List<ContractDocumentJpaEntity> findAllByOrderByCreatedAtDesc();
}

