/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.example.be.application.dto.StaffUserDto;
import java.time.OffsetDateTime;
import lombok.Generated;

public class CaseAssignmentResponse {
    private Long id;
    private Long legalCaseId;
    private StaffUserDto assignee;
    private StaffUserDto assigner;
    private String roleInCase;
    private String note;
    private Double commissionPercent;
    private OffsetDateTime createdAt;

    @Generated
    public static CaseAssignmentResponseBuilder builder() {
        return new CaseAssignmentResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getLegalCaseId() {
        return this.legalCaseId;
    }

    @Generated
    public StaffUserDto getAssignee() {
        return this.assignee;
    }

    @Generated
    public StaffUserDto getAssigner() {
        return this.assigner;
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
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setLegalCaseId(Long legalCaseId) {
        this.legalCaseId = legalCaseId;
    }

    @Generated
    public void setAssignee(StaffUserDto assignee) {
        this.assignee = assignee;
    }

    @Generated
    public void setAssigner(StaffUserDto assigner) {
        this.assigner = assigner;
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
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CaseAssignmentResponse)) {
            return false;
        }
        CaseAssignmentResponse other = (CaseAssignmentResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$legalCaseId = this.getLegalCaseId();
        Long other$legalCaseId = other.getLegalCaseId();
        if (this$legalCaseId == null ? other$legalCaseId != null : !((Object)this$legalCaseId).equals(other$legalCaseId)) {
            return false;
        }
        Double this$commissionPercent = this.getCommissionPercent();
        Double other$commissionPercent = other.getCommissionPercent();
        if (this$commissionPercent == null ? other$commissionPercent != null : !((Object)this$commissionPercent).equals(other$commissionPercent)) {
            return false;
        }
        StaffUserDto this$assignee = this.getAssignee();
        StaffUserDto other$assignee = other.getAssignee();
        if (this$assignee == null ? other$assignee != null : !((Object)this$assignee).equals(other$assignee)) {
            return false;
        }
        StaffUserDto this$assigner = this.getAssigner();
        StaffUserDto other$assigner = other.getAssigner();
        if (this$assigner == null ? other$assigner != null : !((Object)this$assigner).equals(other$assigner)) {
            return false;
        }
        String this$roleInCase = this.getRoleInCase();
        String other$roleInCase = other.getRoleInCase();
        if (this$roleInCase == null ? other$roleInCase != null : !this$roleInCase.equals(other$roleInCase)) {
            return false;
        }
        String this$note = this.getNote();
        String other$note = other.getNote();
        if (this$note == null ? other$note != null : !this$note.equals(other$note)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CaseAssignmentResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        Double $commissionPercent = this.getCommissionPercent();
        result = result * 59 + ($commissionPercent == null ? 43 : ((Object)$commissionPercent).hashCode());
        StaffUserDto $assignee = this.getAssignee();
        result = result * 59 + ($assignee == null ? 43 : ((Object)$assignee).hashCode());
        StaffUserDto $assigner = this.getAssigner();
        result = result * 59 + ($assigner == null ? 43 : ((Object)$assigner).hashCode());
        String $roleInCase = this.getRoleInCase();
        result = result * 59 + ($roleInCase == null ? 43 : $roleInCase.hashCode());
        String $note = this.getNote();
        result = result * 59 + ($note == null ? 43 : $note.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CaseAssignmentResponse(id=" + this.getId() + ", legalCaseId=" + this.getLegalCaseId() + ", assignee=" + String.valueOf(this.getAssignee()) + ", assigner=" + String.valueOf(this.getAssigner()) + ", roleInCase=" + this.getRoleInCase() + ", note=" + this.getNote() + ", commissionPercent=" + this.getCommissionPercent() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public CaseAssignmentResponse() {
    }

    @Generated
    public CaseAssignmentResponse(Long id, Long legalCaseId, StaffUserDto assignee, StaffUserDto assigner, String roleInCase, String note, Double commissionPercent, OffsetDateTime createdAt) {
        this.id = id;
        this.legalCaseId = legalCaseId;
        this.assignee = assignee;
        this.assigner = assigner;
        this.roleInCase = roleInCase;
        this.note = note;
        this.commissionPercent = commissionPercent;
        this.createdAt = createdAt;
    }

    @Generated
    public static class CaseAssignmentResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private Long legalCaseId;
        @Generated
        private StaffUserDto assignee;
        @Generated
        private StaffUserDto assigner;
        @Generated
        private String roleInCase;
        @Generated
        private String note;
        @Generated
        private Double commissionPercent;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        CaseAssignmentResponseBuilder() {
        }

        @Generated
        public CaseAssignmentResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder assignee(StaffUserDto assignee) {
            this.assignee = assignee;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder assigner(StaffUserDto assigner) {
            this.assigner = assigner;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder roleInCase(String roleInCase) {
            this.roleInCase = roleInCase;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder note(String note) {
            this.note = note;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder commissionPercent(Double commissionPercent) {
            this.commissionPercent = commissionPercent;
            return this;
        }

        @Generated
        public CaseAssignmentResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public CaseAssignmentResponse build() {
            return new CaseAssignmentResponse(this.id, this.legalCaseId, this.assignee, this.assigner, this.roleInCase, this.note, this.commissionPercent, this.createdAt);
        }

        @Generated
        public String toString() {
            return "CaseAssignmentResponse.CaseAssignmentResponseBuilder(id=" + this.id + ", legalCaseId=" + this.legalCaseId + ", assignee=" + String.valueOf(this.assignee) + ", assigner=" + String.valueOf(this.assigner) + ", roleInCase=" + this.roleInCase + ", note=" + this.note + ", commissionPercent=" + this.commissionPercent + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

