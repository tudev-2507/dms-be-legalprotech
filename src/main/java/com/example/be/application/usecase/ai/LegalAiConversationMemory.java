/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.usecase.ai.LegalAiPromptBuilder;
import com.example.be.infrastructure.ai.ShopAiClient;
import com.example.be.infrastructure.persistence.entity.LegalAiConversationJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalAiMessageJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiConversationRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiMessageRepository;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Component;

@Component
public class LegalAiConversationMemory {
    private static final int MAX_FULL_PAIRS = 7;
    private static final int MAX_FALLBACK_SUMMARY_CHARS = 6000;
    private final SpringDataLegalAiConversationRepository conversationRepository;
    private final SpringDataLegalAiMessageRepository messageRepository;
    private final LegalAiPromptBuilder promptBuilder;
    private final ShopAiClient aiClient;

    public LegalAiConversationMemory(SpringDataLegalAiConversationRepository conversationRepository, SpringDataLegalAiMessageRepository messageRepository, LegalAiPromptBuilder promptBuilder, ShopAiClient aiClient) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.promptBuilder = promptBuilder;
        this.aiClient = aiClient;
    }

    public MemoryState prepare(LegalAiConversationJpaEntity conversation, List<LegalAiMessageJpaEntity> loadedMessages) {
        List<LegalAiMessageJpaEntity> scopedMessages;
        if (conversation == null || conversation.getId() == null) {
            throw new IllegalArgumentException("Conversation h\u1ee3p l\u1ec7 l\u00e0 b\u1eaft bu\u1ed9c.");
        }
        List<LegalAiMessageJpaEntity> list = scopedMessages = loadedMessages == null ? List.of() : loadedMessages.stream().filter(Objects::nonNull).filter(message -> Objects.equals(conversation.getId(), message.getConversationId())).toList();
        if (this.countPairs(scopedMessages) < 7) {
            return new MemoryState(conversation, scopedMessages);
        }
        String summary = this.summarize(conversation.getSummary(), scopedMessages);
        conversation.setSummary(summary);
        for (LegalAiMessageJpaEntity message2 : scopedMessages) {
            message2.setArchived(true);
        }
        this.messageRepository.saveAll(scopedMessages);
        LegalAiConversationJpaEntity savedConversation = (LegalAiConversationJpaEntity)this.conversationRepository.save(conversation);
        return new MemoryState(savedConversation, List.of());
    }

    private String summarize(String oldSummary, List<LegalAiMessageJpaEntity> recent) {
        List<ShopAiClient.AiMessage> messages = this.promptBuilder.buildSummaryMessages(oldSummary, recent);
        try {
            String answer = this.aiClient.chat(messages).getAnswer();
            if (answer != null && !answer.isBlank()) {
                return this.limit(answer, 6000);
            }
        }
        catch (Exception answer) {
            // empty catch block
        }
        StringBuilder fallback = new StringBuilder();
        if (oldSummary != null && !oldSummary.isBlank()) {
            fallback.append(oldSummary.trim()).append("\n");
        }
        fallback.append("- B\u1ed9 nh\u1edb d\u00e0i h\u1ea1n \u0111\u01b0\u1ee3c c\u1eadp nh\u1eadt t\u1eeb c\u00e1c trao \u0111\u1ed5i g\u1ea7n \u0111\u00e2y:\n");
        for (LegalAiMessageJpaEntity message : recent) {
            if (!"USER".equals(message.getRole()) && !"ASSISTANT".equals(message.getRole())) continue;
            fallback.append("  - ").append(message.getRole()).append(": ").append(this.limit(message.getContent(), 300)).append("\n");
        }
        return this.limit(fallback.toString(), 6000);
    }

    private int countPairs(List<LegalAiMessageJpaEntity> messages) {
        long users = messages.stream().filter(message -> "USER".equals(message.getRole())).count();
        long assistants = messages.stream().filter(message -> "ASSISTANT".equals(message.getRole())).count();
        return (int)Math.min(users, assistants);
    }

    private String limit(String value, int max) {
        if (value == null) {
            return "";
        }
        return value.length() <= max ? value : value.substring(0, max);
    }

    public record MemoryState(LegalAiConversationJpaEntity conversation, List<LegalAiMessageJpaEntity> recentMessages) {
        public MemoryState {
            recentMessages = recentMessages == null ? List.of() : List.copyOf(recentMessages);
        }
    }
}

