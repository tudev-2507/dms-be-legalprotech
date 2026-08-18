/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.contract.ContractListItemResponse;
import com.example.be.application.dto.contract.ContractResponse;
import com.example.be.application.dto.contract.CreateContractRequest;
import com.example.be.application.usecase.ContractUseCase;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/contracts"})
public class ContractController {
    private final ContractUseCase contractUseCase;

    public ContractController(ContractUseCase contractUseCase) {
        this.contractUseCase = contractUseCase;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateContractRequest request, Authentication authentication) throws Exception {
        Long userId = this.extractUserId(authentication);
        String creatorName = this.extractUserName(authentication);
        ContractResponse response = this.contractUseCase.create(request, userId, creatorName);
        return ResponseEntity.status((int)201).body(new Envelope<ContractResponse>(201, "Th\u00e0nh c\u00f4ng", response));
    }

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(required=false) Long legalCaseId, @RequestParam(required=false) Long templateId, Authentication authentication) {
        Long userId = this.extractUserId(authentication);
        List<ContractListItemResponse> list = this.contractUseCase.list(legalCaseId, templateId, userId);
        return ResponseEntity.ok(new Envelope<List<ContractListItemResponse>>(200, "Th\u00e0nh c\u00f4ng", list));
    }

    @GetMapping(value={"/{id}"})
    public ResponseEntity<?> getById(@PathVariable Long id, Authentication authentication) throws Exception {
        Long userId = this.extractUserId(authentication);
        ContractResponse response = this.contractUseCase.getById(id, userId);
        return ResponseEntity.ok(new Envelope<ContractResponse>(200, "Th\u00e0nh c\u00f4ng", response));
    }

    @GetMapping(value={"/{id}/download/docx"})
    public ResponseEntity<byte[]> downloadDocx(@PathVariable Long id, Authentication authentication) throws Exception {
        Long userId = this.extractUserId(authentication);
        byte[] docxBytes = this.contractUseCase.loadDocxBytes(id, userId);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType((String)"application/vnd.openxmlformats-officedocument.wordprocessingml.document"));
        headers.set("Content-Disposition", "attachment; filename=\"contract_" + id + ".docx\"");
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().headers(headers)).body((Object)docxBytes);
    }

    @GetMapping(value={"/{id}/download/pdf"})
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long id, Authentication authentication) throws Exception {
        Long userId = this.extractUserId(authentication);
        byte[] pdfBytes = this.contractUseCase.loadPdfBytes(id, userId);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.set("Content-Disposition", "attachment; filename=\"contract_" + id + ".pdf\"");
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().headers(headers)).body((Object)pdfBytes);
    }

    private Long extractUserId(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof User) {
            return ((User)authentication.getPrincipal()).getId();
        }
        throw new ForbiddenException("Y\u00eau c\u1ea7u \u0111\u0103ng nh\u1eadp.");
    }

    private String extractUserName(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof User) {
            return ((User)authentication.getPrincipal()).getFullName();
        }
        throw new ForbiddenException("Y\u00eau c\u1ea7u \u0111\u0103ng nh\u1eadp.");
    }

    static class Envelope<T> {
        public int status;
        public String message;
        public T data;

        public Envelope(int status, String message, T data) {
            this.status = status;
            this.message = message;
            this.data = data;
        }
    }
}

