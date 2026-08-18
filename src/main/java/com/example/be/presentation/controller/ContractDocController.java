/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.ContentDisposition
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.ContractDocDetailResponse;
import com.example.be.application.dto.ContractDocResponse;
import com.example.be.application.usecase.ContractDocUseCase;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import java.io.IOException;
import java.util.List;
import org.springframework.http.ContentDisposition;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/api/v1/contract-docs"})
public class ContractDocController {
    private final ContractDocUseCase useCase;

    public ContractDocController(ContractDocUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping(consumes={"multipart/form-data"})
    public ResponseEntity<ContractDocResponse> upload(@RequestParam(value="file") MultipartFile file, @RequestParam(value="ocr", defaultValue="false") boolean ocr, @RequestParam(value="legalCaseId") Long legalCaseId, @RequestParam(value="folderName") String folderName, Authentication authentication) throws IOException {
        User u;
        Object object;
        User currentUser = authentication != null && (object = authentication.getPrincipal()) instanceof User ? (u = (User)object) : null;
        Long ownerId = currentUser != null ? currentUser.getId() : null;
        return ResponseEntity.ok((Object)this.useCase.upload(file, ocr, ownerId, currentUser, legalCaseId, folderName));
    }

    @GetMapping
    public ResponseEntity<List<ContractDocResponse>> list(Authentication authentication) {
        return ResponseEntity.ok(this.useCase.list(this.currentUser(authentication)));
    }

    @GetMapping(value={"/{id:\\d+}"})
    public ResponseEntity<ContractDocDetailResponse> get(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.get(id, this.currentUser(authentication)));
    }

    @GetMapping(value={"/{id:\\d+}/export.xlsx"})
    public ResponseEntity<byte[]> exportExcel(@PathVariable Long id, Authentication authentication) {
        User currentUser = this.currentUser(authentication);
        ContractDocDetailResponse doc = this.useCase.get(id, currentUser);
        String base = doc.getFileName() == null || doc.getFileName().isBlank() ? "contract-doc-" + id : doc.getFileName();
        String filename = base.replaceAll("\\.[^.]+$", "").replaceAll("[\\\\/:*?\"<>|]+", "_") + ".xlsx";
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().header("Content-Disposition", new String[]{ContentDisposition.attachment().filename(filename).build().toString()})).contentType(MediaType.parseMediaType((String)"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")).body((Object)this.useCase.exportExcel(id, currentUser));
    }

    @GetMapping(value={"/{id:\\d+}/suggest"})
    public ResponseEntity<Object> suggest(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.suggest(id, this.currentUser(authentication)));
    }

    @GetMapping(value={"/{id:\\d+}/dictionary"})
    public ResponseEntity<Object> getDictionary(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.getDictionary(id, this.currentUser(authentication)));
    }

    @PutMapping(value={"/{id:\\d+}/dictionary"})
    public ResponseEntity<Void> putDictionary(@PathVariable Long id, @RequestBody Object rule, Authentication authentication) {
        this.useCase.putDictionary(id, rule, this.currentUser(authentication));
        return ResponseEntity.ok().build();
    }

    @PostMapping(value={"/{id:\\d+}/remask"})
    public ResponseEntity<ContractDocDetailResponse> remask(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.remask(id, this.currentUser(authentication)));
    }

    @PostMapping(value={"/{id:\\d+}/analyze"})
    public ResponseEntity<Object> analyze(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.analyze(id, this.currentUser(authentication)));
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

