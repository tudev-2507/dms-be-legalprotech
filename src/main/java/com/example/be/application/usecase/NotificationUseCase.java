/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.NotificationResponse;
import com.example.be.domain.entity.Notification;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.NotificationRepository;
import com.example.be.domain.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class NotificationUseCase {
    private final NotificationRepository repo;
    private final UserRepository userRepository;

    public NotificationUseCase(NotificationRepository repo, UserRepository userRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
    }

    public void notify(Long userId, String type, String title, String message, String link) {
        if (userId == null) {
            return;
        }
        try {
            this.repo.save(Notification.builder().userId(userId).type(type).title(title).message(message).link(link).read(false).build());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void notifyAdmins(String type, String title, String message, String link) {
        try {
            for (User u : this.userRepository.findAll()) {
                String rc;
                String string = rc = u.getRole() != null ? u.getRole().getCode() : "";
                if (!"ADMIN".equals(rc) && !"SUPER_ADMIN".equals(rc)) continue;
                this.notify(u.getId(), type, title, message, link);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public List<NotificationResponse> list(User user) {
        return this.repo.findRecentByUserId(user.getId()).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public long unreadCount(User user) {
        return this.repo.countUnread(user.getId());
    }

    public void markRead(Long id, User user) {
        this.repo.findById(id).filter(n -> n.getUserId() != null && n.getUserId().equals(user.getId())).ifPresent(n -> {
            n.setRead(true);
            this.repo.save((Notification)n);
        });
    }

    public void markAllRead(User user) {
        for (Notification n : this.repo.findUnreadByUserId(user.getId())) {
            n.setRead(true);
            this.repo.save(n);
        }
    }

    private NotificationResponse toResponse(Notification n) {
        return NotificationResponse.builder().id(n.getId()).type(n.getType()).title(n.getTitle()).message(n.getMessage()).link(n.getLink()).read(n.isRead()).createdAt(n.getCreatedAt()).build();
    }
}

