/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.ai;

import com.example.be.application.dto.ai.LegalAiChatResponse;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Generated;

public class LegalAiMessageResponse {
    private Long id;
    private String role;
    private String content;
    private String contentType;
    private String fileName;
    private String downloadUrl;
    private List<LegalAiChatResponse.LegalAiSourceResponse> sources;
    private OffsetDateTime createdAt;

    @Generated
    public static LegalAiMessageResponseBuilder builder() {
        return new LegalAiMessageResponseBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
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
    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    @Generated
    public List<LegalAiChatResponse.LegalAiSourceResponse> getSources() {
        return this.sources;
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
    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    @Generated
    public void setSources(List<LegalAiChatResponse.LegalAiSourceResponse> sources) {
        this.sources = sources;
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
        if (!(o instanceof LegalAiMessageResponse)) {
            return false;
        }
        LegalAiMessageResponse other = (LegalAiMessageResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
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
        String this$downloadUrl = this.getDownloadUrl();
        String other$downloadUrl = other.getDownloadUrl();
        if (this$downloadUrl == null ? other$downloadUrl != null : !this$downloadUrl.equals(other$downloadUrl)) {
            return false;
        }
        List<LegalAiChatResponse.LegalAiSourceResponse> this$sources = this.getSources();
        List<LegalAiChatResponse.LegalAiSourceResponse> other$sources = other.getSources();
        if (this$sources == null ? other$sources != null : !((Object)this$sources).equals(other$sources)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LegalAiMessageResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : $role.hashCode());
        String $content = this.getContent();
        result = result * 59 + ($content == null ? 43 : $content.hashCode());
        String $contentType = this.getContentType();
        result = result * 59 + ($contentType == null ? 43 : $contentType.hashCode());
        String $fileName = this.getFileName();
        result = result * 59 + ($fileName == null ? 43 : $fileName.hashCode());
        String $downloadUrl = this.getDownloadUrl();
        result = result * 59 + ($downloadUrl == null ? 43 : $downloadUrl.hashCode());
        List<LegalAiChatResponse.LegalAiSourceResponse> $sources = this.getSources();
        result = result * 59 + ($sources == null ? 43 : ((Object)$sources).hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalAiMessageResponse(id=" + this.getId() + ", role=" + this.getRole() + ", content=" + this.getContent() + ", contentType=" + this.getContentType() + ", fileName=" + this.getFileName() + ", downloadUrl=" + this.getDownloadUrl() + ", sources=" + String.valueOf(this.getSources()) + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public LegalAiMessageResponse() {
    }

    @Generated
    public LegalAiMessageResponse(Long id, String role, String content, String contentType, String fileName, String downloadUrl, List<LegalAiChatResponse.LegalAiSourceResponse> sources, OffsetDateTime createdAt) {
        this.id = id;
        this.role = role;
        this.content = content;
        this.contentType = contentType;
        this.fileName = fileName;
        this.downloadUrl = downloadUrl;
        this.sources = sources;
        this.createdAt = createdAt;
    }

    @Generated
    public static class LegalAiMessageResponseBuilder {
        @Generated
        private Long id;
        @Generated
        private String role;
        @Generated
        private String content;
        @Generated
        private String contentType;
        @Generated
        private String fileName;
        @Generated
        private String downloadUrl;
        @Generated
        private List<LegalAiChatResponse.LegalAiSourceResponse> sources;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        LegalAiMessageResponseBuilder() {
        }

        @Generated
        public LegalAiMessageResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder role(String role) {
            this.role = role;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder content(String content) {
            this.content = content;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder downloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder sources(List<LegalAiChatResponse.LegalAiSourceResponse> sources) {
            this.sources = sources;
            return this;
        }

        @Generated
        public LegalAiMessageResponseBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public LegalAiMessageResponse build() {
            return new LegalAiMessageResponse(this.id, this.role, this.content, this.contentType, this.fileName, this.downloadUrl, this.sources, this.createdAt);
        }

        @Generated
        public String toString() {
            return "LegalAiMessageResponse.LegalAiMessageResponseBuilder(id=" + this.id + ", role=" + this.role + ", content=" + this.content + ", contentType=" + this.contentType + ", fileName=" + this.fileName + ", downloadUrl=" + this.downloadUrl + ", sources=" + String.valueOf(this.sources) + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

