/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.ContractTemplate;
import com.example.be.domain.entity.TemplateStatus;
import java.util.List;
import java.util.Optional;

public interface ContractTemplateRepository {
    public ContractTemplate save(ContractTemplate var1);

    public Optional<ContractTemplate> findById(Long var1);

    public List<ContractTemplate> findByStatus(TemplateStatus var1);

    public Optional<ContractTemplate> findByCodeAndVersion(String var1, int var2);

    public Optional<ContractTemplate> findActiveByCode(String var1);

    public int findMaxVersionByCode(String var1);
}

