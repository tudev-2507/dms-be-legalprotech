/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonParser
 *  com.fasterxml.jackson.core.JsonToken
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.usecase.ai.LegalAiReranker;
import com.example.be.infrastructure.ai.ShopAiClient;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LegalAiLawCorpusRetriever {
    private static final Logger log = LoggerFactory.getLogger(LegalAiLawCorpusRetriever.class);
    private static final int MAX_TREE_NODES = 40;
    private static final int MAX_RAW_NODES_TO_EXPAND = 120;
    private static final int MAX_CONTEXT_CHARS = 10000;
    private static final Pattern CITATION_PATTERN = Pattern.compile("\\b\\d{1,4}/\\d{4}/[A-Z\u0110]+(?:-[A-Z\u0110]+)*\\b", 66);
    private static final Pattern LEGAL_HEADING_PATTERN = Pattern.compile("^(Ch\u01b0\u01a1ng\\s+[IVXLCDM0-9]+\\b.*|M\u1ee5c\\s+\\d+\\b.*|\u0110i\u1ec1u\\s+\\d+[a-zA-Z]?\\b[.:\\s-].*|\\d+[.)]\\s+\\S.*|[a-z\u0111][)]\\s+\\S.*)$", 66);
    private static final Set<String> IMPORTANT_SHORT_KEYWORDS = Set.of("gia", "dat", "an", "no", "lai", "von", "thue", "phi", "tu", "phat", "hop", "lao", "boi", "hon", "nhan", "vo", "chong", "con", "giadinh", "giaodich");
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ShopAiClient aiClient;
    private final LegalAiReranker reranker;
    @Value(value="${app.ai.law-corpus.enabled:true}")
    private boolean enabled;
    @Value(value="${app.ai.law-corpus.index-path:./storage/pageindex-legal-corpus/corpus.json}")
    private String indexPath;

    public LegalAiLawCorpusRetriever(ShopAiClient aiClient, LegalAiReranker reranker) {
        this.aiClient = aiClient;
        this.reranker = reranker;
    }

    public String retrieve(String question) {
        if (!this.enabled) {
            log.info("[LAW_RAG] skipped: disabled");
            return "";
        }
        if (question == null || question.isBlank()) {
            log.info("[LAW_RAG] skipped: blank question");
            return "";
        }
        List<LawNode> candidates = this.loadCandidates(question);
        log.info("[LAW_RAG] candidates={} question=\"{}\"", (Object)candidates.size(), (Object)this.limit(question, 180).replaceAll("\\s+", " "));
        if (candidates.isEmpty()) {
            log.info("[LAW_RAG] miss: no keyword candidate");
            return "";
        }
        List<String> forced = this.exactCitationNodes(candidates, question);
        List<String> selected = this.reranker.rerankRelevant(question, candidates.stream().map(node -> new LegalAiReranker.Candidate(node.id, node.title, node.summary, node.text)).toList(), forced, 6, 5).stream().map(LegalAiReranker.Candidate::id).toList();
        log.info("[LAW_RAG] index_selected={}", selected);
        if (!forced.isEmpty()) {
            ArrayList<String> merged = new ArrayList<String>(forced);
            merged.addAll(selected);
            selected = merged.stream().distinct().limit(8L).toList();
            log.info("[LAW_RAG] citation_forced={}", forced);
        }
        if ((selected = this.withScopeNodes(candidates, selected)).isEmpty()) {
            log.info("[LAW_RAG] miss: semantic reranker rejected every candidate");
            return "";
        }
        StringBuilder out = new StringBuilder();
        out.append("[PUBLIC LAW CORPUS - PAGEINDEX TREE SEARCH]\n");
        out.append("- Source: vanbanphapluat.co imported corpus\n");
        out.append("- Retrieval: PageIndex-style tree search over API records, not vector search\n\n");
        out.append("[RAG USAGE RULE]\n");
        out.append("- Always state the legal scope of each retrieved section before applying it.\n");
        out.append("- If a retrieved section only applies to a narrow group, do not generalize it to all labor contracts.\n");
        out.append("- If the corpus does not contain the general rule requested by the user, say the current corpus is insufficient and identify the closest available section.\n\n");
        for (String id : selected) {
            LawNode node2 = this.find(candidates, id);
            if (node2 == null) continue;
            String section = "[" + node2.id + "] " + node2.docTitle + " / " + node2.title + "\n- UID: " + node2.uid + "\n" + (String)(node2.sourceUrl == null || node2.sourceUrl.isBlank() ? "" : "- URL: " + node2.sourceUrl + "\n") + "- Content:\n" + this.limit(node2.text, 2200) + "\n\n";
            if (out.length() + section.length() > 10000) break;
            out.append(section);
        }
        log.info("[LAW_RAG] context_chars={} selected_count={}", (Object)out.length(), (Object)selected.size());
        return out.toString();
    }

    private List<String> withScopeNodes(List<LawNode> allNodes, List<String> selected) {
        if (selected.isEmpty()) {
            return selected;
        }
        LinkedHashSet<String> selectedSet = new LinkedHashSet<String>(selected);
        LinkedHashSet<String> docUids = new LinkedHashSet<String>();
        for (String id : selected) {
            LawNode node2 = this.find(allNodes, id);
            if (node2 == null) continue;
            docUids.add(node2.uid);
        }
        ArrayList<String> out = new ArrayList<String>();
        for (String uid : docUids) {
            allNodes.stream().filter(node -> node.uid.equals(uid)).filter(this::isScopeNode).map(LawNode::id).findFirst().ifPresent(out::add);
        }
        out.addAll(selectedSet);
        return out.stream().distinct().limit(8L).toList();
    }

    private boolean isScopeNode(LawNode node) {
        String normalized = this.normalize(node.title + " " + node.summary);
        return normalized.contains("dieu 1") && normalized.contains("pham vi dieu chinh");
    }

    private List<String> selectWithTreeSearch(List<LawNode> nodes, String question) {
        StringBuilder tree = new StringBuilder();
        for (LawNode node : nodes) {
            tree.append("  ".repeat(Math.max(0, Math.min(node.level - 1, 4)))).append("- ").append(node.id).append(" | ").append(node.docTitle).append(" | ").append(node.title).append(" | ").append(this.limit(node.summary, 300)).append("\n");
        }
        String system = "You are given a query and the tree structure of a legal corpus.\nYou need to find all nodes that are likely to contain the answer.\nReply in valid JSON only:\n{\"thinking\":\"your reasoning about which nodes are relevant\",\"node_list\":[\"node_id1\",\"node_id2\"]}\n";
        String user = "Query: " + question + "\n\nDocument tree structure:\n" + String.valueOf(tree);
        try {
            ShopAiClient.AiResult result = this.aiClient.chat(List.of(new ShopAiClient.AiMessage("system", system), new ShopAiClient.AiMessage("user", user)));
            LinkedHashSet<String> valid = new LinkedHashSet<String>(nodes.stream().map(LawNode::id).toList());
            LinkedHashSet<String> selected = new LinkedHashSet<String>();
            Matcher matcher = Pattern.compile("VBPL-[A-Za-z0-9-]+-N\\d{4}(?:-S\\d{4})?").matcher(result.getAnswer());
            while (matcher.find()) {
                String id = matcher.group();
                if (valid.contains(id)) {
                    selected.add(id);
                }
                if (selected.size() < 6) continue;
                break;
            }
            return new ArrayList<String>(selected);
        }
        catch (Exception e) {
            return List.of();
        }
    }

    private List<LawNode> loadNodes() {
        Path path = Path.of(this.indexPath, new String[0]).toAbsolutePath().normalize();
        if (!Files.isRegularFile(path, new LinkOption[0])) {
            log.warn("[LAW_RAG] miss: corpus file not found path={}", (Object)path);
            return List.of();
        }
        try {
            Map root = (Map)this.objectMapper.readValue(Files.readString(path), (TypeReference)new TypeReference<Map<String, Object>>(){});
            Object docsObj = root.get("documents");
            if (!(docsObj instanceof List)) {
                return List.of();
            }
            List docs = (List)docsObj;
            ArrayList<LawNode> out = new ArrayList<LawNode>();
            for (Object docObj : docs) {
                Object nodesObj;
                if (!(docObj instanceof Map)) continue;
                Map doc = (Map)docObj;
                String uid = this.value(doc.get("uid"));
                String docTitle = this.value(doc.get("title"));
                String sourceUrl = this.value(doc.get("source_url"));
                String contentStatus = this.value(doc.get("content_status"));
                String structureType = this.value(doc.get("structure_type"));
                if (!"full_text".equals(contentStatus) || !"legal_article_clause".equals(structureType) || !((nodesObj = doc.get("nodes")) instanceof List)) continue;
                List nodes = (List)nodesObj;
                for (Object nodeObj : nodes) {
                    if (!(nodeObj instanceof Map)) continue;
                    Map node = (Map)nodeObj;
                    out.add(new LawNode(this.value(node.get("id")), uid, docTitle, sourceUrl, this.intValue(node.get("level"), 1), this.value(node.get("title")), this.value(node.get("summary")), this.value(node.get("text"))));
                }
            }
            return out;
        }
        catch (Exception e) {
            log.warn("[LAW_RAG] miss: failed to load corpus path={} error={}", (Object)path, (Object)e.toString());
            return List.of();
        }
    }

    /*
     * Enabled aggressive exception aggregation
     */
    private List<LawNode> loadCandidates(String question) {
        Path path = Path.of(this.indexPath, new String[0]).toAbsolutePath().normalize();
        if (!Files.isRegularFile(path, new LinkOption[0])) {
            log.warn("[LAW_RAG] miss: corpus file not found path={}", (Object)path);
            return List.of();
        }
        PriorityQueue<ScoredNode> rawTop = new PriorityQueue<ScoredNode>(Comparator.comparingInt(ScoredNode::score));
        ArrayList<LawNode> forcedRaw = new ArrayList<LawNode>();
        List<String> questionCitations = this.citations(question);
        long scannedNodes = 0L;
        try (JsonParser parser = this.objectMapper.getFactory().createParser(path.toFile());){
            if (parser.nextToken() != JsonToken.START_OBJECT) {
                List<LawNode> list = List.of();
                return list;
            }
            while (parser.nextToken() != null) {
                if (parser.currentToken() != JsonToken.FIELD_NAME) continue;
                String fieldName = parser.currentName();
                JsonToken token = parser.nextToken();
                if (!"documents".equals(fieldName)) {
                    parser.skipChildren();
                    continue;
                }
                if (token != JsonToken.START_ARRAY) {
                    List<LawNode> list = List.of();
                    return list;
                }
                while (parser.nextToken() == JsonToken.START_OBJECT) {
                    JsonNode nodes;
                    JsonNode doc = (JsonNode)this.objectMapper.readTree(parser);
                    String uid = this.value(doc.get("uid"));
                    Iterator docTitle = this.value(doc.get("title"));
                    String sourceUrl = this.value(doc.get("source_url"));
                    String contentStatus = this.value(doc.get("content_status"));
                    String structureType = this.value(doc.get("structure_type"));
                    if (!"full_text".equals(contentStatus) || !"legal_article_clause".equals(structureType) || (nodes = doc.get("nodes")) == null || !nodes.isArray()) continue;
                    for (JsonNode node : nodes) {
                        int rawScore;
                        ++scannedNodes;
                        LawNode rawNode = new LawNode(this.value(node.get("id")), uid, (String)((Object)docTitle), sourceUrl, this.intValue(node.get("level"), 1), this.value(node.get("title")), this.value(node.get("summary")), this.value(node.get("text")));
                        if (this.matchesAnyCitation(rawNode, questionCitations) && forcedRaw.stream().noneMatch(n -> n.uid.equals(rawNode.uid))) {
                            forcedRaw.add(rawNode);
                        }
                        if ((rawScore = this.score(rawNode, question)) <= 0) continue;
                        ScoredNode scored2 = new ScoredNode(rawNode, rawScore);
                        if (rawTop.size() < 120) {
                            rawTop.offer(scored2);
                            continue;
                        }
                        if (rawTop.peek() == null || rawScore <= rawTop.peek().score()) continue;
                        rawTop.poll();
                        rawTop.offer(scored2);
                    }
                }
            }
            log.info("[LAW_RAG] streamed_nodes={} raw_top={} forced_raw={} index_path={}", new Object[]{scannedNodes, rawTop.size(), forcedRaw.size(), path});
            PriorityQueue<ScoredNode> top = new PriorityQueue<ScoredNode>(Comparator.comparingInt(ScoredNode::score));
            long expandedNodes = 0L;
            ArrayList<ScoredNode> rawForExpansion = new ArrayList<ScoredNode>();
            for (LawNode forced : forcedRaw) {
                rawForExpansion.add(new ScoredNode(forced, Math.max(10000, this.score(forced, question))));
            }
            rawForExpansion.addAll(rawTop.stream().sorted(Comparator.comparingInt(s -> s.score).reversed()).filter(scored -> forcedRaw.stream().noneMatch(n -> n.uid.equals(scored.node().uid))).toList());
            for (ScoredNode raw : rawForExpansion) {
                List<LawNode> searchableNodes = this.expandLegalTree(raw.node());
                expandedNodes += (long)searchableNodes.size();
                for (LawNode lawNode : searchableNodes) {
                    int score = this.score(lawNode, question);
                    if (score <= 0) continue;
                    ScoredNode scored3 = new ScoredNode(lawNode, score);
                    if (top.size() < 40) {
                        top.offer(scored3);
                        continue;
                    }
                    if (top.peek() == null || score <= top.peek().score()) continue;
                    top.poll();
                    top.offer(scored3);
                }
            }
            List<LawNode> out = top.stream().sorted(Comparator.comparingInt(s -> s.score).reversed()).map(ScoredNode::node).toList();
            log.info("[LAW_RAG] streamed_nodes={} expanded_nodes={} selected_top={} index_path={}", new Object[]{scannedNodes, expandedNodes, out.size(), path});
            List<LawNode> list = out;
            return list;
        }
        catch (Exception e) {
            log.warn("[LAW_RAG] miss: failed to stream corpus path={} error={}", (Object)path, (Object)e.toString());
            return List.of();
        }
    }

    private boolean matchesAnyCitation(LawNode node, List<String> citations) {
        if (citations.isEmpty()) {
            return false;
        }
        Set<String> identity = this.citationSet(node.docTitle + " " + node.title + " " + node.summary + " " + this.limit(node.text, 1000));
        for (String citation : citations) {
            if (!identity.contains(citation)) continue;
            return true;
        }
        return false;
    }

    private int score(LawNode node, String question) {
        List<String> keywords = this.keywords(question);
        List<String> citations = this.citations(question);
        if (keywords.isEmpty() && citations.isEmpty()) {
            return 0;
        }
        String haystack = this.normalize(node.docTitle + " " + node.title + " " + node.summary + " " + this.limit(node.text, 3000));
        Set<String> citationHaystack = this.citationSet(node.docTitle + " " + node.title + " " + node.summary + " " + this.limit(node.text, 1000));
        Set<String> docIdentity = this.citationSet(node.docTitle + " " + node.title + " " + this.limit(node.summary, 500));
        int score = 0;
        for (String citation : citations) {
            if (docIdentity.contains(citation)) {
                score += 10000;
                continue;
            }
            if (!citationHaystack.contains(citation)) continue;
            score += 1000;
        }
        String normalizedQuestion = this.normalize(question);
        if (normalizedQuestion.contains("gia dat") && haystack.contains("gia dat")) {
            score += 30;
        }
        if (normalizedQuestion.contains("hop dong lao dong") && haystack.contains("hop dong lao dong")) {
            score += 30;
        }
        if (normalizedQuestion.contains("hon nhan") && haystack.contains("hon nhan")) {
            score += 30;
        }
        if (normalizedQuestion.contains("gia dinh") && haystack.contains("gia dinh")) {
            score += 30;
        }
        for (String keyword : keywords) {
            if (!haystack.contains(keyword)) continue;
            ++score;
        }
        return score;
    }

    private List<String> exactCitationNodes(List<LawNode> nodes, String question) {
        List<String> citations = this.citations(question);
        if (citations.isEmpty()) {
            return List.of();
        }
        ArrayList<String> out = new ArrayList<String>();
        for (LawNode node : nodes) {
            Set<String> identity = this.citationSet(node.docTitle + " " + node.title + " " + this.limit(node.summary, 800));
            for (String citation : citations) {
                if (!identity.contains(citation)) continue;
                out.add(node.id);
                break;
            }
            if (out.size() < 3) continue;
            break;
        }
        return out;
    }

    private List<LawNode> expandLegalTree(LawNode rawNode) {
        String text;
        String string = text = rawNode.text == null ? "" : rawNode.text;
        if (text.length() < 1200 || !this.looksLikeLegalText(text)) {
            return List.of(rawNode);
        }
        ArrayList<LawNode> out = new ArrayList<LawNode>();
        StringBuilder current = new StringBuilder();
        String currentTitle = rawNode.title;
        int currentLevel = Math.max(1, rawNode.level);
        int seq = 1;
        for (String line : text.replace("\r\n", "\n").replace("\r", "\n").split("\n")) {
            String trimmed = line.trim();
            if (this.isLegalHeading(trimmed) && current.length() > 0) {
                out.add(this.nodeFromBlock(rawNode, seq++, currentLevel, currentTitle, current.toString()));
                current.setLength(0);
                currentTitle = trimmed;
                currentLevel = this.legalLevel(trimmed);
            } else if (this.isLegalHeading(trimmed)) {
                currentTitle = trimmed;
                currentLevel = this.legalLevel(trimmed);
            }
            current.append(line).append("\n");
        }
        if (current.length() > 0) {
            out.add(this.nodeFromBlock(rawNode, seq, currentLevel, currentTitle, current.toString()));
        }
        return out.isEmpty() ? List.of(rawNode) : out.stream().filter(node -> node.text.length() > 40).limit(250L).toList();
    }

    private LawNode nodeFromBlock(LawNode rawNode, int seq, int level, String title, String text) {
        String id = rawNode.id + "-S" + String.format("%04d", seq);
        return new LawNode(id, rawNode.uid, rawNode.docTitle, rawNode.sourceUrl, level, title, this.limit(text.trim(), 6000), text.trim());
    }

    private boolean looksLikeLegalText(String text) {
        String normalized = this.normalize(this.limit(text, 5000));
        return normalized.contains("dieu 1") || normalized.contains("chuong i") || normalized.contains("cong hoa xa hoi chu nghia viet nam");
    }

    private boolean isLegalHeading(String line) {
        return line.length() <= 220 && LEGAL_HEADING_PATTERN.matcher(line).matches();
    }

    private int legalLevel(String line) {
        String normalized = this.normalize(line);
        if (normalized.startsWith("chuong ")) {
            return 2;
        }
        if (normalized.startsWith("muc ")) {
            return 3;
        }
        if (normalized.startsWith("dieu ")) {
            return 4;
        }
        if (normalized.matches("^\\d+[.)].*")) {
            return 5;
        }
        return 6;
    }

    private List<String> keywords(String question) {
        String normalized = this.normalize(question);
        String[] parts = normalized.split("[^\\p{L}\\p{N}]+");
        LinkedHashSet<String> out = new LinkedHashSet<String>();
        for (String part : parts) {
            if (part.length() < 4 && !IMPORTANT_SHORT_KEYWORDS.contains(part) && !part.matches("\\d+") || this.isStopWord(part)) continue;
            out.add(part);
        }
        return new ArrayList<String>(out);
    }

    private List<String> citations(String question) {
        LinkedHashSet<String> out = new LinkedHashSet<String>();
        Matcher matcher = CITATION_PATTERN.matcher(question == null ? "" : question.toUpperCase(Locale.ROOT));
        while (matcher.find()) {
            out.add(this.normalizeCitation(matcher.group()));
        }
        return new ArrayList<String>(out);
    }

    private Set<String> citationSet(String value) {
        LinkedHashSet<String> out = new LinkedHashSet<String>();
        Matcher matcher = CITATION_PATTERN.matcher(value == null ? "" : value.toUpperCase(Locale.ROOT));
        while (matcher.find()) {
            out.add(this.normalizeCitation(matcher.group()));
        }
        return out;
    }

    private boolean isStopWord(String value) {
        return Set.of("trong", "duoc", "dang", "nhung", "khong", "theo", "phap", "luat", "what", "when", "where").contains(value);
    }

    private LawNode find(List<LawNode> nodes, String id) {
        return nodes.stream().filter(node -> node.id.equals(id)).findFirst().orElse(null);
    }

    private String normalize(String value) {
        String raw = value == null ? "" : value;
        String n = Normalizer.normalize(raw, Normalizer.Form.NFD).replaceAll("\\p{M}+", "");
        return n.toLowerCase(Locale.ROOT);
    }

    private String normalizeCitation(String value) {
        return this.normalize(value).replaceAll("[^a-z0-9]+", "");
    }

    private String value(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private String value(JsonNode value) {
        return value == null || value.isNull() ? "" : value.asText("");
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

    private int intValue(JsonNode value, int fallback) {
        if (value == null || value.isNull()) {
            return fallback;
        }
        return value.isNumber() ? value.intValue() : this.intValue(value.asText(), fallback);
    }

    private String limit(String value, int max) {
        if (value == null) {
            return "";
        }
        return value.length() <= max ? value : value.substring(0, max) + "\n...[truncated]";
    }

    private record LawNode(String id, String uid, String docTitle, String sourceUrl, int level, String title, String summary, String text) {
    }

    private record ScoredNode(LawNode node, int score) {
    }
}

