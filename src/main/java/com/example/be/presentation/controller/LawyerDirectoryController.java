/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.PageRequest
 *  org.springframework.data.domain.Pageable
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.user.LawyerDetailResponse;
import com.example.be.application.dto.user.LawyerDirectoryItemResponse;
import com.example.be.application.usecase.user.LawyerDirectoryUseCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/api/v1/directory/lawyers"})
public class LawyerDirectoryController {
    private final LawyerDirectoryUseCase lawyerDirectoryUseCase;

    public LawyerDirectoryController(LawyerDirectoryUseCase lawyerDirectoryUseCase) {
        this.lawyerDirectoryUseCase = lawyerDirectoryUseCase;
    }

    @GetMapping
    public ResponseEntity<Page<LawyerDirectoryItemResponse>> getLawyerDirectory(@RequestParam(required=false) String keyword, @RequestParam(required=false) String rankLevel, @RequestParam(required=false) String specialty, @RequestParam(required=false) Integer yearsOfExperience, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        PageRequest pageable = PageRequest.of((int)page, (int)size);
        return ResponseEntity.ok(this.lawyerDirectoryUseCase.getLawyerDirectory(keyword, rankLevel, specialty, yearsOfExperience, (Pageable)pageable));
    }

    @GetMapping(value={"/{id}"})
    public ResponseEntity<LawyerDetailResponse> getLawyerDetails(@PathVariable Long id) {
        return ResponseEntity.ok((Object)this.lawyerDirectoryUseCase.getLawyerDetails(id));
    }
}

