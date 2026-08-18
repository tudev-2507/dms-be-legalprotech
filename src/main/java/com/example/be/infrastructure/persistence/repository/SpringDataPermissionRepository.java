/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.PermissionJpaEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataPermissionRepository
extends JpaRepository<PermissionJpaEntity, Long> {
    public Optional<PermissionJpaEntity> findByCode(String var1);
}

