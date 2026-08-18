/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.CaseAssignment;
import java.util.List;

public interface CaseAssignmentRepository {
    public CaseAssignment save(CaseAssignment var1);

    public List<CaseAssignment> saveAll(List<CaseAssignment> var1);

    public List<CaseAssignment> findByCaseId(Long var1);

    public List<CaseAssignment> findByCaseIdAndAssigneeId(Long var1, Long var2);

    public void delete(CaseAssignment var1);
}

