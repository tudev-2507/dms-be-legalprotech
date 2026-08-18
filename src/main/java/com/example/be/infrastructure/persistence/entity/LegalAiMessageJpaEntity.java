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
@Table(name="legal_ai_messages", indexes={@Index(name="idx_ai_messages_conversation", columnList="conversationId")})
public class LegalAiMessageJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private Long conversationId;
    @Column(nullable=false, length=30)
    private String role;
    @Lob
    @Column(nullable=false, columnDefinition="LONGTEXT")
    private String content;
    private String contentType;
    private String fileName;
    private String filePath;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String ocrText;
    @Lob
    @Column(columnDefinition="LONGTEXT")
    private String sourcesJson;
    private Boolean archived;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;

    @Generated
    private static String $default$contentType() {
        return "TEXT";
    }

    @Generated
    private static Boolean $default$archived() {
        return false;
    }

    @Generated
    public static LegalAiMessageJpaEntityBuilder builder() {
        return new LegalAiMessageJpaEntityBuilder();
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
    public String getRole() {
        return this.role;
    }

    @Generated
    public String getContent() {
        return this.content;
    }

    @Generated
    public String getContentType() {
        return this.contentType;
    }

    @Generated
    public String getFileName() {
        return this.fileName;
    }

    @Generated
    public String getFilePath() {
        return this.filePath;
    }

    @Generated
    public String getOcrText() {
        return this.ocrText;
    }

    @Generated
    public String getSourcesJson() {
        return this.sourcesJson;
    }

    @Generated
    public Boolean getArchived() {
        return this.archived;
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
    public void setRole(String role) {
        this.role = role;
    }

    @Generated
    public void setContent(String content) {
        this.content = content;
    }

    @Generated
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Generated
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @Generated
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    @Generated
    public void setOcrText(String ocrText) {
        this.ocrText = ocrText;
    }

    @Generated
    public void setSourcesJson(String sourcesJson) {
        this.sourcesJson = sourcesJson;
    }

    @Generated
    public void setArchived(Boolean archived) {
        this.archived = archived;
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
        if (!(o instanceof LegalAiMessageJpaEntity)) {
            return false;
        }
        LegalAiMessageJpaEntity other = (LegalAiMessageJpaEntity)o;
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
        Boolean this$archived = this.getArchived();
        Boolean other$archived = other.getArchived();
        if (this$archived == null ? other$archived != null : !((Object)this$archived).equals(other$archived)) {
            return false;
        }
        String this$role = this.getRole();
        String other$role = other.getRole();
        if (this$role == null ? other$role != null : !this$role.equals(other$role)) {
            return false;
        }
        String this$content = this.getContent();
        String other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) {
            return false;
        }
        String this$contentType = this.getContentType();
        String other$contentType = other.getContentType();
        if (this$contentType == null ? other$contentType != null : !this$contentType.equals(other$contentType)) {
            return false;
        }
        String this$fileName = this.getFileName();
        String other$fileName = other.getFileName();
        if (this$fileName == null ? other$fileName != null : !this$fileName.equals(other$fileName)) {
            return false;
        }
        String this$filePath = this.getFilePath();
        String other$filePath = other.getFilePath();
        if (this$filePath == null ? other$filePath != null : !this$filePath.equals(other$filePath)) {
            return false;
        }
        String this$ocrText = this.getOcrText();
        String other$ocrText = other.getOcrText();
        if (this$ocrText == null ? other$ocrText != null : !this$ocrText.equals(other$ocrText)) {
            return false;
        }
        String this$sourcesJson = this.getSourcesJson();
        String other$sourcesJson = other.getSourcesJson();
        if (this$sourcesJson == null ? other$sourcesJson != null : !this$sourcesJson.equals(other$sourcesJson)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LegalAiMessageJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $conversationId = this.getConversationId();
        result = result * 59 + ($conversationId == null ? 43 : ((Object)$conversationId).hashCode());
        Boolean $archived = this.getArchived();
        result = result * 59 + ($archived == null ? 43 : ((Object)$archived).hashCode());
        String $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : $role.hashCode());
        String $content = this.getContent();
        result = result * 59 + ($content == null ? 43 : $content.hashCode());
        String $contentType = this.getContentType();
        result = result * 59 + ($contentType == null ? 43 : $contentType.hashCode());
        String $fileName = this.getFileName();
        result = result * 59 + ($fileName == null ? 43 : $fileName.hashCode());
        String $filePath = this.getFilePath();
        result = result * 59 + ($filePath == null ? 43 : $filePath.hashCode());
        String $ocrText = this.getOcrText();
        result = result * 59 + ($ocrText == null ? 43 : $ocrText.hashCode());
        String $sourcesJson = this.getSourcesJson();
        result = result * 59 + ($sourcesJson == null ? 43 : $sourcesJson.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalAiMessageJpaEntity(id=" + this.getId() + ", conversationId=" + this.getConversationId() + ", role=" + this.getRole() + ", content=" + this.getContent() + ", contentType=" + this.getContentType() + ", fileName=" + this.getFileName() + ", filePath=" + this.getFilePath() + ", ocrText=" + this.getOcrText() + ", sourcesJson=" + this.getSourcesJson() + ", archived=" + this.getArchived() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public LegalAiMessageJpaEntity() {
        this.contentType = LegalAiMessageJpaEntity.$default$contentType();
        this.archived = LegalAiMessageJpaEntity.$default$archived();
    }

    @Generated
    public LegalAiMessageJpaEntity(Long id, Long conversationId, String role, String content, String contentType, String fileName, String filePath, String ocrText, String sourcesJson, Boolean archived, OffsetDateTime createdAt) {
        this.id = id;
        this.conversationId = conversationId;
        this.role = role;
        this.content = content;
        this.contentType = contentType;
        this.fileName = fileName;
        this.filePath = filePath;
        this.ocrText = ocrText;
        this.sourcesJson = sourcesJson;
        this.archived = archived;
        this.createdAt = createdAt;
    }

    @Generated
    public static class LegalAiMessageJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private Long conversationId;
        @Generated
        private String role;
        @Generated
        private String content;
        @Generated
        private boolean contentType$set;
        @Generated
        private String contentType$value;
        @Generated
        private String fileName;
        @Generated
        private String filePath;
        @Generated
        private String ocrText;
        @Generated
        private String sourcesJson;
        @Generated
        private boolean archived$set;
        @Generated
        private Boolean archived$value;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        LegalAiMessageJpaEntityBuilder() {
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder role(String role) {
            this.role = role;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder content(String content) {
            this.content = content;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder contentType(String contentType) {
            this.contentType$value = contentType;
            this.contentType$set = true;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder filePath(String filePath) {
            this.filePath = filePath;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder ocrText(String ocrText) {
            this.ocrText = ocrText;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder sourcesJson(String sourcesJson) {
            this.sourcesJson = sourcesJson;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder archived(Boolean archived) {
            this.archived$value = archived;
            this.archived$set = true;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LegalAiMessageJpaEntity build() {
            String contentType$value = this.contentType$value;
            if (!this.contentType$set) {
                contentType$value = LegalAiMessageJpaEntity.$default$contentType();
            }
            Boolean archived$value = this.archived$value;
            if (!this.archived$set) {
                archived$value = LegalAiMessageJpaEntity.$default$archived();
            }
            return new LegalAiMessageJpaEntity(this.id, this.conversationId, this.role, this.content, contentType$value, this.fileName, this.filePath, this.ocrText, this.sourcesJson, archived$value, this.createdAt);
        }

        @Generated
        public String toString() {
            return "LegalAiMessageJpaEntity.LegalAiMessageJpaEntityBuilder(id=" + this.id + ", conversationId=" + this.conversationId + ", role=" + this.role + ", content=" + this.content + ", contentType$value=" + this.contentType$value + ", fileName=" + this.fileName + ", filePath=" + this.filePath + ", ocrText=" + this.ocrText + ", sourcesJson=" + this.sourcesJson + ", archived$value=" + this.archived$value + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

