/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatResponse;
import com.example.be.infrastructure.ai.ShopAiClient;
import java.lang.invoke.CallSite;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class LegalAiCitationBuilder {
    private static final int MAX_CITATIONS = 8;
    private static final int MAX_EXCERPT_CHARS = 500;
    private static final String CORPUS_IMAGE_URL = "assets/lotus-corpus.png";
    private static final Pattern HEADER = Pattern.compile("^\\[(VBPL-[^\\]]+)]\\s*(.*)$");
    private static final Pattern MARKDOWN_LINK = Pattern.compile("\\[([^]\\r\\n]+)]\\((https?://[^\\s)]+)\\)", 2);
    private static final Pattern RAW_URL = Pattern.compile("https?://[^\\s<>\"']+", 2);

    public List<LegalAiChatResponse.LegalAiCitationResponse> build(String documentContext) {
        if (documentContext == null || documentContext.isBlank()) {
            return List.of();
        }
        ArrayList<LegalAiChatResponse.LegalAiCitationResponse> citations = new ArrayList<LegalAiChatResponse.LegalAiCitationResponse>();
        Draft draft = null;
        boolean readingContent = false;
        for (String rawLine : documentContext.split("\\R")) {
            String line = this.clean(rawLine);
            Matcher header = HEADER.matcher(line);
            if (header.find()) {
                this.addCitation(citations, draft);
                if (citations.size() >= 8) break;
                draft = new Draft(this.clean(header.group(1)), this.clean(header.group(2)));
                readingContent = false;
                continue;
            }
            if (draft == null) continue;
            if (line.regionMatches(true, 0, "- UID:", 0, 6)) {
                draft.uid = this.clean(line.substring(6));
                readingContent = false;
                continue;
            }
            if (line.regionMatches(true, 0, "- URL:", 0, 6)) {
                draft.url = this.clean(line.substring(6));
                readingContent = false;
                continue;
            }
            if (line.equalsIgnoreCase("- Content:")) {
                readingContent = true;
                continue;
            }
            if (!readingContent || line.isBlank() || draft.excerpt.length() >= 500) continue;
            if (!draft.excerpt.isEmpty()) {
                draft.excerpt.append(' ');
            }
            draft.excerpt.append(line);
        }
        this.addCitation(citations, draft);
        return List.copyOf(citations);
    }

    public PreparedContext prepare(String documentContext) {
        List<LegalAiChatResponse.LegalAiCitationResponse> citations = this.build(documentContext);
        if (citations.isEmpty()) {
            return new PreparedContext(documentContext == null ? "" : documentContext, List.of());
        }
        LinkedHashMap<String, Integer> citationIds = new LinkedHashMap<String, Integer>();
        for (LegalAiChatResponse.LegalAiCitationResponse citation : citations) {
            citationIds.put(citation.getChunkId(), citation.getId());
        }
        StringBuilder numberedContext = new StringBuilder();
        numberedContext.append("[CITATION MAP]\n");
        numberedContext.append("- Khi s\u1eed d\u1ee5ng nh\u1eadn \u0111\u1ecbnh t\u1eeb ngu\u1ed3n, ch\u1ec9 d\u00f9ng k\u00fd hi\u1ec7u [N] c\u00f3 trong context.\n");
        numberedContext.append("- Kh\u00f4ng t\u1ef1 t\u1ea1o s\u1ed1 citation v\u00e0 kh\u00f4ng d\u1eabn ngu\u1ed3n kh\u00f4ng c\u00f3 trong map.\n\n");
        for (String rawLine : (documentContext == null ? "" : documentContext).split("\\R", -1)) {
            Matcher header = HEADER.matcher(this.clean(rawLine));
            if (header.find() && citationIds.containsKey(this.clean(header.group(1)))) {
                numberedContext.append("[").append(citationIds.get(this.clean(header.group(1)))).append("] ").append(rawLine.trim()).append("\n");
                continue;
            }
            numberedContext.append(rawLine).append("\n");
        }
        return new PreparedContext(numberedContext.toString().trim(), citations);
    }

    public AnswerReferences parseAnswerReferences(String answer) {
        String value = answer == null ? "" : answer.trim();
        Matcher marker = Pattern.compile("(?im)^\\s*(?:ngu\u1ed3n tham kh\u1ea3o|nguon tham khao|tr\u00edch d\u1eabn ngu\u1ed3n|trich dan nguon)\\s*:?[ \\t]*$").matcher(value);
        if (!marker.find()) {
            return new AnswerReferences(value, List.of());
        }
        String cleanAnswer = value.substring(0, marker.start()).trim();
        String referenceBlock = value.substring(marker.end()).trim();
        ArrayList<LegalAiChatResponse.LegalAiSourceResponse> sources = new ArrayList<LegalAiChatResponse.LegalAiSourceResponse>();
        for (String rawLine : referenceBlock.split("\\R")) {
            String section;
            String url;
            String title;
            String line = rawLine.replaceFirst("^[\\s\u2022*+\\-\u2013\u2014\\d.)]+", "").trim();
            if (line.isBlank()) continue;
            Matcher markdown = MARKDOWN_LINK.matcher(line);
            Matcher rawUrl = RAW_URL.matcher(line);
            if (markdown.find()) {
                title = this.clean(markdown.group(1));
                url = this.trimUrl(markdown.group(2));
                section = this.clean(line.substring(markdown.end()).replaceFirst("^[\\s,;:.\\-\u2013\u2014]+", ""));
            } else {
                if (!rawUrl.find()) continue;
                url = this.trimUrl(rawUrl.group());
                title = this.clean(line.substring(0, rawUrl.start()).replaceFirst("[\\s,;:.\\-\u2013\u2014]+$", ""));
                section = this.clean(line.substring(rawUrl.end()).replaceFirst("^[\\s,;:.\\-\u2013\u2014]+", ""));
            }
            if (!this.isHttpUrl(url)) continue;
            if (title.isBlank()) {
                title = url;
            }
            sources.add(LegalAiChatResponse.LegalAiSourceResponse.builder().title(title).section(section).uid("").url(url).sourceType("WEB").provider("LLM").build());
        }
        return new AnswerReferences(cleanAnswer, List.copyOf(sources));
    }

    private int indexOfSection(String line) {
        String normalized = this.normalizeForMatch(line);
        Matcher section = Pattern.compile("\\s(?:dieu|chuong|muc|khoan)\\s+").matcher(normalized);
        if (!section.find()) {
            return -1;
        }
        int normalizedIndex = section.start();
        int seen = 0;
        for (int index = 0; index < line.length(); ++index) {
            char character = line.charAt(index);
            String normalizedCharacter = this.normalizeForMatch(String.valueOf(character));
            if (!normalizedCharacter.isBlank()) {
                if (seen >= normalizedIndex) {
                    int comma = line.lastIndexOf(44, index);
                    return comma >= 0 ? comma : Math.max(0, index - 1);
                }
                seen += normalizedCharacter.length();
                continue;
            }
            if (seen >= normalizedIndex) continue;
            ++seen;
        }
        return -1;
    }

    public List<LegalAiChatResponse.LegalAiCitationResponse> usedByAnswer(List<LegalAiChatResponse.LegalAiCitationResponse> citations, String answer) {
        if (citations == null || citations.isEmpty() || answer == null || answer.isBlank()) {
            return List.of();
        }
        LinkedHashMap<Integer, LegalAiChatResponse.LegalAiCitationResponse> byId = new LinkedHashMap<Integer, LegalAiChatResponse.LegalAiCitationResponse>();
        for (LegalAiChatResponse.LegalAiCitationResponse citation : citations) {
            if (citation == null || citation.getId() == null) continue;
            byId.put(citation.getId(), citation);
        }
        LinkedHashMap<Integer, LegalAiChatResponse.LegalAiCitationResponse> used = new LinkedHashMap<Integer, LegalAiChatResponse.LegalAiCitationResponse>();
        Matcher matcher = Pattern.compile("\\[(\\d{1,2})]").matcher(answer);
        while (matcher.find()) {
            int id = Integer.parseInt(matcher.group(1));
            LegalAiChatResponse.LegalAiCitationResponse citation = (LegalAiChatResponse.LegalAiCitationResponse)byId.get(id);
            if (citation == null) continue;
            used.putIfAbsent(id, citation);
        }
        if (!used.isEmpty()) {
            return List.copyOf(used.values());
        }
        String normalizedAnswer = this.normalizeForMatch(answer);
        for (LegalAiChatResponse.LegalAiCitationResponse citation : citations) {
            String article;
            if (citation == null || citation.getId() == null || !this.mentionsDocument(normalizedAnswer, citation.getDocument()) || !(article = this.extractArticle(citation.getSection())).isBlank() && !normalizedAnswer.contains(article)) continue;
            used.putIfAbsent(citation.getId(), citation);
        }
        return List.copyOf(used.values());
    }

    private boolean mentionsDocument(String normalizedAnswer, String document) {
        String normalizedDocument = this.normalizeForMatch(document);
        if (normalizedDocument.isBlank()) {
            return false;
        }
        if (normalizedAnswer.contains(normalizedDocument)) {
            return true;
        }
        String acronym = this.acronym(normalizedDocument);
        if (acronym.length() >= 4 && Pattern.compile("(^|\\s)" + Pattern.quote(acronym) + "($|\\s)").matcher(normalizedAnswer).find()) {
            return true;
        }
        Matcher legalNumber = Pattern.compile("\\b\\d{1,4}/\\d{4}/[a-z0-9-]+\\b").matcher(normalizedDocument);
        return legalNumber.find() && normalizedAnswer.contains(legalNumber.group());
    }

    private String extractArticle(String section) {
        Matcher matcher = Pattern.compile("\\bdieu\\s+\\d+[a-z]?\\b").matcher(this.normalizeForMatch(section));
        return matcher.find() ? matcher.group() : "";
    }

    private String acronym(String normalizedDocument) {
        StringBuilder result = new StringBuilder();
        for (String word : normalizedDocument.split("[^a-z]+")) {
            if (word.isBlank()) continue;
            result.append(word.charAt(0));
        }
        return result.toString();
    }

    private String normalizeForMatch(String value) {
        String decomposed = Normalizer.normalize(this.clean(value), Normalizer.Form.NFD).replace("\u0110", "D").replace("\u0111", "d").replaceAll("\\p{M}+", "");
        return decomposed.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9/.-]+", " ").replaceAll("\\s+", " ").trim();
    }

    public List<LegalAiChatResponse.LegalAiSourceResponse> toSources(List<LegalAiChatResponse.LegalAiCitationResponse> citations) {
        if (citations == null || citations.isEmpty()) {
            return List.of();
        }
        LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse> sources = new LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse>();
        for (LegalAiChatResponse.LegalAiCitationResponse citation : citations) {
            String key;
            if (citation == null) continue;
            String string = !this.clean(citation.getUrl()).isBlank() ? this.clean(citation.getUrl()) : (key = !this.clean(citation.getUid()).isBlank() ? this.clean(citation.getUid()) : this.clean(citation.getChunkId()));
            if (key.isBlank()) continue;
            sources.putIfAbsent(key, LegalAiChatResponse.LegalAiSourceResponse.builder().title(this.clean(citation.getDocument())).uid(this.clean(citation.getUid())).url(this.clean(citation.getUrl())).section(this.clean(citation.getSection())).sourceType("CORPUS").imageUrl(CORPUS_IMAGE_URL).provider("LOTUS_CORPUS").build());
        }
        return List.copyOf(sources.values());
    }

    public List<LegalAiChatResponse.LegalAiSourceResponse> fromProviderSources(List<ShopAiClient.AiSource> providerSources, String provider) {
        if (providerSources == null || providerSources.isEmpty()) {
            return List.of();
        }
        LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse> sources = new LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse>();
        for (ShopAiClient.AiSource source : providerSources) {
            if (source == null || !this.isHttpUrl(source.url())) continue;
            String url = this.trimUrl(source.url());
            sources.putIfAbsent(url, LegalAiChatResponse.LegalAiSourceResponse.builder().title(this.clean(source.title()).isBlank() ? url : this.clean(source.title())).url(url).uid("").section("").sourceType("WEB").imageUrl(this.isHttpUrl(source.imageUrl()) ? this.trimUrl(source.imageUrl()) : "").provider(this.clean(provider).isBlank() ? "LLM" : this.clean(provider)).build());
        }
        return List.copyOf(sources.values());
    }

    public List<LegalAiChatResponse.LegalAiSourceResponse> selectSources(List<LegalAiChatResponse.LegalAiSourceResponse> corpusSources, List<LegalAiChatResponse.LegalAiSourceResponse> webSources) {
        return this.selectSources(corpusSources, List.of(), webSources);
    }

    public List<LegalAiChatResponse.LegalAiSourceResponse> selectSources(List<LegalAiChatResponse.LegalAiSourceResponse> corpusSources, List<LegalAiChatResponse.LegalAiSourceResponse> documentSources, List<LegalAiChatResponse.LegalAiSourceResponse> webSources) {
        List<LegalAiChatResponse.LegalAiSourceResponse> verifiedCorpus = this.verifiedSources(corpusSources, "CORPUS");
        List<LegalAiChatResponse.LegalAiSourceResponse> verifiedDocuments = this.verifiedDocumentSources(documentSources);
        if (!verifiedCorpus.isEmpty() || !verifiedDocuments.isEmpty()) {
            LinkedHashMap<CallSite, LegalAiChatResponse.LegalAiSourceResponse> trusted = new LinkedHashMap<CallSite, LegalAiChatResponse.LegalAiSourceResponse>();
            for (LegalAiChatResponse.LegalAiSourceResponse source : verifiedCorpus) {
                trusted.putIfAbsent((CallSite)((Object)("CORPUS:" + this.trimUrl(source.getUrl()))), source);
            }
            for (LegalAiChatResponse.LegalAiSourceResponse source : verifiedDocuments) {
                String key = !this.clean(source.getUid()).isBlank() ? this.clean(source.getUid()) : this.clean(source.getTitle());
                trusted.putIfAbsent((CallSite)((Object)("DOCUMENT:" + key)), source);
            }
            return trusted.values().stream().limit(8L).toList();
        }
        return this.verifiedSources(webSources, "WEB");
    }

    private List<LegalAiChatResponse.LegalAiSourceResponse> verifiedDocumentSources(List<LegalAiChatResponse.LegalAiSourceResponse> candidates) {
        if (candidates == null || candidates.isEmpty()) {
            return List.of();
        }
        LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse> sources = new LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse>();
        for (LegalAiChatResponse.LegalAiSourceResponse source : candidates) {
            String key;
            if (source == null || !"DOCUMENT".equalsIgnoreCase(this.clean(source.getSourceType()))) continue;
            String string = key = !this.clean(source.getUid()).isBlank() ? this.clean(source.getUid()) : this.clean(source.getTitle());
            if (key.isBlank()) continue;
            sources.putIfAbsent(key, source);
        }
        return List.copyOf(sources.values());
    }

    private List<LegalAiChatResponse.LegalAiSourceResponse> verifiedSources(List<LegalAiChatResponse.LegalAiSourceResponse> candidates, String sourceType) {
        if (candidates == null || candidates.isEmpty()) {
            return List.of();
        }
        LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse> sources = new LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse>();
        for (LegalAiChatResponse.LegalAiSourceResponse source : candidates) {
            if (source == null || !sourceType.equalsIgnoreCase(this.clean(source.getSourceType())) || !this.isHttpUrl(source.getUrl())) continue;
            sources.putIfAbsent(this.trimUrl(source.getUrl()), source);
        }
        return List.copyOf(sources.values());
    }

    private void addCitation(List<LegalAiChatResponse.LegalAiCitationResponse> citations, Draft draft) {
        String excerpt;
        Object url;
        if (draft == null || citations.size() >= 8 || draft.chunkId.isBlank()) {
            return;
        }
        String document = draft.titleLine;
        String section = draft.chunkId;
        int split = draft.titleLine.indexOf(" / ");
        if (split >= 0) {
            document = this.clean(draft.titleLine.substring(0, split));
            section = this.clean(draft.titleLine.substring(split + 3));
        }
        if (((String)(url = this.clean(draft.url))).isBlank() && !this.clean(draft.uid).isBlank()) {
            url = "https://vbpl.vn/Pages/vbpq-van-ban-goc.aspx?ItemID=" + this.clean(draft.uid);
        }
        if ((excerpt = draft.excerpt.toString()).length() > 500) {
            excerpt = excerpt.substring(0, 500);
        }
        citations.add(LegalAiChatResponse.LegalAiCitationResponse.builder().id(citations.size() + 1).document(document).section(section).chunkId(draft.chunkId).uid(this.clean(draft.uid)).url((String)url).excerpt(excerpt).build());
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private boolean isHttpUrl(String value) {
        String url = this.clean(value).toLowerCase(Locale.ROOT);
        return url.startsWith("https://") || url.startsWith("http://");
    }

    private String trimUrl(String value) {
        return this.clean(value).replaceFirst("[),.;]+$", "");
    }

    private static final class Draft {
        private final String chunkId;
        private final String titleLine;
        private String uid = "";
        private String url = "";
        private final StringBuilder excerpt = new StringBuilder();

        private Draft(String chunkId, String titleLine) {
            this.chunkId = chunkId;
            this.titleLine = titleLine;
        }
    }

    public record PreparedContext(String promptContext, List<LegalAiChatResponse.LegalAiCitationResponse> citations) {
        public PreparedContext {
            promptContext = promptContext == null ? "" : promptContext;
            citations = citations == null ? List.of() : List.copyOf(citations);
        }
    }

    public record AnswerReferences(String answer, List<LegalAiChatResponse.LegalAiSourceResponse> sources) {
        public AnswerReferences {
            answer = answer == null ? "" : answer;
            sources = sources == null ? List.of() : List.copyOf(sources);
        }
    }
}

