/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import java.time.OffsetDateTime;
import lombok.Generated;

public class AudioJobResponse {
    private Long id;
    private String meetingTitle;
    private String meetingDate;
    private String participants;
    private String originalFilename;
    private Long sizeBytes;
    private String status;
    private Integer progress;
    private String message;
    private Integer durationSec;
    private Integer tasksCount;
    private Integer decisionsCount;
    private boolean hasDocx;
    private boolean hasTranscript;
    private OffsetDateTime createdAt;

    @Generated
    public static AudioJobResponseBuilder builder() {
        return new AudioJobResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getMeetingTitle() {
        return this.meetingTitle;
    }

    @Generated
    public String getMeetingDate() {
        return this.meetingDate;
    }

    @Generated
    public String getParticipants() {
        return this.participants;
    }

    @Generated
    public String getOriginalFilename() {
        return this.originalFilename;
    }

    @Generated
    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    @Generated
    public String getStatus() {
        return this.status;
    }

    @Generated
    public Integer getProgress() {
        return this.progress;
    }

    @Generated
    public String getMessage() {
        return this.message;
    }

    @Generated
    public Integer getDurationSec() {
        return this.durationSec;
    }

    @Generated
    public Integer getTasksCount() {
        return this.tasksCount;
    }

    @Generated
    public Integer getDecisionsCount() {
        return this.decisionsCount;
    }

    @Generated
    public boolean isHasDocx() {
        return this.hasDocx;
    }

    @Generated
    public boolean isHasTranscript() {
        return this.hasTranscript;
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
    public void setMeetingTitle(String meetingTitle) {
        this.meetingTitle = meetingTitle;
    }

    @Generated
    public void setMeetingDate(String meetingDate) {
        this.meetingDate = meetingDate;
    }

    @Generated
    public void setParticipants(String participants) {
        this.participants = participants;
    }

    @Generated
    public void setOriginalFilename(String originalFilename) {
        this.originalFilename = originalFilename;
    }

    @Generated
    public void setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
    }

    @Generated
    public void setStatus(String status) {
        this.status = status;
    }

    @Generated
    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    @Generated
    public void setMessage(String message) {
        this.message = message;
    }

    @Generated
    public void setDurationSec(Integer durationSec) {
        this.durationSec = durationSec;
    }

    @Generated
    public void setTasksCount(Integer tasksCount) {
        this.tasksCount = tasksCount;
    }

    @Generated
    public void setDecisionsCount(Integer decisionsCount) {
        this.decisionsCount = decisionsCount;
    }

    @Generated
    public void setHasDocx(boolean hasDocx) {
        this.hasDocx = hasDocx;
    }

    @Generated
    public void setHasTranscript(boolean hasTranscript) {
        this.hasTranscript = hasTranscript;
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
        if (!(o instanceof AudioJobResponse)) {
            return false;
        }
        AudioJobResponse other = (AudioJobResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isHasDocx() != other.isHasDocx()) {
            return false;
        }
        if (this.isHasTranscript() != other.isHasTranscript()) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$sizeBytes = this.getSizeBytes();
        Long other$sizeBytes = other.getSizeBytes();
        if (this$sizeBytes == null ? other$sizeBytes != null : !((Object)this$sizeBytes).equals(other$sizeBytes)) {
            return false;
        }
        Integer this$progress = this.getProgress();
        Integer other$progress = other.getProgress();
        if (this$progress == null ? other$progress != null : !((Object)this$progress).equals(other$progress)) {
            return false;
        }
        Integer this$durationSec = this.getDurationSec();
        Integer other$durationSec = other.getDurationSec();
        if (this$durationSec == null ? other$durationSec != null : !((Object)this$durationSec).equals(other$durationSec)) {
            return false;
        }
        Integer this$tasksCount = this.getTasksCount();
        Integer other$tasksCount = other.getTasksCount();
        if (this$tasksCount == null ? other$tasksCount != null : !((Object)this$tasksCount).equals(other$tasksCount)) {
            return false;
        }
        Integer this$decisionsCount = this.getDecisionsCount();
        Integer other$decisionsCount = other.getDecisionsCount();
        if (this$decisionsCount == null ? other$decisionsCount != null : !((Object)this$decisionsCount).equals(other$decisionsCount)) {
            return false;
        }
        String this$meetingTitle = this.getMeetingTitle();
        String other$meetingTitle = other.getMeetingTitle();
        if (this$meetingTitle == null ? other$meetingTitle != null : !this$meetingTitle.equals(other$meetingTitle)) {
            return false;
        }
        String this$meetingDate = this.getMeetingDate();
        String other$meetingDate = other.getMeetingDate();
        if (this$meetingDate == null ? other$meetingDate != null : !this$meetingDate.equals(other$meetingDate)) {
            return false;
        }
        String this$participants = this.getParticipants();
        String other$participants = other.getParticipants();
        if (this$participants == null ? other$participants != null : !this$participants.equals(other$participants)) {
            return false;
        }
        String this$originalFilename = this.getOriginalFilename();
        String other$originalFilename = other.getOriginalFilename();
        if (this$originalFilename == null ? other$originalFilename != null : !this$originalFilename.equals(other$originalFilename)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AudioJobResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isHasDocx() ? 79 : 97);
        result = result * 59 + (this.isHasTranscript() ? 79 : 97);
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $sizeBytes = this.getSizeBytes();
        result = result * 59 + ($sizeBytes == null ? 43 : ((Object)$sizeBytes).hashCode());
        Integer $progress = this.getProgress();
        result = result * 59 + ($progress == null ? 43 : ((Object)$progress).hashCode());
        Integer $durationSec = this.getDurationSec();
        result = result * 59 + ($durationSec == null ? 43 : ((Object)$durationSec).hashCode());
        Integer $tasksCount = this.getTasksCount();
        result = result * 59 + ($tasksCount == null ? 43 : ((Object)$tasksCount).hashCode());
        Integer $decisionsCount = this.getDecisionsCount();
        result = result * 59 + ($decisionsCount == null ? 43 : ((Object)$decisionsCount).hashCode());
        String $meetingTitle = this.getMeetingTitle();
        result = result * 59 + ($meetingTitle == null ? 43 : $meetingTitle.hashCode());
        String $meetingDate = this.getMeetingDate();
        result = result * 59 + ($meetingDate == null ? 43 : $meetingDate.hashCode());
        String $participants = this.getParticipants();
        result = result * 59 + ($participants == null ? 43 : $participants.hashCode());
        String $originalFilename = this.getOriginalFilename();
        result = result * 59 + ($originalFilename == null ? 43 : $originalFilename.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "AudioJobResponse(id=" + this.getId() + ", meetingTitle=" + this.getMeetingTitle() + ", meetingDate=" + this.getMeetingDate() + ", participants=" + this.getParticipants() + ", originalFilename=" + this.getOriginalFilename() + ", sizeBytes=" + this.getSizeBytes() + ", status=" + this.getStatus() + ", progress=" + this.getProgress() + ", message=" + this.getMessage() + ", durationSec=" + this.getDurationSec() + ", tasksCount=" + this.getTasksCount() + ", decisionsCount=" + this.getDecisionsCount() + ", hasDocx=" + this.isHasDocx() + ", hasTranscript=" + this.isHasTranscript() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public AudioJobResponse() {
    }

    @Generated
    public AudioJobResponse(Long id, String meetingTitle, String meetingDate, String participants, String originalFilename, Long sizeBytes, String status, Integer progress, String message, Integer durationSec, Integer tasksCount, Integer decisionsCount, boolean hasDocx, boolean hasTranscript, OffsetDateTime createdAt) {
        this.id = id;
        this.meetingTitle = meetingTitle;
        this.meetingDate = meetingDate;
        this.participants = participants;
        this.originalFilename = originalFilename;
        this.sizeBytes = sizeBytes;
        this.status = status;
        this.progress = progress;
        this.message = message;
        this.durationSec = durationSec;
        this.tasksCount = tasksCount;
        this.decisionsCount = decisionsCount;
        this.hasDocx = hasDocx;
        this.hasTranscript = hasTranscript;
        this.createdAt = createdAt;
    }

    @Generated
    public static class AudioJobResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String meetingTitle;
        @Generated
        private String meetingDate;
        @Generated
        private String participants;
        @Generated
        private String originalFilename;
        @Generated
        private Long sizeBytes;
        @Generated
        private String status;
        @Generated
        private Integer progress;
        @Generated
        private String message;
        @Generated
        private Integer durationSec;
        @Generated
        private Integer tasksCount;
        @Generated
        private Integer decisionsCount;
        @Generated
        private boolean hasDocx;
        @Generated
        private boolean hasTranscript;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        AudioJobResponseBuilder() {
        }

        @Generated
        public AudioJobResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder meetingTitle(String meetingTitle) {
            this.meetingTitle = meetingTitle;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder meetingDate(String meetingDate) {
            this.meetingDate = meetingDate;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder participants(String participants) {
            this.participants = participants;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder originalFilename(String originalFilename) {
            this.originalFilename = originalFilename;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder sizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder progress(Integer progress) {
            this.progress = progress;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder message(String message) {
            this.message = message;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder durationSec(Integer durationSec) {
            this.durationSec = durationSec;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder tasksCount(Integer tasksCount) {
            this.tasksCount = tasksCount;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder decisionsCount(Integer decisionsCount) {
            this.decisionsCount = decisionsCount;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder hasDocx(boolean hasDocx) {
            this.hasDocx = hasDocx;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder hasTranscript(boolean hasTranscript) {
            this.hasTranscript = hasTranscript;
            return this;
        }

        @Generated
        public AudioJobResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public AudioJobResponse build() {
            return new AudioJobResponse(this.id, this.meetingTitle, this.meetingDate, this.participants, this.originalFilename, this.sizeBytes, this.status, this.progress, this.message, this.durationSec, this.tasksCount, this.decisionsCount, this.hasDocx, this.hasTranscript, this.createdAt);
        }

        @Generated
        public String toString() {
            return "AudioJobResponse.AudioJobResponseBuilder(id=" + this.id + ", meetingTitle=" + this.meetingTitle + ", meetingDate=" + this.meetingDate + ", participants=" + this.participants + ", originalFilename=" + this.originalFilename + ", sizeBytes=" + this.sizeBytes + ", status=" + this.status + ", progress=" + this.progress + ", message=" + this.message + ", durationSec=" + this.durationSec + ", tasksCount=" + this.tasksCount + ", decisionsCount=" + this.decisionsCount + ", hasDocx=" + this.hasDocx + ", hasTranscript=" + this.hasTranscript + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

