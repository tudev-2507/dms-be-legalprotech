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

@Entity
@Table(name="legal_ai_runs", indexes={@Index(name="idx_ai_runs_conversation", columnList="conversationId")})
public class LegalAiRunJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long conversationId;
    private String provider;
    private String model;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String requestJson;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String responseJson;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String outputText;
    private String status;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String errorMessage;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;

    @Generated
    public static LegalAiRunJpaEntityBuilder builder() {
        return new LegalAiRunJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getConversationId() {
        return this.conversationId;
    }

    @Generated
    public String getProvider() {
        return this.provider;
    }

    @Generated
    public String getModel() {
        return this.model;
    }

    @Generated
    public String getRequestJson() {
        return this.requestJson;
    }

    @Generated
    public String getResponseJson() {
        return this.responseJson;
    }

    @Generated
    public String getOutputText() {
        return this.outputText;
    }

    @Generated
    public String getStatus() {
        return this.status;
    }

    @Generated
    public String getErrorMessage() {
        return this.errorMessage;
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
    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
    }

    @Generated
    public void setProvider(String provider) {
        this.provider = provider;
    }

    @Generated
    public void setModel(String model) {
        this.model = model;
    }

    @Generated
    public void setRequestJson(String requestJson) {
        this.requestJson = requestJson;
    }

    @Generated
    public void setResponseJson(String responseJson) {
        this.responseJson = responseJson;
    }

    @Generated
    public void setOutputText(String outputText) {
        this.outputText = outputText;
    }

    @Generated
    public void setStatus(String status) {
        this.status = status;
    }

    @Generated
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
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
        if (!(o instanceof LegalAiRunJpaEntity)) {
            return false;
        }
        LegalAiRunJpaEntity other = (LegalAiRunJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$conversationId = this.getConversationId();
        Long other$conversationId = other.getConversationId();
        if (this$conversationId == null ? other$conversationId != null : !((Object)this$conversationId).equals(other$conversationId)) {
            return false;
        }
        String this$provider = this.getProvider();
        String other$provider = other.getProvider();
        if (this$provider == null ? other$provider != null : !this$provider.equals(other$provider)) {
            return false;
        }
        String this$model = this.getModel();
        String other$model = other.getModel();
        if (this$model == null ? other$model != null : !this$model.equals(other$model)) {
            return false;
        }
        String this$requestJson = this.getRequestJson();
        String other$requestJson = other.getRequestJson();
        if (this$requestJson == null ? other$requestJson != null : !this$requestJson.equals(other$requestJson)) {
            return false;
        }
        String this$responseJson = this.getResponseJson();
        String other$responseJson = other.getResponseJson();
        if (this$responseJson == null ? other$responseJson != null : !this$responseJson.equals(other$responseJson)) {
            return false;
        }
        String this$outputText = this.getOutputText();
        String other$outputText = other.getOutputText();
        if (this$outputText == null ? other$outputText != null : !this$outputText.equals(other$outputText)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$errorMessage = this.getErrorMessage();
        String other$errorMessage = other.getErrorMessage();
        if (this$errorMessage == null ? other$errorMessage != null : !this$errorMessage.equals(other$errorMessage)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LegalAiRunJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $conversationId = this.getConversationId();
        result = result * 59 + ($conversationId == null ? 43 : ((Object)$conversationId).hashCode());
        String $provider = this.getProvider();
        result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
        String $model = this.getModel();
        result = result * 59 + ($model == null ? 43 : $model.hashCode());
        String $requestJson = this.getRequestJson();
        result = result * 59 + ($requestJson == null ? 43 : $requestJson.hashCode());
        String $responseJson = this.getResponseJson();
        result = result * 59 + ($responseJson == null ? 43 : $responseJson.hashCode());
        String $outputText = this.getOutputText();
        result = result * 59 + ($outputText == null ? 43 : $outputText.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $errorMessage = this.getErrorMessage();
        result = result * 59 + ($errorMessage == null ? 43 : $errorMessage.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalAiRunJpaEntity(id=" + this.getId() + ", conversationId=" + this.getConversationId() + ", provider=" + this.getProvider() + ", model=" + this.getModel() + ", requestJson=" + this.getRequestJson() + ", responseJson=" + this.getResponseJson() + ", outputText=" + this.getOutputText() + ", status=" + this.getStatus() + ", errorMessage=" + this.getErrorMessage() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public LegalAiRunJpaEntity() {
    }

    @Generated
    public LegalAiRunJpaEntity(Long id, Long conversationId, String provider, String model, String requestJson, String responseJson, String outputText, String status, String errorMessage, OffsetDateTime createdAt) {
        this.id = id;
        this.conversationId = conversationId;
        this.provider = provider;
        this.model = model;
        this.requestJson = requestJson;
        this.responseJson = responseJson;
        this.outputText = outputText;
        this.status = status;
        this.errorMessage = errorMessage;
        this.createdAt = createdAt;
    }

    @Generated
    public static class LegalAiRunJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private Long conversationId;
        @Generated
        private String provider;
        @Generated
        private String model;
        @Generated
        private String requestJson;
        @Generated
        private String responseJson;
        @Generated
        private String outputText;
        @Generated
        private String status;
        @Generated
        private String errorMessage;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        LegalAiRunJpaEntityBuilder() {
        }

        @Generated
        public LegalAiRunJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder provider(String provider) {
            this.provider = provider;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder model(String model) {
            this.model = model;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder requestJson(String requestJson) {
            this.requestJson = requestJson;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder responseJson(String responseJson) {
            this.responseJson = responseJson;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder outputText(String outputText) {
            this.outputText = outputText;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder status(String status) {
            this.status = status;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LegalAiRunJpaEntity build() {
            return new LegalAiRunJpaEntity(this.id, this.conversationId, this.provider, this.model, this.requestJson, this.responseJson, this.outputText, this.status, this.errorMessage, this.createdAt);
        }

        @Generated
        public String toString() {
            return "LegalAiRunJpaEntity.LegalAiRunJpaEntityBuilder(id=" + this.id + ", conversationId=" + this.conversationId + ", provider=" + this.provider + ", model=" + this.model + ", requestJson=" + this.requestJson + ", responseJson=" + this.responseJson + ", outputText=" + this.outputText + ", status=" + this.status + ", errorMessage=" + this.errorMessage + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

