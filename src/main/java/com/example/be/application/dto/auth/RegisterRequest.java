/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.Pattern
 *  jakarta.validation.constraints.Size
 *  lombok.Generated
 */
package com.example.be.application.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Generated;

public class RegisterRequest {
    @NotBlank(message="H\u1ecd v\u00e0 t\u00ean kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Size(max=150, message="H\u1ecd v\u00e0 t\u00ean kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 150 k\u00fd t\u1ef1")
    private @NotBlank(message="H\u1ecd v\u00e0 t\u00ean kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Size(max=150, message="H\u1ecd v\u00e0 t\u00ean kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 150 k\u00fd t\u1ef1") String fullName;
    @NotBlank(message="Email kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Email(message="Email kh\u00f4ng \u0111\u00fang \u0111\u1ecbnh d\u1ea1ng")
    @Size(max=254, message="Email kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 254 k\u00fd t\u1ef1")
    private @NotBlank(message="Email kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Email(message="Email kh\u00f4ng \u0111\u00fang \u0111\u1ecbnh d\u1ea1ng") @Size(max=254, message="Email kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 254 k\u00fd t\u1ef1") String workEmail;
    @NotBlank(message="Ch\u1ee9c v\u1ee5 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Size(max=120, message="Ch\u1ee9c v\u1ee5 kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 120 k\u00fd t\u1ef1")
    private @NotBlank(message="Ch\u1ee9c v\u1ee5 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Size(max=120, message="Ch\u1ee9c v\u1ee5 kh\u00f4ng \u0111\u01b0\u1ee3c v\u01b0\u1ee3t qu\u00e1 120 k\u00fd t\u1ef1") String position;
    @NotBlank(message="S\u1ed1 \u0111i\u1ec7n tho\u1ea1i kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Pattern(regexp="^0\\d{8,14}$", message="S\u1ed1 \u0111i\u1ec7n tho\u1ea1i ph\u1ea3i b\u1eaft \u0111\u1ea7u b\u1eb1ng 0 v\u00e0 c\u00f3 t\u1eeb 9 \u0111\u1ebfn 15 ch\u1eef s\u1ed1")
    private @NotBlank(message="S\u1ed1 \u0111i\u1ec7n tho\u1ea1i kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Pattern(regexp="^0\\d{8,14}$", message="S\u1ed1 \u0111i\u1ec7n tho\u1ea1i ph\u1ea3i b\u1eaft \u0111\u1ea7u b\u1eb1ng 0 v\u00e0 c\u00f3 t\u1eeb 9 \u0111\u1ebfn 15 ch\u1eef s\u1ed1") String phoneNumber;
    @NotBlank(message="M\u1eadt kh\u1ea9u kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Size(min=8, max=72, message="M\u1eadt kh\u1ea9u ph\u1ea3i c\u00f3 t\u1eeb 8 \u0111\u1ebfn 72 k\u00fd t\u1ef1")
    private @NotBlank(message="M\u1eadt kh\u1ea9u kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Size(min=8, max=72, message="M\u1eadt kh\u1ea9u ph\u1ea3i c\u00f3 t\u1eeb 8 \u0111\u1ebfn 72 k\u00fd t\u1ef1") String password;
    @NotBlank(message="M\u1eadt kh\u1ea9u x\u00e1c nh\u1eadn kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Size(min=8, max=72, message="M\u1eadt kh\u1ea9u x\u00e1c nh\u1eadn ph\u1ea3i c\u00f3 t\u1eeb 8 \u0111\u1ebfn 72 k\u00fd t\u1ef1")
    private @NotBlank(message="M\u1eadt kh\u1ea9u x\u00e1c nh\u1eadn kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Size(min=8, max=72, message="M\u1eadt kh\u1ea9u x\u00e1c nh\u1eadn ph\u1ea3i c\u00f3 t\u1eeb 8 \u0111\u1ebfn 72 k\u00fd t\u1ef1") String confirmPassword;
    private String invitedByCode;
    @NotBlank(message="Vai tr\u00f2 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotBlank(message="Vai tr\u00f2 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") String role;

    @Generated
    public RegisterRequest() {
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
    public String getPassword() {
        return this.password;
    }

    @Generated
    public String getConfirmPassword() {
        return this.confirmPassword;
    }

    @Generated
    public String getInvitedByCode() {
        return this.invitedByCode;
    }

    @Generated
    public String getRole() {
        return this.role;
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
    public void setPassword(String password) {
        this.password = password;
    }

    @Generated
    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    @Generated
    public void setInvitedByCode(String invitedByCode) {
        this.invitedByCode = invitedByCode;
    }

    @Generated
    public void setRole(String role) {
        this.role = role;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest other = (RegisterRequest)o;
        if (!other.canEqual(this)) {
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
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$confirmPassword = this.getConfirmPassword();
        String other$confirmPassword = other.getConfirmPassword();
        if (this$confirmPassword == null ? other$confirmPassword != null : !this$confirmPassword.equals(other$confirmPassword)) {
            return false;
        }
        String this$invitedByCode = this.getInvitedByCode();
        String other$invitedByCode = other.getInvitedByCode();
        if (this$invitedByCode == null ? other$invitedByCode != null : !this$invitedByCode.equals(other$invitedByCode)) {
            return false;
        }
        String this$role = this.getRole();
        String other$role = other.getRole();
        return !(this$role == null ? other$role != null : !this$role.equals(other$role));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof RegisterRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $workEmail = this.getWorkEmail();
        result = result * 59 + ($workEmail == null ? 43 : $workEmail.hashCode());
        String $position = this.getPosition();
        result = result * 59 + ($position == null ? 43 : $position.hashCode());
        String $phoneNumber = this.getPhoneNumber();
        result = result * 59 + ($phoneNumber == null ? 43 : $phoneNumber.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $confirmPassword = this.getConfirmPassword();
        result = result * 59 + ($confirmPassword == null ? 43 : $confirmPassword.hashCode());
        String $invitedByCode = this.getInvitedByCode();
        result = result * 59 + ($invitedByCode == null ? 43 : $invitedByCode.hashCode());
        String $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : $role.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "RegisterRequest(fullName=" + this.getFullName() + ", workEmail=" + this.getWorkEmail() + ", position=" + this.getPosition() + ", phoneNumber=" + this.getPhoneNumber() + ", password=" + this.getPassword() + ", confirmPassword=" + this.getConfirmPassword() + ", invitedByCode=" + this.getInvitedByCode() + ", role=" + this.getRole() + ")";
    }
}

