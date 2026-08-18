/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.LegalCase;
import java.util.List;
import java.util.Optional;

public interface LegalCaseRepository {
    public LegalCase save(LegalCase var1);

    public Optional<LegalCase> findById(Long var1);

    public List<LegalCase> findAll();

    public List<LegalCase> findByRelatedUserId(Long var1);
}

