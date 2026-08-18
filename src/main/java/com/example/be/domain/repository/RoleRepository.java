/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.Role;
import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    public Optional<Role> findByName(String var1);

    public Optional<Role> findByCode(String var1);

    public List<Role> findAll();
}

