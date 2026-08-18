/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.ai;

import java.time.OffsetDateTime;
import lombok.Generated;

public class LegalAiConversationResponse {
    private Long id;
    private String sessionCode;
    private Long caseId;
    private String title;
    private String mode;
    private String status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @Generated
    public static LegalAiConversationResponseBuilder builder() {
        return new LegalAiConversationResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getSessionCode() {
        return this.sessionCode;
    }

    @Generated
    public Long getCaseId() {
        return this.caseId;
    }

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public String getMode() {
        return this.mode;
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
    public void setSessionCode(String sessionCode) {
        this.sessionCode = sessionCode;
    }

    @Generated
    public void setCaseId(Long caseId) {
        this.caseId = caseId;
    }

    @Generated
    public void setTitle(String title) {
        this.title = title;
    }

    @Generated
    public void setMode(String mode) {
        this.mode = mode;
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
        if (!(o instanceof LegalAiConversationResponse)) {
            return false;
        }
        LegalAiConversationResponse other = (LegalAiConversationResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$caseId = this.getCaseId();
        Long other$caseId = other.getCaseId();
        if (this$caseId == null ? other$caseId != null : !((Object)this$caseId).equals(other$caseId)) {
            return false;
        }
        String this$sessionCode = this.getSessionCode();
        String other$sessionCode = other.getSessionCode();
        if (this$sessionCode == null ? other$sessionCode != null : !this$sessionCode.equals(other$sessionCode)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$mode = this.getMode();
        String other$mode = other.getMode();
        if (this$mode == null ? other$mode != null : !this$mode.equals(other$mode)) {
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
        return other instanceof LegalAiConversationResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $caseId = this.getCaseId();
        result = result * 59 + ($caseId == null ? 43 : ((Object)$caseId).hashCode());
        String $sessionCode = this.getSessionCode();
        result = result * 59 + ($sessionCode == null ? 43 : $sessionCode.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $mode = this.getMode();
        result = result * 59 + ($mode == null ? 43 : $mode.hashCode());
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
        return "LegalAiConversationResponse(id=" + this.getId() + ", sessionCode=" + this.getSessionCode() + ", caseId=" + this.getCaseId() + ", title=" + this.getTitle() + ", mode=" + this.getMode() + ", status=" + this.getStatus() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public LegalAiConversationResponse() {
    }

    @Generated
    public LegalAiConversationResponse(Long id, String sessionCode, Long caseId, String title, String mode, String status, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.sessionCode = sessionCode;
        this.caseId = caseId;
        this.title = title;
        this.mode = mode;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class LegalAiConversationResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String sessionCode;
        @Generated
        private Long caseId;
        @Generated
        private String title;
        @Generated
        private String mode;
        @Generated
        private String status;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        LegalAiConversationResponseBuilder() {
        }

        @Generated
        public LegalAiConversationResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder sessionCode(String sessionCode) {
            this.sessionCode = sessionCode;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder caseId(Long caseId) {
            this.caseId = caseId;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder title(String title) {
            this.title = title;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder mode(String mode) {
            this.mode = mode;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LegalAiConversationResponseBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public LegalAiConversationResponse build() {
            return new LegalAiConversationResponse(this.id, this.sessionCode, this.caseId, this.title, this.mode, this.status, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "LegalAiConversationResponse.LegalAiConversationResponseBuilder(id=" + this.id + ", sessionCode=" + this.sessionCode + ", caseId=" + this.caseId + ", title=" + this.title + ", mode=" + this.mode + ", status=" + this.status + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

