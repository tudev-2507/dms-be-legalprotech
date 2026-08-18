/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import lombok.Generated;

public class StaffUserDto {
    private Long id;
    private String fullName;
    private String workEmail;

    @Generated
    public static StaffUserDtoBuilder builder() {
        return new StaffUserDtoBuilder();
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StaffUserDto)) {
            return false;
        }
        StaffUserDto other = (StaffUserDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$workEmail = this.getWorkEmail();
        String other$workEmail = other.getWorkEmail();
        return !(this$workEmail == null ? other$workEmail != null : !this$workEmail.equals(other$workEmail));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof StaffUserDto;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $workEmail = this.getWorkEmail();
        result = result * 59 + ($workEmail == null ? 43 : $workEmail.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "StaffUserDto(id=" + this.getId() + ", fullName=" + this.getFullName() + ", workEmail=" + this.getWorkEmail() + ")";
    }

    @Generated
    public StaffUserDto() {
    }

    @Generated
    public StaffUserDto(Long id, String fullName, String workEmail) {
        this.id = id;
        this.fullName = fullName;
        this.workEmail = workEmail;
    }

    @Generated
    public static class StaffUserDtoBuilder {
        @Generated
        private Long id;
        @Generated
        private String fullName;
        @Generated
        private String workEmail;

        @Generated
        StaffUserDtoBuilder() {
        }

        @Generated
        public StaffUserDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public StaffUserDtoBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        @Generated
        public StaffUserDtoBuilder workEmail(String workEmail) {
            this.workEmail = workEmail;
            return this;
        }

        @Generated
        public StaffUserDto build() {
            return new StaffUserDto(this.id, this.fullName, this.workEmail);
        }

        @Generated
        public String toString() {
            return "StaffUserDto.StaffUserDtoBuilder(id=" + this.id + ", fullName=" + this.fullName + ", workEmail=" + this.workEmail + ")";
        }
    }
}

