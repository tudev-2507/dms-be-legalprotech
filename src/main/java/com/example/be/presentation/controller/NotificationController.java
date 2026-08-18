/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.NotificationResponse;
import com.example.be.application.usecase.NotificationUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/notifications"})
public class NotificationController {
    private final NotificationUseCase useCase;

    public NotificationController(NotificationUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> list(Authentication auth) {
        User u = (User)auth.getPrincipal();
        HashMap<String, Object> r = new HashMap<String, Object>();
        r.put("status", 200);
        r.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        List<NotificationResponse> data = this.useCase.list(u);
        r.put("data", data);
        r.put("unread", this.useCase.unreadCount(u));
        return ResponseEntity.ok(r);
    }

    @GetMapping(value={"/unread-count"})
    public ResponseEntity<Map<String, Object>> unread(Authentication auth) {
        User u = (User)auth.getPrincipal();
        HashMap<String, Number> r = new HashMap<String, Number>();
        r.put("status", 200);
        r.put("data", this.useCase.unreadCount(u));
        return ResponseEntity.ok(r);
    }

    @PostMapping(value={"/{id}/read"})
    public ResponseEntity<Map<String, Object>> read(@PathVariable Long id, Authentication auth) {
        this.useCase.markRead(id, (User)auth.getPrincipal());
        HashMap<String, Integer> r = new HashMap<String, Integer>();
        r.put("status", 200);
        return ResponseEntity.ok(r);
    }

    @PostMapping(value={"/read-all"})
    public ResponseEntity<Map<String, Object>> readAll(Authentication auth) {
        this.useCase.markAllRead((User)auth.getPrincipal());
        HashMap<String, Integer> r = new HashMap<String, Integer>();
        r.put("status", 200);
        return ResponseEntity.ok(r);
    }
}

