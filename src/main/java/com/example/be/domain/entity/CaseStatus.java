/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.entity;

import com.example.be.application.util.LanguageContextHolder;

public enum CaseStatus {
    NEW("M\u1edbi", "\u65b0\u589e"),
    PENDING_VERIFICATION("\u0110\u1ee3i x\u00e1c minh", "\u5f85\u9a57\u8b49"),
    VERIFYING("\u0110ang x\u00e1c minh", "\u9a57\u8b49\u4e2d"),
    CONTRACT_NEGOTIATING("\u0110ang ch\u1ed1t h\u1ee3p \u0111\u1ed3ng", "\u5408\u7d04\u6d3d\u8ac7\u4e2d"),
    CONTRACTED("\u0110\u00e3 ch\u1ed1t h\u1ee3p \u0111\u1ed3ng", "\u5df2\u7c3d\u7d04"),
    PROCESSING("\u0110ang x\u1eed l\u00fd", "\u8655\u7406\u4e2d"),
    PAUSED("T\u1ea1m d\u1eebng", "\u66ab\u505c"),
    ACCEPTANCE_PAYMENT("\u0110ang nghi\u1ec7m thu/thanh to\u00e1n", "\u9a57\u6536/\u4ed8\u6b3e\u4e2d"),
    CLOSED("\u0110\u00e3 \u0111\u00f3ng", "\u5df2\u7d50\u6848");

    private final String descriptionVi;
    private final String descriptionTw;

    private CaseStatus(String descriptionVi, String descriptionTw) {
        this.descriptionVi = descriptionVi;
        this.descriptionTw = descriptionTw;
    }

    public String getDescription() {
        String lan = LanguageContextHolder.getLanguage();
        if ("TW".equalsIgnoreCase(lan)) {
            return this.descriptionTw;
        }
        return this.descriptionVi;
    }
}

