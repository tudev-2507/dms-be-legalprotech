/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.example.be.domain.entity.CaseAssignment;
import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import com.example.be.domain.exception.ResourceNotFoundException;
import com.example.be.domain.repository.CaseAssignmentRepository;
import com.example.be.domain.repository.LegalCaseRepository;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class CaseAccessPolicy {
    private static final Set<String> PRIVILEGED_ROLES = Set.of("ADMIN", "SUPER_ADMIN", "MANAGER_LAWYER");
    private final LegalCaseRepository legalCaseRepository;
    private final CaseAssignmentRepository caseAssignmentRepository;

    public CaseAccessPolicy(LegalCaseRepository legalCaseRepository, CaseAssignmentRepository caseAssignmentRepository) {
        this.legalCaseRepository = legalCaseRepository;
        this.caseAssignmentRepository = caseAssignmentRepository;
    }

    public LegalCase requireAccess(Long caseId, User user) {
        LegalCase legalCase = this.legalCaseRepository.findById(caseId).orElseThrow(() -> new ResourceNotFoundException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
        this.requireAccess(legalCase, user);
        return legalCase;
    }

    public void requireAccess(LegalCase legalCase, User user) {
        if (!this.canAccess(legalCase, user)) {
            throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp v\u1ee5 vi\u1ec7c n\u00e0y.");
        }
    }

    public LegalCase requireManageAccess(Long caseId, User user) {
        LegalCase legalCase = this.legalCaseRepository.findById(caseId).orElseThrow(() -> new ResourceNotFoundException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
        this.requireManageAccess(legalCase, user);
        return legalCase;
    }

    public void requireManageAccess(LegalCase legalCase, User user) {
        if (!this.canManage(legalCase, user)) {
            throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n thay \u0111\u1ed5i v\u1ee5 vi\u1ec7c n\u00e0y.");
        }
    }

    public boolean canAccess(LegalCase legalCase, User user) {
        if (legalCase == null || user == null || user.getId() == null) {
            return false;
        }
        if (this.isPrivileged(user)) {
            return true;
        }
        Long userId = user.getId();
        if (legalCase.getCreatedBy() != null && userId.equals(legalCase.getCreatedBy().getId())) {
            return true;
        }
        if (legalCase.getAssignedLawyer() != null && userId.equals(legalCase.getAssignedLawyer().getId())) {
            return true;
        }
        List<CaseAssignment> assignments = this.caseAssignmentRepository.findByCaseIdAndAssigneeId(legalCase.getId(), userId);
        return assignments != null && !assignments.isEmpty();
    }

    public boolean canManage(LegalCase legalCase, User user) {
        if (legalCase == null || user == null || user.getId() == null) {
            return false;
        }
        if (this.isPrivileged(user)) {
            return true;
        }
        Long userId = user.getId();
        return legalCase.getCreatedBy() != null && userId.equals(legalCase.getCreatedBy().getId()) || legalCase.getAssignedLawyer() != null && userId.equals(legalCase.getAssignedLawyer().getId());
    }

    public boolean isPrivileged(User user) {
        String roleCode = user == null || user.getRole() == null ? "" : user.getRole().getCode();
        return PRIVILEGED_ROLES.contains(roleCode);
    }
}

