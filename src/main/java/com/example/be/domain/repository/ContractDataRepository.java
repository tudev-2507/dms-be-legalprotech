/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.ContractData;
import java.util.Optional;

public interface ContractDataRepository {
    public ContractData save(ContractData var1);

    public Optional<ContractData> findByContractId(Long var1);
}

