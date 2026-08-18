/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class LegalAiDocumentCitationBuilder {
    private static final String DOCUMENT_HEADER = "[T\u00c0I LI\u1ec6U]";

    public List<LegalAiChatResponse.LegalAiSourceResponse> build(String documentContext) {
        if (documentContext == null || documentContext.isBlank()) {
            return List.of();
        }
        LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse> sources = new LinkedHashMap<String, LegalAiChatResponse.LegalAiSourceResponse>();
        Draft draft = null;
        for (String rawLine : documentContext.split("\\R")) {
            String line;
            String string = line = rawLine == null ? "" : rawLine.trim();
            if (DOCUMENT_HEADER.equalsIgnoreCase(line)) {
                this.addSource(sources, draft);
                draft = new Draft();
                continue;
            }
            if (draft == null) continue;
            if (line.regionMatches(true, 0, "- ID:", 0, 5)) {
                draft.id = this.positiveId(line.substring(5));
                continue;
            }
            if (!line.regionMatches(true, 0, "- T\u00ean file:", 0, 11)) continue;
            draft.fileName = line.substring(11).trim();
        }
        this.addSource(sources, draft);
        return List.copyOf(sources.values());
    }

    private void addSource(Map<String, LegalAiChatResponse.LegalAiSourceResponse> sources, Draft draft) {
        if (draft == null || draft.id == null || draft.fileName.isBlank()) {
            return;
        }
        String uid = "DOC-" + draft.id;
        sources.putIfAbsent(uid, LegalAiChatResponse.LegalAiSourceResponse.builder().title(draft.fileName).uid(uid).url("").section("T\u00e0i li\u1ec7u h\u1ed3 s\u01a1 #" + draft.id).sourceType("DOCUMENT").imageUrl("").provider("USER_DOCUMENT").build());
    }

    private Long positiveId(String value) {
        try {
            long id = Long.parseLong(value == null ? "" : value.trim());
            return id > 0L ? Long.valueOf(id) : null;
        }
        catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static final class Draft {
        private Long id;
        private String fileName = "";

        private Draft() {
        }
    }
}

