/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import java.time.OffsetDateTime;
import lombok.Generated;

public class LawyerDetailResponse {
    private Long id;
    private String fullName;
    private String workEmail;
    private String position;
    private String phoneNumber;
    private String status;
    private String roleCode;
    private String roleName;
    private String rankLevel;
    private String specialty;
    private Integer yearsOfExperience;
    private OffsetDateTime createdAt;

    @Generated
    LawyerDetailResponse(Long id, String fullName, String workEmail, String position, String phoneNumber, String status, String roleCode, String roleName, String rankLevel, String specialty, Integer yearsOfExperience, OffsetDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.workEmail = workEmail;
        this.position = position;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.roleCode = roleCode;
        this.roleName = roleName;
        this.rankLevel = rankLevel;
        this.specialty = specialty;
        this.yearsOfExperience = yearsOfExperience;
        this.createdAt = createdAt;
    }

    @Generated
    public static LawyerDetailResponseBuilder builder() {
        return new LawyerDetailResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getFullName() {
        return this.fullName;
    }

    @Generated
    public String getWorkEmail() {
        return this.workEmail;
    }

    @Generated
    public String getPosition() {
        return this.position;
    }

    @Generated
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Generated
    public String getStatus() {
        return this.status;
    }

    @Generated
    public String getRoleCode() {
        return this.roleCode;
    }

    @Generated
    public String getRoleName() {
        return this.roleName;
    }

    @Generated
    public String getRankLevel() {
        return this.rankLevel;
    }

    @Generated
    public String getSpecialty() {
        return this.specialty;
    }

    @Generated
    public Integer getYearsOfExperience() {
        return this.yearsOfExperience;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Generated
    public void setWorkEmail(String workEmail) {
        this.workEmail = workEmail;
    }

    @Generated
    public void setPosition(String position) {
        this.position = position;
    }

    @Generated
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Generated
    public void setStatus(String status) {
        this.status = status;
    }

    @Generated
    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    @Generated
    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    @Generated
    public void setRankLevel(String rankLevel) {
        this.rankLevel = rankLevel;
    }

    @Generated
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @Generated
    public void setYearsOfExperience(Integer yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LawyerDetailResponse)) {
            return false;
        }
        LawyerDetailResponse other = (LawyerDetailResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$yearsOfExperience = this.getYearsOfExperience();
        Integer other$yearsOfExperience = other.getYearsOfExperience();
        if (this$yearsOfExperience == null ? other$yearsOfExperience != null : !((Object)this$yearsOfExperience).equals(other$yearsOfExperience)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$workEmail = this.getWorkEmail();
        String other$workEmail = other.getWorkEmail();
        if (this$workEmail == null ? other$workEmail != null : !this$workEmail.equals(other$workEmail)) {
            return false;
        }
        String this$position = this.getPosition();
        String other$position = other.getPosition();
        if (this$position == null ? other$position != null : !this$position.equals(other$position)) {
            return false;
        }
        String this$phoneNumber = this.getPhoneNumber();
        String other$phoneNumber = other.getPhoneNumber();
        if (this$phoneNumber == null ? other$phoneNumber != null : !this$phoneNumber.equals(other$phoneNumber)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$roleCode = this.getRoleCode();
        String other$roleCode = other.getRoleCode();
        if (this$roleCode == null ? other$roleCode != null : !this$roleCode.equals(other$roleCode)) {
            return false;
        }
        String this$roleName = this.getRoleName();
        String other$roleName = other.getRoleName();
        if (this$roleName == null ? other$roleName != null : !this$roleName.equals(other$roleName)) {
            return false;
        }
        String this$rankLevel = this.getRankLevel();
        String other$rankLevel = other.getRankLevel();
        if (this$rankLevel == null ? other$rankLevel != null : !this$rankLevel.equals(other$rankLevel)) {
            return false;
        }
        String this$specialty = this.getSpecialty();
        String other$specialty = other.getSpecialty();
        if (this$specialty == null ? other$specialty != null : !this$specialty.equals(other$specialty)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LawyerDetailResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $yearsOfExperience = this.getYearsOfExperience();
        result = result * 59 + ($yearsOfExperience == null ? 43 : ((Object)$yearsOfExperience).hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $workEmail = this.getWorkEmail();
        result = result * 59 + ($workEmail == null ? 43 : $workEmail.hashCode());
        String $position = this.getPosition();
        result = result * 59 + ($position == null ? 43 : $position.hashCode());
        String $phoneNumber = this.getPhoneNumber();
        result = result * 59 + ($phoneNumber == null ? 43 : $phoneNumber.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $roleCode = this.getRoleCode();
        result = result * 59 + ($roleCode == null ? 43 : $roleCode.hashCode());
        String $roleName = this.getRoleName();
        result = result * 59 + ($roleName == null ? 43 : $roleName.hashCode());
        String $rankLevel = this.getRankLevel();
        result = result * 59 + ($rankLevel == null ? 43 : $rankLevel.hashCode());
        String $specialty = this.getSpecialty();
        result = result * 59 + ($specialty == null ? 43 : $specialty.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LawyerDetailResponse(id=" + this.getId() + ", fullName=" + this.getFullName() + ", workEmail=" + this.getWorkEmail() + ", position=" + this.getPosition() + ", phoneNumber=" + this.getPhoneNumber() + ", status=" + this.getStatus() + ", roleCode=" + this.getRoleCode() + ", roleName=" + this.getRoleName() + ", rankLevel=" + this.getRankLevel() + ", specialty=" + this.getSpecialty() + ", yearsOfExperience=" + this.getYearsOfExperience() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public static class LawyerDetailResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String fullName;
        @Generated
        private String workEmail;
        @Generated
        private String position;
        @Generated
        private String phoneNumber;
        @Generated
        private String status;
        @Generated
        private String roleCode;
        @Generated
        private String roleName;
        @Generated
        private String rankLevel;
        @Generated
        private String specialty;
        @Generated
        private Integer yearsOfExperience;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        LawyerDetailResponseBuilder() {
        }

        @Generated
        public LawyerDetailResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder workEmail(String workEmail) {
            this.workEmail = workEmail;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder position(String position) {
            this.position = position;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder roleCode(String roleCode) {
            this.roleCode = roleCode;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder rankLevel(String rankLevel) {
            this.rankLevel = rankLevel;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder specialty(String specialty) {
            this.specialty = specialty;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder yearsOfExperience(Integer yearsOfExperience) {
            this.yearsOfExperience = yearsOfExperience;
            return this;
        }

        @Generated
        public LawyerDetailResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LawyerDetailResponse build() {
            return new LawyerDetailResponse(this.id, this.fullName, this.workEmail, this.position, this.phoneNumber, this.status, this.roleCode, this.roleName, this.rankLevel, this.specialty, this.yearsOfExperience, this.createdAt);
        }

        @Generated
        public String toString() {
            return "LawyerDetailResponse.LawyerDetailResponseBuilder(id=" + this.id + ", fullName=" + this.fullName + ", workEmail=" + this.workEmail + ", position=" + this.position + ", phoneNumber=" + this.phoneNumber + ", status=" + this.status + ", roleCode=" + this.roleCode + ", roleName=" + this.roleName + ", rankLevel=" + this.rankLevel + ", specialty=" + this.specialty + ", yearsOfExperience=" + this.yearsOfExperience + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

