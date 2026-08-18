/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotNull
 *  jakarta.validation.constraints.Pattern
 *  lombok.Generated
 */
package com.example.be.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Generated;

public class ReminderRequest {
    @NotNull(message="Case ID kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotNull(message="Case ID kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") Long legalCaseId;
    @NotBlank(message="Th\u1eddi h\u1ea1n kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    @Pattern(regexp="^\\d{2}-\\d{2}-\\d{4}$", message="Th\u1eddi h\u1ea1n ph\u1ea3i \u0111\u00fang \u0111\u1ecbnh d\u1ea1ng dd-MM-yyyy")
    private @NotBlank(message="Th\u1eddi h\u1ea1n kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") @Pattern(regexp="^\\d{2}-\\d{2}-\\d{4}$", message="Th\u1eddi h\u1ea1n ph\u1ea3i \u0111\u00fang \u0111\u1ecbnh d\u1ea1ng dd-MM-yyyy") String deadline;
    private String note;

    @Generated
    public ReminderRequest() {
    }

    @Generated
    public Long getLegalCaseId() {
        return this.legalCaseId;
    }

    @Generated
    public String getDeadline() {
        return this.deadline;
    }

    @Generated
    public String getNote() {
        return this.note;
    }

    @Generated
    public void setLegalCaseId(Long legalCaseId) {
        this.legalCaseId = legalCaseId;
    }

    @Generated
    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    @Generated
    public void setNote(String note) {
        this.note = note;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ReminderRequest)) {
            return false;
        }
        ReminderRequest other = (ReminderRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$legalCaseId = this.getLegalCaseId();
        Long other$legalCaseId = other.getLegalCaseId();
        if (this$legalCaseId == null ? other$legalCaseId != null : !((Object)this$legalCaseId).equals(other$legalCaseId)) {
            return false;
        }
        String this$deadline = this.getDeadline();
        String other$deadline = other.getDeadline();
        if (this$deadline == null ? other$deadline != null : !this$deadline.equals(other$deadline)) {
            return false;
        }
        String this$note = this.getNote();
        String other$note = other.getNote();
        return !(this$note == null ? other$note != null : !this$note.equals(other$note));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ReminderRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $legalCaseId = this.getLegalCaseId();
        result = result * 59 + ($legalCaseId == null ? 43 : ((Object)$legalCaseId).hashCode());
        String $deadline = this.getDeadline();
        result = result * 59 + ($deadline == null ? 43 : $deadline.hashCode());
        String $note = this.getNote();
        result = result * 59 + ($note == null ? 43 : $note.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ReminderRequest(legalCaseId=" + this.getLegalCaseId() + ", deadline=" + this.getDeadline() + ", note=" + this.getNote() + ")";
    }
}

