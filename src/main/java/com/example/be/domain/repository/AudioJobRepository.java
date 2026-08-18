/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.AudioJob;
import java.util.List;
import java.util.Optional;

public interface AudioJobRepository {
    public AudioJob save(AudioJob var1);

    public Optional<AudioJob> findById(Long var1);

    public List<AudioJob> findByUserId(Long var1);

    public Optional<AudioJob> findFirstQueued();

    public void deleteById(Long var1);
}

