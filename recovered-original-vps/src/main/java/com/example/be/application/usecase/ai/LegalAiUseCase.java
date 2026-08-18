package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatRequest;
import com.example.be.application.dto.ai.LegalAiChatResponse;
import com.example.be.application.dto.ai.LegalAiConversationResponse;
import com.example.be.application.dto.ai.LegalAiMessageResponse;
import com.example.be.application.service.PermissionChecker;
import com.example.be.domain.entity.User;
import com.example.be.infrastructure.ai.ShopAiClient;
import com.example.be.infrastructure.persistence.entity.LegalAiConversationJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalAiMessageJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalAiRunJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiConversationRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiMessageRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalAiRunRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class LegalAiUseCase {
    private static final Logger log = LoggerFactory.getLogger(LegalAiUseCase.class);
    private static final int MAX_FULL_PAIRS = 7;
    private static final Set<String> AI_ALLOWED_ROLES = Set.of(
            "SUPER_ADMIN",
            "ADMIN",
            "MANAGER_LAWYER",
            "PARTNER",
            "LAWYER",
            "INTERN_LAWYER",
            "TRAINEE"
    );

    private final SpringDataLegalAiConversationRepository conversationRepository;
    private final SpringDataLegalAiMessageRepository messageRepository;
    private final SpringDataLegalAiRunRepository runRepository;
    private final PermissionChecker permissionChecker;
    private final LegalAiPromptBuilder promptBuilder;
    private final LegalAiContextBuilder contextBuilder;
    private final LegalAiAttachmentExtractor attachmentExtractor;
    private final ShopAiClient aiClient;

    public LegalAiUseCase(SpringDataLegalAiConversationRepository conversationRepository,
                          SpringDataLegalAiMessageRepository messageRepository,
                          SpringDataLegalAiRunRepository runRepository,
                          PermissionChecker permissionChecker,
                          LegalAiPromptBuilder promptBuilder,
                          LegalAiContextBuilder contextBuilder,
                          LegalAiAttachmentExtractor attachmentExtractor,
                          ShopAiClient aiClient) {
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.runRepository = runRepository;
        this.permissionChecker = permissionChecker;
        this.promptBuilder = promptBuilder;
        this.contextBuilder = contextBuilder;
        this.attachmentExtractor = attachmentExtractor;
        this.aiClient = aiClient;
    }

    @Transactional
    public LegalAiChatResponse chat(User user, LegalAiChatRequest request, List<MultipartFile> files) {
        requireUse(user);
        LegalAiConversationJpaEntity conversation = getOrCreateConversation(user, request);
        List<LegalAiMessageJpaEntity> recent = messageRepository.findByConversationIdAndArchivedFalseOrderByCreatedAtAsc(conversation.getId());

        if (countPairs(recent) >= MAX_FULL_PAIRS) {
            String newSummary = summarize(conversation.getSummary(), recent);
            conversation.setSummary(newSummary);
            for (LegalAiMessageJpaEntity msg : recent) {
                msg.setArchived(true);
            }
            messageRepository.saveAll(recent);
            conversation = conversationRepository.save(conversation);
            recent = List.of();
        }

        String userText = request.getMessage() == null ? "" : request.getMessage().trim();
        String attachmentContext = saveAttachments(conversation.getId(), files);
        String caseContext = contextBuilder.buildCaseContext(request.getCaseId() != null ? request.getCaseId() : conversation.getCaseId());
        String documentContext = contextBuilder.buildDocumentContext(request.getDocumentIds(), userText);
        if (!attachmentContext.isBlank()) {
            documentContext = (documentContext == null ? "" : documentContext) + "\n" + attachmentContext;
        }
        log.info("[AI_CHAT] conversation_id={} document_context_chars={} has_law_rag={}",
                conversation.getId(),
                documentContext == null ? 0 : documentContext.length(),
                documentContext != null && documentContext.contains("[PUBLIC LAW CORPUS - PAGEINDEX TREE SEARCH]"));

        if (userText.isBlank() && !attachmentContext.isBlank()) {
            userText = "Phân tích các tệp đã tải lên.";
        }
        LegalAiMessageJpaEntity userMessage = LegalAiMessageJpaEntity.builder()
                .conversationId(conversation.getId())
                .role("USER")
                .content(userText)
                .contentType(files == null || files.isEmpty() ? "TEXT" : "TEXT_WITH_ATTACHMENTS")
                .build();
        messageRepository.save(userMessage);

        List<ShopAiClient.AiMessage> promptMessages = promptBuilder.buildChatMessages(
                conversation.getMode(),
                request.getAiConfig(),
                conversation.getSummary(),
                recent,
                caseContext,
                documentContext,
                userText
        );

        ShopAiClient.AiResult aiResult;
        try {
            aiResult = aiClient.chat(promptMessages);
        } catch (Exception e) {
            saveRun(conversation.getId(), "SHOPAIKEY", aiClient.getModel(), promptMessages.toString(), null, null, "ERROR", e.getMessage());
            throw e;
        }

        LegalAiMessageJpaEntity assistantMessage = LegalAiMessageJpaEntity.builder()
                .conversationId(conversation.getId())
                .role("ASSISTANT")
                .content(aiResult.getAnswer())
                .contentType("TEXT")
                .build();
        messageRepository.save(assistantMessage);
        saveRun(conversation.getId(), aiResult.getProvider(), aiResult.getModel(), aiResult.getRequestJson(), aiResult.getResponseJson(), aiResult.getAnswer(), "SUCCESS", null);

        if (conversation.getTitle() == null || conversation.getTitle().isBlank()) {
            conversation.setTitle(promptBuilder.titleFrom(userText));
        }
        conversation = conversationRepository.save(conversation);

        List<LegalAiChatResponse.LegalAiSourceResponse> sources = extractSources(documentContext);
        log.info("[AI_CHAT] conversation_id={} provider={} model={} sources={}",
                conversation.getId(), aiResult.getProvider(), aiResult.getModel(), sources.size());

        return LegalAiChatResponse.builder()
                .conversationId(conversation.getId())
                .answer(aiResult.getAnswer())
                .provider(aiResult.getProvider())
                .model(aiResult.getModel())
                .mode(conversation.getMode())
                .sources(sources)
                .messages(toMessageResponses(messageRepository.findByConversationIdOrderByCreatedAtAsc(conversation.getId())))
                .updatedAt(conversation.getUpdatedAt())
                .build();
    }

    public List<LegalAiConversationResponse> listConversations(User user) {
        requireUse(user);
        return conversationRepository.findTop30ByUserIdOrderByUpdatedAtDesc(user.getId())
                .stream().map(this::toConversationResponse).toList();
    }

    public List<LegalAiMessageResponse> listMessages(User user, Long conversationId) {
        requireUse(user);
        LegalAiConversationJpaEntity conversation = conversationRepository.findByIdAndUserId(conversationId, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đoạn chat #" + conversationId));
        return toMessageResponses(messageRepository.findByConversationIdOrderByCreatedAtAsc(conversation.getId()));
    }

    @Transactional
    public void deleteConversation(User user, Long conversationId) {
        requireUse(user);
        LegalAiConversationJpaEntity conversation = conversationRepository.findByIdAndUserId(conversationId, user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đoạn chat #" + conversationId));
        runRepository.deleteByConversationId(conversation.getId());
        messageRepository.deleteByConversationId(conversation.getId());
        conversationRepository.delete(conversation);
    }

    private LegalAiConversationJpaEntity getOrCreateConversation(User user, LegalAiChatRequest request) {
        if (request.getConversationId() != null) {
            return conversationRepository.findByIdAndUserId(request.getConversationId(), user.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đoạn chat #" + request.getConversationId()));
        }
        return conversationRepository.save(LegalAiConversationJpaEntity.builder()
                .userId(user.getId())
                .caseId(request.getCaseId())
                .mode(request.getMode() == null || request.getMode().isBlank() ? "LEGAL_ADVICE" : request.getMode())
                .title(promptBuilder.titleFrom(request.getMessage()))
                .status("ACTIVE")
                .build());
    }

    private String summarize(String oldSummary, List<LegalAiMessageJpaEntity> recent) {
        List<ShopAiClient.AiMessage> messages = promptBuilder.buildSummaryMessages(oldSummary, recent);
        try {
            return aiClient.chat(messages).getAnswer();
        } catch (Exception e) {
            StringBuilder fallback = new StringBuilder(oldSummary == null ? "" : oldSummary + "\n");
            fallback.append("- Backend chưa tóm tắt được bằng AI provider, giữ rút gọn nội dung gần đây:\n");
            for (LegalAiMessageJpaEntity m : recent) {
                fallback.append("  - ").append(m.getRole()).append(": ").append(limit(m.getContent(), 300)).append("\n");
            }
            return limit(fallback.toString(), 6000);
        }
    }

    private String saveAttachments(Long conversationId, List<MultipartFile> files) {
        if (files == null || files.isEmpty()) return "";
        StringBuilder context = new StringBuilder();
        context.append("[TỆP NGƯỜI DÙNG TẢI LÊN]\n");
        for (MultipartFile file : files) {
            if (file == null || file.isEmpty()) continue;
            try {
                LegalAiAttachmentExtractor.AttachmentData data = attachmentExtractor.saveAndExtract(file);
                messageRepository.save(LegalAiMessageJpaEntity.builder()
                        .conversationId(conversationId)
                        .role("USER_ATTACHMENT")
                        .content("Tệp đính kèm: " + data.fileName())
                        .contentType(data.contentType() == null || !data.contentType().startsWith("image/") ? "FILE" : "IMAGE")
                        .fileName(data.fileName())
                        .filePath(data.filePath())
                        .ocrText(data.extractedText())
                        .build());
                context.append("- ").append(data.fileName()).append(" (").append(data.contentType() == null ? "unknown" : data.contentType()).append(")\n");
                if (data.extractedText() != null && !data.extractedText().isBlank()) {
                    context.append("  Nội dung trích xuất:\n").append(limit(data.extractedText(), 4000)).append("\n");
                } else {
                    context.append("  Chưa có text trích xuất. Nếu là PDF scan hoặc ảnh, cần OCR để phân tích sâu.\n");
                }
            } catch (IOException e) {
                context.append("- Không lưu được tệp ").append(file.getOriginalFilename()).append(": ").append(e.getMessage()).append("\n");
            }
        }
        return context.toString();
    }

    private void saveRun(Long conversationId, String provider, String model, String requestJson, String responseJson, String outputText, String status, String error) {
        runRepository.save(LegalAiRunJpaEntity.builder()
                .conversationId(conversationId)
                .provider(provider)
                .model(model)
                .requestJson(requestJson)
                .responseJson(responseJson)
                .outputText(outputText)
                .status(status)
                .errorMessage(error)
                .build());
    }

    private int countPairs(List<LegalAiMessageJpaEntity> messages) {
        long users = messages.stream().filter(m -> "USER".equals(m.getRole())).count();
        long assistants = messages.stream().filter(m -> "ASSISTANT".equals(m.getRole())).count();
        return (int) Math.min(users, assistants);
    }

    private void requireUse(User user) {
        if (user != null && user.getRole() != null && AI_ALLOWED_ROLES.contains(user.getRole().getCode())) {
            return;
        }
        try {
            permissionChecker.requirePermission(user, "ai.assistant.use");
        } catch (Exception e) {
            throw e;
        }
    }

    private LegalAiConversationResponse toConversationResponse(LegalAiConversationJpaEntity c) {
        return LegalAiConversationResponse.builder()
                .id(c.getId())
                .caseId(c.getCaseId())
                .title(c.getTitle())
                .mode(c.getMode())
                .status(c.getStatus())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .build();
    }

    private List<LegalAiMessageResponse> toMessageResponses(List<LegalAiMessageJpaEntity> messages) {
        return messages.stream()
                .sorted(Comparator.comparing(LegalAiMessageJpaEntity::getCreatedAt, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(m -> LegalAiMessageResponse.builder()
                        .id(m.getId())
                        .role(m.getRole())
                        .content(m.getContent())
                        .contentType(m.getContentType())
                        .fileName(m.getFileName())
                        .createdAt(m.getCreatedAt())
                        .build())
                .toList();
    }

    private List<LegalAiChatResponse.LegalAiSourceResponse> extractSources(String documentContext) {
        if (documentContext == null || documentContext.isBlank()) return List.of();
        Map<String, LegalAiChatResponse.LegalAiSourceResponse> out = new LinkedHashMap<>();

        String nodeId = "";
        String titleLine = "";
        String uid = "";
        String url = "";
        for (String line : documentContext.split("\\R")) {
            String trimmed = clean(line);
            Matcher header = Pattern.compile("^\\[(VBPL-[^\\]]+)]\\s*(.*)$").matcher(trimmed);
            if (header.find()) {
                addSource(out, nodeId, titleLine, uid, url);
                nodeId = clean(header.group(1));
                titleLine = clean(header.group(2));
                uid = "";
                url = "";
                continue;
            }

            if (trimmed.regionMatches(true, 0, "- UID:", 0, 6)) {
                uid = clean(trimmed.substring(6));
            } else if (trimmed.regionMatches(true, 0, "- URL:", 0, 6)) {
                url = clean(trimmed.substring(6));
            }
            if (out.size() >= 8) break;
        }
        addSource(out, nodeId, titleLine, uid, url);
        return new ArrayList<>(out.values());
    }

    private void addSource(Map<String, LegalAiChatResponse.LegalAiSourceResponse> out,
                           String nodeId,
                           String titleLine,
                           String uid,
                           String url) {
        nodeId = clean(nodeId);
        titleLine = clean(titleLine);
        uid = clean(uid);
        url = clean(url);
        if (nodeId.isBlank() && uid.isBlank() && url.isBlank()) return;
        if (url.isBlank() && !uid.isBlank()) {
            url = "https://vbpl.vn/Pages/vbpq-van-ban-goc.aspx?ItemID=" + uid;
        }
        String docTitle = titleLine.isBlank() ? (!uid.isBlank() ? "VBPL-" + uid : nodeId) : titleLine;
        String section = nodeId;
        int split = titleLine.indexOf(" / ");
        if (split >= 0) {
            docTitle = titleLine.substring(0, split).trim();
            section = titleLine.substring(split + 3).trim();
        }
        String key = !url.isBlank() ? url : (!uid.isBlank() ? uid : nodeId);
        out.putIfAbsent(key, LegalAiChatResponse.LegalAiSourceResponse.builder()
                .title(docTitle)
                .uid(uid)
                .url(url)
                .section(section)
                .build());
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private String limit(String value, int max) {
        if (value == null) return "";
        return value.length() <= max ? value : value.substring(0, max) + "...";
    }
}
