/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.entity;

public enum ContractStatus {
    DRAFT("Nh\u00e1p"),
    FINALIZED("\u0110\u00e3 ch\u1ed1t");

    private final String description;

    private ContractStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }
}

