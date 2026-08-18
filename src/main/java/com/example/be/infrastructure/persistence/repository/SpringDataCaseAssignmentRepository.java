/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.CaseAssignmentJpaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataCaseAssignmentRepository
extends JpaRepository<CaseAssignmentJpaEntity, Long> {
    public List<CaseAssignmentJpaEntity> findByLegalCase_IdOrderByCreatedAtDesc(Long var1);

    public List<CaseAssignmentJpaEntity> findByLegalCase_IdAndAssignee_Id(Long var1, Long var2);
}

