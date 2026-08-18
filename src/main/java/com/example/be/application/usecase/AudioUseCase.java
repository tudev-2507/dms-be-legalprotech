/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.AudioJobResponse;
import com.example.be.application.service.AudioProps;
import com.example.be.domain.entity.AudioJob;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.AudioJobRepository;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AudioUseCase {
    private static final List<String> ALLOWED = Arrays.asList("mp3", "wav", "m4a", "mp4", "aac", "ogg", "webm", "flac", "opus");
    private final AudioJobRepository repo;
    private final AudioProps props;

    public AudioUseCase(AudioJobRepository repo, AudioProps props) {
        this.repo = repo;
        this.props = props;
    }

    public AudioJobResponse upload(MultipartFile file, String meetingTitle, String meetingDate, String participants, User user) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Kh\u00f4ng t\u1ea3i \u0111\u01b0\u1ee3c file. Vui l\u00f2ng th\u1eed l\u1ea1i.");
        }
        if (file.getSize() > (long)this.props.maxMb * 1024L * 1024L) {
            throw new RuntimeException("File v\u01b0\u1ee3t qu\u00e1 " + this.props.maxMb + "MB.");
        }
        String orig = file.getOriginalFilename() != null ? file.getOriginalFilename() : "audio";
        String ext = "";
        int dot = orig.lastIndexOf(46);
        if (dot >= 0) {
            ext = orig.substring(dot + 1).toLowerCase(Locale.ROOT);
        }
        if (!ALLOWED.contains(ext)) {
            throw new RuntimeException("\u0110\u1ecbnh d\u1ea1ng kh\u00f4ng h\u1ed7 tr\u1ee3. H\u1ed7 tr\u1ee3: " + String.join((CharSequence)", ", ALLOWED));
        }
        String title = meetingTitle != null && !meetingTitle.isBlank() ? meetingTitle.trim() : "Cu\u1ed9c h\u1ecdp " + String.valueOf(LocalDate.now());
        String date = meetingDate != null && !meetingDate.isBlank() ? meetingDate.trim() : LocalDate.now().toString();
        AudioJob job = this.repo.save(AudioJob.builder().userId(user.getId()).userName(user.getFullName()).meetingTitle(title).meetingDate(date).participants(participants != null ? participants.trim() : "").originalFilename(orig).sizeBytes(file.getSize()).status("preprocessing").progress(0).message("\u0110ang l\u01b0u file...").build());
        Path dir = Paths.get(this.props.storageDir, new String[0]).toAbsolutePath().normalize().resolve(String.valueOf(user.getId())).resolve(String.valueOf(job.getId()));
        Files.createDirectories(dir, new FileAttribute[0]);
        File dest = dir.resolve("audio." + ext).toFile();
        try {
            file.transferTo(dest);
        }
        catch (Exception e) {
            job.setStatus("failed");
            job.setMessage("Kh\u00f4ng l\u01b0u \u0111\u01b0\u1ee3c file v\u00e0o \u1ed5 \u0111\u0129a.");
            this.repo.save(job);
            throw new RuntimeException("Kh\u00f4ng l\u01b0u \u0111\u01b0\u1ee3c file. Ki\u1ec3m tra quy\u1ec1n ghi th\u01b0 m\u1ee5c l\u01b0u tr\u1eef.");
        }
        job.setAudioPath(dest.getAbsolutePath());
        job.setAudioExt(ext);
        job.setStatus("queued");
        job.setProgress(0);
        job.setMessage("\u0110\u00e3 \u0111\u01b0a v\u00e0o h\u00e0ng \u0111\u1ee3i. \u0110ang ch\u1edd x\u1eed l\u00fd.");
        return this.toResponse(this.repo.save(job));
    }

    public List<AudioJobResponse> listForUser(User user) {
        return this.repo.findByUserId(user.getId()).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public AudioJob getOwned(Long id, User user) {
        AudioJob j = this.repo.findById(id).orElseThrow(() -> new RuntimeException("Kh\u00f4ng t\u00ecm th\u1ea5y."));
        if (j.getUserId() == null || !j.getUserId().equals(user.getId())) {
            throw new RuntimeException("403_FORBIDDEN: Kh\u00f4ng c\u00f3 quy\u1ec1n.");
        }
        return j;
    }

    public void delete(Long id, User user) {
        AudioJob j = this.getOwned(id, user);
        try {
            File parent;
            if (j.getAudioPath() != null && (parent = new File(j.getAudioPath()).getParentFile()) != null && parent.isDirectory()) {
                this.deleteDir(parent);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.repo.deleteById(id);
    }

    private void deleteDir(File dir) {
        File[] kids = dir.listFiles();
        if (kids != null) {
            for (File f : kids) {
                if (f.isDirectory()) {
                    this.deleteDir(f);
                    continue;
                }
                f.delete();
            }
        }
        dir.delete();
    }

    private AudioJobResponse toResponse(AudioJob j) {
        boolean hasDocx = j.getDocxPath() != null && new File(j.getDocxPath()).exists();
        boolean hasTrans = j.getTranscriptPath() != null && new File(j.getTranscriptPath()).exists();
        return AudioJobResponse.builder().id(j.getId()).meetingTitle(j.getMeetingTitle()).meetingDate(j.getMeetingDate()).participants(j.getParticipants()).originalFilename(j.getOriginalFilename()).sizeBytes(j.getSizeBytes()).status(j.getStatus()).progress(j.getProgress() != null ? j.getProgress() : 0).message(j.getMessage()).durationSec(j.getDurationSec()).tasksCount(j.getTasksCount()).decisionsCount(j.getDecisionsCount()).hasDocx(hasDocx).hasTranscript(hasTrans).createdAt(j.getCreatedAt()).build();
    }
}

