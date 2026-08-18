/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Index
 *  jakarta.persistence.Lob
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
import jakarta.persistence.Index;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="legal_ai_conversations", indexes={@Index(name="idx_legal_ai_conversation_user", columnList="userId"), @Index(name="idx_legal_ai_conversation_case", columnList="caseId")})
public class LegalAiConversationJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long userId;
    private Long caseId;
    private String mode;
    private String title;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String summary;
    private String status;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    @Column(nullable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime updatedAt;

    @Generated
    private static String $default$status() {
        return "ACTIVE";
    }

    @Generated
    public static LegalAiConversationJpaEntityBuilder builder() {
        return new LegalAiConversationJpaEntityBuilder();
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
    public Long getCaseId() {
        return this.caseId;
    }

    @Generated
    public String getMode() {
        return this.mode;
    }

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public String getSummary() {
        return this.summary;
    }

    @Generated
    public String getStatus() {
        return this.status;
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
    public void setCaseId(Long caseId) {
        this.caseId = caseId;
    }

    @Generated
    public void setMode(String mode) {
        this.mode = mode;
    }

    @Generated
    public void setTitle(String title) {
        this.title = title;
    }

    @Generated
    public void setSummary(String summary) {
        this.summary = summary;
    }

    @Generated
    public void setStatus(String status) {
        this.status = status;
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
        if (!(o instanceof LegalAiConversationJpaEntity)) {
            return false;
        }
        LegalAiConversationJpaEntity other = (LegalAiConversationJpaEntity)o;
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
        Long this$caseId = this.getCaseId();
        Long other$caseId = other.getCaseId();
        if (this$caseId == null ? other$caseId != null : !((Object)this$caseId).equals(other$caseId)) {
            return false;
        }
        String this$mode = this.getMode();
        String other$mode = other.getMode();
        if (this$mode == null ? other$mode != null : !this$mode.equals(other$mode)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$summary = this.getSummary();
        String other$summary = other.getSummary();
        if (this$summary == null ? other$summary != null : !this$summary.equals(other$summary)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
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
        return other instanceof LegalAiConversationJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : ((Object)$userId).hashCode());
        Long $caseId = this.getCaseId();
        result = result * 59 + ($caseId == null ? 43 : ((Object)$caseId).hashCode());
        String $mode = this.getMode();
        result = result * 59 + ($mode == null ? 43 : $mode.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $summary = this.getSummary();
        result = result * 59 + ($summary == null ? 43 : $summary.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalAiConversationJpaEntity(id=" + this.getId() + ", userId=" + this.getUserId() + ", caseId=" + this.getCaseId() + ", mode=" + this.getMode() + ", title=" + this.getTitle() + ", summary=" + this.getSummary() + ", status=" + this.getStatus() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public LegalAiConversationJpaEntity() {
        this.status = LegalAiConversationJpaEntity.$default$status();
    }

    @Generated
    public LegalAiConversationJpaEntity(Long id, Long userId, Long caseId, String mode, String title, String summary, String status, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.caseId = caseId;
        this.mode = mode;
        this.title = title;
        this.summary = summary;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class LegalAiConversationJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private Long userId;
        @Generated
        private Long caseId;
        @Generated
        private String mode;
        @Generated
        private String title;
        @Generated
        private String summary;
        @Generated
        private boolean status$set;
        @Generated
        private String status$value;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        LegalAiConversationJpaEntityBuilder() {
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder caseId(Long caseId) {
            this.caseId = caseId;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder mode(String mode) {
            this.mode = mode;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder title(String title) {
            this.title = title;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder summary(String summary) {
            this.summary = summary;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder status(String status) {
            this.status$value = status;
            this.status$set = true;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public LegalAiConversationJpaEntity build() {
            String status$value = this.status$value;
            if (!this.status$set) {
                status$value = LegalAiConversationJpaEntity.$default$status();
            }
            return new LegalAiConversationJpaEntity(this.id, this.userId, this.caseId, this.mode, this.title, this.summary, status$value, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "LegalAiConversationJpaEntity.LegalAiConversationJpaEntityBuilder(id=" + this.id + ", userId=" + this.userId + ", caseId=" + this.caseId + ", mode=" + this.mode + ", title=" + this.title + ", summary=" + this.summary + ", status$value=" + this.status$value + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

