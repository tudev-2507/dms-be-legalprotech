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
 *  org.hibernate.annotations.UpdateTimestamp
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
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="reminders")
public class ReminderJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    private UserJpaEntity user;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="legal_case_id", nullable=false)
    private LegalCaseJpaEntity legalCase;
    @Column(nullable=false)
    private OffsetDateTime deadline;
    @Column(columnDefinition="TEXT")
    private String note;
    @Column(nullable=false)
    private boolean isCompleted;
    @CreationTimestamp
    @Column(updatable=false)
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    private OffsetDateTime updatedAt;

    @Generated
    private static boolean $default$isCompleted() {
        return false;
    }

    @Generated
    public static ReminderJpaEntityBuilder builder() {
        return new ReminderJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public UserJpaEntity getUser() {
        return this.user;
    }

    @Generated
    public LegalCaseJpaEntity getLegalCase() {
        return this.legalCase;
    }

    @Generated
    public OffsetDateTime getDeadline() {
        return this.deadline;
    }

    @Generated
    public String getNote() {
        return this.note;
    }

    @Generated
    public boolean isCompleted() {
        return this.isCompleted;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setUser(UserJpaEntity user) {
        this.user = user;
    }

    @Generated
    public void setLegalCase(LegalCaseJpaEntity legalCase) {
        this.legalCase = legalCase;
    }

    @Generated
    public void setDeadline(OffsetDateTime deadline) {
        this.deadline = deadline;
    }

    @Generated
    public void setNote(String note) {
        this.note = note;
    }

    @Generated
    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ReminderJpaEntity)) {
            return false;
        }
        ReminderJpaEntity other = (ReminderJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isCompleted() != other.isCompleted()) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        UserJpaEntity this$user = this.getUser();
        UserJpaEntity other$user = other.getUser();
        if (this$user == null ? other$user != null : !((Object)this$user).equals(other$user)) {
            return false;
        }
        LegalCaseJpaEntity this$legalCase = this.getLegalCase();
        LegalCaseJpaEntity other$legalCase = other.getLegalCase();
        if (this$legalCase == null ? other$legalCase != null : !((Object)this$legalCase).equals(other$legalCase)) {
            return false;
        }
        OffsetDateTime this$deadline = this.getDeadline();
        OffsetDateTime other$deadline = other.getDeadline();
        if (this$deadline == null ? other$deadline != null : !((Object)this$deadline).equals(other$deadline)) {
            return false;
        }
        String this$note = this.getNote();
        String other$note = other.getNote();
        if (this$note == null ? other$note != null : !this$note.equals(other$note)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        OffsetDateTime this$updatedAt = this.getUpdatedAt();
        OffsetDateTime other$updatedAt = other.getUpdatedAt();
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ReminderJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCompleted() ? 79 : 97);
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        UserJpaEntity $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : ((Object)$user).hashCode());
        LegalCaseJpaEntity $legalCase = this.getLegalCase();
        result = result * 59 + ($legalCase == null ? 43 : ((Object)$legalCase).hashCode());
        OffsetDateTime $deadline = this.getDeadline();
        result = result * 59 + ($deadline == null ? 43 : ((Object)$deadline).hashCode());
        String $note = this.getNote();
        result = result * 59 + ($note == null ? 43 : $note.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ReminderJpaEntity(id=" + this.getId() + ", user=" + String.valueOf(this.getUser()) + ", legalCase=" + String.valueOf(this.getLegalCase()) + ", deadline=" + String.valueOf(this.getDeadline()) + ", note=" + this.getNote() + ", isCompleted=" + this.isCompleted() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public ReminderJpaEntity() {
        this.isCompleted = ReminderJpaEntity.$default$isCompleted();
    }

    @Generated
    public ReminderJpaEntity(Long id, UserJpaEntity user, LegalCaseJpaEntity legalCase, OffsetDateTime deadline, String note, boolean isCompleted, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.user = user;
        this.legalCase = legalCase;
        this.deadline = deadline;
        this.note = note;
        this.isCompleted = isCompleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class ReminderJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private UserJpaEntity user;
        @Generated
        private LegalCaseJpaEntity legalCase;
        @Generated
        private OffsetDateTime deadline;
        @Generated
        private String note;
        @Generated
        private boolean isCompleted$set;
        @Generated
        private boolean isCompleted$value;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        ReminderJpaEntityBuilder() {
        }

        @Generated
        public ReminderJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder user(UserJpaEntity user) {
            this.user = user;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder legalCase(LegalCaseJpaEntity legalCase) {
            this.legalCase = legalCase;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder deadline(OffsetDateTime deadline) {
            this.deadline = deadline;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder note(String note) {
            this.note = note;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder isCompleted(boolean isCompleted) {
            this.isCompleted$value = isCompleted;
            this.isCompleted$set = true;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ReminderJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public ReminderJpaEntity build() {
            boolean isCompleted$value = this.isCompleted$value;
            if (!this.isCompleted$set) {
                isCompleted$value = ReminderJpaEntity.$default$isCompleted();
            }
            return new ReminderJpaEntity(this.id, this.user, this.legalCase, this.deadline, this.note, isCompleted$value, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "ReminderJpaEntity.ReminderJpaEntityBuilder(id=" + this.id + ", user=" + String.valueOf(this.user) + ", legalCase=" + String.valueOf(this.legalCase) + ", deadline=" + String.valueOf(this.deadline) + ", note=" + this.note + ", isCompleted$value=" + this.isCompleted$value + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

