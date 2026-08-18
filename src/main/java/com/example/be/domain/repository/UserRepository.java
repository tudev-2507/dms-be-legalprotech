/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.Pageable
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserRepository {
    public User save(User var1);

    public Optional<User> findById(Long var1);

    public Optional<User> findByWorkEmail(String var1);

    public Optional<User> findByPhoneNumber(String var1);

    public boolean existsByWorkEmail(String var1);

    public boolean existsByPhoneNumber(String var1);

    public boolean existsByPersonalReferralCode(String var1);

    public List<User> findByInvitedByCode(String var1);

    public List<User> findAll();

    public Page<User> findAll(Pageable var1);

    public Page<User> searchLawyers(String var1, String var2, String var3, Integer var4, Pageable var5);

    public void deleteById(Long var1);
}

