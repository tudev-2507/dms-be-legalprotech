/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.entity;

import com.example.be.application.util.LanguageContextHolder;

public enum PaymentStatus {
    UNPAID("Ch\u01b0a thu", "\u672a\u4ed8\u6b3e"),
    PAID("\u0110\u00e3 thu", "\u5df2\u4ed8\u6b3e");

    private final String descriptionVi;
    private final String descriptionTw;

    private PaymentStatus(String descriptionVi, String descriptionTw) {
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

