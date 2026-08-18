/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.Contract;
import java.util.List;
import java.util.Optional;

public interface ContractRepository {
    public Contract save(Contract var1);

    public Optional<Contract> findById(Long var1);

    public boolean existsByContractNo(String var1);

    public List<Contract> findAll();

    public List<Contract> findByLegalCaseId(Long var1);

    public List<Contract> findByTemplateId(Long var1);

    public List<Contract> findByLegalCaseIdAndTemplateId(Long var1, Long var2);
}

