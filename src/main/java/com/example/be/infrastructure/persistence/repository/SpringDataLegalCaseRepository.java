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

import com.example.be.infrastructure.persistence.entity.LegalCaseJpaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataLegalCaseRepository
extends JpaRepository<LegalCaseJpaEntity, Long> {
    @Query(value="SELECT DISTINCT lc FROM LegalCaseJpaEntity lc LEFT JOIN CaseAssignmentJpaEntity ca ON ca.legalCase.id = lc.id WHERE lc.assignedLawyer.id = :userId OR ca.assignee.id = :userId")
    public List<LegalCaseJpaEntity> findByRelatedUserId(@Param(value="userId") Long var1);
}

