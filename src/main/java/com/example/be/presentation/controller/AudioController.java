/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.ContentDisposition
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.ResponseEntity$BodyBuilder
 *  org.springframework.security.core.Authentication
 *  org.springframework.web.bind.annotation.DeleteMapping
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.presentation.controller;

import com.example.be.application.dto.AudioJobResponse;
import com.example.be.application.usecase.AudioUseCase;
import com.example.be.application.util.MessageUtils;
import com.example.be.domain.entity.AudioJob;
import com.example.be.domain.entity.User;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.ContentDisposition;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/api/v1/audio"})
public class AudioController {
    private final AudioUseCase audioUseCase;

    public AudioController(AudioUseCase audioUseCase) {
        this.audioUseCase = audioUseCase;
    }

    @PostMapping(consumes={"multipart/form-data"})
    public ResponseEntity<Map<String, Object>> upload(@RequestParam(value="audio") MultipartFile audio, @RequestParam(value="meeting_title", required=false) String meetingTitle, @RequestParam(value="meeting_date", required=false) String meetingDate, @RequestParam(value="participants", required=false) String participants, Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        try {
            AudioJobResponse data = this.audioUseCase.upload(audio, meetingTitle, meetingDate, participants, user);
            return ResponseEntity.ok(this.ok("\u0110\u00e3 t\u1ea3i l\u00ean. H\u1ec7 th\u1ed1ng s\u1ebd x\u1eed l\u00fd n\u1ec1n.", data));
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(this.err(e));
        }
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> list(Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        try {
            List<AudioJobResponse> data = this.audioUseCase.listForUser(user);
            return ResponseEntity.ok(this.ok("Th\u00e0nh c\u00f4ng", data));
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(this.err(e));
        }
    }

    @GetMapping(value={"/{id}/download"})
    public ResponseEntity<byte[]> download(@PathVariable Long id, @RequestParam(value="kind", defaultValue="docx") String kind, Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        try {
            String path;
            AudioJob job = this.audioUseCase.getOwned(id, user);
            boolean transcript = "transcript".equals(kind);
            String string = path = transcript ? job.getTranscriptPath() : job.getDocxPath();
            if (path == null || !new File(path).exists()) {
                return ResponseEntity.notFound().build();
            }
            byte[] body = Files.readAllBytes(new File(path).toPath());
            String safe = (job.getMeetingTitle() == null ? "bien-ban" : job.getMeetingTitle()).replaceAll("[^\\p{L}\\p{N}\\-_]+", "_");
            String ext = transcript ? "txt" : "docx";
            MediaType type = transcript ? MediaType.TEXT_PLAIN : MediaType.parseMediaType((String)"application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            ContentDisposition cd = ContentDisposition.attachment().filename(safe + "." + ext, StandardCharsets.UTF_8).build();
            return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().header("Content-Disposition", new String[]{cd.toString()})).contentType(type).body((Object)body);
        }
        catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping(value={"/{id}"})
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id, Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        try {
            this.audioUseCase.delete(id, user);
            return ResponseEntity.ok(this.ok("\u0110\u00e3 xo\u00e1 bi\u00ean b\u1ea3n v\u00e0 file ghi \u00e2m.", null));
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(this.err(e));
        }
    }

    private Map<String, Object> ok(String msg, Object data) {
        HashMap<String, Object> r = new HashMap<String, Object>();
        r.put("status", 200);
        r.put("message", MessageUtils.getMessage("SUCCESS", msg));
        if (data != null) {
            r.put("data", data);
        }
        return r;
    }

    private Map<String, Object> err(Exception e) {
        HashMap<String, Object> r = new HashMap<String, Object>();
        r.put("status", 400);
        r.put("message", MessageUtils.getMessage("UNKNOWN", "Request could not be completed."));
        return r;
    }
}

