/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.UserDocument;
import java.util.List;
import java.util.Optional;

public interface UserDocumentRepository {
    public UserDocument save(UserDocument var1);

    public List<UserDocument> findMetaByUserId(Long var1);

    public Optional<UserDocument> findById(Long var1);
}

