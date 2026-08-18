/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.CaseAssignmentRequest;
import com.example.be.application.dto.CaseAssignmentResponse;
import com.example.be.application.usecase.AssignCaseUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/cases/{id}/assignments"})
public class CaseAssignmentController {
    private final AssignCaseUseCase assignCaseUseCase;

    public CaseAssignmentController(AssignCaseUseCase assignCaseUseCase) {
        this.assignCaseUseCase = assignCaseUseCase;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> assignUsersToCase(@PathVariable Long id, @RequestBody @Valid List<CaseAssignmentRequest> requests, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            List<CaseAssignmentResponse> responses = this.assignCaseUseCase.assignUsersToCase(id, requests, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Ph\u00e2n c\u00f4ng th\u00e0nh c\u00f4ng"));
            response.put("data", responses);
            return ResponseEntity.ok(response);
        }
        catch (ForbiddenException e) {
            throw e;
        }
        catch (Exception e) {
            HashMap<String, Object> error = new HashMap<String, Object>();
            error.put("status", 400);
            error.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
            if (e.getMessage() != null && e.getMessage().contains("403_FORBIDDEN")) {
                error.put("status", 403);
                error.put("message", MessageUtils.getMessage("FORBIDDEN", "Kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp"));
                return ResponseEntity.status((HttpStatusCode)HttpStatus.FORBIDDEN).body(error);
            }
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAssignments(@PathVariable Long id, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            List<CaseAssignmentResponse> responses = this.assignCaseUseCase.getAssignments(id, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
            response.put("data", responses);
            return ResponseEntity.ok(response);
        }
        catch (ForbiddenException e) {
            throw e;
        }
        catch (Exception e) {
            HashMap<String, Object> error = new HashMap<String, Object>();
            error.put("status", 400);
            error.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping(value={"/{assigneeId}"})
    public ResponseEntity<Map<String, Object>> removeAssignmentFromCase(@PathVariable Long id, @PathVariable Long assigneeId, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            this.assignCaseUseCase.removeAssignmentFromCase(id, assigneeId, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "X\u00f3a ph\u00e2n c\u00f4ng th\u00e0nh c\u00f4ng"));
            return ResponseEntity.ok(response);
        }
        catch (ForbiddenException e) {
            throw e;
        }
        catch (Exception e) {
            HashMap<String, Object> error = new HashMap<String, Object>();
            error.put("status", 400);
            error.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
            if (e.getMessage() != null && e.getMessage().contains("403_FORBIDDEN")) {
                error.put("status", 403);
                error.put("message", MessageUtils.getMessage("FORBIDDEN", "Kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp"));
                return ResponseEntity.status((HttpStatusCode)HttpStatus.FORBIDDEN).body(error);
            }
            return ResponseEntity.badRequest().body(error);
        }
    }
}

