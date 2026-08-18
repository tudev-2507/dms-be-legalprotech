/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.transaction.annotation.Transactional
 *  org.springframework.web.bind.annotation.ModelAttribute
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.auth.AuthResponse;
import com.example.be.application.dto.auth.LoginRequest;
import com.example.be.application.dto.auth.RegisterRequest;
import com.example.be.application.usecase.LoginUseCase;
import com.example.be.application.usecase.NotificationUseCase;
import com.example.be.application.usecase.RegisterUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.User;
import com.example.be.domain.entity.UserDocument;
import com.example.be.domain.repository.UserDocumentRepository;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/api/v1/auth"})
public class AuthController {
    private static final long MAX_CERTIFICATE_BYTES = 0xA00000L;
    private static final Set<String> CERTIFICATE_EXTENSIONS = Set.of("pdf", "png", "jpg", "jpeg");
    private final RegisterUseCase registerUseCase;
    private final LoginUseCase loginUseCase;
    private final NotificationUseCase notificationUseCase;
    private final UserDocumentRepository userDocumentRepository;

    public AuthController(RegisterUseCase registerUseCase, LoginUseCase loginUseCase, NotificationUseCase notificationUseCase, UserDocumentRepository userDocumentRepository) {
        this.registerUseCase = registerUseCase;
        this.loginUseCase = loginUseCase;
        this.notificationUseCase = notificationUseCase;
        this.userDocumentRepository = userDocumentRepository;
    }

    @Transactional
    @PostMapping(value={"/register"}, consumes={"application/json"})
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterRequest request) {
        return this.doRegister(request, null);
    }

    @Transactional
    @PostMapping(value={"/register"}, consumes={"multipart/form-data"})
    public ResponseEntity<Map<String, Object>> registerWithCert(@Valid @ModelAttribute RegisterRequest request, @RequestParam(value="certificate", required=false) MultipartFile certificate) {
        return this.doRegister(request, certificate);
    }

    private ResponseEntity<Map<String, Object>> doRegister(RegisterRequest request, MultipartFile certificate) {
        CertificateData certificateData = this.validateCertificate(certificate);
        User savedUser = this.registerUseCase.execute(request);
        if (certificateData != null) {
            this.userDocumentRepository.save(UserDocument.builder().userId(savedUser.getId()).docType("CERTIFICATE").fileName(certificateData.fileName()).contentType(certificateData.contentType()).fileSize(Long.valueOf(certificateData.bytes().length)).data(certificateData.bytes()).build());
        }
        this.notificationUseCase.notifyAdmins("REGISTER", "H\u1ed3 s\u01a1 \u0111\u0103ng k\u00fd m\u1edbi", (savedUser.getFullName() != null ? savedUser.getFullName() : savedUser.getWorkEmail()) + " v\u1eeba \u0111\u0103ng k\u00fd, \u0111ang ch\u1edd duy\u1ec7t.", "#/users");
        HashMap<String, Object> data = new HashMap<String, Object>();
        data.put("id", savedUser.getId());
        data.put("email", savedUser.getWorkEmail());
        data.put("personalReferralCode", savedUser.getPersonalReferralCode());
        data.put("status", savedUser.getStatus());
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 201);
        response.put("message", MessageUtils.getMessage("SUCCESS_REGISTER", "\u0110\u0103ng k\u00fd th\u00e0nh c\u00f4ng. H\u1ed3 s\u01a1 \u0111ang ch\u1edd qu\u1ea3n tr\u1ecb vi\u00ean duy\u1ec7t."));
        response.put("data", data);
        return ResponseEntity.status((HttpStatusCode)HttpStatus.CREATED).body(response);
    }

    private CertificateData validateCertificate(MultipartFile certificate) {
        if (certificate == null || certificate.isEmpty()) {
            return null;
        }
        if (certificate.getSize() <= 0L || certificate.getSize() > 0xA00000L) {
            throw new IllegalArgumentException("T\u1ec7p b\u1eb1ng c\u1ea5p ph\u1ea3i c\u00f3 dung l\u01b0\u1ee3ng t\u1eeb 1 byte \u0111\u1ebfn 10 MB.");
        }
        String originalName = certificate.getOriginalFilename();
        String safeName = this.sanitizeFileName(originalName);
        String extension = this.extension(safeName);
        if (!CERTIFICATE_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("B\u1eb1ng c\u1ea5p ch\u1ec9 h\u1ed7 tr\u1ee3 PDF, PNG ho\u1eb7c JPEG.");
        }
        try {
            byte[] bytes = certificate.getBytes();
            String detectedType = this.detectCertificateType(bytes);
            if (detectedType == null || !this.extensionMatchesType(extension, detectedType)) {
                throw new IllegalArgumentException("N\u1ed9i dung t\u1ec7p b\u1eb1ng c\u1ea5p kh\u00f4ng kh\u1edbp v\u1edbi ph\u1ea7n m\u1edf r\u1ed9ng.");
            }
            return new CertificateData(safeName, detectedType, bytes);
        }
        catch (IOException e) {
            throw new IllegalStateException("Kh\u00f4ng th\u1ec3 \u0111\u1ecdc t\u1ec7p b\u1eb1ng c\u1ea5p.", e);
        }
    }

    private String detectCertificateType(byte[] bytes) {
        if (bytes.length >= 5 && bytes[0] == 37 && bytes[1] == 80 && bytes[2] == 68 && bytes[3] == 70 && bytes[4] == 45) {
            return "application/pdf";
        }
        if (bytes.length >= 8 && (bytes[0] & 0xFF) == 137 && bytes[1] == 80 && bytes[2] == 78 && bytes[3] == 71 && (bytes[4] & 0xFF) == 13 && (bytes[5] & 0xFF) == 10 && (bytes[6] & 0xFF) == 26 && (bytes[7] & 0xFF) == 10) {
            return "image/png";
        }
        if (bytes.length >= 3 && (bytes[0] & 0xFF) == 255 && (bytes[1] & 0xFF) == 216 && (bytes[2] & 0xFF) == 255) {
            return "image/jpeg";
        }
        return null;
    }

    private boolean extensionMatchesType(String extension, String contentType) {
        return "pdf".equals(extension) && "application/pdf".equals(contentType) || "png".equals(extension) && "image/png".equals(contentType) || ("jpg".equals(extension) || "jpeg".equals(extension)) && "image/jpeg".equals(contentType);
    }

    private String sanitizeFileName(String value) {
        String name = value == null || value.isBlank() ? "certificate" : value.trim();
        name = name.replaceAll("[\\r\\n\\\\/:*?\"<>|]", "_");
        return name.length() <= 180 ? name : name.substring(name.length() - 180);
    }

    private String extension(String fileName) {
        String lower = fileName.toLowerCase(Locale.ROOT);
        int dot = lower.lastIndexOf(46);
        return dot < 0 || dot == lower.length() - 1 ? "" : lower.substring(dot + 1);
    }

    @PostMapping(value={"/login"})
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse authResponse = this.loginUseCase.execute(request);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS_LOGIN", "\u0110\u0103ng nh\u1eadp th\u00e0nh c\u00f4ng"));
        response.put("data", authResponse);
        return ResponseEntity.ok(response);
    }

    private record CertificateData(String fileName, String contentType, byte[] bytes) {
    }
}

