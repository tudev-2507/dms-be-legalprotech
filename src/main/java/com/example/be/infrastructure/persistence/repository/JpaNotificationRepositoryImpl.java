/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.Notification;
import com.example.be.domain.repository.NotificationRepository;
import com.example.be.infrastructure.persistence.entity.NotificationJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataNotificationRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

@Component
public class JpaNotificationRepositoryImpl
implements NotificationRepository {
    private final SpringDataNotificationRepository repo;

    public JpaNotificationRepositoryImpl(SpringDataNotificationRepository repo) {
        this.repo = repo;
    }

    @Override
    public Notification save(Notification n) {
        return this.toDomain((NotificationJpaEntity)this.repo.save(this.toEntity(n)));
    }

    @Override
    public List<Notification> findRecentByUserId(Long userId) {
        return this.repo.findByUserIdOrderByCreatedAtDesc(userId, PageRequest.of((int)0, (int)30)).stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public long countUnread(Long userId) {
        return this.repo.countByUserIdAndReadFalse(userId);
    }

    @Override
    public List<Notification> findUnreadByUserId(Long userId) {
        return this.repo.findByUserIdAndReadFalse(userId).stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Notification> findById(Long id) {
        return this.repo.findById(id).map(this::toDomain);
    }

    private NotificationJpaEntity toEntity(Notification n) {
        return NotificationJpaEntity.builder().id(n.getId()).userId(n.getUserId()).type(n.getType()).title(n.getTitle()).message(n.getMessage()).link(n.getLink()).read(n.isRead()).build();
    }

    private Notification toDomain(NotificationJpaEntity e) {
        return Notification.builder().id(e.getId()).userId(e.getUserId()).type(e.getType()).title(e.getTitle()).message(e.getMessage()).link(e.getLink()).read(e.isRead()).createdAt(e.getCreatedAt()).build();
    }
}

