/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatResponse;
import java.util.LinkedHashSet;
import java.util.List;

public record LegalAiProgressMetrics(int documentCount, int selectedChunkCount) {
    public static LegalAiProgressMetrics from(List<LegalAiChatResponse.LegalAiCitationResponse> citations) {
        if (citations == null || citations.isEmpty()) {
            return new LegalAiProgressMetrics(0, 0);
        }
        LinkedHashSet<String> documents = new LinkedHashSet<String>();
        int chunks = 0;
        for (LegalAiChatResponse.LegalAiCitationResponse citation : citations) {
            if (citation == null) continue;
            ++chunks;
            String key = citation.getUid();
            if (key == null || key.isBlank()) {
                key = citation.getDocument();
            }
            if (key == null || key.isBlank()) {
                key = citation.getChunkId();
            }
            if (key == null || key.isBlank()) continue;
            documents.add(key.trim());
        }
        return new LegalAiProgressMetrics(documents.size(), chunks);
    }
}

