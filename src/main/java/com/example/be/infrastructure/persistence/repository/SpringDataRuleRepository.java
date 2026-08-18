/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.RuleJpaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataRuleRepository
extends JpaRepository<RuleJpaEntity, Long> {
    public List<RuleJpaEntity> findByUserId(Long var1);

    public void deleteByUserIdAndPermissionId(Long var1, Long var2);

    public void deleteByUserId(Long var1);
}

