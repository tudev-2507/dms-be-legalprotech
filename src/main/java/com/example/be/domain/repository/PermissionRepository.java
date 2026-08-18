/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.Permission;
import java.util.List;
import java.util.Optional;

public interface PermissionRepository {
    public Optional<Permission> findByCode(String var1);

    public Permission save(Permission var1);

    public List<Permission> findAll();
}

