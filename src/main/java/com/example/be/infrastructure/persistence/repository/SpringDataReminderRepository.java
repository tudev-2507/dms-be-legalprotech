/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.ReminderJpaEntity;
import com.example.be.infrastructure.persistence.entity.UserJpaEntity;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataReminderRepository
extends JpaRepository<ReminderJpaEntity, Long> {
    public List<ReminderJpaEntity> findTop3ByUserAndIsCompletedFalseAndDeadlineAfterOrderByDeadlineAsc(UserJpaEntity var1, OffsetDateTime var2);

    public List<ReminderJpaEntity> findByUserOrderByDeadlineAsc(UserJpaEntity var1);

    public List<ReminderJpaEntity> findAllByOrderByDeadlineAsc();
}

