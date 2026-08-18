/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.domain.repository;

import com.example.be.domain.entity.Reminder;
import com.example.be.domain.entity.User;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface ReminderRepository {
    public Reminder save(Reminder var1);

    public Optional<Reminder> findById(Long var1);

    public List<Reminder> findTop3ByUserAndIsCompletedFalseAndDeadlineAfterOrderByDeadlineAsc(User var1, OffsetDateTime var2);

    public List<Reminder> findByUserOrderByDeadlineAsc(User var1);

    public List<Reminder> findAllOrderByDeadlineAsc();

    public void deleteById(Long var1);
}

