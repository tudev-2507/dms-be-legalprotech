/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestHeader
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 *  org.springframework.web.server.ResponseStatusException
 */
package com.example.be.presentation.controller;

import com.example.be.application.service.PermissionChecker;
import com.example.be.domain.entity.Role;
import com.example.be.domain.entity.User;
import com.example.be.infrastructure.sign.SignEngineClient;
import com.example.be.infrastructure.sign.SignIdentity;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping(value={"/api/v1/sign"})
public class SignGatewayController {
    private final SignEngineClient engine;
    private final PermissionChecker permissionChecker;

    public SignGatewayController(SignEngineClient engine, PermissionChecker permissionChecker) {
        this.engine = engine;
        this.permissionChecker = permissionChecker;
    }

    @GetMapping(value={"/scan", "/scan/"})
    public ResponseEntity<byte[]> listScans(Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.GET, "/api/scan/", null, this.identity(authentication, lang, "sign.scan.view"));
    }

    @PostMapping(value={"/scan/upload"})
    public ResponseEntity<byte[]> uploadScan(@RequestParam(value="file") MultipartFile file, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.upload("/api/scan/upload", "file", List.of(file), null, this.identity(authentication, lang, "sign.scan.upload"));
    }

    @PostMapping(value={"/scan/batch"})
    public ResponseEntity<byte[]> uploadBatch(@RequestParam(value="files") List<MultipartFile> files, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.upload("/api/scan/batch", "files", files, null, this.identity(authentication, lang, "sign.scan.upload"));
    }

    @GetMapping(value={"/scan/batch/{batchId}"})
    public ResponseEntity<byte[]> getBatch(@PathVariable String batchId, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.GET, "/api/scan/batch/" + batchId, null, this.identity(authentication, lang, "sign.scan.view"));
    }

    @GetMapping(value={"/scan/{scanId}"})
    public ResponseEntity<byte[]> getScan(@PathVariable String scanId, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.GET, "/api/scan/" + scanId, null, this.identity(authentication, lang, "sign.scan.view"));
    }

    @DeleteMapping(value={"/scan/{scanId}"})
    public ResponseEntity<byte[]> deleteScan(@PathVariable String scanId, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.DELETE, "/api/scan/" + scanId, null, this.identity(authentication, lang, "sign.admin.manage"));
    }

    @PutMapping(value={"/scan/{scanId}/html"})
    public ResponseEntity<byte[]> updateHtml(@PathVariable String scanId, @RequestBody Map<String, Object> body, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.PUT, "/api/scan/" + scanId + "/html", body, this.identity(authentication, lang, "sign.scan.update"));
    }

    @PutMapping(value={"/scan/{scanId}/json"})
    public ResponseEntity<byte[]> updateJson(@PathVariable String scanId, @RequestBody Map<String, Object> body, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.PUT, "/api/scan/" + scanId + "/json", body, this.identity(authentication, lang, "sign.scan.update"));
    }

    @PostMapping(value={"/scan/{scanId}/signature"})
    public ResponseEntity<byte[]> applySignature(@PathVariable String scanId, @RequestBody Map<String, Object> body, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.POST, "/api/scan/" + scanId + "/signature", body, this.signerIdentity(authentication, lang, this.workflowRole(body)));
    }

    @DeleteMapping(value={"/scan/{scanId}/signature"})
    public ResponseEntity<byte[]> removeSignature(@PathVariable String scanId, @RequestBody(required=false) Map<String, Object> body, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.DELETE, "/api/scan/" + scanId + "/signature", null, this.signerIdentity(authentication, lang, this.workflowRole(body)));
    }

    @PostMapping(value={"/scan/{scanId}/approve"})
    public ResponseEntity<byte[]> approve(@PathVariable String scanId, @RequestBody(required=false) Map<String, Object> body, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.POST, "/api/scan/" + scanId + "/approve", this.withWorkflowRole(body, "CEO"), this.identity(authentication, lang, "sign.scan.approve", "CEO"));
    }

    @PostMapping(value={"/scan/{scanId}/reject"})
    public ResponseEntity<byte[]> reject(@PathVariable String scanId, @RequestBody(required=false) Map<String, Object> body, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.POST, "/api/scan/" + scanId + "/reject", this.withWorkflowRole(body, "CEO"), this.identity(authentication, lang, "sign.scan.reject", "CEO"));
    }

    @GetMapping(value={"/scan/{scanId}/export-pdf"})
    public ResponseEntity<byte[]> exportPdf(@PathVariable String scanId, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.GET, "/api/scan/" + scanId + "/export-pdf", null, this.identity(authentication, lang, "sign.pdf.export"));
    }

    @PostMapping(value={"/scan/{scanId}/export-pdf"})
    public ResponseEntity<byte[]> exportPdfPost(@PathVariable String scanId, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.POST, "/api/scan/" + scanId + "/export-pdf", null, this.identity(authentication, lang, "sign.pdf.export"));
    }

    @GetMapping(value={"/assets"})
    public ResponseEntity<byte[]> asset(@RequestParam(value="path") String path, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        String assetPath = this.normalizeAssetPath(path);
        return this.engine.relay(HttpMethod.GET, "/" + assetPath, null, this.identity(authentication, lang, "sign.scan.view"));
    }

    @GetMapping(value={"/signatures/me"})
    public ResponseEntity<byte[]> mySignatures(Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.GET, "/api/signatures/me", null, this.identity(authentication, lang, "sign.signature.manage"));
    }

    @PostMapping(value={"/signatures/upload"})
    public ResponseEntity<byte[]> uploadSignature(@RequestParam(value="file") MultipartFile file, @RequestParam(value="signer_name", required=false) String signerName, @RequestParam(value="remove_background", defaultValue="true") String removeBackground, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        Map<String, String> form = Map.of("signer_name", signerName == null ? "" : signerName, "remove_background", removeBackground);
        return this.engine.upload("/api/signatures/upload", "file", List.of(file), form, this.identity(authentication, lang, "sign.signature.manage"));
    }

    @DeleteMapping(value={"/signatures/{signatureId}"})
    public ResponseEntity<byte[]> deleteSignature(@PathVariable String signatureId, Authentication authentication, @RequestHeader(value="Accept-Language", required=false) String lang) {
        return this.engine.relay(HttpMethod.DELETE, "/api/signatures/" + signatureId, null, this.identity(authentication, lang, "sign.signature.manage"));
    }

    private SignIdentity identity(Authentication authentication, String acceptLanguage) {
        return this.identity(authentication, acceptLanguage, "sign.scan.view", null);
    }

    private SignIdentity identity(Authentication authentication, String acceptLanguage, String permissionCode) {
        return this.identity(authentication, acceptLanguage, permissionCode, null);
    }

    private SignIdentity signerIdentity(Authentication authentication, String acceptLanguage, String requestedWorkflowRole) {
        Object object;
        if (authentication == null || !((object = authentication.getPrincipal()) instanceof User)) {
            throw new ResponseStatusException((HttpStatusCode)HttpStatus.FORBIDDEN, "Forbidden");
        }
        User user = (User)object;
        if (this.isSignAdmin(user)) {
            throw new ResponseStatusException((HttpStatusCode)HttpStatus.FORBIDDEN, "Signing administrators approve or reject; they do not sign workflow slots");
        }
        return this.identity(authentication, acceptLanguage, "sign.scan.view", requestedWorkflowRole);
    }

    private SignIdentity identity(Authentication authentication, String acceptLanguage, String permissionCode, String requestedWorkflowRole) {
        Object object;
        if (authentication == null || !((object = authentication.getPrincipal()) instanceof User)) {
            throw new ResponseStatusException((HttpStatusCode)HttpStatus.FORBIDDEN, "Forbidden");
        }
        User user = (User)object;
        this.requireSignPermission(user, permissionCode);
        Role role = user.getRole();
        String roleCode = role == null ? "" : role.getCode();
        String roleName = role == null ? "" : role.getName();
        String normalized = this.normalize(!roleCode.isBlank() ? roleCode : roleName);
        String workflowRole = this.resolveWorkflowRole(user, requestedWorkflowRole);
        return new SignIdentity(user.getId(), user.getFullName(), normalized, workflowRole, acceptLanguage);
    }

    private String resolveWorkflowRole(User user, String requestedWorkflowRole) {
        String requested = this.normalizeWorkflowRole(requestedWorkflowRole);
        if (this.isSignAdmin(user)) {
            return requested == null ? "CEO" : requested;
        }
        if (requested != null) {
            String permission = this.workflowPermission(requested);
            if (permission != null && this.permissionChecker.hasPermission(user, permission)) {
                return requested;
            }
            throw new ResponseStatusException((HttpStatusCode)HttpStatus.FORBIDDEN, "Missing signing workflow permission: " + permission);
        }
        for (String role : List.of("CEO", "TREASURY", "ACCOUNTING", "SUB_TREASURY", "EMPLOYEE")) {
            if (!this.permissionChecker.hasPermission(user, this.workflowPermission(role))) continue;
            return role;
        }
        return "EMPLOYEE";
    }

    private String workflowPermission(String role) {
        return switch (role) {
            case "EMPLOYEE" -> "sign.workflow.employee";
            case "CEO" -> "sign.workflow.ceo";
            case "TREASURY" -> "sign.workflow.treasury";
            case "ACCOUNTING" -> "sign.workflow.accounting";
            case "SUB_TREASURY" -> "sign.workflow.sub_treasury";
            default -> null;
        };
    }

    private boolean isSignAdmin(User user) {
        Role role = user.getRole();
        return this.isAllowed(role == null ? "" : role.getCode()) || this.isAllowed(role == null ? "" : role.getName()) || this.permissionChecker.hasPermission(user, "sign.admin.manage");
    }

    private void requireSignPermission(User user, String permissionCode) {
        if (this.isAllowed(user.getRole() == null ? "" : user.getRole().getCode()) || this.isAllowed(user.getRole() == null ? "" : user.getRole().getName()) || this.permissionChecker.hasPermission(user, "sign.admin.manage") || this.permissionChecker.hasPermission(user, permissionCode)) {
            return;
        }
        throw new ResponseStatusException((HttpStatusCode)HttpStatus.FORBIDDEN, "Missing signing permission: " + permissionCode);
    }

    private String workflowRole(Map<String, Object> body) {
        if (body == null) {
            return null;
        }
        Object value = body.get("workflow_role");
        if (value == null) {
            value = body.get("workflowRole");
        }
        return value == null ? null : String.valueOf(value);
    }

    private Map<String, Object> withWorkflowRole(Map<String, Object> body, String role) {
        HashMap<String, Object> result = body == null ? new HashMap<String, Object>() : new HashMap<String, Object>(body);
        result.put("workflow_role", role);
        result.remove("workflowRole");
        return result;
    }

    private String normalizeWorkflowRole(String value) {
        String role;
        if (value == null || value.isBlank()) {
            return null;
        }
        return switch (role = this.normalize(value)) {
            case "EMPLOYEE", "MAKER" -> "EMPLOYEE";
            case "ACCOUNTING", "TREASURY", "CEO", "SUB_TREASURY" -> role;
            default -> null;
        };
    }

    private boolean isAllowed(String value) {
        String role = this.normalize(value);
        return "SUPER_ADMIN".equals(role) || "ADMIN".equals(role) || "QUAN_TRI_CAP_CAO".equals(role) || "QUAN_TRI_VIEN".equals(role);
    }

    private String normalizeAssetPath(String value) {
        String path = value == null ? "" : value.trim().replace('\\', '/');
        int uploadsIndex = path.indexOf("/uploads/");
        if (uploadsIndex >= 0) {
            path = path.substring(uploadsIndex + 1);
        }
        while (path.startsWith("/")) {
            path = path.substring(1);
        }
        if (!path.startsWith("uploads/") || path.contains("..")) {
            throw new ResponseStatusException((HttpStatusCode)HttpStatus.FORBIDDEN, "Invalid signing asset path");
        }
        return path;
    }

    private String normalize(String value) {
        String noAccent = Normalizer.normalize(value == null ? "" : value, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        return noAccent.trim().toUpperCase().replaceAll("[\\s-]+", "_");
    }
}

