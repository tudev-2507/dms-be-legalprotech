/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class LegalAiReranker {
    private static final Pattern DIACRITICS = Pattern.compile("\\p{M}+");
    private static final Pattern NON_ALPHANUMERIC = Pattern.compile("[^a-z0-9\u0111]+");
    private static final Pattern NON_NATIVE_ALPHANUMERIC = Pattern.compile("[^\\p{L}\\p{N}\u0111]+", 256);
    private static final Set<String> STOP_WORDS = Set.of("va", "hoac", "cua", "cho", "cac", "mot", "nhung", "nay", "do", "theo", "trong", "tren", "duoi", "ve", "la", "co", "khong", "muc", "toi", "muon", "dang", "phai", "nao", "tai", "noi", "quan", "cu", "chi", "quy", "dinh", "phap", "luat", "dieu", "khoan", "truc", "tiep", "chinh", "kien", "pham", "vi", "ap", "dung", "nguon", "trich", "dan", "kiem", "chung", "thuc", "hien", "van", "ban", "lien", "can", "khia", "xuat", "chong", "ly");

    public List<Candidate> rerank(String query, List<Candidate> candidates, List<String> preferredIds, int limit) {
        return this.rerankInternal(query, candidates, preferredIds, limit, 0);
    }

    public List<Candidate> rerankRelevant(String query, List<Candidate> candidates, List<String> preferredIds, int limit, int minimumLexicalScore) {
        return this.rerankInternal(query, candidates, preferredIds, limit, Math.max(0, minimumLexicalScore));
    }

    private List<Candidate> rerankInternal(String query, List<Candidate> candidates, List<String> preferredIds, int limit, int minimumLexicalScore) {
        if (candidates == null || candidates.isEmpty() || limit <= 0) {
            return List.of();
        }
        Set<String> queryTerms = this.terms(query);
        String relevanceQuery = this.originalQueryPart(query);
        Set<String> nativeQueryTerms = this.nativeTerms(relevanceQuery);
        Set<String> nativeQueryPhrases = this.nativePhrases(relevanceQuery);
        LinkedHashSet<String> preferred = preferredIds == null ? Set.of() : new LinkedHashSet<String>(preferredIds);
        ArrayList<ScoredCandidate> scored = new ArrayList<ScoredCandidate>();
        for (int index = 0; index < candidates.size(); ++index) {
            int lexicalScore;
            Candidate candidate = candidates.get(index);
            if (candidate == null || candidate.id().isBlank() || (lexicalScore = this.lexicalScore(queryTerms, candidate)) < minimumLexicalScore) continue;
            if (minimumLexicalScore > 0) {
                int minimumPhraseMatches;
                int n = minimumPhraseMatches = nativeQueryPhrases.size() >= 6 ? 2 : 1;
                if (this.nativeMatchCount(nativeQueryTerms, candidate) < 2 || this.nativePhraseMatchCount(nativeQueryPhrases, candidate) < minimumPhraseMatches) continue;
            }
            int score = lexicalScore;
            if (preferred.contains(candidate.id())) {
                score += 3;
            }
            scored.add(new ScoredCandidate(candidate, score, index));
        }
        return scored.stream().sorted(Comparator.comparingInt(ScoredCandidate::score).reversed().thenComparingInt(ScoredCandidate::originalIndex)).limit(limit).map(ScoredCandidate::candidate).toList();
    }

    private int lexicalScore(Set<String> queryTerms, Candidate candidate) {
        if (queryTerms.isEmpty()) {
            return 0;
        }
        Set<String> titleTerms = this.terms(candidate.title());
        Set<String> summaryTerms = this.terms(candidate.summary());
        Set<String> contentTerms = this.terms(candidate.content());
        int score = 0;
        for (String term : queryTerms) {
            if (titleTerms.contains(term)) {
                score += 4;
            }
            if (summaryTerms.contains(term)) {
                score += 2;
            }
            if (!contentTerms.contains(term)) continue;
            ++score;
        }
        return score;
    }

    private Set<String> terms(String value) {
        String normalized = value == null ? "" : value.toLowerCase(Locale.ROOT);
        normalized = Normalizer.normalize(normalized, Normalizer.Form.NFD);
        normalized = DIACRITICS.matcher(normalized).replaceAll("");
        normalized = normalized.replace('\u0111', 'd');
        normalized = NON_ALPHANUMERIC.matcher(normalized).replaceAll(" ").trim();
        LinkedHashSet<String> terms = new LinkedHashSet<String>();
        if (normalized.isBlank()) {
            return terms;
        }
        for (String term : normalized.split("\\s+")) {
            if (term.length() < 2 || STOP_WORDS.contains(term)) continue;
            terms.add(term);
        }
        return terms;
    }

    private int nativeMatchCount(Set<String> queryTerms, Candidate candidate) {
        if (queryTerms.isEmpty()) {
            return 0;
        }
        Set<String> candidateTerms = this.nativeTerms(candidate.title() + " " + candidate.summary() + " " + candidate.content());
        int matches = 0;
        for (String term : queryTerms) {
            if (!candidateTerms.contains(term)) continue;
            ++matches;
        }
        return matches;
    }

    private Set<String> nativeTerms(String value) {
        String normalized = value == null ? "" : value.toLowerCase(Locale.ROOT);
        normalized = NON_NATIVE_ALPHANUMERIC.matcher(normalized).replaceAll(" ").trim();
        LinkedHashSet<String> result = new LinkedHashSet<String>();
        if (normalized.isBlank()) {
            return result;
        }
        for (String term : normalized.split("\\s+")) {
            String stopWordKey = Normalizer.normalize(term, Normalizer.Form.NFD).replaceAll("\\p{M}+", "").replace('\u0111', 'd');
            if (term.length() < 2 || STOP_WORDS.contains(stopWordKey)) continue;
            result.add(term);
        }
        return result;
    }

    private int nativePhraseMatchCount(Set<String> queryPhrases, Candidate candidate) {
        if (queryPhrases.isEmpty()) {
            return 0;
        }
        String candidateText = " " + this.nativeText(candidate.title() + " " + candidate.summary() + " " + candidate.content()) + " ";
        int matches = 0;
        for (String phrase : queryPhrases) {
            if (!candidateText.contains(" " + phrase + " ")) continue;
            ++matches;
        }
        return matches;
    }

    private Set<String> nativePhrases(String value) {
        String normalized = this.nativeText(value);
        LinkedHashSet<String> result = new LinkedHashSet<String>();
        if (normalized.isBlank()) {
            return result;
        }
        String previous = null;
        for (String term : normalized.split("\\s+")) {
            boolean meaningful;
            String stopWordKey = Normalizer.normalize(term, Normalizer.Form.NFD).replaceAll("\\p{M}+", "").replace('\u0111', 'd');
            boolean bl = meaningful = term.length() >= 2 && !STOP_WORDS.contains(stopWordKey);
            if (meaningful && previous != null) {
                result.add(previous + " " + term);
            }
            previous = meaningful ? term : null;
        }
        return result;
    }

    private String nativeText(String value) {
        String normalized = value == null ? "" : value.toLowerCase(Locale.ROOT);
        return NON_NATIVE_ALPHANUMERIC.matcher(normalized).replaceAll(" ").replaceAll("\\s+", " ").trim();
    }

    private String originalQueryPart(String query) {
        String value = query == null ? "" : query;
        int marker = value.indexOf("C\u00e1c kh\u00eda c\u1ea1nh c\u1ea7n truy xu\u1ea5t:");
        return marker < 0 ? value : value.substring(0, marker).trim();
    }

    public record Candidate(String id, String title, String summary, String content) {
        public Candidate {
            id = id == null ? "" : id.trim();
            title = title == null ? "" : title;
            summary = summary == null ? "" : summary;
            content = content == null ? "" : content;
        }
    }

    private record ScoredCandidate(Candidate candidate, int score, int originalIndex) {
    }
}

