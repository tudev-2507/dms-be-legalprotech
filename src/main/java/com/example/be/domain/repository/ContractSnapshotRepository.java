/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.ContractSnapshot;
import java.util.Optional;

public interface ContractSnapshotRepository {
    public ContractSnapshot save(ContractSnapshot var1);

    public Optional<ContractSnapshot> findByContractId(Long var1);
}

