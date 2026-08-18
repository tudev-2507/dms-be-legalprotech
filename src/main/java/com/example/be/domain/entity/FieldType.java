/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.entity;

import com.example.be.application.util.MessageUtils;

public enum FieldType {
    TEXT("V\u0103n b\u1ea3n"),
    NUMBER("S\u1ed1"),
    DATE("Ng\u00e0y"),
    MONEY("Ti\u1ec1n t\u1ec7"),
    PARAGRAPH("\u0110o\u1ea1n v\u0103n");

    private final String description;

    private FieldType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return MessageUtils.getMessage("FIELD_TYPE_" + this.name(), this.description);
    }
}

