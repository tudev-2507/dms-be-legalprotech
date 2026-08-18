/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.port.out;

import com.example.be.domain.entity.User;

public interface JwtPort {
    public String generateToken(User var1);

    public long getExpirationTime();
}

