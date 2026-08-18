/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.CaseResponse;
import com.example.be.application.dto.CreateCaseRequest;
import com.example.be.application.dto.StaffUserDto;
import com.example.be.application.dto.UpdateCaseRequest;
import com.example.be.domain.entity.CaseAssignment;
import com.example.be.domain.entity.CaseCategory;
import com.example.be.domain.entity.CaseStatus;
import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.PaymentStatus;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.CaseAssignmentRepository;
import com.example.be.domain.repository.LegalCaseRepository;
import com.example.be.domain.repository.UserRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class CaseUseCase {
    private final LegalCaseRepository legalCaseRepository;
    private final UserRepository userRepository;
    private final CaseAssignmentRepository caseAssignmentRepository;

    public CaseUseCase(LegalCaseRepository legalCaseRepository, UserRepository userRepository, CaseAssignmentRepository caseAssignmentRepository) {
        this.legalCaseRepository = legalCaseRepository;
        this.userRepository = userRepository;
        this.caseAssignmentRepository = caseAssignmentRepository;
    }

    public CaseResponse createCase(CreateCaseRequest request, User currentUser) {
        String roleName;
        String string = roleName = currentUser.getRole() != null ? currentUser.getRole().getCode() : "";
        if (!(roleName.equals("ADMIN") || roleName.equals("SUPER_ADMIN") || roleName.equals("LAWYER") || roleName.equals("PARTNER"))) {
            throw new RuntimeException("403_FORBIDDEN: B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n t\u1ea1o v\u1ee5 vi\u1ec7c.");
        }
        CaseCategory categoryEnum = CaseCategory.valueOf(request.getCategory());
        String customCategory = categoryEnum == CaseCategory.OTHER ? request.getCustomCategory() : null;
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyy"));
        String generatedTitle = String.format("%s_%s_%s_%s", request.getTitle(), categoryEnum.getDescription(), dateStr, currentUser.getFullName());
        LegalCase newCase = LegalCase.builder().generatedTitle(generatedTitle).title(request.getTitle()).category(categoryEnum).customCategory(customCategory).description(request.getDescription()).referrerName(request.getReferrerName()).customerName(request.getCustomerName()).assignedLawyer(currentUser).createdBy(currentUser).partnerName(request.getPartnerName()).internLawyerName(request.getInternLawyerName()).traineeName(request.getTraineeName()).caseValue(request.getCaseValue() != null ? request.getCaseValue() : BigDecimal.ZERO).referrerPercent(request.getReferrerPercent() != null ? request.getReferrerPercent() : 0.0).assignedLawyerPercent(request.getAssignedLawyerPercent() != null ? request.getAssignedLawyerPercent() : 0.0).partnerPercent(request.getPartnerPercent() != null ? request.getPartnerPercent() : 0.0).internPercent(request.getInternPercent() != null ? request.getInternPercent() : 0.0).traineePercent(request.getTraineePercent() != null ? request.getTraineePercent() : 0.0).build();
        this.validateCommissionTotal(newCase);
        LegalCase savedCase = this.legalCaseRepository.save(newCase);
        return this.toCaseResponse(savedCase);
    }

    public List<CaseResponse> getCases(User currentUser) {
        String roleName = currentUser.getRole() != null ? currentUser.getRole().getCode() : "";
        List<LegalCase> cases = roleName.equals("ADMIN") || roleName.equals("SUPER_ADMIN") || roleName.equals("MANAGER_LAWYER") ? this.legalCaseRepository.findAll() : this.legalCaseRepository.findByRelatedUserId(currentUser.getId());
        return cases.stream().map(this::toCaseResponse).collect(Collectors.toList());
    }

    public CaseResponse getCaseDetails(Long id, User currentUser) {
        LegalCase legalCase = this.legalCaseRepository.findById(id).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
        if (!this.hasAccess(legalCase, currentUser)) {
            throw new RuntimeException("403_FORBIDDEN: B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n xem v\u1ee5 vi\u1ec7c n\u00e0y. V\u1ee5 vi\u1ec7c ch\u1ec9 \u0111\u01b0\u1ee3c xem b\u1edfi Admin ho\u1eb7c nh\u1eefng ng\u01b0\u1eddi \u0111\u01b0\u1ee3c ph\u00e2n c\u00f4ng.");
        }
        return this.toCaseResponse(legalCase);
    }

    public CaseResponse updateCase(Long id, UpdateCaseRequest request, User currentUser) {
        boolean isAdmin;
        LegalCase legalCase = this.legalCaseRepository.findById(id).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c."));
        String roleName = currentUser.getRole() != null ? currentUser.getRole().getCode() : "";
        boolean bl = isAdmin = roleName.equals("ADMIN") || roleName.equals("SUPER_ADMIN") || roleName.equals("MANAGER_LAWYER");
        if (!isAdmin && !this.hasAccess(legalCase, currentUser)) {
            throw new RuntimeException("403_FORBIDDEN: B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n s\u1eeda ho\u1eb7c ph\u00e2n c\u00f4ng v\u1ee5 vi\u1ec7c n\u00e0y. Ch\u1ec9 Admin, ng\u01b0\u1eddi t\u1ea1o ho\u1eb7c ng\u01b0\u1eddi \u0111\u01b0\u1ee3c ph\u00e2n c\u00f4ng m\u1edbi \u0111\u01b0\u1ee3c ph\u00e9p.");
        }
        if (request.getTitle() != null) {
            legalCase.setTitle(request.getTitle());
        }
        if (request.getCategory() != null) {
            CaseCategory newCategory = CaseCategory.valueOf(request.getCategory());
            legalCase.setCategory(newCategory);
            legalCase.setCustomCategory(newCategory == CaseCategory.OTHER ? request.getCustomCategory() : null);
        } else if (request.getCustomCategory() != null) {
            legalCase.setCustomCategory(legalCase.getCategory() == CaseCategory.OTHER ? request.getCustomCategory() : null);
        }
        if (request.getDescription() != null) {
            legalCase.setDescription(request.getDescription());
        }
        if (request.getReferrerName() != null) {
            legalCase.setReferrerName(request.getReferrerName());
        }
        if (request.getCustomerName() != null) {
            legalCase.setCustomerName(request.getCustomerName());
        }
        if (request.getCaseValue() != null) {
            legalCase.setCaseValue(request.getCaseValue());
        }
        if (request.getReferrerPercent() != null) {
            legalCase.setReferrerPercent(request.getReferrerPercent());
        }
        if (request.getAssignedLawyerPercent() != null) {
            legalCase.setAssignedLawyerPercent(request.getAssignedLawyerPercent());
        }
        if (request.getPartnerPercent() != null) {
            legalCase.setPartnerPercent(request.getPartnerPercent());
        }
        if (request.getInternPercent() != null) {
            legalCase.setInternPercent(request.getInternPercent());
        }
        if (request.getTraineePercent() != null) {
            legalCase.setTraineePercent(request.getTraineePercent());
        }
        if (request.getStatus() != null) {
            legalCase.setStatus(CaseStatus.valueOf(request.getStatus()));
        }
        if (request.getPaymentStatus() != null) {
            legalCase.setPaymentStatus(PaymentStatus.valueOf(request.getPaymentStatus()));
        }
        if (request.getPartnerName() != null) {
            legalCase.setPartnerName(request.getPartnerName());
        }
        if (request.getInternLawyerName() != null) {
            legalCase.setInternLawyerName(request.getInternLawyerName());
        }
        if (request.getTraineeName() != null) {
            legalCase.setTraineeName(request.getTraineeName());
        }
        this.validateCommissionTotal(legalCase);
        LegalCase savedCase = this.legalCaseRepository.save(legalCase);
        return this.toCaseResponse(savedCase);
    }

    private boolean hasAccess(LegalCase legalCase, User user) {
        String roleName;
        String string = roleName = user.getRole() != null ? user.getRole().getCode() : "";
        if (roleName.equals("ADMIN") || roleName.equals("SUPER_ADMIN") || roleName.equals("MANAGER_LAWYER")) {
            return true;
        }
        Long userId = user.getId();
        if (legalCase.getCreatedBy() != null && legalCase.getCreatedBy().getId().equals(userId)) {
            return true;
        }
        if (legalCase.getAssignedLawyer() != null && legalCase.getAssignedLawyer().getId().equals(userId)) {
            return true;
        }
        List<CaseAssignment> assignments = this.caseAssignmentRepository.findByCaseIdAndAssigneeId(legalCase.getId(), userId);
        return assignments != null && !assignments.isEmpty();
    }

    private CaseResponse toCaseResponse(LegalCase legalCase) {
        BigDecimal caseVal = legalCase.getCaseValue() != null ? legalCase.getCaseValue() : BigDecimal.ZERO;
        BigDecimal refVal = this.calculateCommission(caseVal, legalCase.getReferrerPercent());
        BigDecimal assignVal = this.calculateCommission(caseVal, legalCase.getAssignedLawyerPercent());
        BigDecimal partVal = this.calculateCommission(caseVal, legalCase.getPartnerPercent());
        BigDecimal internVal = this.calculateCommission(caseVal, legalCase.getInternPercent());
        BigDecimal trainVal = this.calculateCommission(caseVal, legalCase.getTraineePercent());
        BigDecimal totalCommissions = refVal.add(assignVal).add(partVal).add(internVal).add(trainVal);
        BigDecimal netVal = caseVal.subtract(totalCommissions);
        return CaseResponse.builder().id(legalCase.getId()).generatedTitle(legalCase.getGeneratedTitle()).title(legalCase.getTitle()).category(legalCase.getCategory() != null ? legalCase.getCategory().name() : null).customCategory(legalCase.getCustomCategory()).description(legalCase.getDescription()).referrerName(legalCase.getReferrerName()).customerName(legalCase.getCustomerName()).assignedLawyer(this.toStaffDto(legalCase.getAssignedLawyer())).partnerName(legalCase.getPartnerName()).internLawyerName(legalCase.getInternLawyerName()).traineeName(legalCase.getTraineeName()).caseValue(caseVal).paymentStatus(legalCase.getPaymentStatus()).status(legalCase.getStatus()).referrerPercent(legalCase.getReferrerPercent()).assignedLawyerPercent(legalCase.getAssignedLawyerPercent()).partnerPercent(legalCase.getPartnerPercent()).internPercent(legalCase.getInternPercent()).traineePercent(legalCase.getTraineePercent()).referrerValue(refVal).assignedLawyerValue(assignVal).partnerValue(partVal).internValue(internVal).traineeValue(trainVal).netValue(netVal).createdAt(legalCase.getCreatedAt()).updatedAt(legalCase.getUpdatedAt()).build();
    }

    private BigDecimal calculateCommission(BigDecimal value, Double percent) {
        if (value == null || percent == null) {
            return BigDecimal.ZERO;
        }
        return value.multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100L), 2, RoundingMode.HALF_UP);
    }

    private void validateCommissionTotal(LegalCase legalCase) {
        double total = this.percent(legalCase.getReferrerPercent()) + this.percent(legalCase.getAssignedLawyerPercent()) + this.percent(legalCase.getPartnerPercent()) + this.percent(legalCase.getInternPercent()) + this.percent(legalCase.getTraineePercent());
        if (total > 100.0) {
            throw new IllegalArgumentException("T\u1ed5ng ph\u1ea7n tr\u0103m hoa h\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100.");
        }
    }

    private double percent(Double value) {
        return value == null ? 0.0 : value;
    }

    private StaffUserDto toStaffDto(User user) {
        if (user == null) {
            return null;
        }
        return StaffUserDto.builder().id(user.getId()).fullName(user.getFullName()).workEmail(user.getWorkEmail()).build();
    }
}

