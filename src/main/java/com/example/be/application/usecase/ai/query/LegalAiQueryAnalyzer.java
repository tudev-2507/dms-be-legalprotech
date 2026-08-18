/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai.query;

import com.example.be.application.usecase.ai.query.LegalAiQueryPlan;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Component;

@Component
public class LegalAiQueryAnalyzer {
    public LegalAiQueryPlan analyze(String question, boolean hasDocuments) {
        String normalized;
        String string = normalized = question == null ? "" : question.toLowerCase(Locale.ROOT);
        if (this.containsAny(normalized, "so s\u00e1nh", "\u0111\u1ed1i chi\u1ebfu", "kh\u00e1c nhau")) {
            return this.plan(LegalAiQueryPlan.Intent.DOCUMENT_COMPARISON, List.of("C\u00e1c \u0111i\u1ec3m gi\u1ed1ng v\u00e0 kh\u00e1c nhau gi\u1eefa c\u00e1c t\u00e0i li\u1ec7u", "\u0110i\u1ec1u kho\u1ea3n t\u1ea1o ngh\u0129a v\u1ee5 ho\u1eb7c r\u1ee7i ro kh\u00e1c bi\u1ec7t", "C\u0103n c\u1ee9 ph\u00e1p lu\u1eadt li\u00ean quan"));
        }
        if (this.containsAny(normalized, "r\u1ee7i ro", "b\u1ea5t l\u1ee3i", "r\u00e0 so\u00e1t", "ki\u1ec3m tra h\u1ee3p \u0111\u1ed3ng")) {
            return this.plan(LegalAiQueryPlan.Intent.RISK_ANALYSIS, List.of("\u0110i\u1ec1u kho\u1ea3n v\u1ec1 ngh\u0129a v\u1ee5 v\u00e0 thanh to\u00e1n", "\u0110i\u1ec1u kho\u1ea3n ph\u1ea1t, b\u1ed3i th\u01b0\u1eddng v\u00e0 gi\u1edbi h\u1ea1n tr\u00e1ch nhi\u1ec7m", "\u0110i\u1ec1u kho\u1ea3n ch\u1ea5m d\u1ee9t, gia h\u1ea1n v\u00e0 gi\u1ea3i quy\u1ebft tranh ch\u1ea5p", "\u0110i\u1ec1u kho\u1ea3n c\u00f2n thi\u1ebfu ho\u1eb7c b\u1ea5t l\u1ee3i", "C\u0103n c\u1ee9 ph\u00e1p lu\u1eadt li\u00ean quan"));
        }
        if (this.containsAny(normalized, "t\u00f3m t\u1eaft", "t\u1ed5ng h\u1ee3p", "n\u1ed9i dung ch\u00ednh") && hasDocuments) {
            return this.plan(LegalAiQueryPlan.Intent.DOCUMENT_SUMMARY, List.of("Ch\u1ee7 th\u1ec3 v\u00e0 m\u1ee5c \u0111\u00edch c\u1ee7a t\u00e0i li\u1ec7u", "Ngh\u0129a v\u1ee5, th\u1eddi h\u1ea1n v\u00e0 gi\u00e1 tr\u1ecb ch\u00ednh", "\u0110i\u1ec1u kho\u1ea3n c\u1ea7n l\u01b0u \u00fd"));
        }
        if (this.containsAny(normalized, "ly h\u00f4n", "ly d\u1ecb")) {
            return this.plan(LegalAiQueryPlan.Intent.LEGAL_RESEARCH, List.of("ly h\u00f4n \u0111\u01a1n ph\u01b0\u01a1ng v\u00e0 th\u1ea9m quy\u1ec1n c\u1ee7a T\u00f2a \u00e1n", "T\u00f2a \u00e1n n\u01a1i b\u1ecb \u0111\u01a1n c\u01b0 tr\u00fa ho\u1eb7c l\u00e0m vi\u1ec7c", "\u0110i\u1ec1u 35 v\u00e0 \u0110i\u1ec1u 39 B\u1ed9 lu\u1eadt T\u1ed1 t\u1ee5ng d\u00e2n s\u1ef1"));
        }
        if (this.containsAny(normalized, "\u0111i\u1ec1u ", "kho\u1ea3n ", "lu\u1eadt", "ngh\u1ecb \u0111\u1ecbnh", "th\u00f4ng t\u01b0", "c\u0103n c\u1ee9", "khung ph\u00e1p l\u00fd", "c\u01a1 s\u1edf ph\u00e1p l\u00fd", "ngu\u1ed3n ph\u00e1p lu\u1eadt", "ngu\u1ed3n tr\u00edch d\u1eabn", "tr\u00edch d\u1eabn", "d\u1eabn ngu\u1ed3n", "ly h\u00f4n", "h\u00f4n nh\u00e2n", "t\u00f2a \u00e1n", "kh\u1edfi ki\u1ec7n", "th\u1ea9m quy\u1ec1n", "\u00e1n ph\u00ed")) {
            return this.plan(LegalAiQueryPlan.Intent.LEGAL_RESEARCH, List.of());
        }
        if (hasDocuments) {
            return this.plan(LegalAiQueryPlan.Intent.CONTRACT_REVIEW, List.of());
        }
        return new LegalAiQueryPlan(LegalAiQueryPlan.Intent.GENERAL_ADVICE, List.of(), false, false);
    }

    private LegalAiQueryPlan plan(LegalAiQueryPlan.Intent intent, List<String> subQueries) {
        return new LegalAiQueryPlan(intent, subQueries, true, true);
    }

    private boolean containsAny(String value, String ... needles) {
        for (String needle : needles) {
            if (!value.contains(needle)) continue;
            return true;
        }
        return false;
    }
}

