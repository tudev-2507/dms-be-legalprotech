/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.infrastructure.ai.ShopAiClient;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LegalAiPageIndexSourceClient {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ShopAiClient aiClient;
    @Value(value="${app.ai.pageindex.source-enabled:true}")
    private boolean sourceEnabled;
    @Value(value="${app.ai.pageindex.python:python}")
    private String pythonExecutable;
    @Value(value="${app.ai.pageindex.bridge-path:}")
    private String configuredBridgePath;
    @Value(value="${app.ai.pageindex.workspace:./storage/pageindex-workspace}")
    private String workspace;
    @Value(value="${app.ai.pageindex.bridge-timeout-seconds:90}")
    private long bridgeTimeoutSeconds;
    @Value(value="${app.ai.api-key:${SHOPAIKEY_API_KEY:${OPENAI_API_KEY:}}}")
    private String apiKey;

    public LegalAiPageIndexSourceClient(ShopAiClient aiClient) {
        this.aiClient = aiClient;
    }

    public boolean isEnabled() {
        return this.sourceEnabled && this.resolveBridgePath().isPresent();
    }

    public Optional<IndexResult> indexFile(Path filePath) {
        if (!this.sourceEnabled || filePath == null || !Files.isRegularFile(filePath, new LinkOption[0])) {
            return Optional.empty();
        }
        Map<String, Object> payload = this.basePayload("index");
        payload.put("file_path", filePath.toAbsolutePath().normalize().toString());
        if (this.apiKey != null && !this.apiKey.isBlank()) {
            payload.put("api_key", this.apiKey);
        }
        return this.call(payload, Duration.ofSeconds(Math.max(this.bridgeTimeoutSeconds, 180L))).flatMap(root -> {
            String docId = this.stringValue(root.get("doc_id"));
            if (docId.isBlank()) {
                return Optional.empty();
            }
            return Optional.of(new IndexResult(docId, this.objectMapper.valueToTree(root).toString()));
        });
    }

    public List<PageIndexNode> buildTextTree(String fileName, String contentType, String text) {
        if (!this.sourceEnabled || text == null || text.isBlank()) {
            return List.of();
        }
        Map<String, Object> payload = this.basePayload("text_tree");
        payload.put("file_name", fileName);
        payload.put("content_type", contentType);
        payload.put("text", text);
        return this.readNodes(this.call(payload, Duration.ofSeconds(this.bridgeTimeoutSeconds)).orElse(Map.of()));
    }

    public List<PageIndexNode> getStructure(String docId) {
        if (!this.sourceEnabled || docId == null || docId.isBlank()) {
            return List.of();
        }
        Map<String, Object> payload = this.basePayload("structure");
        payload.put("doc_id", docId);
        return this.readNodes(this.call(payload, Duration.ofSeconds(this.bridgeTimeoutSeconds)).orElse(Map.of()));
    }

    public String getContent(String docId, String pages) {
        if (!this.sourceEnabled || docId == null || docId.isBlank() || pages == null || pages.isBlank()) {
            return "";
        }
        Map<String, Object> payload = this.basePayload("content");
        payload.put("doc_id", docId);
        payload.put("pages", pages);
        return this.call(payload, Duration.ofSeconds(this.bridgeTimeoutSeconds)).map(root -> {
            Object content = root.get("content");
            try {
                return this.objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(content);
            }
            catch (Exception e) {
                return String.valueOf(content);
            }
        }).orElse("");
    }

    private Map<String, Object> basePayload(String command) {
        LinkedHashMap<String, Object> payload = new LinkedHashMap<String, Object>();
        payload.put("command", command);
        payload.put("workspace", Path.of(this.workspace, new String[0]).toAbsolutePath().normalize().toString());
        payload.put("model", this.aiClient.getModel());
        return payload;
    }

    private Optional<Map<String, Object>> call(Map<String, Object> payload, Duration timeout) {
        Optional<Path> bridge = this.resolveBridgePath();
        if (bridge.isEmpty()) {
            return Optional.empty();
        }
        try {
            Process process = new ProcessBuilder(this.pythonExecutable, bridge.get().toString()).redirectErrorStream(true).start();
            try (OutputStream stdin = process.getOutputStream();){
                stdin.write(this.objectMapper.writeValueAsBytes(payload));
            }
            boolean finished = process.waitFor(timeout.toSeconds(), TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
                return Optional.empty();
            }
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
            if (output.isBlank()) {
                return Optional.empty();
            }
            Map root = (Map)this.objectMapper.readValue(output, (TypeReference)new TypeReference<Map<String, Object>>(){});
            if (root.get("error") != null) {
                return Optional.empty();
            }
            return Optional.of(root);
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }

    private Optional<Path> resolveBridgePath() {
        ArrayList<String> candidates = new ArrayList<String>();
        if (this.configuredBridgePath != null && !this.configuredBridgePath.isBlank()) {
            candidates.add(this.configuredBridgePath);
        }
        candidates.add("../../vendor/pageindex_bridge.py");
        candidates.add("../vendor/pageindex_bridge.py");
        candidates.add("vendor/pageindex_bridge.py");
        for (String candidate : candidates) {
            Path path = Path.of(candidate, new String[0]).toAbsolutePath().normalize();
            if (!Files.isRegularFile(path, new LinkOption[0])) continue;
            return Optional.of(path);
        }
        return Optional.empty();
    }

    private List<PageIndexNode> readNodes(Map<String, Object> root) {
        Object nodesObj = root.get("nodes");
        if (!(nodesObj instanceof List)) {
            return List.of();
        }
        List rawNodes = (List)nodesObj;
        ArrayList<PageIndexNode> nodes = new ArrayList<PageIndexNode>();
        for (Object raw : rawNodes) {
            if (!(raw instanceof Map)) continue;
            Map map = (Map)raw;
            String text = this.stringValue(map.get("text"));
            nodes.add(new PageIndexNode(this.stringValue(this.firstNonBlank(map.get("java_id"), map.get("id"))), this.stringValue(map.get("id")), this.intValue(map.get("level"), 1), this.stringValue(map.get("title")), this.stringValue(map.get("summary")), this.stringValue(map.get("page_ref")), text));
        }
        return nodes;
    }

    private Object firstNonBlank(Object first, Object second) {
        String value = this.stringValue(first);
        return value.isBlank() ? second : first;
    }

    private String stringValue(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private int intValue(Object value, int fallback) {
        if (value instanceof Number) {
            Number number = (Number)value;
            return number.intValue();
        }
        try {
            return Integer.parseInt(String.valueOf(value));
        }
        catch (Exception e) {
            return fallback;
        }
    }

    public record PageIndexNode(String javaId, String sourceId, int level, String title, String summary, String pageRef, String text) {
    }

    public record IndexResult(String docId, String rawJson) {
    }
}

