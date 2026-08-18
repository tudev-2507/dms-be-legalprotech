/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import lombok.Generated;

public class UpdateMyProfileRequest {
    private String fullName;
    private String phoneNumber;
    private String password;
    private String rankLevel;
    private String specialty;
    private Integer yearsOfExperience;

    @Generated
    public UpdateMyProfileRequest() {
    }

    @Generated
    public String getFullName() {
        return this.fullName;
    }

    @Generated
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Generated
    public String getPassword() {
        return this.password;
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
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Generated
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Generated
    public void setPassword(String password) {
        this.password = password;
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpdateMyProfileRequest)) {
            return false;
        }
        UpdateMyProfileRequest other = (UpdateMyProfileRequest)o;
        if (!other.canEqual(this)) {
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
        String this$phoneNumber = this.getPhoneNumber();
        String other$phoneNumber = other.getPhoneNumber();
        if (this$phoneNumber == null ? other$phoneNumber != null : !this$phoneNumber.equals(other$phoneNumber)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$rankLevel = this.getRankLevel();
        String other$rankLevel = other.getRankLevel();
        if (this$rankLevel == null ? other$rankLevel != null : !this$rankLevel.equals(other$rankLevel)) {
            return false;
        }
        String this$specialty = this.getSpecialty();
        String other$specialty = other.getSpecialty();
        return !(this$specialty == null ? other$specialty != null : !this$specialty.equals(other$specialty));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UpdateMyProfileRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $yearsOfExperience = this.getYearsOfExperience();
        result = result * 59 + ($yearsOfExperience == null ? 43 : ((Object)$yearsOfExperience).hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $phoneNumber = this.getPhoneNumber();
        result = result * 59 + ($phoneNumber == null ? 43 : $phoneNumber.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $rankLevel = this.getRankLevel();
        result = result * 59 + ($rankLevel == null ? 43 : $rankLevel.hashCode());
        String $specialty = this.getSpecialty();
        result = result * 59 + ($specialty == null ? 43 : $specialty.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UpdateMyProfileRequest(fullName=" + this.getFullName() + ", phoneNumber=" + this.getPhoneNumber() + ", password=" + this.getPassword() + ", rankLevel=" + this.getRankLevel() + ", specialty=" + this.getSpecialty() + ", yearsOfExperience=" + this.getYearsOfExperience() + ")";
    }
}

