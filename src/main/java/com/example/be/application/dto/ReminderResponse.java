/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.time.OffsetDateTime;
import lombok.Generated;

public class ReminderResponse {
    private Long id;
    private Long legalCaseId;
    private String legalCaseTitle;
    private OffsetDateTime deadline;
    private String note;
    private boolean isCompleted;
    private OffsetDateTime createdAt;

    @Generated
    ReminderResponse(Long id, Long legalCaseId, String legalCaseTitle, OffsetDateTime deadline, String note, boolean isCompleted, OffsetDateTime createdAt) {
        this.id = id;
        this.legalCaseId = legalCaseId;
        this.legalCaseTitle = legalCaseTitle;
        this.deadline = deadline;
        this.note = note;
        this.isCompleted = isCompleted;
        this.createdAt = createdAt;
    }

    @Generated
    public static ReminderResponseBuilder builder() {
        return new ReminderResponseBuilder();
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
    public String getLegalCaseTitle() {
        return this.legalCaseTitle;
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
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setLegalCaseId(Long legalCaseId) {
        this.legalCaseId = legalCaseId;
    }

    @Generated
    public void setLegalCaseTitle(String legalCaseTitle) {
        this.legalCaseTitle = legalCaseTitle;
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ReminderResponse)) {
            return false;
        }
        ReminderResponse other = (ReminderResponse)o;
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
        Long this$legalCaseId = this.getLegalCaseId();
        Long other$legalCaseId = other.getLegalCaseId();
        if (this$legalCaseId == null ? other$legalCaseId != null : !((Object)this$legalCaseId).equals(other$legalCaseId)) {
            return false;
        }
        String this$legalCaseTitle = this.getLegalCaseTitle();
        String other$legalCaseTitle = other.getLegalCaseTitle();
        if (this$legalCaseTitle == null ? other$legalCaseTitle != null : !this$legalCaseTitle.equals(other$legalCaseTitle)) {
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
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ReminderResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCompleted() ? 79 : 97);
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        String $legalCaseTitle = this.getLegalCaseTitle();
        result = result * 59 + ($legalCaseTitle == null ? 43 : $legalCaseTitle.hashCode());
        OffsetDateTime $deadline = this.getDeadline();
        result = result * 59 + ($deadline == null ? 43 : ((Object)$deadline).hashCode());
        String $note = this.getNote();
        result = result * 59 + ($note == null ? 43 : $note.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ReminderResponse(id=" + this.getId() + ", legalCaseId=" + this.getLegalCaseId() + ", legalCaseTitle=" + this.getLegalCaseTitle() + ", deadline=" + String.valueOf(this.getDeadline()) + ", note=" + this.getNote() + ", isCompleted=" + this.isCompleted() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public static class ReminderResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private Long legalCaseId;
        @Generated
        private String legalCaseTitle;
        @Generated
        private OffsetDateTime deadline;
        @Generated
        private String note;
        @Generated
        private boolean isCompleted;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        ReminderResponseBuilder() {
        }

        @Generated
        public ReminderResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ReminderResponseBuilder legalCaseId(Long legalCaseId) {
            this.legalCaseId = legalCaseId;
            return this;
        }

        @Generated
        public ReminderResponseBuilder legalCaseTitle(String legalCaseTitle) {
            this.legalCaseTitle = legalCaseTitle;
            return this;
        }

        @Generated
        public ReminderResponseBuilder deadline(OffsetDateTime deadline) {
            this.deadline = deadline;
            return this;
        }

        @Generated
        public ReminderResponseBuilder note(String note) {
            this.note = note;
            return this;
        }

        @Generated
        public ReminderResponseBuilder isCompleted(boolean isCompleted) {
            this.isCompleted = isCompleted;
            return this;
        }

        @Generated
        public ReminderResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ReminderResponse build() {
            return new ReminderResponse(this.id, this.legalCaseId, this.legalCaseTitle, this.deadline, this.note, this.isCompleted, this.createdAt);
        }

        @Generated
        public String toString() {
            return "ReminderResponse.ReminderResponseBuilder(id=" + this.id + ", legalCaseId=" + this.legalCaseId + ", legalCaseTitle=" + this.legalCaseTitle + ", deadline=" + String.valueOf(this.deadline) + ", note=" + this.note + ", isCompleted=" + this.isCompleted + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

