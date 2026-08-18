/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotNull
 *  lombok.Generated
 */
package com.example.be.application.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Generated;

public class CaseAssignmentRequest {
    @NotNull(message="ID nh\u00e2n s\u1ef1 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotNull(message="ID nh\u00e2n s\u1ef1 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") Long assigneeId;
    @NotNull(message="Vai tr\u00f2 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotNull(message="Vai tr\u00f2 kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") String roleInCase;
    private String note;
    @NotNull(message="Ph\u1ea7n tr\u0103m hoa h\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotNull(message="Ph\u1ea7n tr\u0103m hoa h\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") Double commissionPercent;

    @Generated
    public static CaseAssignmentRequestBuilder builder() {
        return new CaseAssignmentRequestBuilder();
    }

    @Generated
    public Long getAssigneeId() {
        return this.assigneeId;
    }

    @Generated
    public String getRoleInCase() {
        return this.roleInCase;
    }

    @Generated
    public String getNote() {
        return this.note;
    }

    @Generated
    public Double getCommissionPercent() {
        return this.commissionPercent;
    }

    @Generated
    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    @Generated
    public void setRoleInCase(String roleInCase) {
        this.roleInCase = roleInCase;
    }

    @Generated
    public void setNote(String note) {
        this.note = note;
    }

    @Generated
    public void setCommissionPercent(Double commissionPercent) {
        this.commissionPercent = commissionPercent;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CaseAssignmentRequest)) {
            return false;
        }
        CaseAssignmentRequest other = (CaseAssignmentRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$assigneeId = this.getAssigneeId();
        Long other$assigneeId = other.getAssigneeId();
        if (this$assigneeId == null ? other$assigneeId != null : !((Object)this$assigneeId).equals(other$assigneeId)) {
            return false;
        }
        Double this$commissionPercent = this.getCommissionPercent();
        Double other$commissionPercent = other.getCommissionPercent();
        if (this$commissionPercent == null ? other$commissionPercent != null : !((Object)this$commissionPercent).equals(other$commissionPercent)) {
            return false;
        }
        String this$roleInCase = this.getRoleInCase();
        String other$roleInCase = other.getRoleInCase();
        if (this$roleInCase == null ? other$roleInCase != null : !this$roleInCase.equals(other$roleInCase)) {
            return false;
        }
        String this$note = this.getNote();
        String other$note = other.getNote();
        return !(this$note == null ? other$note != null : !this$note.equals(other$note));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CaseAssignmentRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $assigneeId = this.getAssigneeId();
        result = result * 59 + ($assigneeId == null ? 43 : ((Object)$assigneeId).hashCode());
        Double $commissionPercent = this.getCommissionPercent();
        result = result * 59 + ($commissionPercent == null ? 43 : ((Object)$commissionPercent).hashCode());
        String $roleInCase = this.getRoleInCase();
        result = result * 59 + ($roleInCase == null ? 43 : $roleInCase.hashCode());
        String $note = this.getNote();
        result = result * 59 + ($note == null ? 43 : $note.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CaseAssignmentRequest(assigneeId=" + this.getAssigneeId() + ", roleInCase=" + this.getRoleInCase() + ", note=" + this.getNote() + ", commissionPercent=" + this.getCommissionPercent() + ")";
    }

    @Generated
    public CaseAssignmentRequest() {
    }

    @Generated
    public CaseAssignmentRequest(Long assigneeId, String roleInCase, String note, Double commissionPercent) {
        this.assigneeId = assigneeId;
        this.roleInCase = roleInCase;
        this.note = note;
        this.commissionPercent = commissionPercent;
    }

    @Generated
    public static class CaseAssignmentRequestBuilder {
        @Generated
        private Long assigneeId;
        @Generated
        private String roleInCase;
        @Generated
        private String note;
        @Generated
        private Double commissionPercent;

        @Generated
        CaseAssignmentRequestBuilder() {
        }

        @Generated
        public CaseAssignmentRequestBuilder assigneeId(Long assigneeId) {
            this.assigneeId = assigneeId;
            return this;
        }

        @Generated
        public CaseAssignmentRequestBuilder roleInCase(String roleInCase) {
            this.roleInCase = roleInCase;
            return this;
        }

        @Generated
        public CaseAssignmentRequestBuilder note(String note) {
            this.note = note;
            return this;
        }

        @Generated
        public CaseAssignmentRequestBuilder commissionPercent(Double commissionPercent) {
            this.commissionPercent = commissionPercent;
            return this;
        }

        @Generated
        public CaseAssignmentRequest build() {
            return new CaseAssignmentRequest(this.assigneeId, this.roleInCase, this.note, this.commissionPercent);
        }

        @Generated
        public String toString() {
            return "CaseAssignmentRequest.CaseAssignmentRequestBuilder(assigneeId=" + this.assigneeId + ", roleInCase=" + this.roleInCase + ", note=" + this.note + ", commissionPercent=" + this.commissionPercent + ")";
        }
    }
}

