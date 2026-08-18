/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Size
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import jakarta.validation.constraints.Size;
import lombok.Generated;

public class UpdateUserRequest {
    private String fullName;
    @Size(min=10, max=15, message="S\u1ed1 \u0111i\u1ec7n tho\u1ea1i t\u1eeb 10-15 k\u00fd t\u1ef1")
    private @Size(min=10, max=15, message="S\u1ed1 \u0111i\u1ec7n tho\u1ea1i t\u1eeb 10-15 k\u00fd t\u1ef1") String phoneNumber;
    private String position;
    private String roleCode;

    @Generated
    public UpdateUserRequest() {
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
    public String getPosition() {
        return this.position;
    }

    @Generated
    public String getRoleCode() {
        return this.roleCode;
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
    public void setPosition(String position) {
        this.position = position;
    }

    @Generated
    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpdateUserRequest)) {
            return false;
        }
        UpdateUserRequest other = (UpdateUserRequest)o;
        if (!other.canEqual(this)) {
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
        String this$position = this.getPosition();
        String other$position = other.getPosition();
        if (this$position == null ? other$position != null : !this$position.equals(other$position)) {
            return false;
        }
        String this$roleCode = this.getRoleCode();
        String other$roleCode = other.getRoleCode();
        return !(this$roleCode == null ? other$roleCode != null : !this$roleCode.equals(other$roleCode));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UpdateUserRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $phoneNumber = this.getPhoneNumber();
        result = result * 59 + ($phoneNumber == null ? 43 : $phoneNumber.hashCode());
        String $position = this.getPosition();
        result = result * 59 + ($position == null ? 43 : $position.hashCode());
        String $roleCode = this.getRoleCode();
        result = result * 59 + ($roleCode == null ? 43 : $roleCode.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UpdateUserRequest(fullName=" + this.getFullName() + ", phoneNumber=" + this.getPhoneNumber() + ", position=" + this.getPosition() + ", roleCode=" + this.getRoleCode() + ")";
    }
}

