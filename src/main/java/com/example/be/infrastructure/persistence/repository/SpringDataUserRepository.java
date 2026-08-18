/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.JpaSpecificationExecutor
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.UserJpaEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataUserRepository
extends JpaRepository<UserJpaEntity, Long>,
JpaSpecificationExecutor<UserJpaEntity> {
    public Optional<UserJpaEntity> findByWorkEmail(String var1);

    public Optional<UserJpaEntity> findByPhoneNumber(String var1);

    public boolean existsByWorkEmail(String var1);

    public boolean existsByPhoneNumber(String var1);

    public boolean existsByPersonalReferralCode(String var1);

    public List<UserJpaEntity> findByInvitedByCode(String var1);
}

