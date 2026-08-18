/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.User;
import java.time.OffsetDateTime;
import lombok.Generated;

public class CaseAssignment {
    private Long id;
    private LegalCase legalCase;
    private User assignee;
    private User assigner;
    private String roleInCase;
    private String note;
    private Double commissionPercent;
    private OffsetDateTime createdAt;

    @Generated
    public static CaseAssignmentBuilder builder() {
        return new CaseAssignmentBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public LegalCase getLegalCase() {
        return this.legalCase;
    }

    @Generated
    public User getAssignee() {
        return this.assignee;
    }

    @Generated
    public User getAssigner() {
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
    public void setLegalCase(LegalCase legalCase) {
        this.legalCase = legalCase;
    }

    @Generated
    public void setAssignee(User assignee) {
        this.assignee = assignee;
    }

    @Generated
    public void setAssigner(User assigner) {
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
        if (!(o instanceof CaseAssignment)) {
            return false;
        }
        CaseAssignment other = (CaseAssignment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Double this$commissionPercent = this.getCommissionPercent();
        Double other$commissionPercent = other.getCommissionPercent();
        if (this$commissionPercent == null ? other$commissionPercent != null : !((Object)this$commissionPercent).equals(other$commissionPercent)) {
            return false;
        }
        LegalCase this$legalCase = this.getLegalCase();
        LegalCase other$legalCase = other.getLegalCase();
        if (this$legalCase == null ? other$legalCase != null : !((Object)this$legalCase).equals(other$legalCase)) {
            return false;
        }
        User this$assignee = this.getAssignee();
        User other$assignee = other.getAssignee();
        if (this$assignee == null ? other$assignee != null : !((Object)this$assignee).equals(other$assignee)) {
            return false;
        }
        User this$assigner = this.getAssigner();
        User other$assigner = other.getAssigner();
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
        return other instanceof CaseAssignment;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Double $commissionPercent = this.getCommissionPercent();
        result = result * 59 + ($commissionPercent == null ? 43 : ((Object)$commissionPercent).hashCode());
        LegalCase $legalCase = this.getLegalCase();
        result = result * 59 + ($legalCase == null ? 43 : ((Object)$legalCase).hashCode());
        User $assignee = this.getAssignee();
        result = result * 59 + ($assignee == null ? 43 : ((Object)$assignee).hashCode());
        User $assigner = this.getAssigner();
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
        return "CaseAssignment(id=" + this.getId() + ", legalCase=" + String.valueOf(this.getLegalCase()) + ", assignee=" + String.valueOf(this.getAssignee()) + ", assigner=" + String.valueOf(this.getAssigner()) + ", roleInCase=" + this.getRoleInCase() + ", note=" + this.getNote() + ", commissionPercent=" + this.getCommissionPercent() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public CaseAssignment() {
    }

    @Generated
    public CaseAssignment(Long id, LegalCase legalCase, User assignee, User assigner, String roleInCase, String note, Double commissionPercent, OffsetDateTime createdAt) {
        this.id = id;
        this.legalCase = legalCase;
        this.assignee = assignee;
        this.assigner = assigner;
        this.roleInCase = roleInCase;
        this.note = note;
        this.commissionPercent = commissionPercent;
        this.createdAt = createdAt;
    }

    @Generated
    public static class CaseAssignmentBuilder {
        @Generated
        private Long id;
        @Generated
        private LegalCase legalCase;
        @Generated
        private User assignee;
        @Generated
        private User assigner;
        @Generated
        private String roleInCase;
        @Generated
        private String note;
        @Generated
        private Double commissionPercent;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        CaseAssignmentBuilder() {
        }

        @Generated
        public CaseAssignmentBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder legalCase(LegalCase legalCase) {
            this.legalCase = legalCase;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder assignee(User assignee) {
            this.assignee = assignee;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder assigner(User assigner) {
            this.assigner = assigner;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder roleInCase(String roleInCase) {
            this.roleInCase = roleInCase;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder note(String note) {
            this.note = note;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder commissionPercent(Double commissionPercent) {
            this.commissionPercent = commissionPercent;
            return this;
        }

        @Generated
        public CaseAssignmentBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public CaseAssignment build() {
            return new CaseAssignment(this.id, this.legalCase, this.assignee, this.assigner, this.roleInCase, this.note, this.commissionPercent, this.createdAt);
        }

        @Generated
        public String toString() {
            return "CaseAssignment.CaseAssignmentBuilder(id=" + this.id + ", legalCase=" + String.valueOf(this.legalCase) + ", assignee=" + String.valueOf(this.assignee) + ", assigner=" + String.valueOf(this.assigner) + ", roleInCase=" + this.roleInCase + ", note=" + this.note + ", commissionPercent=" + this.commissionPercent + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

