/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.example.be.application.dto.StaffUserDto;
import com.example.be.domain.entity.CaseStatus;
import com.example.be.domain.entity.PaymentStatus;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.Generated;

public class CaseResponse {
    private Long id;
    private String generatedTitle;
    private String title;
    private String category;
    private String customCategory;
    private String description;
    private String referrerName;
    private String customerName;
    private StaffUserDto assignedLawyer;
    private String partnerName;
    private String internLawyerName;
    private String traineeName;
    private BigDecimal caseValue;
    private PaymentStatus paymentStatus;
    private CaseStatus status;
    private Double referrerPercent;
    private Double assignedLawyerPercent;
    private Double partnerPercent;
    private Double internPercent;
    private Double traineePercent;
    private BigDecimal referrerValue;
    private BigDecimal assignedLawyerValue;
    private BigDecimal partnerValue;
    private BigDecimal internValue;
    private BigDecimal traineeValue;
    private BigDecimal netValue;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @Generated
    public static CaseResponseBuilder builder() {
        return new CaseResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getGeneratedTitle() {
        return this.generatedTitle;
    }

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public String getCategory() {
        return this.category;
    }

    @Generated
    public String getCustomCategory() {
        return this.customCategory;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public String getReferrerName() {
        return this.referrerName;
    }

    @Generated
    public String getCustomerName() {
        return this.customerName;
    }

    @Generated
    public StaffUserDto getAssignedLawyer() {
        return this.assignedLawyer;
    }

    @Generated
    public String getPartnerName() {
        return this.partnerName;
    }

    @Generated
    public String getInternLawyerName() {
        return this.internLawyerName;
    }

    @Generated
    public String getTraineeName() {
        return this.traineeName;
    }

    @Generated
    public BigDecimal getCaseValue() {
        return this.caseValue;
    }

    @Generated
    public PaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }

    @Generated
    public CaseStatus getStatus() {
        return this.status;
    }

    @Generated
    public Double getReferrerPercent() {
        return this.referrerPercent;
    }

    @Generated
    public Double getAssignedLawyerPercent() {
        return this.assignedLawyerPercent;
    }

    @Generated
    public Double getPartnerPercent() {
        return this.partnerPercent;
    }

    @Generated
    public Double getInternPercent() {
        return this.internPercent;
    }

    @Generated
    public Double getTraineePercent() {
        return this.traineePercent;
    }

    @Generated
    public BigDecimal getReferrerValue() {
        return this.referrerValue;
    }

    @Generated
    public BigDecimal getAssignedLawyerValue() {
        return this.assignedLawyerValue;
    }

    @Generated
    public BigDecimal getPartnerValue() {
        return this.partnerValue;
    }

    @Generated
    public BigDecimal getInternValue() {
        return this.internValue;
    }

    @Generated
    public BigDecimal getTraineeValue() {
        return this.traineeValue;
    }

    @Generated
    public BigDecimal getNetValue() {
        return this.netValue;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setGeneratedTitle(String generatedTitle) {
        this.generatedTitle = generatedTitle;
    }

    @Generated
    public void setTitle(String title) {
        this.title = title;
    }

    @Generated
    public void setCategory(String category) {
        this.category = category;
    }

    @Generated
    public void setCustomCategory(String customCategory) {
        this.customCategory = customCategory;
    }

    @Generated
    public void setDescription(String description) {
        this.description = description;
    }

    @Generated
    public void setReferrerName(String referrerName) {
        this.referrerName = referrerName;
    }

    @Generated
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Generated
    public void setAssignedLawyer(StaffUserDto assignedLawyer) {
        this.assignedLawyer = assignedLawyer;
    }

    @Generated
    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    @Generated
    public void setInternLawyerName(String internLawyerName) {
        this.internLawyerName = internLawyerName;
    }

    @Generated
    public void setTraineeName(String traineeName) {
        this.traineeName = traineeName;
    }

    @Generated
    public void setCaseValue(BigDecimal caseValue) {
        this.caseValue = caseValue;
    }

    @Generated
    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Generated
    public void setStatus(CaseStatus status) {
        this.status = status;
    }

    @Generated
    public void setReferrerPercent(Double referrerPercent) {
        this.referrerPercent = referrerPercent;
    }

    @Generated
    public void setAssignedLawyerPercent(Double assignedLawyerPercent) {
        this.assignedLawyerPercent = assignedLawyerPercent;
    }

    @Generated
    public void setPartnerPercent(Double partnerPercent) {
        this.partnerPercent = partnerPercent;
    }

    @Generated
    public void setInternPercent(Double internPercent) {
        this.internPercent = internPercent;
    }

    @Generated
    public void setTraineePercent(Double traineePercent) {
        this.traineePercent = traineePercent;
    }

    @Generated
    public void setReferrerValue(BigDecimal referrerValue) {
        this.referrerValue = referrerValue;
    }

    @Generated
    public void setAssignedLawyerValue(BigDecimal assignedLawyerValue) {
        this.assignedLawyerValue = assignedLawyerValue;
    }

    @Generated
    public void setPartnerValue(BigDecimal partnerValue) {
        this.partnerValue = partnerValue;
    }

    @Generated
    public void setInternValue(BigDecimal internValue) {
        this.internValue = internValue;
    }

    @Generated
    public void setTraineeValue(BigDecimal traineeValue) {
        this.traineeValue = traineeValue;
    }

    @Generated
    public void setNetValue(BigDecimal netValue) {
        this.netValue = netValue;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CaseResponse)) {
            return false;
        }
        CaseResponse other = (CaseResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Double this$referrerPercent = this.getReferrerPercent();
        Double other$referrerPercent = other.getReferrerPercent();
        if (this$referrerPercent == null ? other$referrerPercent != null : !((Object)this$referrerPercent).equals(other$referrerPercent)) {
            return false;
        }
        Double this$assignedLawyerPercent = this.getAssignedLawyerPercent();
        Double other$assignedLawyerPercent = other.getAssignedLawyerPercent();
        if (this$assignedLawyerPercent == null ? other$assignedLawyerPercent != null : !((Object)this$assignedLawyerPercent).equals(other$assignedLawyerPercent)) {
            return false;
        }
        Double this$partnerPercent = this.getPartnerPercent();
        Double other$partnerPercent = other.getPartnerPercent();
        if (this$partnerPercent == null ? other$partnerPercent != null : !((Object)this$partnerPercent).equals(other$partnerPercent)) {
            return false;
        }
        Double this$internPercent = this.getInternPercent();
        Double other$internPercent = other.getInternPercent();
        if (this$internPercent == null ? other$internPercent != null : !((Object)this$internPercent).equals(other$internPercent)) {
            return false;
        }
        Double this$traineePercent = this.getTraineePercent();
        Double other$traineePercent = other.getTraineePercent();
        if (this$traineePercent == null ? other$traineePercent != null : !((Object)this$traineePercent).equals(other$traineePercent)) {
            return false;
        }
        String this$generatedTitle = this.getGeneratedTitle();
        String other$generatedTitle = other.getGeneratedTitle();
        if (this$generatedTitle == null ? other$generatedTitle != null : !this$generatedTitle.equals(other$generatedTitle)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$category = this.getCategory();
        String other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) {
            return false;
        }
        String this$customCategory = this.getCustomCategory();
        String other$customCategory = other.getCustomCategory();
        if (this$customCategory == null ? other$customCategory != null : !this$customCategory.equals(other$customCategory)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
            return false;
        }
        String this$referrerName = this.getReferrerName();
        String other$referrerName = other.getReferrerName();
        if (this$referrerName == null ? other$referrerName != null : !this$referrerName.equals(other$referrerName)) {
            return false;
        }
        String this$customerName = this.getCustomerName();
        String other$customerName = other.getCustomerName();
        if (this$customerName == null ? other$customerName != null : !this$customerName.equals(other$customerName)) {
            return false;
        }
        StaffUserDto this$assignedLawyer = this.getAssignedLawyer();
        StaffUserDto other$assignedLawyer = other.getAssignedLawyer();
        if (this$assignedLawyer == null ? other$assignedLawyer != null : !((Object)this$assignedLawyer).equals(other$assignedLawyer)) {
            return false;
        }
        String this$partnerName = this.getPartnerName();
        String other$partnerName = other.getPartnerName();
        if (this$partnerName == null ? other$partnerName != null : !this$partnerName.equals(other$partnerName)) {
            return false;
        }
        String this$internLawyerName = this.getInternLawyerName();
        String other$internLawyerName = other.getInternLawyerName();
        if (this$internLawyerName == null ? other$internLawyerName != null : !this$internLawyerName.equals(other$internLawyerName)) {
            return false;
        }
        String this$traineeName = this.getTraineeName();
        String other$traineeName = other.getTraineeName();
        if (this$traineeName == null ? other$traineeName != null : !this$traineeName.equals(other$traineeName)) {
            return false;
        }
        BigDecimal this$caseValue = this.getCaseValue();
        BigDecimal other$caseValue = other.getCaseValue();
        if (this$caseValue == null ? other$caseValue != null : !((Object)this$caseValue).equals(other$caseValue)) {
            return false;
        }
        PaymentStatus this$paymentStatus = this.getPaymentStatus();
        PaymentStatus other$paymentStatus = other.getPaymentStatus();
        if (this$paymentStatus == null ? other$paymentStatus != null : !((Object)((Object)this$paymentStatus)).equals((Object)other$paymentStatus)) {
            return false;
        }
        CaseStatus this$status = this.getStatus();
        CaseStatus other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)((Object)this$status)).equals((Object)other$status)) {
            return false;
        }
        BigDecimal this$referrerValue = this.getReferrerValue();
        BigDecimal other$referrerValue = other.getReferrerValue();
        if (this$referrerValue == null ? other$referrerValue != null : !((Object)this$referrerValue).equals(other$referrerValue)) {
            return false;
        }
        BigDecimal this$assignedLawyerValue = this.getAssignedLawyerValue();
        BigDecimal other$assignedLawyerValue = other.getAssignedLawyerValue();
        if (this$assignedLawyerValue == null ? other$assignedLawyerValue != null : !((Object)this$assignedLawyerValue).equals(other$assignedLawyerValue)) {
            return false;
        }
        BigDecimal this$partnerValue = this.getPartnerValue();
        BigDecimal other$partnerValue = other.getPartnerValue();
        if (this$partnerValue == null ? other$partnerValue != null : !((Object)this$partnerValue).equals(other$partnerValue)) {
            return false;
        }
        BigDecimal this$internValue = this.getInternValue();
        BigDecimal other$internValue = other.getInternValue();
        if (this$internValue == null ? other$internValue != null : !((Object)this$internValue).equals(other$internValue)) {
            return false;
        }
        BigDecimal this$traineeValue = this.getTraineeValue();
        BigDecimal other$traineeValue = other.getTraineeValue();
        if (this$traineeValue == null ? other$traineeValue != null : !((Object)this$traineeValue).equals(other$traineeValue)) {
            return false;
        }
        BigDecimal this$netValue = this.getNetValue();
        BigDecimal other$netValue = other.getNetValue();
        if (this$netValue == null ? other$netValue != null : !((Object)this$netValue).equals(other$netValue)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        OffsetDateTime this$updatedAt = this.getUpdatedAt();
        OffsetDateTime other$updatedAt = other.getUpdatedAt();
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CaseResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Double $referrerPercent = this.getReferrerPercent();
        result = result * 59 + ($referrerPercent == null ? 43 : ((Object)$referrerPercent).hashCode());
        Double $assignedLawyerPercent = this.getAssignedLawyerPercent();
        result = result * 59 + ($assignedLawyerPercent == null ? 43 : ((Object)$assignedLawyerPercent).hashCode());
        Double $partnerPercent = this.getPartnerPercent();
        result = result * 59 + ($partnerPercent == null ? 43 : ((Object)$partnerPercent).hashCode());
        Double $internPercent = this.getInternPercent();
        result = result * 59 + ($internPercent == null ? 43 : ((Object)$internPercent).hashCode());
        Double $traineePercent = this.getTraineePercent();
        result = result * 59 + ($traineePercent == null ? 43 : ((Object)$traineePercent).hashCode());
        String $generatedTitle = this.getGeneratedTitle();
        result = result * 59 + ($generatedTitle == null ? 43 : $generatedTitle.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : $category.hashCode());
        String $customCategory = this.getCustomCategory();
        result = result * 59 + ($customCategory == null ? 43 : $customCategory.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        String $referrerName = this.getReferrerName();
        result = result * 59 + ($referrerName == null ? 43 : $referrerName.hashCode());
        String $customerName = this.getCustomerName();
        result = result * 59 + ($customerName == null ? 43 : $customerName.hashCode());
        StaffUserDto $assignedLawyer = this.getAssignedLawyer();
        result = result * 59 + ($assignedLawyer == null ? 43 : ((Object)$assignedLawyer).hashCode());
        String $partnerName = this.getPartnerName();
        result = result * 59 + ($partnerName == null ? 43 : $partnerName.hashCode());
        String $internLawyerName = this.getInternLawyerName();
        result = result * 59 + ($internLawyerName == null ? 43 : $internLawyerName.hashCode());
        String $traineeName = this.getTraineeName();
        result = result * 59 + ($traineeName == null ? 43 : $traineeName.hashCode());
        BigDecimal $caseValue = this.getCaseValue();
        result = result * 59 + ($caseValue == null ? 43 : ((Object)$caseValue).hashCode());
        PaymentStatus $paymentStatus = this.getPaymentStatus();
        result = result * 59 + ($paymentStatus == null ? 43 : ((Object)((Object)$paymentStatus)).hashCode());
        CaseStatus $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)((Object)$status)).hashCode());
        BigDecimal $referrerValue = this.getReferrerValue();
        result = result * 59 + ($referrerValue == null ? 43 : ((Object)$referrerValue).hashCode());
        BigDecimal $assignedLawyerValue = this.getAssignedLawyerValue();
        result = result * 59 + ($assignedLawyerValue == null ? 43 : ((Object)$assignedLawyerValue).hashCode());
        BigDecimal $partnerValue = this.getPartnerValue();
        result = result * 59 + ($partnerValue == null ? 43 : ((Object)$partnerValue).hashCode());
        BigDecimal $internValue = this.getInternValue();
        result = result * 59 + ($internValue == null ? 43 : ((Object)$internValue).hashCode());
        BigDecimal $traineeValue = this.getTraineeValue();
        result = result * 59 + ($traineeValue == null ? 43 : ((Object)$traineeValue).hashCode());
        BigDecimal $netValue = this.getNetValue();
        result = result * 59 + ($netValue == null ? 43 : ((Object)$netValue).hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CaseResponse(id=" + this.getId() + ", generatedTitle=" + this.getGeneratedTitle() + ", title=" + this.getTitle() + ", category=" + this.getCategory() + ", customCategory=" + this.getCustomCategory() + ", description=" + this.getDescription() + ", referrerName=" + this.getReferrerName() + ", customerName=" + this.getCustomerName() + ", assignedLawyer=" + String.valueOf(this.getAssignedLawyer()) + ", partnerName=" + this.getPartnerName() + ", internLawyerName=" + this.getInternLawyerName() + ", traineeName=" + this.getTraineeName() + ", caseValue=" + String.valueOf(this.getCaseValue()) + ", paymentStatus=" + String.valueOf((Object)this.getPaymentStatus()) + ", status=" + String.valueOf((Object)this.getStatus()) + ", referrerPercent=" + this.getReferrerPercent() + ", assignedLawyerPercent=" + this.getAssignedLawyerPercent() + ", partnerPercent=" + this.getPartnerPercent() + ", internPercent=" + this.getInternPercent() + ", traineePercent=" + this.getTraineePercent() + ", referrerValue=" + String.valueOf(this.getReferrerValue()) + ", assignedLawyerValue=" + String.valueOf(this.getAssignedLawyerValue()) + ", partnerValue=" + String.valueOf(this.getPartnerValue()) + ", internValue=" + String.valueOf(this.getInternValue()) + ", traineeValue=" + String.valueOf(this.getTraineeValue()) + ", netValue=" + String.valueOf(this.getNetValue()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public CaseResponse() {
    }

    @Generated
    public CaseResponse(Long id, String generatedTitle, String title, String category, String customCategory, String description, String referrerName, String customerName, StaffUserDto assignedLawyer, String partnerName, String internLawyerName, String traineeName, BigDecimal caseValue, PaymentStatus paymentStatus, CaseStatus status, Double referrerPercent, Double assignedLawyerPercent, Double partnerPercent, Double internPercent, Double traineePercent, BigDecimal referrerValue, BigDecimal assignedLawyerValue, BigDecimal partnerValue, BigDecimal internValue, BigDecimal traineeValue, BigDecimal netValue, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.generatedTitle = generatedTitle;
        this.title = title;
        this.category = category;
        this.customCategory = customCategory;
        this.description = description;
        this.referrerName = referrerName;
        this.customerName = customerName;
        this.assignedLawyer = assignedLawyer;
        this.partnerName = partnerName;
        this.internLawyerName = internLawyerName;
        this.traineeName = traineeName;
        this.caseValue = caseValue;
        this.paymentStatus = paymentStatus;
        this.status = status;
        this.referrerPercent = referrerPercent;
        this.assignedLawyerPercent = assignedLawyerPercent;
        this.partnerPercent = partnerPercent;
        this.internPercent = internPercent;
        this.traineePercent = traineePercent;
        this.referrerValue = referrerValue;
        this.assignedLawyerValue = assignedLawyerValue;
        this.partnerValue = partnerValue;
        this.internValue = internValue;
        this.traineeValue = traineeValue;
        this.netValue = netValue;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class CaseResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String generatedTitle;
        @Generated
        private String title;
        @Generated
        private String category;
        @Generated
        private String customCategory;
        @Generated
        private String description;
        @Generated
        private String referrerName;
        @Generated
        private String customerName;
        @Generated
        private StaffUserDto assignedLawyer;
        @Generated
        private String partnerName;
        @Generated
        private String internLawyerName;
        @Generated
        private String traineeName;
        @Generated
        private BigDecimal caseValue;
        @Generated
        private PaymentStatus paymentStatus;
        @Generated
        private CaseStatus status;
        @Generated
        private Double referrerPercent;
        @Generated
        private Double assignedLawyerPercent;
        @Generated
        private Double partnerPercent;
        @Generated
        private Double internPercent;
        @Generated
        private Double traineePercent;
        @Generated
        private BigDecimal referrerValue;
        @Generated
        private BigDecimal assignedLawyerValue;
        @Generated
        private BigDecimal partnerValue;
        @Generated
        private BigDecimal internValue;
        @Generated
        private BigDecimal traineeValue;
        @Generated
        private BigDecimal netValue;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        CaseResponseBuilder() {
        }

        @Generated
        public CaseResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public CaseResponseBuilder generatedTitle(String generatedTitle) {
            this.generatedTitle = generatedTitle;
            return this;
        }

        @Generated
        public CaseResponseBuilder title(String title) {
            this.title = title;
            return this;
        }

        @Generated
        public CaseResponseBuilder category(String category) {
            this.category = category;
            return this;
        }

        @Generated
        public CaseResponseBuilder customCategory(String customCategory) {
            this.customCategory = customCategory;
            return this;
        }

        @Generated
        public CaseResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public CaseResponseBuilder referrerName(String referrerName) {
            this.referrerName = referrerName;
            return this;
        }

        @Generated
        public CaseResponseBuilder customerName(String customerName) {
            this.customerName = customerName;
            return this;
        }

        @Generated
        public CaseResponseBuilder assignedLawyer(StaffUserDto assignedLawyer) {
            this.assignedLawyer = assignedLawyer;
            return this;
        }

        @Generated
        public CaseResponseBuilder partnerName(String partnerName) {
            this.partnerName = partnerName;
            return this;
        }

        @Generated
        public CaseResponseBuilder internLawyerName(String internLawyerName) {
            this.internLawyerName = internLawyerName;
            return this;
        }

        @Generated
        public CaseResponseBuilder traineeName(String traineeName) {
            this.traineeName = traineeName;
            return this;
        }

        @Generated
        public CaseResponseBuilder caseValue(BigDecimal caseValue) {
            this.caseValue = caseValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder paymentStatus(PaymentStatus paymentStatus) {
            this.paymentStatus = paymentStatus;
            return this;
        }

        @Generated
        public CaseResponseBuilder status(CaseStatus status) {
            this.status = status;
            return this;
        }

        @Generated
        public CaseResponseBuilder referrerPercent(Double referrerPercent) {
            this.referrerPercent = referrerPercent;
            return this;
        }

        @Generated
        public CaseResponseBuilder assignedLawyerPercent(Double assignedLawyerPercent) {
            this.assignedLawyerPercent = assignedLawyerPercent;
            return this;
        }

        @Generated
        public CaseResponseBuilder partnerPercent(Double partnerPercent) {
            this.partnerPercent = partnerPercent;
            return this;
        }

        @Generated
        public CaseResponseBuilder internPercent(Double internPercent) {
            this.internPercent = internPercent;
            return this;
        }

        @Generated
        public CaseResponseBuilder traineePercent(Double traineePercent) {
            this.traineePercent = traineePercent;
            return this;
        }

        @Generated
        public CaseResponseBuilder referrerValue(BigDecimal referrerValue) {
            this.referrerValue = referrerValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder assignedLawyerValue(BigDecimal assignedLawyerValue) {
            this.assignedLawyerValue = assignedLawyerValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder partnerValue(BigDecimal partnerValue) {
            this.partnerValue = partnerValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder internValue(BigDecimal internValue) {
            this.internValue = internValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder traineeValue(BigDecimal traineeValue) {
            this.traineeValue = traineeValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder netValue(BigDecimal netValue) {
            this.netValue = netValue;
            return this;
        }

        @Generated
        public CaseResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public CaseResponseBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public CaseResponse build() {
            return new CaseResponse(this.id, this.generatedTitle, this.title, this.category, this.customCategory, this.description, this.referrerName, this.customerName, this.assignedLawyer, this.partnerName, this.internLawyerName, this.traineeName, this.caseValue, this.paymentStatus, this.status, this.referrerPercent, this.assignedLawyerPercent, this.partnerPercent, this.internPercent, this.traineePercent, this.referrerValue, this.assignedLawyerValue, this.partnerValue, this.internValue, this.traineeValue, this.netValue, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "CaseResponse.CaseResponseBuilder(id=" + this.id + ", generatedTitle=" + this.generatedTitle + ", title=" + this.title + ", category=" + this.category + ", customCategory=" + this.customCategory + ", description=" + this.description + ", referrerName=" + this.referrerName + ", customerName=" + this.customerName + ", assignedLawyer=" + String.valueOf(this.assignedLawyer) + ", partnerName=" + this.partnerName + ", internLawyerName=" + this.internLawyerName + ", traineeName=" + this.traineeName + ", caseValue=" + String.valueOf(this.caseValue) + ", paymentStatus=" + String.valueOf((Object)this.paymentStatus) + ", status=" + String.valueOf((Object)this.status) + ", referrerPercent=" + this.referrerPercent + ", assignedLawyerPercent=" + this.assignedLawyerPercent + ", partnerPercent=" + this.partnerPercent + ", internPercent=" + this.internPercent + ", traineePercent=" + this.traineePercent + ", referrerValue=" + String.valueOf(this.referrerValue) + ", assignedLawyerValue=" + String.valueOf(this.assignedLawyerValue) + ", partnerValue=" + String.valueOf(this.partnerValue) + ", internValue=" + String.valueOf(this.internValue) + ", traineeValue=" + String.valueOf(this.traineeValue) + ", netValue=" + String.valueOf(this.netValue) + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

