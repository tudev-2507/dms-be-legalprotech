/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.auth;

import lombok.Generated;

public class AuthResponse {
    private Long userId;
    private String accessToken;
    private long expiresIn;
    private String role;
    private String roleCode;
    private String fullName;
    private String email;

    @Generated
    public static AuthResponseBuilder builder() {
        return new AuthResponseBuilder();
    }

    @Generated
    public Long getUserId() {
        return this.userId;
    }

    @Generated
    public String getAccessToken() {
        return this.accessToken;
    }

    @Generated
    public long getExpiresIn() {
        return this.expiresIn;
    }

    @Generated
    public String getRole() {
        return this.role;
    }

    @Generated
    public String getRoleCode() {
        return this.roleCode;
    }

    @Generated
    public String getFullName() {
        return this.fullName;
    }

    @Generated
    public String getEmail() {
        return this.email;
    }

    @Generated
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Generated
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    @Generated
    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }

    @Generated
    public void setRole(String role) {
        this.role = role;
    }

    @Generated
    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    @Generated
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Generated
    public void setEmail(String email) {
        this.email = email;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AuthResponse)) {
            return false;
        }
        AuthResponse other = (AuthResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getExpiresIn() != other.getExpiresIn()) {
            return false;
        }
        Long this$userId = this.getUserId();
        Long other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !((Object)this$userId).equals(other$userId)) {
            return false;
        }
        String this$accessToken = this.getAccessToken();
        String other$accessToken = other.getAccessToken();
        if (this$accessToken == null ? other$accessToken != null : !this$accessToken.equals(other$accessToken)) {
            return false;
        }
        String this$role = this.getRole();
        String other$role = other.getRole();
        if (this$role == null ? other$role != null : !this$role.equals(other$role)) {
            return false;
        }
        String this$roleCode = this.getRoleCode();
        String other$roleCode = other.getRoleCode();
        if (this$roleCode == null ? other$roleCode != null : !this$roleCode.equals(other$roleCode)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        return !(this$email == null ? other$email != null : !this$email.equals(other$email));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AuthResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $expiresIn = this.getExpiresIn();
        result = result * 59 + (int)($expiresIn >>> 32 ^ $expiresIn);
        Long $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : ((Object)$userId).hashCode());
        String $accessToken = this.getAccessToken();
        result = result * 59 + ($accessToken == null ? 43 : $accessToken.hashCode());
        String $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : $role.hashCode());
        String $roleCode = this.getRoleCode();
        result = result * 59 + ($roleCode == null ? 43 : $roleCode.hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "AuthResponse(userId=" + this.getUserId() + ", accessToken=" + this.getAccessToken() + ", expiresIn=" + this.getExpiresIn() + ", role=" + this.getRole() + ", roleCode=" + this.getRoleCode() + ", fullName=" + this.getFullName() + ", email=" + this.getEmail() + ")";
    }

    @Generated
    public AuthResponse() {
    }

    @Generated
    public AuthResponse(Long userId, String accessToken, long expiresIn, String role, String roleCode, String fullName, String email) {
        this.userId = userId;
        this.accessToken = accessToken;
        this.expiresIn = expiresIn;
        this.role = role;
        this.roleCode = roleCode;
        this.fullName = fullName;
        this.email = email;
    }

    @Generated
    public static class AuthResponseBuilder {
        @Generated
        private Long userId;
        @Generated
        private String accessToken;
        @Generated
        private long expiresIn;
        @Generated
        private String role;
        @Generated
        private String roleCode;
        @Generated
        private String fullName;
        @Generated
        private String email;

        @Generated
        AuthResponseBuilder() {
        }

        @Generated
        public AuthResponseBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public AuthResponseBuilder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        @Generated
        public AuthResponseBuilder expiresIn(long expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        @Generated
        public AuthResponseBuilder role(String role) {
            this.role = role;
            return this;
        }

        @Generated
        public AuthResponseBuilder roleCode(String roleCode) {
            this.roleCode = roleCode;
            return this;
        }

        @Generated
        public AuthResponseBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        @Generated
        public AuthResponseBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Generated
        public AuthResponse build() {
            return new AuthResponse(this.userId, this.accessToken, this.expiresIn, this.role, this.roleCode, this.fullName, this.email);
        }

        @Generated
        public String toString() {
            return "AuthResponse.AuthResponseBuilder(userId=" + this.userId + ", accessToken=" + this.accessToken + ", expiresIn=" + this.expiresIn + ", role=" + this.role + ", roleCode=" + this.roleCode + ", fullName=" + this.fullName + ", email=" + this.email + ")";
        }
    }
}

