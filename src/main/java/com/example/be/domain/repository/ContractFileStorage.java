/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

public interface ContractFileStorage {
    public String store(byte[] var1, String var2);

    public byte[] load(String var1);
}

