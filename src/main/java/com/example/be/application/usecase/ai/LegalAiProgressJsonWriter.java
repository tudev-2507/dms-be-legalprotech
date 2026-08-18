/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.databind.SerializationFeature
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.usecase.ai.LegalAiProgressListener;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.stereotype.Component;

@Component
public class LegalAiProgressJsonWriter {
    private final ObjectMapper objectMapper;

    public LegalAiProgressJsonWriter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper.copy().findAndRegisterModules();
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public String write(LegalAiProgressListener.ProgressEvent event) {
        try {
            return this.objectMapper.writeValueAsString((Object)event);
        }
        catch (JsonProcessingException exception) {
            throw new IllegalStateException("Kh\u00f4ng th\u1ec3 m\u00e3 h\u00f3a s\u1ef1 ki\u1ec7n ti\u1ebfn tr\u00ecnh AI", exception);
        }
    }

    public String writeSse(LegalAiProgressListener.ProgressEvent event) {
        return "event: progress\ndata: " + this.write(event) + "\n\n";
    }
}

