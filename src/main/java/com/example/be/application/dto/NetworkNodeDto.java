/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.util.List;
import lombok.Generated;

public class NetworkNodeDto {
    private Long id;
    private String fullName;
    private String email;
    private String roleCode;
    private String referralCode;
    private List<NetworkNodeDto> children;

    @Generated
    public static NetworkNodeDtoBuilder builder() {
        return new NetworkNodeDtoBuilder();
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
    public String getEmail() {
        return this.email;
    }

    @Generated
    public String getRoleCode() {
        return this.roleCode;
    }

    @Generated
    public String getReferralCode() {
        return this.referralCode;
    }

    @Generated
    public List<NetworkNodeDto> getChildren() {
        return this.children;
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
    public void setEmail(String email) {
        this.email = email;
    }

    @Generated
    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }

    @Generated
    public void setReferralCode(String referralCode) {
        this.referralCode = referralCode;
    }

    @Generated
    public void setChildren(List<NetworkNodeDto> children) {
        this.children = children;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof NetworkNodeDto)) {
            return false;
        }
        NetworkNodeDto other = (NetworkNodeDto)o;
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
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$roleCode = this.getRoleCode();
        String other$roleCode = other.getRoleCode();
        if (this$roleCode == null ? other$roleCode != null : !this$roleCode.equals(other$roleCode)) {
            return false;
        }
        String this$referralCode = this.getReferralCode();
        String other$referralCode = other.getReferralCode();
        if (this$referralCode == null ? other$referralCode != null : !this$referralCode.equals(other$referralCode)) {
            return false;
        }
        List<NetworkNodeDto> this$children = this.getChildren();
        List<NetworkNodeDto> other$children = other.getChildren();
        return !(this$children == null ? other$children != null : !((Object)this$children).equals(other$children));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof NetworkNodeDto;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $roleCode = this.getRoleCode();
        result = result * 59 + ($roleCode == null ? 43 : $roleCode.hashCode());
        String $referralCode = this.getReferralCode();
        result = result * 59 + ($referralCode == null ? 43 : $referralCode.hashCode());
        List<NetworkNodeDto> $children = this.getChildren();
        result = result * 59 + ($children == null ? 43 : ((Object)$children).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "NetworkNodeDto(id=" + this.getId() + ", fullName=" + this.getFullName() + ", email=" + this.getEmail() + ", roleCode=" + this.getRoleCode() + ", referralCode=" + this.getReferralCode() + ", children=" + String.valueOf(this.getChildren()) + ")";
    }

    @Generated
    public NetworkNodeDto() {
    }

    @Generated
    public NetworkNodeDto(Long id, String fullName, String email, String roleCode, String referralCode, List<NetworkNodeDto> children) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.roleCode = roleCode;
        this.referralCode = referralCode;
        this.children = children;
    }

    @Generated
    public static class NetworkNodeDtoBuilder {
        @Generated
        private Long id;
        @Generated
        private String fullName;
        @Generated
        private String email;
        @Generated
        private String roleCode;
        @Generated
        private String referralCode;
        @Generated
        private List<NetworkNodeDto> children;

        @Generated
        NetworkNodeDtoBuilder() {
        }

        @Generated
        public NetworkNodeDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public NetworkNodeDtoBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        @Generated
        public NetworkNodeDtoBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Generated
        public NetworkNodeDtoBuilder roleCode(String roleCode) {
            this.roleCode = roleCode;
            return this;
        }

        @Generated
        public NetworkNodeDtoBuilder referralCode(String referralCode) {
            this.referralCode = referralCode;
            return this;
        }

        @Generated
        public NetworkNodeDtoBuilder children(List<NetworkNodeDto> children) {
            this.children = children;
            return this;
        }

        @Generated
        public NetworkNodeDto build() {
            return new NetworkNodeDto(this.id, this.fullName, this.email, this.roleCode, this.referralCode, this.children);
        }

        @Generated
        public String toString() {
            return "NetworkNodeDto.NetworkNodeDtoBuilder(id=" + this.id + ", fullName=" + this.fullName + ", email=" + this.email + ", roleCode=" + this.roleCode + ", referralCode=" + this.referralCode + ", children=" + String.valueOf(this.children) + ")";
        }
    }
}

