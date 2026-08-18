/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.springframework.http.ContentDisposition
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 *  org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.ai.LegalAiChatRequest;
import com.example.be.application.dto.ai.LegalAiChatResponse;
import com.example.be.application.dto.ai.LegalAiConversationResponse;
import com.example.be.application.dto.ai.LegalAiMessageResponse;
import com.example.be.application.usecase.ai.LegalAiStreamingService;
import com.example.be.application.usecase.ai.LegalAiUseCase;
import com.example.be.domain.entity.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

@RestController
@RequestMapping(value={"/api/v1/ai"})
public class LegalAiController {
    private final LegalAiUseCase useCase;
    private final ObjectMapper objectMapper;
    private final LegalAiStreamingService streamingService;

    public LegalAiController(LegalAiUseCase useCase, ObjectMapper objectMapper, LegalAiStreamingService streamingService) {
        this.useCase = useCase;
        this.objectMapper = objectMapper;
        this.streamingService = streamingService;
    }

    @PostMapping(value={"/chat"}, consumes={"application/json"})
    public ResponseEntity<LegalAiChatResponse> chatJson(@RequestBody LegalAiChatRequest request, Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.chat(this.currentUser(authentication), request, List.of()));
    }

    @PostMapping(value={"/chat"}, consumes={"multipart/form-data"})
    public ResponseEntity<LegalAiChatResponse> chatMultipart(@RequestParam(value="conversationId", required=false) Long conversationId, @RequestParam(value="caseId", required=false) Long caseId, @RequestParam(value="mode", required=false, defaultValue="LEGAL_ADVICE") String mode, @RequestParam(value="message", required=false, defaultValue="") String message, @RequestParam(value="documentIds", required=false) List<Long> documentIds, @RequestParam(value="aiConfig", required=false) String aiConfig, @RequestParam(value="files", required=false) List<MultipartFile> files, Authentication authentication) {
        LegalAiChatRequest request = LegalAiChatRequest.builder().conversationId(conversationId).caseId(caseId).mode(mode).message(message).documentIds(documentIds).aiConfig(this.parseAiConfig(aiConfig)).build();
        return ResponseEntity.ok((Object)this.useCase.chat(this.currentUser(authentication), request, files == null ? List.of() : files));
    }

    @PostMapping(value={"/chat/stream"}, consumes={"multipart/form-data"}, produces={"text/event-stream"})
    public ResponseEntity<StreamingResponseBody> chatStream(@RequestParam(value="conversationId", required=false) Long conversationId, @RequestParam(value="caseId", required=false) Long caseId, @RequestParam(value="mode", required=false, defaultValue="LEGAL_ADVICE") String mode, @RequestParam(value="message", required=false, defaultValue="") String message, @RequestParam(value="documentIds", required=false) List<Long> documentIds, @RequestParam(value="aiConfig", required=false) String aiConfig, @RequestParam(value="files", required=false) List<MultipartFile> files, Authentication authentication) {
        User user = this.currentUser(authentication);
        LegalAiChatRequest request = LegalAiChatRequest.builder().conversationId(conversationId).caseId(caseId).mode(mode).message(message).documentIds(documentIds).aiConfig(this.parseAiConfig(aiConfig)).build();
        List<MultipartFile> safeFiles = files == null ? List.of() : List.copyOf(files);
        StreamingResponseBody stream = this.streamingService.stream(user, request, safeFiles);
        return ((ResponseEntity.BodyBuilder)((ResponseEntity.BodyBuilder)ResponseEntity.ok().header("X-Accel-Buffering", new String[]{"no"})).header("Cache-Control", new String[]{"no-cache, no-transform"})).contentType(MediaType.TEXT_EVENT_STREAM).body((Object)stream);
    }

    @GetMapping(value={"/conversations"})
    public ResponseEntity<List<LegalAiConversationResponse>> conversations(Authentication authentication) {
        return ResponseEntity.ok(this.useCase.listConversations(this.currentUser(authentication)));
    }

    @PostMapping(value={"/conversations"})
    public ResponseEntity<LegalAiConversationResponse> createConversation(Authentication authentication) {
        return ResponseEntity.ok((Object)this.useCase.createConversation(this.currentUser(authentication)));
    }

    @GetMapping(value={"/conversations/{id}/messages"})
    public ResponseEntity<List<LegalAiMessageResponse>> messages(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(this.useCase.listMessages(this.currentUser(authentication), id));
    }

    @GetMapping(value={"/conversations/{id}/download"})
    public ResponseEntity<byte[]> downloadConversation(@PathVariable Long id, Authentication authentication) {
        LegalAiUseCase.MessageDownload file = this.useCase.downloadConversation(this.currentUser(authentication), id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType((String)file.contentType()));
        headers.setContentDisposition(ContentDisposition.attachment().filename(file.fileName(), StandardCharsets.UTF_8).build());
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().headers(headers)).body((Object)file.data());
    }

    @DeleteMapping(value={"/conversations/{id}"})
    public ResponseEntity<Void> deleteConversation(@PathVariable Long id, Authentication authentication) {
        this.useCase.deleteConversation(this.currentUser(authentication), id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value={"/messages/{id}/download"})
    public ResponseEntity<byte[]> downloadMessage(@PathVariable Long id, Authentication authentication) {
        LegalAiUseCase.MessageDownload file = this.useCase.downloadMessage(this.currentUser(authentication), id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType((String)file.contentType()));
        headers.setContentDisposition(ContentDisposition.attachment().filename(file.fileName(), StandardCharsets.UTF_8).build());
        return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().headers(headers)).body((Object)file.data());
    }

    private Map<String, Object> parseAiConfig(String raw) {
        if (raw == null || raw.isBlank()) {
            return Map.of();
        }
        try {
            return (Map)this.objectMapper.readValue(raw, (TypeReference)new TypeReference<Map<String, Object>>(){});
        }
        catch (Exception e) {
            return Map.of();
        }
    }

    private User currentUser(Authentication authentication) {
        Object object;
        if (authentication != null && (object = authentication.getPrincipal()) instanceof User) {
            User user = (User)object;
            return user;
        }
        throw new IllegalArgumentException("Phi\u00ean \u0111\u0103ng nh\u1eadp kh\u00f4ng h\u1ee3p l\u1ec7");
    }
}

