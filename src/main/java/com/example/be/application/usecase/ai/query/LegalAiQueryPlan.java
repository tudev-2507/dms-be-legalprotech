/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.usecase.ai.query;

import java.util.List;

public record LegalAiQueryPlan(Intent intent, List<String> subQueries, boolean needsRag, boolean needsCitation) {
    public LegalAiQueryPlan {
        subQueries = subQueries == null ? List.of() : List.copyOf(subQueries);
    }

    public String retrievalQuery(String originalQuestion) {
        String original;
        String string = original = originalQuestion == null ? "" : originalQuestion.trim();
        if (this.subQueries.isEmpty()) {
            return original;
        }
        return original + "\nC\u00e1c kh\u00eda c\u1ea1nh c\u1ea7n truy xu\u1ea5t:\n- " + String.join((CharSequence)"\n- ", this.subQueries);
    }

    public static enum Intent {
        GENERAL_ADVICE,
        CONTRACT_REVIEW,
        RISK_ANALYSIS,
        LEGAL_RESEARCH,
        DOCUMENT_SUMMARY,
        DOCUMENT_COMPARISON;

    }
}

