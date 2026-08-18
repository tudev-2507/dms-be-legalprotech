/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import lombok.Generated;

public class LawyerDirectoryItemResponse {
    private Long id;
    private String fullName;
    private String rankLevel;
    private String specialty;
    private Integer yearsOfExperience;

    @Generated
    public LawyerDirectoryItemResponse() {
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
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setFullName(String fullName) {
        this.fullName = fullName;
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
        if (!(o instanceof LawyerDirectoryItemResponse)) {
            return false;
        }
        LawyerDirectoryItemResponse other = (LawyerDirectoryItemResponse)o;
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
        return other instanceof LawyerDirectoryItemResponse;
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
        String $rankLevel = this.getRankLevel();
        result = result * 59 + ($rankLevel == null ? 43 : $rankLevel.hashCode());
        String $specialty = this.getSpecialty();
        result = result * 59 + ($specialty == null ? 43 : $specialty.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LawyerDirectoryItemResponse(id=" + this.getId() + ", fullName=" + this.getFullName() + ", rankLevel=" + this.getRankLevel() + ", specialty=" + this.getSpecialty() + ", yearsOfExperience=" + this.getYearsOfExperience() + ")";
    }
}

