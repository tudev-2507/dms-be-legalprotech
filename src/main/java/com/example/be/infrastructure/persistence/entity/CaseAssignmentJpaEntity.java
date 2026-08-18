/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import com.example.be.infrastructure.persistence.entity.LegalCaseJpaEntity;
import com.example.be.infrastructure.persistence.entity.UserJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name="case_assignments")
public class CaseAssignmentJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="case_id", nullable=false)
    private LegalCaseJpaEntity legalCase;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="assignee_id", nullable=false)
    private UserJpaEntity assignee;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="assigner_id", nullable=false)
    private UserJpaEntity assigner;
    @Column(name="role_in_case", nullable=false)
    private String roleInCase;
    @Column(columnDefinition="TEXT")
    private String note;
    @Column(name="commission_percent")
    private Double commissionPercent;
    @CreationTimestamp
    @Column(name="created_at", nullable=false, updatable=false)
    private OffsetDateTime createdAt;

    @Generated
    public static CaseAssignmentJpaEntityBuilder builder() {
        return new CaseAssignmentJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public LegalCaseJpaEntity getLegalCase() {
        return this.legalCase;
    }

    @Generated
    public UserJpaEntity getAssignee() {
        return this.assignee;
    }

    @Generated
    public UserJpaEntity getAssigner() {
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
    public void setLegalCase(LegalCaseJpaEntity legalCase) {
        this.legalCase = legalCase;
    }

    @Generated
    public void setAssignee(UserJpaEntity assignee) {
        this.assignee = assignee;
    }

    @Generated
    public void setAssigner(UserJpaEntity assigner) {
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
        if (!(o instanceof CaseAssignmentJpaEntity)) {
            return false;
        }
        CaseAssignmentJpaEntity other = (CaseAssignmentJpaEntity)o;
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
        LegalCaseJpaEntity this$legalCase = this.getLegalCase();
        LegalCaseJpaEntity other$legalCase = other.getLegalCase();
        if (this$legalCase == null ? other$legalCase != null : !((Object)this$legalCase).equals(other$legalCase)) {
            return false;
        }
        UserJpaEntity this$assignee = this.getAssignee();
        UserJpaEntity other$assignee = other.getAssignee();
        if (this$assignee == null ? other$assignee != null : !((Object)this$assignee).equals(other$assignee)) {
            return false;
        }
        UserJpaEntity this$assigner = this.getAssigner();
        UserJpaEntity other$assigner = other.getAssigner();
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
        return other instanceof CaseAssignmentJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Double $commissionPercent = this.getCommissionPercent();
        result = result * 59 + ($commissionPercent == null ? 43 : ((Object)$commissionPercent).hashCode());
        LegalCaseJpaEntity $legalCase = this.getLegalCase();
        result = result * 59 + ($legalCase == null ? 43 : ((Object)$legalCase).hashCode());
        UserJpaEntity $assignee = this.getAssignee();
        result = result * 59 + ($assignee == null ? 43 : ((Object)$assignee).hashCode());
        UserJpaEntity $assigner = this.getAssigner();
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
        return "CaseAssignmentJpaEntity(id=" + this.getId() + ", legalCase=" + String.valueOf(this.getLegalCase()) + ", assignee=" + String.valueOf(this.getAssignee()) + ", assigner=" + String.valueOf(this.getAssigner()) + ", roleInCase=" + this.getRoleInCase() + ", note=" + this.getNote() + ", commissionPercent=" + this.getCommissionPercent() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public CaseAssignmentJpaEntity() {
    }

    @Generated
    public CaseAssignmentJpaEntity(Long id, LegalCaseJpaEntity legalCase, UserJpaEntity assignee, UserJpaEntity assigner, String roleInCase, String note, Double commissionPercent, OffsetDateTime createdAt) {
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
    public static class CaseAssignmentJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private LegalCaseJpaEntity legalCase;
        @Generated
        private UserJpaEntity assignee;
        @Generated
        private UserJpaEntity assigner;
        @Generated
        private String roleInCase;
        @Generated
        private String note;
        @Generated
        private Double commissionPercent;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        CaseAssignmentJpaEntityBuilder() {
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder legalCase(LegalCaseJpaEntity legalCase) {
            this.legalCase = legalCase;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder assignee(UserJpaEntity assignee) {
            this.assignee = assignee;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder assigner(UserJpaEntity assigner) {
            this.assigner = assigner;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder roleInCase(String roleInCase) {
            this.roleInCase = roleInCase;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder note(String note) {
            this.note = note;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder commissionPercent(Double commissionPercent) {
            this.commissionPercent = commissionPercent;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public CaseAssignmentJpaEntity build() {
            return new CaseAssignmentJpaEntity(this.id, this.legalCase, this.assignee, this.assigner, this.roleInCase, this.note, this.commissionPercent, this.createdAt);
        }

        @Generated
        public String toString() {
            return "CaseAssignmentJpaEntity.CaseAssignmentJpaEntityBuilder(id=" + this.id + ", legalCase=" + String.valueOf(this.legalCase) + ", assignee=" + String.valueOf(this.assignee) + ", assigner=" + String.valueOf(this.assigner) + ", roleInCase=" + this.roleInCase + ", note=" + this.note + ", commissionPercent=" + this.commissionPercent + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

