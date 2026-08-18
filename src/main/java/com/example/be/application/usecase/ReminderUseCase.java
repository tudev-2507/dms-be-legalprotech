/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.ReminderRequest;
import com.example.be.application.dto.ReminderResponse;
import com.example.be.application.service.CaseAccessPolicy;
import com.example.be.domain.entity.LegalCase;
import com.example.be.domain.entity.Reminder;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.LegalCaseRepository;
import com.example.be.domain.repository.ReminderRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReminderUseCase {
    private final ReminderRepository reminderRepository;
    private final LegalCaseRepository legalCaseRepository;
    private final CaseAccessPolicy caseAccessPolicy;

    public ReminderUseCase(ReminderRepository reminderRepository, LegalCaseRepository legalCaseRepository, CaseAccessPolicy caseAccessPolicy) {
        this.reminderRepository = reminderRepository;
        this.legalCaseRepository = legalCaseRepository;
        this.caseAccessPolicy = caseAccessPolicy;
    }

    @Transactional
    public ReminderResponse createReminder(ReminderRequest request, User currentUser) {
        LegalCase legalCase = this.legalCaseRepository.findById(request.getLegalCaseId()).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee5 vi\u1ec7c v\u1edbi ID: " + request.getLegalCaseId()));
        this.caseAccessPolicy.requireAccess(legalCase, currentUser);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(request.getDeadline(), formatter);
        OffsetDateTime deadline = OffsetDateTime.of(date, LocalTime.MAX, ZoneOffset.ofHours(7));
        Reminder reminder = Reminder.builder().user(currentUser).legalCase(legalCase).deadline(deadline).note(request.getNote()).build();
        Reminder saved = this.reminderRepository.save(reminder);
        return this.toResponse(saved);
    }

    @Transactional
    public void completeReminder(Long id, User currentUser) {
        Reminder reminder = this.reminderRepository.findById(id).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y nh\u1eafc h\u1ea1n."));
        if (!reminder.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("403_FORBIDDEN: Kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp.");
        }
        reminder.setCompleted(true);
        this.reminderRepository.save(reminder);
    }

    public List<ReminderResponse> getUpcomingReminders(User currentUser) {
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.ofHours(7));
        return this.reminderRepository.findTop3ByUserAndIsCompletedFalseAndDeadlineAfterOrderByDeadlineAsc(currentUser, now).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<ReminderResponse> getReminders(User currentUser) {
        return this.reminderRepository.findByUserOrderByDeadlineAsc(currentUser).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ReminderResponse toResponse(Reminder reminder) {
        String title = null;
        if (reminder.getLegalCase() != null) {
            title = reminder.getLegalCase().getTitle() != null ? reminder.getLegalCase().getTitle() : reminder.getLegalCase().getGeneratedTitle();
        }
        return ReminderResponse.builder().id(reminder.getId()).legalCaseId(reminder.getLegalCase() != null ? reminder.getLegalCase().getId() : null).legalCaseTitle(title).deadline(reminder.getDeadline()).note(reminder.getNote()).isCompleted(reminder.isCompleted()).createdAt(reminder.getCreatedAt()).build();
    }
}

