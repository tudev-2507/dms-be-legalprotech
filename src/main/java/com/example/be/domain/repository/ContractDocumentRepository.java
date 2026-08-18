/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.ContractDocument;
import java.util.List;
import java.util.Optional;

public interface ContractDocumentRepository {
    public ContractDocument save(ContractDocument var1);

    public List<ContractDocument> findAllRecent();

    public Optional<ContractDocument> findById(Long var1);
}

