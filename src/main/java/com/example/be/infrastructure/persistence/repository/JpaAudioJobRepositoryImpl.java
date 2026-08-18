/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.AudioJob;
import com.example.be.domain.repository.AudioJobRepository;
import com.example.be.infrastructure.persistence.entity.AudioJobJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataAudioJobRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class JpaAudioJobRepositoryImpl
implements AudioJobRepository {
    private final SpringDataAudioJobRepository repo;

    public JpaAudioJobRepositoryImpl(SpringDataAudioJobRepository repo) {
        this.repo = repo;
    }

    @Override
    public AudioJob save(AudioJob job) {
        return this.toDomain((AudioJobJpaEntity)this.repo.save(this.toEntity(job)));
    }

    @Override
    public Optional<AudioJob> findById(Long id) {
        return this.repo.findById(id).map(this::toDomain);
    }

    @Override
    public List<AudioJob> findByUserId(Long userId) {
        return this.repo.findByUserIdOrderByCreatedAtDesc(userId).stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<AudioJob> findFirstQueued() {
        List<AudioJobJpaEntity> q = this.repo.findByStatusOrderByCreatedAtAsc("queued");
        return q.isEmpty() ? Optional.empty() : Optional.of(this.toDomain(q.get(0)));
    }

    @Override
    public void deleteById(Long id) {
        this.repo.deleteById(id);
    }

    private AudioJobJpaEntity toEntity(AudioJob d) {
        return AudioJobJpaEntity.builder().id(d.getId()).userId(d.getUserId()).userName(d.getUserName()).meetingTitle(d.getMeetingTitle()).meetingDate(d.getMeetingDate()).participants(d.getParticipants()).originalFilename(d.getOriginalFilename()).sizeBytes(d.getSizeBytes()).audioPath(d.getAudioPath()).audioExt(d.getAudioExt()).status(d.getStatus() != null ? d.getStatus() : "queued").progress(d.getProgress() != null ? d.getProgress() : 0).message(d.getMessage()).transcriptPath(d.getTranscriptPath()).docxPath(d.getDocxPath()).durationSec(d.getDurationSec()).tasksCount(d.getTasksCount()).decisionsCount(d.getDecisionsCount()).build();
    }

    private AudioJob toDomain(AudioJobJpaEntity e) {
        return AudioJob.builder().id(e.getId()).userId(e.getUserId()).userName(e.getUserName()).meetingTitle(e.getMeetingTitle()).meetingDate(e.getMeetingDate()).participants(e.getParticipants()).originalFilename(e.getOriginalFilename()).sizeBytes(e.getSizeBytes()).audioPath(e.getAudioPath()).audioExt(e.getAudioExt()).status(e.getStatus()).progress(e.getProgress()).message(e.getMessage()).transcriptPath(e.getTranscriptPath()).docxPath(e.getDocxPath()).durationSec(e.getDurationSec()).tasksCount(e.getTasksCount()).decisionsCount(e.getDecisionsCount()).createdAt(e.getCreatedAt()).updatedAt(e.getUpdatedAt()).build();
    }
}

