/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.ContentDisposition
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.CaseFileResponse;
import com.example.be.application.usecase.CaseFileUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.CaseFile;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.ContentDisposition;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/api/v1/cases/{id}/files"})
public class CaseFileController {
    private final CaseFileUseCase caseFileUseCase;

    public CaseFileController(CaseFileUseCase caseFileUseCase) {
        this.caseFileUseCase = caseFileUseCase;
    }

    @PostMapping(consumes={"multipart/form-data"})
    public ResponseEntity<Map<String, Object>> upload(@PathVariable Long id, @RequestParam(value="file") MultipartFile file, Authentication authentication) {
        User currentUser = this.currentUser(authentication);
        try {
            CaseFileResponse data = this.caseFileUseCase.upload(id, file, currentUser);
            return ResponseEntity.ok(this.ok("T\u1ea3i t\u1ec7p l\u00ean th\u00e0nh c\u00f4ng", data));
        }
        catch (ForbiddenException e) {
            throw e;
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(this.err(e));
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> list(@PathVariable Long id, Authentication authentication) {
        try {
            List<CaseFileResponse> data = this.caseFileUseCase.list(id, this.currentUser(authentication));
            return ResponseEntity.ok(this.ok("Th\u00e0nh c\u00f4ng", data));
        }
        catch (ForbiddenException e) {
            throw e;
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(this.err(e));
        }
    }

    @GetMapping(value={"/{fileId}/download"})
    public ResponseEntity<byte[]> download(@PathVariable Long id, @PathVariable Long fileId, Authentication authentication) {
        CaseFile f = this.caseFileUseCase.download(id, fileId, this.currentUser(authentication));
        MediaType type = MediaType.APPLICATION_OCTET_STREAM;
        try {
            if (f.getContentType() != null) {
                type = MediaType.parseMediaType((String)f.getContentType());
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        ContentDisposition cd = ContentDisposition.attachment().filename(f.getFileName() != null ? f.getFileName() : "tep", StandardCharsets.UTF_8).build();
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().header("Content-Disposition", new String[]{cd.toString()})).contentType(type).body((Object)f.getData());
    }

    @DeleteMapping(value={"/{fileId}"})
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id, @PathVariable Long fileId, Authentication authentication) {
        try {
            this.caseFileUseCase.delete(id, fileId, this.currentUser(authentication));
            return ResponseEntity.ok(this.ok("X\u00f3a t\u1ec7p th\u00e0nh c\u00f4ng", null));
        }
        catch (ForbiddenException e) {
            throw e;
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(this.err(e));
        }
    }

    private Map<String, Object> ok(String msg, Object data) {
        HashMap<String, Object> r = new HashMap<String, Object>();
        r.put("status", 200);
        r.put("message", MessageUtils.getMessage("SUCCESS", msg));
        if (data != null) {
            r.put("data", data);
        }
        return r;
    }

    private Map<String, Object> err(Exception e) {
        HashMap<String, Object> r = new HashMap<String, Object>();
        r.put("status", 400);
        r.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
        return r;
    }

    private User currentUser(Authentication authentication) {
        Object object;
        if (authentication != null && (object = authentication.getPrincipal()) instanceof User) {
            User user = (User)object;
            return user;
        }
        throw new ForbiddenException("Y\u00eau c\u1ea7u \u0111\u0103ng nh\u1eadp.");
    }
}

