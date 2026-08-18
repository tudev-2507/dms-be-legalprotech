/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import com.example.be.domain.entity.CaseCategory;
import com.example.be.domain.entity.CaseStatus;
import com.example.be.domain.entity.PaymentStatus;
import com.example.be.domain.entity.User;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.Generated;

public class LegalCase {
    private Long id;
    private String generatedTitle;
    private String title;
    private CaseCategory category;
    private String customCategory;
    private String description;
    private String referrerName;
    private String customerName;
    private User assignedLawyer;
    private User createdBy;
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
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @Generated
    private static PaymentStatus $default$paymentStatus() {
        return PaymentStatus.UNPAID;
    }

    @Generated
    private static CaseStatus $default$status() {
        return CaseStatus.NEW;
    }

    @Generated
    private static Double $default$referrerPercent() {
        return 0.0;
    }

    @Generated
    private static Double $default$assignedLawyerPercent() {
        return 0.0;
    }

    @Generated
    private static Double $default$partnerPercent() {
        return 0.0;
    }

    @Generated
    private static Double $default$internPercent() {
        return 0.0;
    }

    @Generated
    private static Double $default$traineePercent() {
        return 0.0;
    }

    @Generated
    public static LegalCaseBuilder builder() {
        return new LegalCaseBuilder();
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
    public CaseCategory getCategory() {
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
    public User getAssignedLawyer() {
        return this.assignedLawyer;
    }

    @Generated
    public User getCreatedBy() {
        return this.createdBy;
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
    public void setCategory(CaseCategory category) {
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
    public void setAssignedLawyer(User assignedLawyer) {
        this.assignedLawyer = assignedLawyer;
    }

    @Generated
    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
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
        if (!(o instanceof LegalCase)) {
            return false;
        }
        LegalCase other = (LegalCase)o;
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
        CaseCategory this$category = this.getCategory();
        CaseCategory other$category = other.getCategory();
        if (this$category == null ? other$category != null : !((Object)((Object)this$category)).equals((Object)other$category)) {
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
        User this$assignedLawyer = this.getAssignedLawyer();
        User other$assignedLawyer = other.getAssignedLawyer();
        if (this$assignedLawyer == null ? other$assignedLawyer != null : !((Object)this$assignedLawyer).equals(other$assignedLawyer)) {
            return false;
        }
        User this$createdBy = this.getCreatedBy();
        User other$createdBy = other.getCreatedBy();
        if (this$createdBy == null ? other$createdBy != null : !((Object)this$createdBy).equals(other$createdBy)) {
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
        return other instanceof LegalCase;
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
        CaseCategory $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : ((Object)((Object)$category)).hashCode());
        String $customCategory = this.getCustomCategory();
        result = result * 59 + ($customCategory == null ? 43 : $customCategory.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        String $referrerName = this.getReferrerName();
        result = result * 59 + ($referrerName == null ? 43 : $referrerName.hashCode());
        String $customerName = this.getCustomerName();
        result = result * 59 + ($customerName == null ? 43 : $customerName.hashCode());
        User $assignedLawyer = this.getAssignedLawyer();
        result = result * 59 + ($assignedLawyer == null ? 43 : ((Object)$assignedLawyer).hashCode());
        User $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : ((Object)$createdBy).hashCode());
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
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalCase(id=" + this.getId() + ", generatedTitle=" + this.getGeneratedTitle() + ", title=" + this.getTitle() + ", category=" + String.valueOf((Object)this.getCategory()) + ", customCategory=" + this.getCustomCategory() + ", description=" + this.getDescription() + ", referrerName=" + this.getReferrerName() + ", customerName=" + this.getCustomerName() + ", assignedLawyer=" + String.valueOf(this.getAssignedLawyer()) + ", createdBy=" + String.valueOf(this.getCreatedBy()) + ", partnerName=" + this.getPartnerName() + ", internLawyerName=" + this.getInternLawyerName() + ", traineeName=" + this.getTraineeName() + ", caseValue=" + String.valueOf(this.getCaseValue()) + ", paymentStatus=" + String.valueOf((Object)this.getPaymentStatus()) + ", status=" + String.valueOf((Object)this.getStatus()) + ", referrerPercent=" + this.getReferrerPercent() + ", assignedLawyerPercent=" + this.getAssignedLawyerPercent() + ", partnerPercent=" + this.getPartnerPercent() + ", internPercent=" + this.getInternPercent() + ", traineePercent=" + this.getTraineePercent() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public LegalCase() {
        this.paymentStatus = LegalCase.$default$paymentStatus();
        this.status = LegalCase.$default$status();
        this.referrerPercent = LegalCase.$default$referrerPercent();
        this.assignedLawyerPercent = LegalCase.$default$assignedLawyerPercent();
        this.partnerPercent = LegalCase.$default$partnerPercent();
        this.internPercent = LegalCase.$default$internPercent();
        this.traineePercent = LegalCase.$default$traineePercent();
    }

    @Generated
    public LegalCase(Long id, String generatedTitle, String title, CaseCategory category, String customCategory, String description, String referrerName, String customerName, User assignedLawyer, User createdBy, String partnerName, String internLawyerName, String traineeName, BigDecimal caseValue, PaymentStatus paymentStatus, CaseStatus status, Double referrerPercent, Double assignedLawyerPercent, Double partnerPercent, Double internPercent, Double traineePercent, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.generatedTitle = generatedTitle;
        this.title = title;
        this.category = category;
        this.customCategory = customCategory;
        this.description = description;
        this.referrerName = referrerName;
        this.customerName = customerName;
        this.assignedLawyer = assignedLawyer;
        this.createdBy = createdBy;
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
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class LegalCaseBuilder {
        @Generated
        private Long id;
        @Generated
        private String generatedTitle;
        @Generated
        private String title;
        @Generated
        private CaseCategory category;
        @Generated
        private String customCategory;
        @Generated
        private String description;
        @Generated
        private String referrerName;
        @Generated
        private String customerName;
        @Generated
        private User assignedLawyer;
        @Generated
        private User createdBy;
        @Generated
        private String partnerName;
        @Generated
        private String internLawyerName;
        @Generated
        private String traineeName;
        @Generated
        private BigDecimal caseValue;
        @Generated
        private boolean paymentStatus$set;
        @Generated
        private PaymentStatus paymentStatus$value;
        @Generated
        private boolean status$set;
        @Generated
        private CaseStatus status$value;
        @Generated
        private boolean referrerPercent$set;
        @Generated
        private Double referrerPercent$value;
        @Generated
        private boolean assignedLawyerPercent$set;
        @Generated
        private Double assignedLawyerPercent$value;
        @Generated
        private boolean partnerPercent$set;
        @Generated
        private Double partnerPercent$value;
        @Generated
        private boolean internPercent$set;
        @Generated
        private Double internPercent$value;
        @Generated
        private boolean traineePercent$set;
        @Generated
        private Double traineePercent$value;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        LegalCaseBuilder() {
        }

        @Generated
        public LegalCaseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LegalCaseBuilder generatedTitle(String generatedTitle) {
            this.generatedTitle = generatedTitle;
            return this;
        }

        @Generated
        public LegalCaseBuilder title(String title) {
            this.title = title;
            return this;
        }

        @Generated
        public LegalCaseBuilder category(CaseCategory category) {
            this.category = category;
            return this;
        }

        @Generated
        public LegalCaseBuilder customCategory(String customCategory) {
            this.customCategory = customCategory;
            return this;
        }

        @Generated
        public LegalCaseBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public LegalCaseBuilder referrerName(String referrerName) {
            this.referrerName = referrerName;
            return this;
        }

        @Generated
        public LegalCaseBuilder customerName(String customerName) {
            this.customerName = customerName;
            return this;
        }

        @Generated
        public LegalCaseBuilder assignedLawyer(User assignedLawyer) {
            this.assignedLawyer = assignedLawyer;
            return this;
        }

        @Generated
        public LegalCaseBuilder createdBy(User createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public LegalCaseBuilder partnerName(String partnerName) {
            this.partnerName = partnerName;
            return this;
        }

        @Generated
        public LegalCaseBuilder internLawyerName(String internLawyerName) {
            this.internLawyerName = internLawyerName;
            return this;
        }

        @Generated
        public LegalCaseBuilder traineeName(String traineeName) {
            this.traineeName = traineeName;
            return this;
        }

        @Generated
        public LegalCaseBuilder caseValue(BigDecimal caseValue) {
            this.caseValue = caseValue;
            return this;
        }

        @Generated
        public LegalCaseBuilder paymentStatus(PaymentStatus paymentStatus) {
            this.paymentStatus$value = paymentStatus;
            this.paymentStatus$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder status(CaseStatus status) {
            this.status$value = status;
            this.status$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder referrerPercent(Double referrerPercent) {
            this.referrerPercent$value = referrerPercent;
            this.referrerPercent$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder assignedLawyerPercent(Double assignedLawyerPercent) {
            this.assignedLawyerPercent$value = assignedLawyerPercent;
            this.assignedLawyerPercent$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder partnerPercent(Double partnerPercent) {
            this.partnerPercent$value = partnerPercent;
            this.partnerPercent$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder internPercent(Double internPercent) {
            this.internPercent$value = internPercent;
            this.internPercent$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder traineePercent(Double traineePercent) {
            this.traineePercent$value = traineePercent;
            this.traineePercent$set = true;
            return this;
        }

        @Generated
        public LegalCaseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LegalCaseBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public LegalCase build() {
            PaymentStatus paymentStatus$value = this.paymentStatus$value;
            if (!this.paymentStatus$set) {
                paymentStatus$value = LegalCase.$default$paymentStatus();
            }
            CaseStatus status$value = this.status$value;
            if (!this.status$set) {
                status$value = LegalCase.$default$status();
            }
            Double referrerPercent$value = this.referrerPercent$value;
            if (!this.referrerPercent$set) {
                referrerPercent$value = LegalCase.$default$referrerPercent();
            }
            Double assignedLawyerPercent$value = this.assignedLawyerPercent$value;
            if (!this.assignedLawyerPercent$set) {
                assignedLawyerPercent$value = LegalCase.$default$assignedLawyerPercent();
            }
            Double partnerPercent$value = this.partnerPercent$value;
            if (!this.partnerPercent$set) {
                partnerPercent$value = LegalCase.$default$partnerPercent();
            }
            Double internPercent$value = this.internPercent$value;
            if (!this.internPercent$set) {
                internPercent$value = LegalCase.$default$internPercent();
            }
            Double traineePercent$value = this.traineePercent$value;
            if (!this.traineePercent$set) {
                traineePercent$value = LegalCase.$default$traineePercent();
            }
            return new LegalCase(this.id, this.generatedTitle, this.title, this.category, this.customCategory, this.description, this.referrerName, this.customerName, this.assignedLawyer, this.createdBy, this.partnerName, this.internLawyerName, this.traineeName, this.caseValue, paymentStatus$value, status$value, referrerPercent$value, assignedLawyerPercent$value, partnerPercent$value, internPercent$value, traineePercent$value, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "LegalCase.LegalCaseBuilder(id=" + this.id + ", generatedTitle=" + this.generatedTitle + ", title=" + this.title + ", category=" + String.valueOf((Object)this.category) + ", customCategory=" + this.customCategory + ", description=" + this.description + ", referrerName=" + this.referrerName + ", customerName=" + this.customerName + ", assignedLawyer=" + String.valueOf(this.assignedLawyer) + ", createdBy=" + String.valueOf(this.createdBy) + ", partnerName=" + this.partnerName + ", internLawyerName=" + this.internLawyerName + ", traineeName=" + this.traineeName + ", caseValue=" + String.valueOf(this.caseValue) + ", paymentStatus$value=" + String.valueOf((Object)this.paymentStatus$value) + ", status$value=" + String.valueOf((Object)this.status$value) + ", referrerPercent$value=" + this.referrerPercent$value + ", assignedLawyerPercent$value=" + this.assignedLawyerPercent$value + ", partnerPercent$value=" + this.partnerPercent$value + ", internPercent$value=" + this.internPercent$value + ", traineePercent$value=" + this.traineePercent$value + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

