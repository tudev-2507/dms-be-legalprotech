/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class LegalAiSourceCodec {
    private static final TypeReference<List<LegalAiChatResponse.LegalAiSourceResponse>> SOURCE_LIST = new TypeReference<List<LegalAiChatResponse.LegalAiSourceResponse>>(){};
    private final ObjectMapper objectMapper;

    public LegalAiSourceCodec(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public String encode(List<LegalAiChatResponse.LegalAiSourceResponse> sources) {
        if (sources == null || sources.isEmpty()) {
            return "";
        }
        try {
            return this.objectMapper.writeValueAsString(sources);
        }
        catch (Exception ignored) {
            return "";
        }
    }

    public List<LegalAiChatResponse.LegalAiSourceResponse> decode(String value) {
        if (value == null || value.isBlank()) {
            return List.of();
        }
        try {
            List sources = (List)this.objectMapper.readValue(value, SOURCE_LIST);
            return sources == null ? List.of() : List.copyOf(sources);
        }
        catch (Exception ignored) {
            return List.of();
        }
    }
}

