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

import com.example.be.application.usecase.ai.LegalAiPageIndexSourceClient;
import com.example.be.application.usecase.ai.LegalAiReranker;
import com.example.be.infrastructure.ai.ShopAiClient;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LegalAiPageIndexRetriever {
    private static final int MAX_NODE_CHARS = 2400;
    private static final int MAX_RETRIEVED_CHARS = 9000;
    private static final int MAX_TREE_CHARS = 9000;
    private static final Pattern HEADING_PATTERN = Pattern.compile("(?m)^(?:\\s*(?:#{1,6}\\s+|\\d+(?:\\.\\d+)*[.)]?\\s+|[IVXLCDM]+[.)]\\s+|[A-Z][.)]\\s+))(.{4,160})$");
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ShopAiClient aiClient;
    private final LegalAiPageIndexSourceClient pageIndexSourceClient;
    private final LegalAiReranker reranker;
    @Value(value="${app.ai.pageindex.enabled:true}")
    private boolean enabled;
    @Value(value="${app.ai.pageindex.min-chars:4500}")
    private int minCharsForTreeRetrieval;
    @Value(value="${app.ai.pageindex.source-enabled:true}")
    private boolean sourceEnabled;
    @Value(value="${app.ai.pageindex.python:python}")
    private String pythonExecutable;
    @Value(value="${app.ai.pageindex.bridge-path:}")
    private String configuredBridgePath;
    @Value(value="${app.ai.pageindex.bridge-timeout-seconds:25}")
    private long bridgeTimeoutSeconds;

    public LegalAiPageIndexRetriever(ShopAiClient aiClient, LegalAiPageIndexSourceClient pageIndexSourceClient, LegalAiReranker reranker) {
        this.aiClient = aiClient;
        this.pageIndexSourceClient = pageIndexSourceClient;
        this.reranker = reranker;
    }

    public String retrieve(String fileName, String contentType, String text, String question) {
        return this.retrieve(fileName, contentType, text, question, null);
    }

    public String retrieve(String fileName, String contentType, String text, String question, String pageIndexDocId) {
        String normalizedText = this.normalize(text);
        if (normalizedText.isBlank()) {
            return "";
        }
        if (!this.enabled || normalizedText.length() < this.minCharsForTreeRetrieval) {
            return this.formatFullDocument(fileName, contentType, normalizedText);
        }
        List<PageNode> nodes = this.buildTreeFromIndexedPageIndex(pageIndexDocId);
        if (nodes.isEmpty()) {
            nodes = this.tryBuildTreeFromPageIndexSource(fileName, contentType, normalizedText, question);
        }
        if (nodes.isEmpty()) {
            nodes = this.buildTree(normalizedText);
        }
        if (nodes.size() <= 1) {
            return this.formatFullDocument(fileName, contentType, normalizedText);
        }
        List<String> selectedIds = this.selectNodesWithReasoning(fileName, nodes, question);
        if (selectedIds.isEmpty()) {
            selectedIds = this.selectNodesByKeywords(nodes, question);
        }
        if (selectedIds.isEmpty()) {
            selectedIds = nodes.stream().sorted(Comparator.comparingInt(n -> n.text.length()).reversed()).limit(3L).map(n -> n.id).toList();
        }
        selectedIds = this.reranker.rerank(question, nodes.stream().map(node -> new LegalAiReranker.Candidate(node.id, node.title, node.summary, node.text)).toList(), selectedIds, 5).stream().map(LegalAiReranker.Candidate::id).toList();
        StringBuilder out = new StringBuilder();
        out.append("[PAGEINDEX TREE RETRIEVAL]\n");
        out.append("- File: ").append(this.nvl(fileName)).append("\n");
        out.append("- Type: ").append(this.nvl(contentType)).append("\n");
        out.append("- Retrieval: reasoning-based tree selection, final answer still uses ShopAiClient model ").append(this.aiClient.getModel()).append("\n\n");
        int used = out.length();
        for (String id : selectedIds) {
            PageNode node2 = this.findNode(nodes, id);
            if (node2 == null) continue;
            String section = this.formatNode(node2, pageIndexDocId);
            if (used + section.length() > 9000) break;
            out.append(section);
            used += section.length();
        }
        return out.toString();
    }

    private List<PageNode> buildTreeFromIndexedPageIndex(String pageIndexDocId) {
        if (pageIndexDocId == null || pageIndexDocId.isBlank()) {
            return List.of();
        }
        return this.pageIndexSourceClient.getStructure(pageIndexDocId).stream().map(n -> new PageNode(n.javaId(), n.level(), n.title(), 0, 0, n.text(), n.summary(), n.pageRef(), n.sourceId())).toList();
    }

    private List<PageNode> tryBuildTreeFromPageIndexSource(String fileName, String contentType, String text, String question) {
        if (!this.sourceEnabled) {
            return List.of();
        }
        Path bridge = this.resolveBridgePath();
        if (bridge == null) {
            return List.of();
        }
        LinkedHashMap<String, String> payload = new LinkedHashMap<String, String>();
        payload.put("file_name", fileName);
        payload.put("content_type", contentType);
        payload.put("text", text);
        payload.put("question", question);
        payload.put("model", this.aiClient.getModel());
        try {
            Process process = new ProcessBuilder(this.pythonExecutable, bridge.toString()).redirectErrorStream(true).start();
            try (OutputStream stdin = process.getOutputStream();){
                stdin.write(this.objectMapper.writeValueAsBytes(payload));
            }
            boolean finished = process.waitFor(this.bridgeTimeoutSeconds, TimeUnit.SECONDS);
            if (!finished) {
                process.destroyForcibly();
                return List.of();
            }
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
            if (output.isBlank()) {
                return List.of();
            }
            Map root = (Map)this.objectMapper.readValue(output, (TypeReference)new TypeReference<Map<String, Object>>(){});
            Object nodesObj = root.get("nodes");
            if (!(nodesObj instanceof List)) {
                return List.of();
            }
            List rawNodes = (List)nodesObj;
            ArrayList<PageNode> nodes = new ArrayList<PageNode>();
            for (Object raw : rawNodes) {
                Map map;
                String nodeText;
                if (!(raw instanceof Map) || (nodeText = this.stringValue((map = (Map)raw).get("text"))).isBlank()) continue;
                nodes.add(new PageNode(this.stringValue(map.get("id")), this.intValue(map.get("level"), 1), this.stringValue(map.get("title")), 0, 0, nodeText, this.stringValue(map.get("summary")), this.stringValue(map.get("page_ref")), this.stringValue(map.get("source_id"))));
            }
            return nodes;
        }
        catch (Exception ignored) {
            return List.of();
        }
    }

    private Path resolveBridgePath() {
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
            return path;
        }
        return null;
    }

    private List<PageNode> buildTree(String text) {
        ArrayList<HeadingMatch> headings = new ArrayList<HeadingMatch>();
        Matcher matcher = HEADING_PATTERN.matcher(text);
        while (matcher.find()) {
            String rawHeading = matcher.group(0).trim();
            String title = matcher.group(1).trim();
            if (this.looksLikeNoise(title)) continue;
            headings.add(new HeadingMatch(rawHeading, title, matcher.start(), matcher.end(), this.levelOf(rawHeading)));
        }
        if (headings.size() < 2) {
            return List.of(new PageNode("N001", 1, "Document", 0, text.length(), text, this.summarize(text), "", ""));
        }
        ArrayList<PageNode> nodes = new ArrayList<PageNode>();
        for (int i = 0; i < headings.size(); ++i) {
            HeadingMatch current = (HeadingMatch)headings.get(i);
            int end = i + 1 < headings.size() ? ((HeadingMatch)headings.get((int)(i + 1))).start : text.length();
            String sectionText = text.substring(current.start, Math.min(end, text.length())).trim();
            if (sectionText.length() < 80) continue;
            nodes.add(new PageNode("N" + String.format("%03d", nodes.size() + 1), current.level, current.title, current.start, end, sectionText, this.summarize(sectionText), "", ""));
        }
        return nodes.isEmpty() ? List.of(new PageNode("N001", 1, "Document", 0, text.length(), text, this.summarize(text), "", "")) : nodes;
    }

    private List<String> selectNodesWithReasoning(String fileName, List<PageNode> nodes, String question) {
        String tree = this.buildTreePrompt(nodes);
        String system = "You are a PageIndex-style document retriever.\nRead the hierarchical document tree and select only the node ids that are most relevant to the user's question.\nReply in valid JSON only:\n{\"thinking\":\"brief reason about relevant nodes\",\"node_list\":[\"N001\",\"N004\"]}\nDo not answer the legal question. Select tight nodes only.\n";
        String user = "File: " + this.nvl(fileName) + "\n\nQuestion:\n" + this.nvl(question) + "\n\nDocument tree:\n" + tree;
        try {
            ShopAiClient.AiResult result = this.aiClient.chat(List.of(new ShopAiClient.AiMessage("system", system), new ShopAiClient.AiMessage("user", user)));
            if (!"SHOPAIKEY".equals(result.getProvider())) {
                return List.of();
            }
            return this.parseNodeIds(result.getAnswer(), nodes);
        }
        catch (Exception ignored) {
            return List.of();
        }
    }

    private String buildTreePrompt(List<PageNode> nodes) {
        StringBuilder out = new StringBuilder();
        for (PageNode node : nodes) {
            if (out.length() > 9000) break;
            out.append("  ".repeat(Math.max(0, Math.min(node.level - 1, 4)))).append("- ").append(node.id).append(" | ").append(node.title).append(" | ").append(node.summary).append("\n");
        }
        return out.toString();
    }

    private List<String> parseNodeIds(String answer, List<PageNode> nodes) {
        LinkedHashSet<String> valid = new LinkedHashSet<String>(nodes.stream().map(n -> n.id).toList());
        LinkedHashSet<String> selected = new LinkedHashSet<String>();
        Matcher matcher = Pattern.compile("N\\d{3,4}").matcher(this.nvl(answer).toUpperCase(Locale.ROOT));
        while (matcher.find()) {
            String id = matcher.group();
            if (valid.contains(id)) {
                selected.add(id);
            }
            if (selected.size() < 5) continue;
            break;
        }
        return new ArrayList<String>(selected);
    }

    private List<String> selectNodesByKeywords(List<PageNode> nodes, String question) {
        List<String> keywords = this.keywords(question);
        if (keywords.isEmpty()) {
            return List.of();
        }
        return nodes.stream().map(node -> new ScoredNode((PageNode)node, this.keywordScore((PageNode)node, keywords))).filter(scored -> scored.score > 0).sorted(Comparator.comparingInt(s -> s.score).reversed()).limit(4L).map(scored -> scored.node.id).toList();
    }

    private int keywordScore(PageNode node, List<String> keywords) {
        String haystack = (node.title + "\n" + node.summary + "\n" + this.limit(node.text, 1200)).toLowerCase(Locale.ROOT);
        int score = 0;
        for (String keyword : keywords) {
            if (!haystack.contains(keyword)) continue;
            ++score;
        }
        return score;
    }

    private List<String> keywords(String question) {
        String normalized = this.normalize(question).toLowerCase(Locale.ROOT);
        if (normalized.isBlank()) {
            return List.of();
        }
        String[] parts = normalized.split("[^\\p{L}\\p{N}]+");
        LinkedHashSet<String> out = new LinkedHashSet<String>();
        for (String part : parts) {
            if (part.length() < 4 || this.isStopWord(part)) continue;
            out.add(part);
        }
        return new ArrayList<String>(out);
    }

    private boolean isStopWord(String value) {
        return Set.of("trong", "duoc", "dang", "nhung", "khong", "what", "when", "where", "which", "that", "this").contains(value);
    }

    private PageNode findNode(List<PageNode> nodes, String id) {
        return nodes.stream().filter(n -> n.id.equals(id)).findFirst().orElse(null);
    }

    private String formatNode(PageNode node, String pageIndexDocId) {
        String content = node.text;
        if (!(content != null && !content.isBlank() || pageIndexDocId == null || pageIndexDocId.isBlank() || node.pageRef == null || node.pageRef.isBlank())) {
            content = this.pageIndexSourceClient.getContent(pageIndexDocId, node.pageRef);
        }
        return "[" + node.id + "] " + node.title + "\n- Summary: " + node.summary + "\n" + (String)(node.pageRef == null || node.pageRef.isBlank() ? "" : "- Page/line range: " + node.pageRef + "\n") + "- Content:\n" + this.limit(content, 2400) + "\n\n";
    }

    private String formatFullDocument(String fileName, String contentType, String text) {
        return "[DOCUMENT CONTEXT]\n- File: " + this.nvl(fileName) + "\n- Type: " + this.nvl(contentType) + "\n- Content:\n" + this.limit(text, 3000) + "\n\n";
    }

    private String summarize(String text) {
        String compact = this.normalize(text);
        return this.limit(compact, 360);
    }

    private int levelOf(String heading) {
        String trimmed = heading.trim();
        if (trimmed.startsWith("#")) {
            int level;
            for (level = 0; level < trimmed.length() && trimmed.charAt(level) == '#'; ++level) {
            }
            return Math.min(level, 6);
        }
        String first = trimmed.split("\\s+", 2)[0].replace(")", ".").replace("(", "");
        long dots = first.chars().filter(ch -> ch == 46).count();
        return (int)Math.max(1L, Math.min(dots + 1L, 6L));
    }

    private boolean looksLikeNoise(String title) {
        String lower = title.toLowerCase(Locale.ROOT);
        return lower.length() < 4 || lower.matches("\\d+") || lower.contains("http://") || lower.contains("https://");
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\r\n", "\n").replace('\r', '\n').replaceAll("[ \\t]+", " ").trim();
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

    private String nvl(String value) {
        return value == null ? "" : value;
    }

    private String limit(String s, int max) {
        if (s == null) {
            return "";
        }
        return s.length() <= max ? s : s.substring(0, max) + "\n...[truncated]";
    }

    private record PageNode(String id, int level, String title, int start, int end, String text, String summary, String pageRef, String sourceId) {
    }

    private record HeadingMatch(String raw, String title, int start, int end, int level) {
    }

    private record ScoredNode(PageNode node, int score) {
    }
}

