/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.entity;

import com.example.be.application.util.LanguageContextHolder;

public enum CaseCategory {
    CIVIL("D\u00e2n s\u1ef1", "\u6c11\u4e8b"),
    CRIMINAL("H\u00ecnh s\u1ef1", "\u5211\u4e8b"),
    ADMINISTRATIVE("H\u00e0nh ch\u00ednh", "\u884c\u653f"),
    MARRIAGE_FAMILY("H\u00f4n nh\u00e2n & Gia \u0111\u00ecnh", "\u5a5a\u59fb\u8207\u5bb6\u5ead"),
    LAND_REAL_ESTATE("\u0110\u1ea5t \u0111ai \u2013 B\u1ea5t \u0111\u1ed9ng s\u1ea3n", "\u571f\u5730\u8207\u623f\u5730\u7522"),
    LABOR("Lao \u0111\u1ed9ng", "\u52de\u52d5"),
    CORPORATE_INVESTMENT("Doanh nghi\u1ec7p \u2013 \u0110\u1ea7u t\u01b0", "\u4f01\u696d\u8207\u6295\u8cc7"),
    COMMERCIAL("Kinh doanh \u2013 Th\u01b0\u01a1ng m\u1ea1i", "\u5546\u696d\u8207\u8cbf\u6613"),
    INTELLECTUAL_PROPERTY("S\u1edf h\u1eefu tr\u00ed tu\u1ec7", "\u667a\u6167\u8ca1\u7522\u6b0a"),
    TAX_FINANCE("Thu\u1ebf \u2013 T\u00e0i ch\u00ednh", "\u7a05\u52d9\u8207\u8ca1\u52d9"),
    BANKRUPTCY("Ph\u00e1 s\u1ea3n", "\u7834\u7522"),
    OTHER("Kh\u00e1c", "\u5176\u4ed6");

    private final String descriptionVi;
    private final String descriptionTw;

    private CaseCategory(String descriptionVi, String descriptionTw) {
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

