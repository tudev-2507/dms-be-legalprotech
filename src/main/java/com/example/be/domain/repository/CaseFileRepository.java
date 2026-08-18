/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.CaseFile;
import java.util.List;
import java.util.Optional;

public interface CaseFileRepository {
    public CaseFile save(CaseFile var1);

    public Optional<CaseFile> findById(Long var1);

    public List<CaseFile> findMetaByCaseId(Long var1);

    public void deleteById(Long var1);
}

