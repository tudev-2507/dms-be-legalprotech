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

import com.example.be.application.dto.ReminderRequest;
import com.example.be.application.dto.ReminderResponse;
import com.example.be.application.usecase.ReminderUseCase;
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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/reminders"})
public class ReminderController {
    private final ReminderUseCase reminderUseCase;

    public ReminderController(ReminderUseCase reminderUseCase) {
        this.reminderUseCase = reminderUseCase;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createReminder(@RequestBody @Valid ReminderRequest request, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            ReminderResponse responseData = this.reminderUseCase.createReminder(request, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "T\u1ea1o nh\u1eafc h\u1ea1n th\u00e0nh c\u00f4ng"));
            response.put("data", responseData);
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

    @GetMapping
    public ResponseEntity<Map<String, Object>> getReminders(Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            List<ReminderResponse> responseData = this.reminderUseCase.getReminders(currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
            response.put("data", responseData);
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

    @GetMapping(value={"/upcoming"})
    public ResponseEntity<Map<String, Object>> getUpcomingReminders(Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            List<ReminderResponse> responseData = this.reminderUseCase.getUpcomingReminders(currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
            response.put("data", responseData);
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

    @PutMapping(value={"/{id}/complete"})
    public ResponseEntity<Map<String, Object>> completeReminder(@PathVariable Long id, Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        try {
            this.reminderUseCase.completeReminder(id, currentUser);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("status", 200);
            response.put("message", MessageUtils.getMessage("SUCCESS", "\u0110\u00e1nh d\u1ea5u ho\u00e0n th\u00e0nh nh\u1eafc h\u1ea1n th\u00e0nh c\u00f4ng"));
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

