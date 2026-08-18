/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.CaseResponse;
import com.example.be.application.dto.CreateCaseRequest;
import com.example.be.application.dto.UpdateCaseRequest;
import com.example.be.application.usecase.CaseUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.CaseCategory;
import com.example.be.domain.entity.CaseStatus;
import com.example.be.domain.entity.User;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/cases"})
public class CaseController {
    private final CaseUseCase caseUseCase;

    public CaseController(CaseUseCase caseUseCase) {
        this.caseUseCase = caseUseCase;
    }

    @GetMapping(value={"/statuses"})
    public ResponseEntity<Map<String, Object>> getCaseStatuses() {
        ArrayList statuses = new ArrayList();
        for (CaseStatus status : CaseStatus.values()) {
            HashMap<String, String> map = new HashMap<String, String>();
            map.put("code", status.name());
            map.put("description", status.getDescription());
            statuses.add(map);
        }
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", statuses);
        return ResponseEntity.ok(response);
    }

    @GetMapping(value={"/categories"})
    public ResponseEntity<Map<String, Object>> getCaseCategories() {
        ArrayList statuses = new ArrayList();
        for (CaseCategory status : CaseCategory.values()) {
            HashMap<String, String> map = new HashMap<String, String>();
            map.put("code", status.name());
            map.put("description", status.getDescription());
            statuses.add(map);
        }
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", statuses);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createCase(@Valid @RequestBody CreateCaseRequest request, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            CaseResponse caseResponse = this.caseUseCase.createCase(request, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 201);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
            response.put("data", caseResponse);
            return ResponseEntity.status((HttpStatusCode)HttpStatus.CREATED).body(response);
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
    public ResponseEntity<Map<String, Object>> getCases(Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        List<CaseResponse> cases = this.caseUseCase.getCases(currentUser);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", cases);
        return ResponseEntity.ok(response);
    }

    @GetMapping(value={"/{id}"})
    public ResponseEntity<Map<String, Object>> getCaseDetails(@PathVariable Long id, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            CaseResponse caseResponse = this.caseUseCase.getCaseDetails(id, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
            response.put("data", caseResponse);
            return ResponseEntity.ok(response);
        }
        catch (Exception e) {
            HashMap<String, Object> error = new HashMap<String, Object>();
            error.put("status", 400);
            error.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
            if (e.getMessage().contains("403_FORBIDDEN")) {
                error.put("status", 403);
                error.put("message", MessageUtils.getMessage("FORBIDDEN", "Kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp"));
                return ResponseEntity.status((HttpStatusCode)HttpStatus.FORBIDDEN).body(error);
            }
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping(value={"/{id}"})
    public ResponseEntity<Map<String, Object>> updateCase(@PathVariable Long id, @Valid @RequestBody UpdateCaseRequest request, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            CaseResponse caseResponse = this.caseUseCase.updateCase(id, request, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
            response.put("data", caseResponse);
            return ResponseEntity.ok(response);
        }
        catch (Exception e) {
            HashMap<String, Object> error = new HashMap<String, Object>();
            error.put("status", 400);
            error.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
            if (e.getMessage().contains("403_FORBIDDEN")) {
                error.put("status", 403);
                error.put("message", MessageUtils.getMessage("FORBIDDEN", "Kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp"));
                return ResponseEntity.status((HttpStatusCode)HttpStatus.FORBIDDEN).body(error);
            }
            return ResponseEntity.badRequest().body(error);
        }
    }
}

