/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  lombok.Generated
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ShopAiClient {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20L)).build();
    @Value(value="${app.ai.api-url:${SHOPAIKEY_API_URL:${OPENAI_API_URL:https://api.shopaikey.com/v1/chat/completions}}}")
    private String apiUrl;
    @Value(value="${app.ai.api-key:${SHOPAIKEY_API_KEY:${OPENAI_API_KEY:}}}")
    private String apiKey;
    @Value(value="${app.ai.model:${SHOPAIKEY_MODEL:${OPENAI_MODEL:o3}}}")
    private String model;

    public AiResult chat(List<AiMessage> messages) {
        if (this.apiKey == null || this.apiKey.isBlank()) {
            String fallback = "T\u00f4i \u0111\u00e3 nh\u1eadn n\u1ed9i dung. Hi\u1ec7n backend AI \u0111\u00e3 l\u01b0u h\u1ed9i tho\u1ea1i v\u00e0 b\u1ed9 nh\u1edb ng\u1eef c\u1ea3nh, nh\u01b0ng ch\u01b0a c\u1ea5u h\u00ecnh SHOPAIKEY_API_KEY ho\u1eb7c OPENAI_API_KEY n\u00ean ch\u01b0a th\u1ec3 g\u1ecdi m\u00f4 h\u00ecnh th\u1eadt.";
            return AiResult.builder().provider("LOCAL_FALLBACK").model(this.model).answer(fallback).requestJson(this.toJson(Map.of("model", this.model, "messages", messages))).responseJson("{\"fallback\":true}").build();
        }
        LinkedHashMap<String, Object> body = new LinkedHashMap<String, Object>();
        body.put("model", this.model);
        body.put("messages", messages.stream().map(AiMessage::toMap).toList());
        String requestJson = this.toJson(body);
        try {
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(this.apiUrl)).timeout(Duration.ofSeconds(90L)).header("Content-Type", "application/json").header("Authorization", "Bearer " + this.apiKey).POST(HttpRequest.BodyPublishers.ofString(requestJson)).build();
            HttpResponse<String> response = this.httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException("AI provider l\u1ed7i HTTP " + response.statusCode() + ": " + response.body());
            }
            AiResult result = this.parseResponse(response.body(), requestJson);
            result.setProvider("SHOPAIKEY");
            result.setModel(this.model);
            return result;
        }
        catch (Exception e) {
            throw new IllegalStateException("Kh\u00f4ng g\u1ecdi \u0111\u01b0\u1ee3c AI provider: " + e.getMessage(), e);
        }
    }

    public String getModel() {
        return this.model;
    }

    AiResult parseResponse(String responseJson, String requestJson) throws Exception {
        JsonNode root = this.objectMapper.readTree(responseJson);
        return AiResult.builder().answer(this.parseAnswer(root, responseJson)).requestJson(requestJson).responseJson(responseJson).sources(this.parseSources(root)).build();
    }

    private String parseAnswer(JsonNode root, String fallback) {
        JsonNode outputText;
        JsonNode choices = root.path("choices");
        if (choices.isArray() && !choices.isEmpty()) {
            JsonNode first = choices.get(0);
            JsonNode content = first.path("message").path("content");
            if (content.isTextual()) {
                return content.asText();
            }
            JsonNode text = first.path("text");
            if (text.isTextual()) {
                return text.asText();
            }
        }
        if ((outputText = root.path("output_text")).isTextual()) {
            return outputText.asText();
        }
        JsonNode output = root.path("output");
        if (output.isArray()) {
            for (JsonNode item : output) {
                JsonNode content = item.path("content");
                if (!content.isArray()) continue;
                for (JsonNode part : content) {
                    if (!part.path("text").isTextual()) continue;
                    return part.path("text").asText();
                }
            }
        }
        return fallback;
    }

    private List<AiSource> parseSources(JsonNode root) {
        JsonNode output;
        LinkedHashMap<String, AiSource> sources = new LinkedHashMap<String, AiSource>();
        this.collectSources(root.path("citations"), sources);
        this.collectSources(root.path("sources"), sources);
        JsonNode choices = root.path("choices");
        if (choices.isArray()) {
            for (JsonNode choice : choices) {
                JsonNode message = choice.path("message");
                this.collectSources(message.path("annotations"), sources);
                this.collectSources(message.path("citations"), sources);
                this.collectSources(message.path("sources"), sources);
            }
        }
        if ((output = root.path("output")).isArray()) {
            for (JsonNode item : output) {
                JsonNode content = item.path("content");
                if (!content.isArray()) continue;
                for (JsonNode part : content) {
                    this.collectSources(part.path("annotations"), sources);
                    this.collectSources(part.path("citations"), sources);
                }
            }
        }
        return List.copyOf(sources.values());
    }

    private void collectSources(JsonNode node, Map<String, AiSource> sources) {
        String url;
        JsonNode sourceNode;
        if (node == null || node.isMissingNode() || node.isNull()) {
            return;
        }
        if (node.isArray()) {
            node.forEach(item -> this.collectSources((JsonNode)item, sources));
            return;
        }
        if (node.isTextual()) {
            String url2 = this.cleanUrl(node.asText());
            if (this.isHttpUrl(url2)) {
                sources.putIfAbsent(url2, new AiSource(url2, url2, ""));
            }
            return;
        }
        if (!node.isObject()) {
            return;
        }
        JsonNode jsonNode = sourceNode = node.has("url_citation") ? node.path("url_citation") : node;
        if (sourceNode.has("citation") && sourceNode.path("citation").isObject()) {
            sourceNode = sourceNode.path("citation");
        }
        if (this.isHttpUrl(url = this.firstText(sourceNode, "url", "uri", "link"))) {
            String cleanUrl = this.cleanUrl(url);
            String title = this.firstText(sourceNode, "title", "name");
            String imageUrl = this.firstText(sourceNode, "image_url", "imageUrl", "thumbnail_url", "thumbnailUrl");
            sources.putIfAbsent(cleanUrl, new AiSource(title.isBlank() ? cleanUrl : title, cleanUrl, this.isHttpUrl(imageUrl) ? this.cleanUrl(imageUrl) : ""));
        }
    }

    private String firstText(JsonNode node, String ... fields) {
        for (String field : fields) {
            JsonNode value = node.path(field);
            if (!value.isTextual() || value.asText().isBlank()) continue;
            return value.asText().trim();
        }
        return "";
    }

    private boolean isHttpUrl(String value) {
        String url = value == null ? "" : value.trim().toLowerCase();
        return url.startsWith("https://") || url.startsWith("http://");
    }

    private String cleanUrl(String value) {
        return value == null ? "" : value.trim().replaceFirst("[),.;]+$", "");
    }

    private String toJson(Object value) {
        try {
            return this.objectMapper.writeValueAsString(value);
        }
        catch (Exception e) {
            return String.valueOf(value);
        }
    }

    public static class AiResult {
        private String provider;
        private String model;
        private String answer;
        private String requestJson;
        private String responseJson;
        private List<AiSource> sources;

        @Generated
        private static List<AiSource> $default$sources() {
            return List.of();
        }

        @Generated
        public static AiResultBuilder builder() {
            return new AiResultBuilder();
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
        public String getAnswer() {
            return this.answer;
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
        public List<AiSource> getSources() {
            return this.sources;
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
        public void setAnswer(String answer) {
            this.answer = answer;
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
        public void setSources(List<AiSource> sources) {
            this.sources = sources;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof AiResult)) {
                return false;
            }
            AiResult other = (AiResult)o;
            if (!other.canEqual(this)) {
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
            String this$answer = this.getAnswer();
            String other$answer = other.getAnswer();
            if (this$answer == null ? other$answer != null : !this$answer.equals(other$answer)) {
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
            List<AiSource> this$sources = this.getSources();
            List<AiSource> other$sources = other.getSources();
            return !(this$sources == null ? other$sources != null : !((Object)this$sources).equals(other$sources));
        }

        @Generated
        protected boolean canEqual(Object other) {
            return other instanceof AiResult;
        }

        @Generated
        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $provider = this.getProvider();
            result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
            String $model = this.getModel();
            result = result * 59 + ($model == null ? 43 : $model.hashCode());
            String $answer = this.getAnswer();
            result = result * 59 + ($answer == null ? 43 : $answer.hashCode());
            String $requestJson = this.getRequestJson();
            result = result * 59 + ($requestJson == null ? 43 : $requestJson.hashCode());
            String $responseJson = this.getResponseJson();
            result = result * 59 + ($responseJson == null ? 43 : $responseJson.hashCode());
            List<AiSource> $sources = this.getSources();
            result = result * 59 + ($sources == null ? 43 : ((Object)$sources).hashCode());
            return result;
        }

        @Generated
        public String toString() {
            return "ShopAiClient.AiResult(provider=" + this.getProvider() + ", model=" + this.getModel() + ", answer=" + this.getAnswer() + ", requestJson=" + this.getRequestJson() + ", responseJson=" + this.getResponseJson() + ", sources=" + String.valueOf(this.getSources()) + ")";
        }

        @Generated
        public AiResult() {
            this.sources = AiResult.$default$sources();
        }

        @Generated
        public AiResult(String provider, String model, String answer, String requestJson, String responseJson, List<AiSource> sources) {
            this.provider = provider;
            this.model = model;
            this.answer = answer;
            this.requestJson = requestJson;
            this.responseJson = responseJson;
            this.sources = sources;
        }

        @Generated
        public static class AiResultBuilder {
            @Generated
            private String provider;
            @Generated
            private String model;
            @Generated
            private String answer;
            @Generated
            private String requestJson;
            @Generated
            private String responseJson;
            @Generated
            private boolean sources$set;
            @Generated
            private List<AiSource> sources$value;

            @Generated
            AiResultBuilder() {
            }

            @Generated
            public AiResultBuilder provider(String provider) {
                this.provider = provider;
                return this;
            }

            @Generated
            public AiResultBuilder model(String model) {
                this.model = model;
                return this;
            }

            @Generated
            public AiResultBuilder answer(String answer) {
                this.answer = answer;
                return this;
            }

            @Generated
            public AiResultBuilder requestJson(String requestJson) {
                this.requestJson = requestJson;
                return this;
            }

            @Generated
            public AiResultBuilder responseJson(String responseJson) {
                this.responseJson = responseJson;
                return this;
            }

            @Generated
            public AiResultBuilder sources(List<AiSource> sources) {
                this.sources$value = sources;
                this.sources$set = true;
                return this;
            }

            @Generated
            public AiResult build() {
                List<AiSource> sources$value = this.sources$value;
                if (!this.sources$set) {
                    sources$value = AiResult.$default$sources();
                }
                return new AiResult(this.provider, this.model, this.answer, this.requestJson, this.responseJson, sources$value);
            }

            @Generated
            public String toString() {
                return "ShopAiClient.AiResult.AiResultBuilder(provider=" + this.provider + ", model=" + this.model + ", answer=" + this.answer + ", requestJson=" + this.requestJson + ", responseJson=" + this.responseJson + ", sources$value=" + String.valueOf(this.sources$value) + ")";
            }
        }
    }

    public record AiSource(String title, String url, String imageUrl) {
        public AiSource {
            title = title == null ? "" : title.trim();
            url = url == null ? "" : url.trim();
            imageUrl = imageUrl == null ? "" : imageUrl.trim();
        }
    }

    public record AiMessage(String role, String content) {
        public Map<String, Object> toMap() {
            LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
            map.put("role", this.role);
            map.put("content", this.content);
            return map;
        }
    }
}

