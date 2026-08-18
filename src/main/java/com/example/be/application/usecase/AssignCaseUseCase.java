/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.transaction.Transactional
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.CaseAssignmentRequest;
import com.example.be.application.dto.CaseAssignmentResponse;
import com.example.be.application.dto.StaffUserDto;
import com.example.be.application.service.CaseAccessPolicy;
import com.example.be.application.usecase.NotificationUseCase;
import com.example.be.domain.entity.CaseAssignment;
import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.CaseAssignmentRepository;
import com.example.be.domain.repository.LegalCaseRepository;
import com.example.be.domain.repository.UserRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class AssignCaseUseCase {
    private final LegalCaseRepository legalCaseRepository;
    private final CaseAssignmentRepository caseAssignmentRepository;
    private final UserRepository userRepository;
    private final NotificationUseCase notificationUseCase;
    private final CaseAccessPolicy caseAccessPolicy;

    public AssignCaseUseCase(LegalCaseRepository legalCaseRepository, CaseAssignmentRepository caseAssignmentRepository, UserRepository userRepository, NotificationUseCase notificationUseCase, CaseAccessPolicy caseAccessPolicy) {
        this.legalCaseRepository = legalCaseRepository;
        this.caseAssignmentRepository = caseAssignmentRepository;
        this.userRepository = userRepository;
        this.notificationUseCase = notificationUseCase;
        this.caseAccessPolicy = caseAccessPolicy;
    }

    @Transactional
    public List<CaseAssignmentResponse> assignUsersToCase(Long caseId, List<CaseAssignmentRequest> requests, User currentUser) {
        LegalCase legalCase = this.legalCaseRepository.findById(caseId).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
        this.caseAccessPolicy.requireManageAccess(legalCase, currentUser);
        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException("Danh s\u00e1ch ph\u00e2n c\u00f4ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng.");
        }
        List<CaseAssignment> assignments = requests.stream().map(req -> {
            User assignee = this.userRepository.findById(req.getAssigneeId()).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u00e2n s\u1ef1 v\u1edbi ID: " + req.getAssigneeId()));
            switch (req.getRoleInCase()) {
                case "LAWYER": {
                    legalCase.setAssignedLawyer(assignee);
                    if (req.getCommissionPercent() == null) break;
                    legalCase.setAssignedLawyerPercent(req.getCommissionPercent());
                    break;
                }
                case "PARTNER": {
                    legalCase.setPartnerName(assignee.getFullName());
                    if (req.getCommissionPercent() == null) break;
                    legalCase.setPartnerPercent(req.getCommissionPercent());
                    break;
                }
                case "INTERN_LAWYER": {
                    legalCase.setInternLawyerName(assignee.getFullName());
                    if (req.getCommissionPercent() == null) break;
                    legalCase.setInternPercent(req.getCommissionPercent());
                    break;
                }
                case "TRAINEE": {
                    legalCase.setTraineeName(assignee.getFullName());
                    if (req.getCommissionPercent() == null) break;
                    legalCase.setTraineePercent(req.getCommissionPercent());
                    break;
                }
                default: {
                    throw new RuntimeException("Vai tr\u00f2 kh\u00f4ng h\u1ee3p l\u1ec7: " + req.getRoleInCase());
                }
            }
            return CaseAssignment.builder().legalCase(legalCase).assignee(assignee).assigner(currentUser).roleInCase(req.getRoleInCase()).note(req.getNote()).commissionPercent(req.getCommissionPercent()).build();
        }).collect(Collectors.toList());
        this.legalCaseRepository.save(legalCase);
        List<CaseAssignment> savedAssignments = this.caseAssignmentRepository.saveAll(assignments);
        Object caseTitle = legalCase.getTitle() != null ? legalCase.getTitle() : "V\u1ee5 vi\u1ec7c #" + caseId;
        for (CaseAssignment a : savedAssignments) {
            if (a.getAssignee() == null || currentUser != null && a.getAssignee().getId().equals(currentUser.getId())) continue;
            this.notificationUseCase.notify(a.getAssignee().getId(), "ASSIGNMENT", "B\u1ea1n \u0111\u01b0\u1ee3c ph\u00e2n c\u00f4ng v\u1ee5 vi\u1ec7c", "B\u1ea1n \u0111\u01b0\u1ee3c ph\u00e2n c\u00f4ng v\u00e0o \"" + (String)caseTitle + "\"" + (String)(a.getNote() != null && !a.getNote().isBlank() ? " \u2014 " + a.getNote() : ""), "#/cases/" + caseId);
        }
        return savedAssignments.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<CaseAssignmentResponse> getAssignments(Long caseId, User currentUser) {
        this.caseAccessPolicy.requireAccess(caseId, currentUser);
        return this.caseAssignmentRepository.findByCaseId(caseId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private CaseAssignmentResponse toResponse(CaseAssignment assignment) {
        return CaseAssignmentResponse.builder().id(assignment.getId()).legalCaseId(assignment.getLegalCase() != null ? assignment.getLegalCase().getId() : null).assignee(this.toStaffDto(assignment.getAssignee())).assigner(this.toStaffDto(assignment.getAssigner())).roleInCase(assignment.getRoleInCase()).note(assignment.getNote()).commissionPercent(assignment.getCommissionPercent()).createdAt(assignment.getCreatedAt()).build();
    }

    @Transactional
    public void removeAssignmentFromCase(Long caseId, Long assigneeId, User currentUser) {
        LegalCase legalCase = this.legalCaseRepository.findById(caseId).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
        this.caseAccessPolicy.requireManageAccess(legalCase, currentUser);
        List<CaseAssignment> assignments = this.caseAssignmentRepository.findByCaseIdAndAssigneeId(caseId, assigneeId);
        if (assignments.isEmpty()) {
            throw new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y ph\u00e2n c\u00f4ng cho nh\u00e2n s\u1ef1 n\u00e0y.");
        }
        for (CaseAssignment assignment : assignments) {
            String roleInCase = assignment.getRoleInCase();
            this.caseAssignmentRepository.delete(assignment);
            switch (roleInCase) {
                case "LAWYER": {
                    if (legalCase.getAssignedLawyer() == null || !legalCase.getAssignedLawyer().getId().equals(assigneeId)) break;
                    legalCase.setAssignedLawyer(null);
                    legalCase.setAssignedLawyerPercent(0.0);
                    break;
                }
                case "PARTNER": {
                    legalCase.setPartnerName(null);
                    legalCase.setPartnerPercent(0.0);
                    break;
                }
                case "INTERN_LAWYER": {
                    legalCase.setInternLawyerName(null);
                    legalCase.setInternPercent(0.0);
                    break;
                }
                case "TRAINEE": {
                    legalCase.setTraineeName(null);
                    legalCase.setTraineePercent(0.0);
                }
            }
        }
        this.legalCaseRepository.save(legalCase);
    }

    private StaffUserDto toStaffDto(User user) {
        if (user == null) {
            return null;
        }
        return StaffUserDto.builder().id(user.getId()).fullName(user.getFullName()).workEmail(user.getWorkEmail()).build();
    }
}

