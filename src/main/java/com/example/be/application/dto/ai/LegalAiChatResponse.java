/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.ai;

import com.example.be.application.dto.ai.LegalAiMessageResponse;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Generated;

public class LegalAiChatResponse {
    private Long conversationId;
    private String sessionCode;
    private String answer;
    private String provider;
    private String model;
    private String mode;
    private List<LegalAiSourceResponse> sources;
    private List<LegalAiCitationResponse> citations;
    private List<LegalAiMessageResponse> messages;
    private OffsetDateTime updatedAt;

    @Generated
    public static LegalAiChatResponseBuilder builder() {
        return new LegalAiChatResponseBuilder();
    }

    @Generated
    public Long getConversationId() {
        return this.conversationId;
    }

    @Generated
    public String getSessionCode() {
        return this.sessionCode;
    }

    @Generated
    public String getAnswer() {
        return this.answer;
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
    public String getMode() {
        return this.mode;
    }

    @Generated
    public List<LegalAiSourceResponse> getSources() {
        return this.sources;
    }

    @Generated
    public List<LegalAiCitationResponse> getCitations() {
        return this.citations;
    }

    @Generated
    public List<LegalAiMessageResponse> getMessages() {
        return this.messages;
    }

    @Generated
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Generated
    public void setConversationId(Long conversationId) {
        this.conversationId = conversationId;
    }

    @Generated
    public void setSessionCode(String sessionCode) {
        this.sessionCode = sessionCode;
    }

    @Generated
    public void setAnswer(String answer) {
        this.answer = answer;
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
    public void setMode(String mode) {
        this.mode = mode;
    }

    @Generated
    public void setSources(List<LegalAiSourceResponse> sources) {
        this.sources = sources;
    }

    @Generated
    public void setCitations(List<LegalAiCitationResponse> citations) {
        this.citations = citations;
    }

    @Generated
    public void setMessages(List<LegalAiMessageResponse> messages) {
        this.messages = messages;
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
        if (!(o instanceof LegalAiChatResponse)) {
            return false;
        }
        LegalAiChatResponse other = (LegalAiChatResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$conversationId = this.getConversationId();
        Long other$conversationId = other.getConversationId();
        if (this$conversationId == null ? other$conversationId != null : !((Object)this$conversationId).equals(other$conversationId)) {
            return false;
        }
        String this$sessionCode = this.getSessionCode();
        String other$sessionCode = other.getSessionCode();
        if (this$sessionCode == null ? other$sessionCode != null : !this$sessionCode.equals(other$sessionCode)) {
            return false;
        }
        String this$answer = this.getAnswer();
        String other$answer = other.getAnswer();
        if (this$answer == null ? other$answer != null : !this$answer.equals(other$answer)) {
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
        String this$mode = this.getMode();
        String other$mode = other.getMode();
        if (this$mode == null ? other$mode != null : !this$mode.equals(other$mode)) {
            return false;
        }
        List<LegalAiSourceResponse> this$sources = this.getSources();
        List<LegalAiSourceResponse> other$sources = other.getSources();
        if (this$sources == null ? other$sources != null : !((Object)this$sources).equals(other$sources)) {
            return false;
        }
        List<LegalAiCitationResponse> this$citations = this.getCitations();
        List<LegalAiCitationResponse> other$citations = other.getCitations();
        if (this$citations == null ? other$citations != null : !((Object)this$citations).equals(other$citations)) {
            return false;
        }
        List<LegalAiMessageResponse> this$messages = this.getMessages();
        List<LegalAiMessageResponse> other$messages = other.getMessages();
        if (this$messages == null ? other$messages != null : !((Object)this$messages).equals(other$messages)) {
            return false;
        }
        OffsetDateTime this$updatedAt = this.getUpdatedAt();
        OffsetDateTime other$updatedAt = other.getUpdatedAt();
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof LegalAiChatResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $conversationId = this.getConversationId();
        result = result * 59 + ($conversationId == null ? 43 : ((Object)$conversationId).hashCode());
        String $sessionCode = this.getSessionCode();
        result = result * 59 + ($sessionCode == null ? 43 : $sessionCode.hashCode());
        String $answer = this.getAnswer();
        result = result * 59 + ($answer == null ? 43 : $answer.hashCode());
        String $provider = this.getProvider();
        result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
        String $model = this.getModel();
        result = result * 59 + ($model == null ? 43 : $model.hashCode());
        String $mode = this.getMode();
        result = result * 59 + ($mode == null ? 43 : $mode.hashCode());
        List<LegalAiSourceResponse> $sources = this.getSources();
        result = result * 59 + ($sources == null ? 43 : ((Object)$sources).hashCode());
        List<LegalAiCitationResponse> $citations = this.getCitations();
        result = result * 59 + ($citations == null ? 43 : ((Object)$citations).hashCode());
        List<LegalAiMessageResponse> $messages = this.getMessages();
        result = result * 59 + ($messages == null ? 43 : ((Object)$messages).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "LegalAiChatResponse(conversationId=" + this.getConversationId() + ", sessionCode=" + this.getSessionCode() + ", answer=" + this.getAnswer() + ", provider=" + this.getProvider() + ", model=" + this.getModel() + ", mode=" + this.getMode() + ", sources=" + String.valueOf(this.getSources()) + ", citations=" + String.valueOf(this.getCitations()) + ", messages=" + String.valueOf(this.getMessages()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public LegalAiChatResponse() {
    }

    @Generated
    public LegalAiChatResponse(Long conversationId, String sessionCode, String answer, String provider, String model, String mode, List<LegalAiSourceResponse> sources, List<LegalAiCitationResponse> citations, List<LegalAiMessageResponse> messages, OffsetDateTime updatedAt) {
        this.conversationId = conversationId;
        this.sessionCode = sessionCode;
        this.answer = answer;
        this.provider = provider;
        this.model = model;
        this.mode = mode;
        this.sources = sources;
        this.citations = citations;
        this.messages = messages;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class LegalAiChatResponseBuilder {
        @Generated
        private Long conversationId;
        @Generated
        private String sessionCode;
        @Generated
        private String answer;
        @Generated
        private String provider;
        @Generated
        private String model;
        @Generated
        private String mode;
        @Generated
        private List<LegalAiSourceResponse> sources;
        @Generated
        private List<LegalAiCitationResponse> citations;
        @Generated
        private List<LegalAiMessageResponse> messages;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        LegalAiChatResponseBuilder() {
        }

        @Generated
        public LegalAiChatResponseBuilder conversationId(Long conversationId) {
            this.conversationId = conversationId;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder sessionCode(String sessionCode) {
            this.sessionCode = sessionCode;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder answer(String answer) {
            this.answer = answer;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder provider(String provider) {
            this.provider = provider;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder model(String model) {
            this.model = model;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder mode(String mode) {
            this.mode = mode;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder sources(List<LegalAiSourceResponse> sources) {
            this.sources = sources;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder citations(List<LegalAiCitationResponse> citations) {
            this.citations = citations;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder messages(List<LegalAiMessageResponse> messages) {
            this.messages = messages;
            return this;
        }

        @Generated
        public LegalAiChatResponseBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public LegalAiChatResponse build() {
            return new LegalAiChatResponse(this.conversationId, this.sessionCode, this.answer, this.provider, this.model, this.mode, this.sources, this.citations, this.messages, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "LegalAiChatResponse.LegalAiChatResponseBuilder(conversationId=" + this.conversationId + ", sessionCode=" + this.sessionCode + ", answer=" + this.answer + ", provider=" + this.provider + ", model=" + this.model + ", mode=" + this.mode + ", sources=" + String.valueOf(this.sources) + ", citations=" + String.valueOf(this.citations) + ", messages=" + String.valueOf(this.messages) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }

    public static class LegalAiCitationResponse {
        private Integer id;
        private String document;
        private String section;
        private String chunkId;
        private String uid;
        private String url;
        private String excerpt;

        @Generated
        public static LegalAiCitationResponseBuilder builder() {
            return new LegalAiCitationResponseBuilder();
        }

        @Generated
        public Integer getId() {
            return this.id;
        }

        @Generated
        public String getDocument() {
            return this.document;
        }

        @Generated
        public String getSection() {
            return this.section;
        }

        @Generated
        public String getChunkId() {
            return this.chunkId;
        }

        @Generated
        public String getUid() {
            return this.uid;
        }

        @Generated
        public String getUrl() {
            return this.url;
        }

        @Generated
        public String getExcerpt() {
            return this.excerpt;
        }

        @Generated
        public void setId(Integer id) {
            this.id = id;
        }

        @Generated
        public void setDocument(String document) {
            this.document = document;
        }

        @Generated
        public void setSection(String section) {
            this.section = section;
        }

        @Generated
        public void setChunkId(String chunkId) {
            this.chunkId = chunkId;
        }

        @Generated
        public void setUid(String uid) {
            this.uid = uid;
        }

        @Generated
        public void setUrl(String url) {
            this.url = url;
        }

        @Generated
        public void setExcerpt(String excerpt) {
            this.excerpt = excerpt;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof LegalAiCitationResponse)) {
                return false;
            }
            LegalAiCitationResponse other = (LegalAiCitationResponse)o;
            if (!other.canEqual(this)) {
                return false;
            }
            Integer this$id = this.getId();
            Integer other$id = other.getId();
            if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
                return false;
            }
            String this$document = this.getDocument();
            String other$document = other.getDocument();
            if (this$document == null ? other$document != null : !this$document.equals(other$document)) {
                return false;
            }
            String this$section = this.getSection();
            String other$section = other.getSection();
            if (this$section == null ? other$section != null : !this$section.equals(other$section)) {
                return false;
            }
            String this$chunkId = this.getChunkId();
            String other$chunkId = other.getChunkId();
            if (this$chunkId == null ? other$chunkId != null : !this$chunkId.equals(other$chunkId)) {
                return false;
            }
            String this$uid = this.getUid();
            String other$uid = other.getUid();
            if (this$uid == null ? other$uid != null : !this$uid.equals(other$uid)) {
                return false;
            }
            String this$url = this.getUrl();
            String other$url = other.getUrl();
            if (this$url == null ? other$url != null : !this$url.equals(other$url)) {
                return false;
            }
            String this$excerpt = this.getExcerpt();
            String other$excerpt = other.getExcerpt();
            return !(this$excerpt == null ? other$excerpt != null : !this$excerpt.equals(other$excerpt));
        }

        @Generated
        protected boolean canEqual(Object other) {
            return other instanceof LegalAiCitationResponse;
        }

        @Generated
        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            Integer $id = this.getId();
            result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
            String $document = this.getDocument();
            result = result * 59 + ($document == null ? 43 : $document.hashCode());
            String $section = this.getSection();
            result = result * 59 + ($section == null ? 43 : $section.hashCode());
            String $chunkId = this.getChunkId();
            result = result * 59 + ($chunkId == null ? 43 : $chunkId.hashCode());
            String $uid = this.getUid();
            result = result * 59 + ($uid == null ? 43 : $uid.hashCode());
            String $url = this.getUrl();
            result = result * 59 + ($url == null ? 43 : $url.hashCode());
            String $excerpt = this.getExcerpt();
            result = result * 59 + ($excerpt == null ? 43 : $excerpt.hashCode());
            return result;
        }

        @Generated
        public String toString() {
            return "LegalAiChatResponse.LegalAiCitationResponse(id=" + this.getId() + ", document=" + this.getDocument() + ", section=" + this.getSection() + ", chunkId=" + this.getChunkId() + ", uid=" + this.getUid() + ", url=" + this.getUrl() + ", excerpt=" + this.getExcerpt() + ")";
        }

        @Generated
        public LegalAiCitationResponse() {
        }

        @Generated
        public LegalAiCitationResponse(Integer id, String document, String section, String chunkId, String uid, String url, String excerpt) {
            this.id = id;
            this.document = document;
            this.section = section;
            this.chunkId = chunkId;
            this.uid = uid;
            this.url = url;
            this.excerpt = excerpt;
        }

        @Generated
        public static class LegalAiCitationResponseBuilder {
            @Generated
            private Integer id;
            @Generated
            private String document;
            @Generated
            private String section;
            @Generated
            private String chunkId;
            @Generated
            private String uid;
            @Generated
            private String url;
            @Generated
            private String excerpt;

            @Generated
            LegalAiCitationResponseBuilder() {
            }

            @Generated
            public LegalAiCitationResponseBuilder id(Integer id) {
                this.id = id;
                return this;
            }

            @Generated
            public LegalAiCitationResponseBuilder document(String document) {
                this.document = document;
                return this;
            }

            @Generated
            public LegalAiCitationResponseBuilder section(String section) {
                this.section = section;
                return this;
            }

            @Generated
            public LegalAiCitationResponseBuilder chunkId(String chunkId) {
                this.chunkId = chunkId;
                return this;
            }

            @Generated
            public LegalAiCitationResponseBuilder uid(String uid) {
                this.uid = uid;
                return this;
            }

            @Generated
            public LegalAiCitationResponseBuilder url(String url) {
                this.url = url;
                return this;
            }

            @Generated
            public LegalAiCitationResponseBuilder excerpt(String excerpt) {
                this.excerpt = excerpt;
                return this;
            }

            @Generated
            public LegalAiCitationResponse build() {
                return new LegalAiCitationResponse(this.id, this.document, this.section, this.chunkId, this.uid, this.url, this.excerpt);
            }

            @Generated
            public String toString() {
                return "LegalAiChatResponse.LegalAiCitationResponse.LegalAiCitationResponseBuilder(id=" + this.id + ", document=" + this.document + ", section=" + this.section + ", chunkId=" + this.chunkId + ", uid=" + this.uid + ", url=" + this.url + ", excerpt=" + this.excerpt + ")";
            }
        }
    }

    public static class LegalAiSourceResponse {
        private String title;
        private String uid;
        private String url;
        private String section;
        private String sourceType;
        private String imageUrl;
        private String provider;

        @Generated
        public static LegalAiSourceResponseBuilder builder() {
            return new LegalAiSourceResponseBuilder();
        }

        @Generated
        public String getTitle() {
            return this.title;
        }

        @Generated
        public String getUid() {
            return this.uid;
        }

        @Generated
        public String getUrl() {
            return this.url;
        }

        @Generated
        public String getSection() {
            return this.section;
        }

        @Generated
        public String getSourceType() {
            return this.sourceType;
        }

        @Generated
        public String getImageUrl() {
            return this.imageUrl;
        }

        @Generated
        public String getProvider() {
            return this.provider;
        }

        @Generated
        public void setTitle(String title) {
            this.title = title;
        }

        @Generated
        public void setUid(String uid) {
            this.uid = uid;
        }

        @Generated
        public void setUrl(String url) {
            this.url = url;
        }

        @Generated
        public void setSection(String section) {
            this.section = section;
        }

        @Generated
        public void setSourceType(String sourceType) {
            this.sourceType = sourceType;
        }

        @Generated
        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        @Generated
        public void setProvider(String provider) {
            this.provider = provider;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof LegalAiSourceResponse)) {
                return false;
            }
            LegalAiSourceResponse other = (LegalAiSourceResponse)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$title = this.getTitle();
            String other$title = other.getTitle();
            if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
                return false;
            }
            String this$uid = this.getUid();
            String other$uid = other.getUid();
            if (this$uid == null ? other$uid != null : !this$uid.equals(other$uid)) {
                return false;
            }
            String this$url = this.getUrl();
            String other$url = other.getUrl();
            if (this$url == null ? other$url != null : !this$url.equals(other$url)) {
                return false;
            }
            String this$section = this.getSection();
            String other$section = other.getSection();
            if (this$section == null ? other$section != null : !this$section.equals(other$section)) {
                return false;
            }
            String this$sourceType = this.getSourceType();
            String other$sourceType = other.getSourceType();
            if (this$sourceType == null ? other$sourceType != null : !this$sourceType.equals(other$sourceType)) {
                return false;
            }
            String this$imageUrl = this.getImageUrl();
            String other$imageUrl = other.getImageUrl();
            if (this$imageUrl == null ? other$imageUrl != null : !this$imageUrl.equals(other$imageUrl)) {
                return false;
            }
            String this$provider = this.getProvider();
            String other$provider = other.getProvider();
            return !(this$provider == null ? other$provider != null : !this$provider.equals(other$provider));
        }

        @Generated
        protected boolean canEqual(Object other) {
            return other instanceof LegalAiSourceResponse;
        }

        @Generated
        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $title = this.getTitle();
            result = result * 59 + ($title == null ? 43 : $title.hashCode());
            String $uid = this.getUid();
            result = result * 59 + ($uid == null ? 43 : $uid.hashCode());
            String $url = this.getUrl();
            result = result * 59 + ($url == null ? 43 : $url.hashCode());
            String $section = this.getSection();
            result = result * 59 + ($section == null ? 43 : $section.hashCode());
            String $sourceType = this.getSourceType();
            result = result * 59 + ($sourceType == null ? 43 : $sourceType.hashCode());
            String $imageUrl = this.getImageUrl();
            result = result * 59 + ($imageUrl == null ? 43 : $imageUrl.hashCode());
            String $provider = this.getProvider();
            result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
            return result;
        }

        @Generated
        public String toString() {
            return "LegalAiChatResponse.LegalAiSourceResponse(title=" + this.getTitle() + ", uid=" + this.getUid() + ", url=" + this.getUrl() + ", section=" + this.getSection() + ", sourceType=" + this.getSourceType() + ", imageUrl=" + this.getImageUrl() + ", provider=" + this.getProvider() + ")";
        }

        @Generated
        public LegalAiSourceResponse() {
        }

        @Generated
        public LegalAiSourceResponse(String title, String uid, String url, String section, String sourceType, String imageUrl, String provider) {
            this.title = title;
            this.uid = uid;
            this.url = url;
            this.section = section;
            this.sourceType = sourceType;
            this.imageUrl = imageUrl;
            this.provider = provider;
        }

        @Generated
        public static class LegalAiSourceResponseBuilder {
            @Generated
            private String title;
            @Generated
            private String uid;
            @Generated
            private String url;
            @Generated
            private String section;
            @Generated
            private String sourceType;
            @Generated
            private String imageUrl;
            @Generated
            private String provider;

            @Generated
            LegalAiSourceResponseBuilder() {
            }

            @Generated
            public LegalAiSourceResponseBuilder title(String title) {
                this.title = title;
                return this;
            }

            @Generated
            public LegalAiSourceResponseBuilder uid(String uid) {
                this.uid = uid;
                return this;
            }

            @Generated
            public LegalAiSourceResponseBuilder url(String url) {
                this.url = url;
                return this;
            }

            @Generated
            public LegalAiSourceResponseBuilder section(String section) {
                this.section = section;
                return this;
            }

            @Generated
            public LegalAiSourceResponseBuilder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            @Generated
            public LegalAiSourceResponseBuilder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
                return this;
            }

            @Generated
            public LegalAiSourceResponseBuilder provider(String provider) {
                this.provider = provider;
                return this;
            }

            @Generated
            public LegalAiSourceResponse build() {
                return new LegalAiSourceResponse(this.title, this.uid, this.url, this.section, this.sourceType, this.imageUrl, this.provider);
            }

            @Generated
            public String toString() {
                return "LegalAiChatResponse.LegalAiSourceResponse.LegalAiSourceResponseBuilder(title=" + this.title + ", uid=" + this.uid + ", url=" + this.url + ", section=" + this.section + ", sourceType=" + this.sourceType + ", imageUrl=" + this.imageUrl + ", provider=" + this.provider + ")";
            }
        }
    }
}

