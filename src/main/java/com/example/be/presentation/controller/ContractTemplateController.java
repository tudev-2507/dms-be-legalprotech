/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PatchMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.AnalyzeTemplateResponse;
import com.example.be.application.dto.ContractTemplateResponse;
import com.example.be.application.usecase.ContractTemplateUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.FieldType;
import com.example.be.domain.entity.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/api/v1/contract-templates"})
public class ContractTemplateController {
    private final ContractTemplateUseCase contractTemplateUseCase;

    public ContractTemplateController(ContractTemplateUseCase contractTemplateUseCase) {
        this.contractTemplateUseCase = contractTemplateUseCase;
    }

    @GetMapping(value={"/field-types"})
    public ResponseEntity<Map<String, Object>> getFieldTypes() {
        ArrayList fieldTypes = new ArrayList();
        for (FieldType type : FieldType.values()) {
            HashMap<String, String> map = new HashMap<String, String>();
            map.put("code", type.name());
            map.put("description", type.getDescription());
            fieldTypes.add(map);
        }
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", fieldTypes);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value={"/analyze"})
    public ResponseEntity<Map<String, Object>> analyzeTemplate(@RequestParam(value="file") MultipartFile file, Authentication authentication) throws Exception {
        User user = (User)authentication.getPrincipal();
        AnalyzeTemplateResponse data = this.contractTemplateUseCase.analyze(user, file);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> saveTemplate(@RequestParam(value="file") MultipartFile file, @RequestParam(value="metadata") String metadataJson, Authentication authentication) throws Exception {
        User user = (User)authentication.getPrincipal();
        ContractTemplateResponse data = this.contractTemplateUseCase.save(user, file, metadataJson);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 201);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.status((HttpStatusCode)HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> listTemplates(@RequestParam(value="status", required=false, defaultValue="ACTIVE") String status, Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        List<ContractTemplateResponse> data = this.contractTemplateUseCase.listActive(user);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @GetMapping(value={"/{id}"})
    public ResponseEntity<Map<String, Object>> getTemplate(@PathVariable Long id, Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        ContractTemplateResponse data = this.contractTemplateUseCase.getById(user, id);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @PutMapping(value={"/{id}"})
    public ResponseEntity<Map<String, Object>> updateTemplate(@PathVariable Long id, @RequestParam(value="file", required=false) MultipartFile file, @RequestParam(value="metadata", required=false) String metadataJson, Authentication authentication) throws Exception {
        User user = (User)authentication.getPrincipal();
        ContractTemplateResponse data = this.contractTemplateUseCase.update(user, id, file, metadataJson);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @PatchMapping(value={"/{id}/archive"})
    public ResponseEntity<Map<String, Object>> archiveTemplate(@PathVariable Long id, Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        ContractTemplateResponse data = this.contractTemplateUseCase.archive(user, id);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.ok(response);
    }
}

