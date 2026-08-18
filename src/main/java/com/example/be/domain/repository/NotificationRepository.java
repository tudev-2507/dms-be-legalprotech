/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.Notification;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository {
    public Notification save(Notification var1);

    public List<Notification> findRecentByUserId(Long var1);

    public long countUnread(Long var1);

    public List<Notification> findUnreadByUserId(Long var1);

    public Optional<Notification> findById(Long var1);
}

