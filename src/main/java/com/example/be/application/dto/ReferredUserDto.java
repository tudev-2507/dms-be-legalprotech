/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.time.OffsetDateTime;
import lombok.Generated;

public class ReferredUserDto {
    private Long id;
    private String fullName;
    private String email;
    private String referralCode;
    private OffsetDateTime createdAt;

    @Generated
    ReferredUserDto(Long id, String fullName, String email, String referralCode, OffsetDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.referralCode = referralCode;
        this.createdAt = createdAt;
    }

    @Generated
    public static ReferredUserDtoBuilder builder() {
        return new ReferredUserDtoBuilder();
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
    public String getReferralCode() {
        return this.referralCode;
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
    public void setEmail(String email) {
        this.email = email;
    }

    @Generated
    public void setReferralCode(String referralCode) {
        this.referralCode = referralCode;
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
        if (!(o instanceof ReferredUserDto)) {
            return false;
        }
        ReferredUserDto other = (ReferredUserDto)o;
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
        String this$referralCode = this.getReferralCode();
        String other$referralCode = other.getReferralCode();
        if (this$referralCode == null ? other$referralCode != null : !this$referralCode.equals(other$referralCode)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ReferredUserDto;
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
        String $referralCode = this.getReferralCode();
        result = result * 59 + ($referralCode == null ? 43 : $referralCode.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ReferredUserDto(id=" + this.getId() + ", fullName=" + this.getFullName() + ", email=" + this.getEmail() + ", referralCode=" + this.getReferralCode() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public static class ReferredUserDtoBuilder {
        @Generated
        private Long id;
        @Generated
        private String fullName;
        @Generated
        private String email;
        @Generated
        private String referralCode;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ReferredUserDtoBuilder() {
        }

        @Generated
        public ReferredUserDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ReferredUserDtoBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        @Generated
        public ReferredUserDtoBuilder email(String email) {
            this.email = email;
            return this;
        }

        @Generated
        public ReferredUserDtoBuilder referralCode(String referralCode) {
            this.referralCode = referralCode;
            return this;
        }

        @Generated
        public ReferredUserDtoBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ReferredUserDto build() {
            return new ReferredUserDto(this.id, this.fullName, this.email, this.referralCode, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ReferredUserDto.ReferredUserDtoBuilder(id=" + this.id + ", fullName=" + this.fullName + ", email=" + this.email + ", referralCode=" + this.referralCode + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

