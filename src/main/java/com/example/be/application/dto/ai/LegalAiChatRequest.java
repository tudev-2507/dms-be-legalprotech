/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.ai;

import java.util.List;
import java.util.Map;
import lombok.Generated;

public class LegalAiChatRequest {
    private Long conversationId;
    private Long caseId;
    private String mode;
    private String message;
    private List<Long> documentIds;
    private Map<String, Object> aiConfig;

    @Generated
    public static LegalAiChatRequestBuilder builder() {
        return new LegalAiChatRequestBuilder();
    }

    @Generated
    public Long getConversationId() {
        return this.conversationId;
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
    public String getMessage() {
        return this.message;
    }

    @Generated
    public List<Long> getDocumentIds() {
        return this.documentIds;
    }

    @Generated
    public Map<String, Object> getAiConfig() {
        return this.aiConfig;
    }

    @Generated
    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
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
    public void setMessage(String message) {
        this.message = message;
    }

    @Generated
    public void setDocumentIds(List<Long> documentIds) {
        this.documentIds = documentIds;
    }

    @Generated
    public void setAiConfig(Map<String, Object> aiConfig) {
        this.aiConfig = aiConfig;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LegalAiChatRequest)) {
            return false;
        }
        LegalAiChatRequest other = (LegalAiChatRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$conversationId = this.getConversationId();
        Long other$conversationId = other.getConversationId();
        if (this$conversationId == null ? other$conversationId != null : !((Object)this$conversationId).equals(other$conversationId)) {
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
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
            return false;
        }
        List<Long> this$documentIds = this.getDocumentIds();
        List<Long> other$documentIds = other.getDocumentIds();
        if (this$documentIds == null ? other$documentIds != null : !((Object)this$documentIds).equals(other$documentIds)) {
            return false;
        }
        Map<String, Object> this$aiConfig = this.getAiConfig();
        Map<String, Object> other$aiConfig = other.getAiConfig();
        return !(this$aiConfig == null ? other$aiConfig != null : !((Object)this$aiConfig).equals(other$aiConfig));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LegalAiChatRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $conversationId = this.getConversationId();
        result = result * 59 + ($conversationId == null ? 43 : ((Object)$conversationId).hashCode());
        Long $caseId = this.getCaseId();
        result = result * 59 + ($caseId == null ? 43 : ((Object)$caseId).hashCode());
        String $mode = this.getMode();
        result = result * 59 + ($mode == null ? 43 : $mode.hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        List<Long> $documentIds = this.getDocumentIds();
        result = result * 59 + ($documentIds == null ? 43 : ((Object)$documentIds).hashCode());
        Map<String, Object> $aiConfig = this.getAiConfig();
        result = result * 59 + ($aiConfig == null ? 43 : ((Object)$aiConfig).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalAiChatRequest(conversationId=" + this.getConversationId() + ", caseId=" + this.getCaseId() + ", mode=" + this.getMode() + ", message=" + this.getMessage() + ", documentIds=" + String.valueOf(this.getDocumentIds()) + ", aiConfig=" + String.valueOf(this.getAiConfig()) + ")";
    }

    @Generated
    public LegalAiChatRequest() {
    }

    @Generated
    public LegalAiChatRequest(Long conversationId, Long caseId, String mode, String message, List<Long> documentIds, Map<String, Object> aiConfig) {
        this.conversationId = conversationId;
        this.caseId = caseId;
        this.mode = mode;
        this.message = message;
        this.documentIds = documentIds;
        this.aiConfig = aiConfig;
    }

    @Generated
    public static class LegalAiChatRequestBuilder {
        @Generated
        private Long conversationId;
        @Generated
        private Long caseId;
        @Generated
        private String mode;
        @Generated
        private String message;
        @Generated
        private List<Long> documentIds;
        @Generated
        private Map<String, Object> aiConfig;

        @Generated
        LegalAiChatRequestBuilder() {
        }

        @Generated
        public LegalAiChatRequestBuilder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        @Generated
        public LegalAiChatRequestBuilder caseId(Long caseId) {
            this.caseId = caseId;
            return this;
        }

        @Generated
        public LegalAiChatRequestBuilder mode(String mode) {
            this.mode = mode;
            return this;
        }

        @Generated
        public LegalAiChatRequestBuilder message(String message) {
            this.message = message;
            return this;
        }

        @Generated
        public LegalAiChatRequestBuilder documentIds(List<Long> documentIds) {
            this.documentIds = documentIds;
            return this;
        }

        @Generated
        public LegalAiChatRequestBuilder aiConfig(Map<String, Object> aiConfig) {
            this.aiConfig = aiConfig;
            return this;
        }

        @Generated
        public LegalAiChatRequest build() {
            return new LegalAiChatRequest(this.conversationId, this.caseId, this.mode, this.message, this.documentIds, this.aiConfig);
        }

        @Generated
        public String toString() {
            return "LegalAiChatRequest.LegalAiChatRequestBuilder(conversationId=" + this.conversationId + ", caseId=" + this.caseId + ", mode=" + this.mode + ", message=" + this.message + ", documentIds=" + String.valueOf(this.documentIds) + ", aiConfig=" + String.valueOf(this.aiConfig) + ")";
        }
    }
}

