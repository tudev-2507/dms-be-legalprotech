/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  jakarta.validation.constraints.AssertTrue
 *  jakarta.validation.constraints.DecimalMax
 *  jakarta.validation.constraints.DecimalMin
 *  jakarta.validation.constraints.Min
 *  jakarta.validation.constraints.Size
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Generated;

public class UpdateCaseRequest {
    @Size(min=1, message="Ti\u00eau \u0111\u1ec1 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @Size(min=1, message="Ti\u00eau \u0111\u1ec1 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") String title;
    private String category;
    private String customCategory;
    private String description;
    private String referrerName;
    private String customerName;
    private String partnerName;
    private String internLawyerName;
    private String traineeName;
    @Min(value=0L, message="Gi\u00e1 tr\u1ecb v\u1ee5 vi\u1ec7c ph\u1ea3i l\u1edbn h\u01a1n ho\u1eb7c b\u1eb1ng 0")
    private @Min(value=0L, message="Gi\u00e1 tr\u1ecb v\u1ee5 vi\u1ec7c ph\u1ea3i l\u1edbn h\u01a1n ho\u1eb7c b\u1eb1ng 0") BigDecimal caseValue;
    private String paymentStatus;
    private String status;
    @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m")
    @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100")
    private @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m") @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100") Double referrerPercent;
    @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m")
    @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100")
    private @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m") @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100") Double assignedLawyerPercent;
    @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m")
    @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100")
    private @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m") @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100") Double partnerPercent;
    @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m")
    @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100")
    private @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m") @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100") Double internPercent;
    @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m")
    @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100")
    private @DecimalMin(value="0.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c \u00e2m") @DecimalMax(value="100.0", message="Ph\u1ea7n tr\u0103m kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100") Double traineePercent;

    @AssertTrue(message="T\u1ed5ng ph\u1ea7n tr\u0103m hoa h\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100")
    @JsonIgnore
    public @AssertTrue(message="T\u1ed5ng ph\u1ea7n tr\u0103m hoa h\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 100") boolean isCommissionTotalValid() {
        return this.percent(this.referrerPercent) + this.percent(this.assignedLawyerPercent) + this.percent(this.partnerPercent) + this.percent(this.internPercent) + this.percent(this.traineePercent) <= 100.0;
    }

    private double percent(Double value) {
        return value == null ? 0.0 : value;
    }

    @Generated
    public static UpdateCaseRequestBuilder builder() {
        return new UpdateCaseRequestBuilder();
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
    public String getPaymentStatus() {
        return this.paymentStatus;
    }

    @Generated
    public String getStatus() {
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
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Generated
    public void setStatus(String status) {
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpdateCaseRequest)) {
            return false;
        }
        UpdateCaseRequest other = (UpdateCaseRequest)o;
        if (!other.canEqual(this)) {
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
        String this$paymentStatus = this.getPaymentStatus();
        String other$paymentStatus = other.getPaymentStatus();
        if (this$paymentStatus == null ? other$paymentStatus != null : !this$paymentStatus.equals(other$paymentStatus)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        return !(this$status == null ? other$status != null : !this$status.equals(other$status));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UpdateCaseRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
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
        String $partnerName = this.getPartnerName();
        result = result * 59 + ($partnerName == null ? 43 : $partnerName.hashCode());
        String $internLawyerName = this.getInternLawyerName();
        result = result * 59 + ($internLawyerName == null ? 43 : $internLawyerName.hashCode());
        String $traineeName = this.getTraineeName();
        result = result * 59 + ($traineeName == null ? 43 : $traineeName.hashCode());
        BigDecimal $caseValue = this.getCaseValue();
        result = result * 59 + ($caseValue == null ? 43 : ((Object)$caseValue).hashCode());
        String $paymentStatus = this.getPaymentStatus();
        result = result * 59 + ($paymentStatus == null ? 43 : $paymentStatus.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UpdateCaseRequest(title=" + this.getTitle() + ", category=" + this.getCategory() + ", customCategory=" + this.getCustomCategory() + ", description=" + this.getDescription() + ", referrerName=" + this.getReferrerName() + ", customerName=" + this.getCustomerName() + ", partnerName=" + this.getPartnerName() + ", internLawyerName=" + this.getInternLawyerName() + ", traineeName=" + this.getTraineeName() + ", caseValue=" + String.valueOf(this.getCaseValue()) + ", paymentStatus=" + this.getPaymentStatus() + ", status=" + this.getStatus() + ", referrerPercent=" + this.getReferrerPercent() + ", assignedLawyerPercent=" + this.getAssignedLawyerPercent() + ", partnerPercent=" + this.getPartnerPercent() + ", internPercent=" + this.getInternPercent() + ", traineePercent=" + this.getTraineePercent() + ")";
    }

    @Generated
    public UpdateCaseRequest() {
    }

    @Generated
    public UpdateCaseRequest(String title, String category, String customCategory, String description, String referrerName, String customerName, String partnerName, String internLawyerName, String traineeName, BigDecimal caseValue, String paymentStatus, String status, Double referrerPercent, Double assignedLawyerPercent, Double partnerPercent, Double internPercent, Double traineePercent) {
        this.title = title;
        this.category = category;
        this.customCategory = customCategory;
        this.description = description;
        this.referrerName = referrerName;
        this.customerName = customerName;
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
    }

    @Generated
    public static class UpdateCaseRequestBuilder {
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
        private String partnerName;
        @Generated
        private String internLawyerName;
        @Generated
        private String traineeName;
        @Generated
        private BigDecimal caseValue;
        @Generated
        private String paymentStatus;
        @Generated
        private String status;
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
        UpdateCaseRequestBuilder() {
        }

        @Generated
        public UpdateCaseRequestBuilder title(String title) {
            this.title = title;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder category(String category) {
            this.category = category;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder customCategory(String customCategory) {
            this.customCategory = customCategory;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder referrerName(String referrerName) {
            this.referrerName = referrerName;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder customerName(String customerName) {
            this.customerName = customerName;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder partnerName(String partnerName) {
            this.partnerName = partnerName;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder internLawyerName(String internLawyerName) {
            this.internLawyerName = internLawyerName;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder traineeName(String traineeName) {
            this.traineeName = traineeName;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder caseValue(BigDecimal caseValue) {
            this.caseValue = caseValue;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder paymentStatus(String paymentStatus) {
            this.paymentStatus = paymentStatus;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder referrerPercent(Double referrerPercent) {
            this.referrerPercent = referrerPercent;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder assignedLawyerPercent(Double assignedLawyerPercent) {
            this.assignedLawyerPercent = assignedLawyerPercent;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder partnerPercent(Double partnerPercent) {
            this.partnerPercent = partnerPercent;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder internPercent(Double internPercent) {
            this.internPercent = internPercent;
            return this;
        }

        @Generated
        public UpdateCaseRequestBuilder traineePercent(Double traineePercent) {
            this.traineePercent = traineePercent;
            return this;
        }

        @Generated
        public UpdateCaseRequest build() {
            return new UpdateCaseRequest(this.title, this.category, this.customCategory, this.description, this.referrerName, this.customerName, this.partnerName, this.internLawyerName, this.traineeName, this.caseValue, this.paymentStatus, this.status, this.referrerPercent, this.assignedLawyerPercent, this.partnerPercent, this.internPercent, this.traineePercent);
        }

        @Generated
        public String toString() {
            return "UpdateCaseRequest.UpdateCaseRequestBuilder(title=" + this.title + ", category=" + this.category + ", customCategory=" + this.customCategory + ", description=" + this.description + ", referrerName=" + this.referrerName + ", customerName=" + this.customerName + ", partnerName=" + this.partnerName + ", internLawyerName=" + this.internLawyerName + ", traineeName=" + this.traineeName + ", caseValue=" + String.valueOf(this.caseValue) + ", paymentStatus=" + this.paymentStatus + ", status=" + this.status + ", referrerPercent=" + this.referrerPercent + ", assignedLawyerPercent=" + this.assignedLawyerPercent + ", partnerPercent=" + this.partnerPercent + ", internPercent=" + this.internPercent + ", traineePercent=" + this.traineePercent + ")";
        }
    }
}

