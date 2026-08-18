/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.Rule;
import java.util.List;

public interface RuleRepository {
    public Rule save(Rule var1);

    public List<Rule> findByUserId(Long var1);

    public void deleteByUserIdAndPermissionId(Long var1, Long var2);

    public void deleteByUserId(Long var1);

    public void flush();
}

