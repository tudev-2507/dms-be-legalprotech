/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.domain.Sort
 *  org.springframework.data.domain.Sort$Direction
 *  org.springframework.http.ContentDisposition
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PatchMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.NetworkNodeDto;
import com.example.be.application.dto.ReferralDataResponse;
import com.example.be.application.dto.user.AssignPermissionsRequest;
import com.example.be.application.dto.user.CreateUserRequest;
import com.example.be.application.dto.user.PermissionResponse;
import com.example.be.application.dto.user.RoleResponse;
import com.example.be.application.dto.user.UpdateMyProfileRequest;
import com.example.be.application.dto.user.UpdateUserRequest;
import com.example.be.application.dto.user.UserResponse;
import com.example.be.application.dto.user.UserStatusUpdateRequest;
import com.example.be.application.usecase.GetReferralsUseCase;
import com.example.be.application.usecase.GetStaffUsersUseCase;
import com.example.be.application.usecase.user.UserUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.User;
import com.example.be.domain.entity.UserDocument;
import com.example.be.domain.repository.UserDocumentRepository;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/users"})
public class UserController {
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "fullName", "workEmail", "status", "createdAt", "updatedAt");
    private final GetReferralsUseCase getReferralsUseCase;
    private final GetStaffUsersUseCase getStaffUsersUseCase;
    private final UserUseCase userUseCase;
    private final UserDocumentRepository userDocumentRepository;

    public UserController(GetReferralsUseCase getReferralsUseCase, GetStaffUsersUseCase getStaffUsersUseCase, UserUseCase userUseCase, UserDocumentRepository userDocumentRepository) {
        this.getReferralsUseCase = getReferralsUseCase;
        this.getStaffUsersUseCase = getStaffUsersUseCase;
        this.userUseCase = userUseCase;
        this.userDocumentRepository = userDocumentRepository;
    }

    @GetMapping(value={"/me/referrals"})
    public ResponseEntity<Map<String, Object>> getMyReferrals(Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        ReferralDataResponse referralData = this.getReferralsUseCase.execute(currentUser);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", referralData);
        return ResponseEntity.ok(response);
    }

    @GetMapping(value={"/me/network"})
    public ResponseEntity<Map<String, Object>> getMyNetwork(Authentication authentication) {
        User currentUser = (User)authentication.getPrincipal();
        NetworkNodeDto data = this.getReferralsUseCase.getNetwork(currentUser);
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @PutMapping(value={"/me"})
    public ResponseEntity<UserResponse> updateMyProfile(@Valid @RequestBody UpdateMyProfileRequest request) {
        return ResponseEntity.ok((Object)this.userUseCase.updateMyProfile(request));
    }

    @GetMapping(value={"/staff"})
    public ResponseEntity<Map<String, Object>> getStaff() {
        HashMap<String, Object> response = new HashMap<String, Object>();
        response.put("status", 200);
        response.put("message", MessageUtils.getMessage("SUCCESS", "Th\u00e0nh c\u00f4ng"));
        response.put("data", this.getStaffUsersUseCase.execute());
        return ResponseEntity.ok(response);
    }

    @GetMapping(value={"/me"})
    public ResponseEntity<UserResponse> getMyProfile() {
        return ResponseEntity.ok((Object)this.userUseCase.getMyProfile());
    }

    @GetMapping
    public ResponseEntity<Page<UserResponse>> getUsers(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size, @RequestParam(defaultValue="createdAt,desc") String[] sort) {
        String sortField;
        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException("Ph\u00e2n trang kh\u00f4ng h\u1ee3p l\u1ec7; size ph\u1ea3i t\u1eeb 1 \u0111\u1ebfn 100.");
        }
        String string = sortField = sort != null && sort.length > 0 ? sort[0] : "createdAt";
        if (!ALLOWED_SORT_FIELDS.contains(sortField)) {
            throw new IllegalArgumentException("Tr\u01b0\u1eddng s\u1eafp x\u1ebfp kh\u00f4ng h\u1ee3p l\u1ec7.");
        }
        Sort.Direction sortDirection = sort != null && sort.length > 1 && sort[1].equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of((int)page, (int)size, (Sort)Sort.by((Sort.Direction)sortDirection, (String[])new String[]{sortField}));
        return ResponseEntity.ok(this.userUseCase.getUsers((Pageable)pageRequest));
    }

    @GetMapping(value={"/{id:\\d+}"})
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return ResponseEntity.ok((Object)this.userUseCase.getUser(id));
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        return ResponseEntity.ok((Object)this.userUseCase.createUser(request));
    }

    @PutMapping(value={"/{id:\\d+}"})
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok((Object)this.userUseCase.updateUser(id, request));
    }

    @PatchMapping(value={"/{id:\\d+}/status"})
    public ResponseEntity<UserResponse> updateStatus(@PathVariable Long id, @Valid @RequestBody UserStatusUpdateRequest request) {
        return ResponseEntity.ok((Object)this.userUseCase.updateStatus(id, request));
    }

    @DeleteMapping(value={"/{id:\\d+}"})
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        this.userUseCase.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping(value={"/{id:\\d+}/documents"})
    public ResponseEntity<List<Map<String, Object>>> getUserDocuments(@PathVariable Long id) {
        this.userUseCase.requireCanViewDocuments(id);
        ArrayList list = new ArrayList();
        for (UserDocument d : this.userDocumentRepository.findMetaByUserId(id)) {
            HashMap<String, Object> m = new HashMap<String, Object>();
            m.put("id", d.getId());
            m.put("docType", d.getDocType());
            m.put("fileName", d.getFileName());
            m.put("contentType", d.getContentType());
            m.put("fileSize", d.getFileSize());
            m.put("createdAt", d.getCreatedAt());
            list.add(m);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping(value={"/{id:\\d+}/documents/{docId:\\d+}/download"})
    public ResponseEntity<byte[]> downloadUserDocument(@PathVariable Long id, @PathVariable Long docId) {
        this.userUseCase.requireCanViewDocuments(id);
        return this.userDocumentRepository.findById(docId).filter(d -> d.getUserId() != null && d.getUserId().equals(id)).map(d -> {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.set("X-Content-Type-Options", "nosniff");
            Object fn = d.getFileName() != null ? d.getFileName() : "document-" + d.getId();
            headers.setContentDisposition(ContentDisposition.attachment().filename((String)fn, StandardCharsets.UTF_8).build());
            return new ResponseEntity((Object)d.getData(), headers, (HttpStatusCode)HttpStatus.OK);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(value={"/roles"})
    public ResponseEntity<List<RoleResponse>> getRoles() {
        return ResponseEntity.ok(this.userUseCase.getRoles());
    }

    @GetMapping(value={"/permissions"})
    public ResponseEntity<List<PermissionResponse>> getPermissions() {
        return ResponseEntity.ok(this.userUseCase.getPermissions());
    }

    @GetMapping(value={"/me/permissions"})
    public ResponseEntity<List<PermissionResponse>> getMyPermissions() {
        return ResponseEntity.ok(this.userUseCase.getMyPermissions());
    }

    @GetMapping(value={"/{id:\\d+}/permissions"})
    public ResponseEntity<List<PermissionResponse>> getUserPermissions(@PathVariable Long id) {
        return ResponseEntity.ok(this.userUseCase.getUserPermissions(id));
    }

    @PutMapping(value={"/{id:\\d+}/permissions"})
    public ResponseEntity<Void> assignPermissions(@PathVariable Long id, @Valid @RequestBody AssignPermissionsRequest request) {
        this.userUseCase.assignPermissions(id, request);
        return ResponseEntity.ok().build();
    }
}

