/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.example.be.application.dto.ReferredUserDto;
import java.util.List;
import lombok.Generated;

public class ReferralDataResponse {
    private String myReferralCode;
    private String referralLink;
    private int totalReferred;
    private List<ReferredUserDto> referredUsers;

    @Generated
    ReferralDataResponse(String myReferralCode, String referralLink, int totalReferred, List<ReferredUserDto> referredUsers) {
        this.myReferralCode = myReferralCode;
        this.referralLink = referralLink;
        this.totalReferred = totalReferred;
        this.referredUsers = referredUsers;
    }

    @Generated
    public static ReferralDataResponseBuilder builder() {
        return new ReferralDataResponseBuilder();
    }

    @Generated
    public String getMyReferralCode() {
        return this.myReferralCode;
    }

    @Generated
    public String getReferralLink() {
        return this.referralLink;
    }

    @Generated
    public int getTotalReferred() {
        return this.totalReferred;
    }

    @Generated
    public List<ReferredUserDto> getReferredUsers() {
        return this.referredUsers;
    }

    @Generated
    public void setMyReferralCode(String myReferralCode) {
        this.myReferralCode = myReferralCode;
    }

    @Generated
    public void setReferralLink(String referralLink) {
        this.referralLink = referralLink;
    }

    @Generated
    public void setTotalReferred(int totalReferred) {
        this.totalReferred = totalReferred;
    }

    @Generated
    public void setReferredUsers(List<ReferredUserDto> referredUsers) {
        this.referredUsers = referredUsers;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ReferralDataResponse)) {
            return false;
        }
        ReferralDataResponse other = (ReferralDataResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getTotalReferred() != other.getTotalReferred()) {
            return false;
        }
        String this$myReferralCode = this.getMyReferralCode();
        String other$myReferralCode = other.getMyReferralCode();
        if (this$myReferralCode == null ? other$myReferralCode != null : !this$myReferralCode.equals(other$myReferralCode)) {
            return false;
        }
        String this$referralLink = this.getReferralLink();
        String other$referralLink = other.getReferralLink();
        if (this$referralLink == null ? other$referralLink != null : !this$referralLink.equals(other$referralLink)) {
            return false;
        }
        List<ReferredUserDto> this$referredUsers = this.getReferredUsers();
        List<ReferredUserDto> other$referredUsers = other.getReferredUsers();
        return !(this$referredUsers == null ? other$referredUsers != null : !((Object)this$referredUsers).equals(other$referredUsers));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ReferralDataResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getTotalReferred();
        String $myReferralCode = this.getMyReferralCode();
        result = result * 59 + ($myReferralCode == null ? 43 : $myReferralCode.hashCode());
        String $referralLink = this.getReferralLink();
        result = result * 59 + ($referralLink == null ? 43 : $referralLink.hashCode());
        List<ReferredUserDto> $referredUsers = this.getReferredUsers();
        result = result * 59 + ($referredUsers == null ? 43 : ((Object)$referredUsers).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ReferralDataResponse(myReferralCode=" + this.getMyReferralCode() + ", referralLink=" + this.getReferralLink() + ", totalReferred=" + this.getTotalReferred() + ", referredUsers=" + String.valueOf(this.getReferredUsers()) + ")";
    }

    @Generated
    public static class ReferralDataResponseBuilder {
        @Generated
        private String myReferralCode;
        @Generated
        private String referralLink;
        @Generated
        private int totalReferred;
        @Generated
        private List<ReferredUserDto> referredUsers;

        @Generated
        ReferralDataResponseBuilder() {
        }

        @Generated
        public ReferralDataResponseBuilder myReferralCode(String myReferralCode) {
            this.myReferralCode = myReferralCode;
            return this;
        }

        @Generated
        public ReferralDataResponseBuilder referralLink(String referralLink) {
            this.referralLink = referralLink;
            return this;
        }

        @Generated
        public ReferralDataResponseBuilder totalReferred(int totalReferred) {
            this.totalReferred = totalReferred;
            return this;
        }

        @Generated
        public ReferralDataResponseBuilder referredUsers(List<ReferredUserDto> referredUsers) {
            this.referredUsers = referredUsers;
            return this;
        }

        @Generated
        public ReferralDataResponse build() {
            return new ReferralDataResponse(this.myReferralCode, this.referralLink, this.totalReferred, this.referredUsers);
        }

        @Generated
        public String toString() {
            return "ReferralDataResponse.ReferralDataResponseBuilder(myReferralCode=" + this.myReferralCode + ", referralLink=" + this.referralLink + ", totalReferred=" + this.totalReferred + ", referredUsers=" + String.valueOf(this.referredUsers) + ")";
        }
    }
}

