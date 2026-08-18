/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.usecase.ai;

import java.util.Map;

@FunctionalInterface
public interface LegalAiProgressListener {
    public static final LegalAiProgressListener NONE = event -> {};

    public void onProgress(ProgressEvent var1);

    public record ProgressEvent(String stage, Map<String, Object> data) {
        public ProgressEvent {
            stage = stage == null ? "" : stage;
            data = data == null ? Map.of() : Map.copyOf(data);
        }
    }
}

