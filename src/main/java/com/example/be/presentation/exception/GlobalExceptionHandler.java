/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.validation.FieldError
 *  org.springframework.web.bind.MethodArgumentNotValidException
 *  org.springframework.web.bind.annotation.ControllerAdvice
 *  org.springframework.web.bind.annotation.ExceptionHandler
 */
package com.example.be.presentation.exception;

import com.example.be.application.util.MessageUtils;
import com.example.be.domain.exception.ForbiddenException;
import com.example.be.domain.exception.InvalidRoleException;
import com.example.be.domain.exception.ResourceNotFoundException;
import com.example.be.domain.exception.UserAlreadyExistsException;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(value={MethodArgumentNotValidException.class})
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        HashMap errors = new HashMap();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError)error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 400);
        response.put("code", "VALIDATION_FAILED");
        response.put("message", MessageUtils.getMessage("VALIDATION_FAILED", "Validation failed"));
        response.put("errors", errors);
        return ResponseEntity.status((HttpStatusCode)HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(value={IllegalArgumentException.class})
    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(IllegalArgumentException ex) {
        HashMap<String, Object> response = new HashMap<String, Object>();
        HttpStatus status = ex.getMessage() != null && ex.getMessage().contains("kh\u00f4ng ch\u00ednh x\u00e1c") ? HttpStatus.UNAUTHORIZED : HttpStatus.BAD_REQUEST;
        response.put("status", status.value());
        response.put("code", status == HttpStatus.UNAUTHORIZED ? "UNAUTHORIZED" : "BAD_REQUEST");
        response.put("message", MessageUtils.getMessage("UNKNOWN", ex.getMessage()));
        return ResponseEntity.status((HttpStatusCode)status).body(response);
    }

    @ExceptionHandler(value={ForbiddenException.class})
    public ResponseEntity<Map<String, Object>> handleForbiddenException(ForbiddenException ex) {
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 403);
        response.put("code", "FORBIDDEN");
        response.put("message", MessageUtils.getMessage("FORBIDDEN", ex.getMessage()));
        return ResponseEntity.status((HttpStatusCode)HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(value={InvalidRoleException.class})
    public ResponseEntity<Map<String, Object>> handleDomainExceptions(RuntimeException ex) {
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 400);
        response.put("code", "BAD_REQUEST");
        response.put("message", MessageUtils.getMessage("UNKNOWN", ex.getMessage()));
        return ResponseEntity.status((HttpStatusCode)HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(value={UserAlreadyExistsException.class})
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 400);
        response.put("code", "USER_ALREADY_EXISTS");
        response.put("message", MessageUtils.getMessage("USER_ALREADY_EXISTS", ex.getMessage()));
        return ResponseEntity.status((HttpStatusCode)HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(value={ResourceNotFoundException.class})
    public ResponseEntity<Map<String, Object>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 404);
        response.put("code", "NOT_FOUND");
        response.put("message", MessageUtils.getMessage("NOT_FOUND", ex.getMessage()));
        return ResponseEntity.status((HttpStatusCode)HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(value={Exception.class})
    public ResponseEntity<Map<String, Object>> handleAllUncaughtException(Exception ex) {
        log.error("Unhandled request failure", (Throwable)ex);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 500);
        response.put("code", "INTERNAL_ERROR");
        response.put("message", MessageUtils.getMessage("INTERNAL_ERROR", "Internal server error"));
        return ResponseEntity.status((HttpStatusCode)HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}

