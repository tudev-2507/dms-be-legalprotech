/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.AudioJobJpaEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataAudioJobRepository
extends JpaRepository<AudioJobJpaEntity, Long> {
    public List<AudioJobJpaEntity> findByUserIdOrderByCreatedAtDesc(Long var1);

    public List<AudioJobJpaEntity> findByStatusOrderByCreatedAtAsc(String var1);
}

