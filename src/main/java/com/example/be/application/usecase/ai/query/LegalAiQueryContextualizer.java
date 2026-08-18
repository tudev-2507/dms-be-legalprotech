/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.usecase.ai.query;

import com.example.be.infrastructure.persistence.entity.LegalAiMessageJpaEntity;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class LegalAiQueryContextualizer {
    private static final int MAX_CONTEXT_CHARS = 3000;
    private static final Set<String> SOURCE_FOLLOW_UP_MARKERS = Set.of("ngu\u1ed3n", "tr\u00edch d\u1eabn", "c\u0103n c\u1ee9 ph\u00e1p l\u00fd", "\u0111i\u1ec1u lu\u1eadt", "v\u0103n b\u1ea3n n\u00e0o");

    public String contextualize(String currentQuestion, List<LegalAiMessageJpaEntity> recentMessages) {
        String current;
        String string = current = currentQuestion == null ? "" : currentQuestion.trim();
        if (!this.isSourceFollowUp(current) || recentMessages == null || recentMessages.isEmpty()) {
            return current;
        }
        for (int index = recentMessages.size() - 1; index >= 0; --index) {
            String priorQuestion;
            LegalAiMessageJpaEntity message = recentMessages.get(index);
            if (message == null || !"USER".equalsIgnoreCase(message.getRole())) continue;
            String string2 = priorQuestion = message.getContent() == null ? "" : message.getContent().trim();
            if (priorQuestion.isBlank() || this.isSourceFollowUp(priorQuestion)) continue;
            if (priorQuestion.length() > 3000) {
                priorQuestion = priorQuestion.substring(0, 3000);
            }
            return priorQuestion + "\nY\u00eau c\u1ea7u n\u1ed1i ti\u1ebfp: " + current;
        }
        return current;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isSourceFollowUp(String question) {
        String normalized = question.toLowerCase(Locale.ROOT);
        if (question.length() > 160) return false;
        if (!SOURCE_FOLLOW_UP_MARKERS.stream().anyMatch(normalized::contains)) return false;
        return true;
    }
}

