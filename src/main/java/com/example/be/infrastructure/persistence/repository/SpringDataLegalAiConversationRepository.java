/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.infrastructure.persistence.entity.LegalAiConversationJpaEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataLegalAiConversationRepository
extends JpaRepository<LegalAiConversationJpaEntity, Long> {
    public Optional<LegalAiConversationJpaEntity> findByIdAndUserId(Long var1, Long var2);

    public List<LegalAiConversationJpaEntity> findTop30ByUserIdOrderByUpdatedAtDesc(Long var1);
}

