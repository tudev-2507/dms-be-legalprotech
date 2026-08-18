/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.usecase.ai.LegalAiContextBuilder;
import com.example.be.application.usecase.ai.query.LegalAiQueryPlan;
import com.example.be.domain.entity.User;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class LegalAiRetrievalPipeline {
    private final LegalAiContextBuilder contextBuilder;

    public LegalAiRetrievalPipeline(LegalAiContextBuilder contextBuilder) {
        this.contextBuilder = contextBuilder;
    }

    public String retrieve(LegalAiQueryPlan queryPlan, List<Long> documentIds, String retrievalQuery, Long scopedCaseId, User currentUser) {
        if (queryPlan == null || !queryPlan.needsRag()) {
            return "";
        }
        return this.contextBuilder.buildDocumentContext(documentIds, retrievalQuery, scopedCaseId, currentUser);
    }
}

