/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="audio_jobs")
public class AudioJobJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name="user_id")
    private Long userId;
    private String userName;
    private String meetingTitle;
    private String meetingDate;
    @Column(columnDefinition="TEXT")
    private String participants;
    private String originalFilename;
    private Long sizeBytes;
    @Column(length=1024)
    private String audioPath;
    private String audioExt;
    @Column(nullable=false)
    private String status;
    private Integer progress;
    @Column(columnDefinition="TEXT")
    private String message;
    @Column(length=1024)
    private String transcriptPath;
    @Column(length=1024)
    private String docxPath;
    private Integer durationSec;
    private Integer tasksCount;
    private Integer decisionsCount;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    @Column(nullable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime updatedAt;

    @Generated
    private static String $default$status() {
        return "queued";
    }

    @Generated
    private static Integer $default$progress() {
        return 0;
    }

    @Generated
    public static AudioJobJpaEntityBuilder builder() {
        return new AudioJobJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getUserId() {
        return this.userId;
    }

    @Generated
    public String getUserName() {
        return this.userName;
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
    public String getAudioPath() {
        return this.audioPath;
    }

    @Generated
    public String getAudioExt() {
        return this.audioExt;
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
    public String getTranscriptPath() {
        return this.transcriptPath;
    }

    @Generated
    public String getDocxPath() {
        return this.docxPath;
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
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Generated
    public void setUserName(String userName) {
        this.userName = userName;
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
    public void setAudioPath(String audioPath) {
        this.audioPath = audioPath;
    }

    @Generated
    public void setAudioExt(String audioExt) {
        this.audioExt = audioExt;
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
    public void setTranscriptPath(String transcriptPath) {
        this.transcriptPath = transcriptPath;
    }

    @Generated
    public void setDocxPath(String docxPath) {
        this.docxPath = docxPath;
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
        if (!(o instanceof AudioJobJpaEntity)) {
            return false;
        }
        AudioJobJpaEntity other = (AudioJobJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$userId = this.getUserId();
        Long other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !((Object)this$userId).equals(other$userId)) {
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
        String this$userName = this.getUserName();
        String other$userName = other.getUserName();
        if (this$userName == null ? other$userName != null : !this$userName.equals(other$userName)) {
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
        String this$audioPath = this.getAudioPath();
        String other$audioPath = other.getAudioPath();
        if (this$audioPath == null ? other$audioPath != null : !this$audioPath.equals(other$audioPath)) {
            return false;
        }
        String this$audioExt = this.getAudioExt();
        String other$audioExt = other.getAudioExt();
        if (this$audioExt == null ? other$audioExt != null : !this$audioExt.equals(other$audioExt)) {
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
        String this$transcriptPath = this.getTranscriptPath();
        String other$transcriptPath = other.getTranscriptPath();
        if (this$transcriptPath == null ? other$transcriptPath != null : !this$transcriptPath.equals(other$transcriptPath)) {
            return false;
        }
        String this$docxPath = this.getDocxPath();
        String other$docxPath = other.getDocxPath();
        if (this$docxPath == null ? other$docxPath != null : !this$docxPath.equals(other$docxPath)) {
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
        return other instanceof AudioJobJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : ((Object)$userId).hashCode());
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
        String $userName = this.getUserName();
        result = result * 59 + ($userName == null ? 43 : $userName.hashCode());
        String $meetingTitle = this.getMeetingTitle();
        result = result * 59 + ($meetingTitle == null ? 43 : $meetingTitle.hashCode());
        String $meetingDate = this.getMeetingDate();
        result = result * 59 + ($meetingDate == null ? 43 : $meetingDate.hashCode());
        String $participants = this.getParticipants();
        result = result * 59 + ($participants == null ? 43 : $participants.hashCode());
        String $originalFilename = this.getOriginalFilename();
        result = result * 59 + ($originalFilename == null ? 43 : $originalFilename.hashCode());
        String $audioPath = this.getAudioPath();
        result = result * 59 + ($audioPath == null ? 43 : $audioPath.hashCode());
        String $audioExt = this.getAudioExt();
        result = result * 59 + ($audioExt == null ? 43 : $audioExt.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        String $transcriptPath = this.getTranscriptPath();
        result = result * 59 + ($transcriptPath == null ? 43 : $transcriptPath.hashCode());
        String $docxPath = this.getDocxPath();
        result = result * 59 + ($docxPath == null ? 43 : $docxPath.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "AudioJobJpaEntity(id=" + this.getId() + ", userId=" + this.getUserId() + ", userName=" + this.getUserName() + ", meetingTitle=" + this.getMeetingTitle() + ", meetingDate=" + this.getMeetingDate() + ", participants=" + this.getParticipants() + ", originalFilename=" + this.getOriginalFilename() + ", sizeBytes=" + this.getSizeBytes() + ", audioPath=" + this.getAudioPath() + ", audioExt=" + this.getAudioExt() + ", status=" + this.getStatus() + ", progress=" + this.getProgress() + ", message=" + this.getMessage() + ", transcriptPath=" + this.getTranscriptPath() + ", docxPath=" + this.getDocxPath() + ", durationSec=" + this.getDurationSec() + ", tasksCount=" + this.getTasksCount() + ", decisionsCount=" + this.getDecisionsCount() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public AudioJobJpaEntity() {
        this.status = AudioJobJpaEntity.$default$status();
        this.progress = AudioJobJpaEntity.$default$progress();
    }

    @Generated
    public AudioJobJpaEntity(Long id, Long userId, String userName, String meetingTitle, String meetingDate, String participants, String originalFilename, Long sizeBytes, String audioPath, String audioExt, String status, Integer progress, String message, String transcriptPath, String docxPath, Integer durationSec, Integer tasksCount, Integer decisionsCount, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.meetingTitle = meetingTitle;
        this.meetingDate = meetingDate;
        this.participants = participants;
        this.originalFilename = originalFilename;
        this.sizeBytes = sizeBytes;
        this.audioPath = audioPath;
        this.audioExt = audioExt;
        this.status = status;
        this.progress = progress;
        this.message = message;
        this.transcriptPath = transcriptPath;
        this.docxPath = docxPath;
        this.durationSec = durationSec;
        this.tasksCount = tasksCount;
        this.decisionsCount = decisionsCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class AudioJobJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private Long userId;
        @Generated
        private String userName;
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
        private String audioPath;
        @Generated
        private String audioExt;
        @Generated
        private boolean status$set;
        @Generated
        private String status$value;
        @Generated
        private boolean progress$set;
        @Generated
        private Integer progress$value;
        @Generated
        private String message;
        @Generated
        private String transcriptPath;
        @Generated
        private String docxPath;
        @Generated
        private Integer durationSec;
        @Generated
        private Integer tasksCount;
        @Generated
        private Integer decisionsCount;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        AudioJobJpaEntityBuilder() {
        }

        @Generated
        public AudioJobJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder userName(String userName) {
            this.userName = userName;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder meetingTitle(String meetingTitle) {
            this.meetingTitle = meetingTitle;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder meetingDate(String meetingDate) {
            this.meetingDate = meetingDate;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder participants(String participants) {
            this.participants = participants;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder originalFilename(String originalFilename) {
            this.originalFilename = originalFilename;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder sizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder audioPath(String audioPath) {
            this.audioPath = audioPath;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder audioExt(String audioExt) {
            this.audioExt = audioExt;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder status(String status) {
            this.status$value = status;
            this.status$set = true;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder progress(Integer progress) {
            this.progress$value = progress;
            this.progress$set = true;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder message(String message) {
            this.message = message;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder transcriptPath(String transcriptPath) {
            this.transcriptPath = transcriptPath;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder docxPath(String docxPath) {
            this.docxPath = docxPath;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder durationSec(Integer durationSec) {
            this.durationSec = durationSec;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder tasksCount(Integer tasksCount) {
            this.tasksCount = tasksCount;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder decisionsCount(Integer decisionsCount) {
            this.decisionsCount = decisionsCount;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public AudioJobJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public AudioJobJpaEntity build() {
            String status$value = this.status$value;
            if (!this.status$set) {
                status$value = AudioJobJpaEntity.$default$status();
            }
            Integer progress$value = this.progress$value;
            if (!this.progress$set) {
                progress$value = AudioJobJpaEntity.$default$progress();
            }
            return new AudioJobJpaEntity(this.id, this.userId, this.userName, this.meetingTitle, this.meetingDate, this.participants, this.originalFilename, this.sizeBytes, this.audioPath, this.audioExt, status$value, progress$value, this.message, this.transcriptPath, this.docxPath, this.durationSec, this.tasksCount, this.decisionsCount, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "AudioJobJpaEntity.AudioJobJpaEntityBuilder(id=" + this.id + ", userId=" + this.userId + ", userName=" + this.userName + ", meetingTitle=" + this.meetingTitle + ", meetingDate=" + this.meetingDate + ", participants=" + this.participants + ", originalFilename=" + this.originalFilename + ", sizeBytes=" + this.sizeBytes + ", audioPath=" + this.audioPath + ", audioExt=" + this.audioExt + ", status$value=" + this.status$value + ", progress$value=" + this.progress$value + ", message=" + this.message + ", transcriptPath=" + this.transcriptPath + ", docxPath=" + this.docxPath + ", durationSec=" + this.durationSec + ", tasksCount=" + this.tasksCount + ", decisionsCount=" + this.decisionsCount + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

