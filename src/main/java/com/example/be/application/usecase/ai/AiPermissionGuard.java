/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.service.CaseAccessPolicy;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import com.example.be.infrastructure.persistence.entity.ContractDocumentJpaEntity;
import java.util.Objects;
import org.springframework.stereotype.Component;

@Component
public class AiPermissionGuard {
    private final CaseAccessPolicy caseAccessPolicy;

    public AiPermissionGuard(CaseAccessPolicy caseAccessPolicy) {
        this.caseAccessPolicy = caseAccessPolicy;
    }

    public Long resolveCaseId(Long conversationCaseId, Long requestedCaseId, User currentUser) {
        Long resolvedCaseId;
        if (conversationCaseId != null && requestedCaseId != null && !Objects.equals(conversationCaseId, requestedCaseId)) {
            throw new ForbiddenException("Kh\u00f4ng \u0111\u01b0\u1ee3c thay \u0111\u1ed5i v\u1ee5 vi\u1ec7c c\u1ee7a \u0111o\u1ea1n chat hi\u1ec7n t\u1ea1i.");
        }
        Long l = resolvedCaseId = conversationCaseId != null ? conversationCaseId : requestedCaseId;
        if (resolvedCaseId != null) {
            this.caseAccessPolicy.requireAccess(resolvedCaseId, currentUser);
        }
        return resolvedCaseId;
    }

    public void requireDocumentAccess(ContractDocumentJpaEntity document, Long scopedCaseId, User currentUser) {
        if (currentUser == null || currentUser.getId() == null) {
            throw new ForbiddenException("Y\u00eau c\u1ea7u \u0111\u0103ng nh\u1eadp.");
        }
        if (document == null) {
            throw new ForbiddenException("T\u00e0i li\u1ec7u kh\u00f4ng h\u1ee3p l\u1ec7.");
        }
        if (scopedCaseId != null && !Objects.equals(scopedCaseId, document.getLegalCaseId())) {
            throw new ForbiddenException("T\u00e0i li\u1ec7u kh\u00f4ng thu\u1ed9c v\u1ee5 vi\u1ec7c c\u1ee7a \u0111o\u1ea1n chat.");
        }
        if (this.caseAccessPolicy.isPrivileged(currentUser) || document.getOwnerId() != null && document.getOwnerId().equals(currentUser.getId())) {
            return;
        }
        if (document.getLegalCaseId() != null) {
            this.caseAccessPolicy.requireAccess(document.getLegalCaseId(), currentUser);
            return;
        }
        throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n s\u1eed d\u1ee5ng t\u00e0i li\u1ec7u n\u00e0y trong AI.");
    }
}

