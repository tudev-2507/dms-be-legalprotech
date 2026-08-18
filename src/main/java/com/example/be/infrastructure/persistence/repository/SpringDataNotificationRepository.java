/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.NotificationJpaEntity;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataNotificationRepository
extends JpaRepository<NotificationJpaEntity, Long> {
    public List<NotificationJpaEntity> findByUserIdOrderByCreatedAtDesc(Long var1, PageRequest var2);

    public long countByUserIdAndReadFalse(Long var1);

    public List<NotificationJpaEntity> findByUserIdAndReadFalse(Long var1);
}

