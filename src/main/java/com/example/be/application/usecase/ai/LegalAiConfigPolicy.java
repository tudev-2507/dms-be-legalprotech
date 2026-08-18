/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.service.PermissionChecker;
import com.example.be.domain.entity.User;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class LegalAiConfigPolicy {
    private final PermissionChecker permissionChecker;

    public LegalAiConfigPolicy(PermissionChecker permissionChecker) {
        this.permissionChecker = permissionChecker;
    }

    public Map<String, Object> allowedConfig(User user, Map<String, Object> requestedConfig) {
        if (requestedConfig == null || requestedConfig.isEmpty()) {
            return Map.of();
        }
        if (!this.permissionChecker.hasPermission(user, "ai.config.update")) {
            return Map.of();
        }
        return Map.copyOf(requestedConfig);
    }
}

