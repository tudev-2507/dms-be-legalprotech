/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.example.be.domain.entity.Permission;
import com.example.be.domain.entity.Rule;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import com.example.be.domain.repository.PermissionRepository;
import com.example.be.domain.repository.RuleRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class PermissionChecker {
    private final RuleRepository ruleRepository;
    private final PermissionRepository permissionRepository;

    public PermissionChecker(RuleRepository ruleRepository, PermissionRepository permissionRepository) {
        this.ruleRepository = ruleRepository;
        this.permissionRepository = permissionRepository;
    }

    public boolean hasPermission(User user, String permissionCode) {
        if (user == null || user.getId() == null) {
            return false;
        }
        Optional<Permission> permissionOpt = this.permissionRepository.findByCode(permissionCode);
        if (permissionOpt.isEmpty()) {
            return false;
        }
        Long permissionId = permissionOpt.get().getId();
        List<Rule> rules = this.ruleRepository.findByUserId(user.getId());
        for (Rule rule : rules) {
            if (!rule.getPermissionId().equals(permissionId) || !"GRANTED".equals(rule.getStatus())) continue;
            return true;
        }
        return false;
    }

    public void requirePermission(User user, String permissionCode) {
        if (!this.hasPermission(user, permissionCode)) {
            throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n: " + permissionCode);
        }
    }
}

