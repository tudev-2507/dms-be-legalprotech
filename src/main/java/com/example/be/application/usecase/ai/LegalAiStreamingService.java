/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 *  org.springframework.web.multipart.MultipartFile
 *  org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody
 */
package com.example.be.application.usecase.ai;

import com.example.be.application.dto.ai.LegalAiChatRequest;
import com.example.be.application.usecase.ai.LegalAiProgressJsonWriter;
import com.example.be.application.usecase.ai.LegalAiProgressListener;
import com.example.be.application.usecase.ai.LegalAiUseCase;
import com.example.be.domain.entity.User;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

@Component
public class LegalAiStreamingService {
    private static final byte[] BUFFER_BREAKING_KICKOFF = (":" + " ".repeat(8192) + "\n\n").getBytes(StandardCharsets.UTF_8);
    private final LegalAiUseCase useCase;
    private final LegalAiProgressJsonWriter jsonWriter;

    public LegalAiStreamingService(LegalAiUseCase useCase, LegalAiProgressJsonWriter jsonWriter) {
        this.useCase = useCase;
        this.jsonWriter = jsonWriter;
    }

    public StreamingResponseBody stream(User user, LegalAiChatRequest request, List<MultipartFile> files) {
        List<Object> safeFiles = files == null ? List.of() : List.copyOf(files);
        return outputStream -> this.run(outputStream, user, request, safeFiles);
    }

    private void run(OutputStream outputStream, User user, LegalAiChatRequest request, List<MultipartFile> files) throws IOException {
        LegalAiProgressListener listener = event -> this.send(outputStream, event);
        try {
            this.sendKickoff(outputStream);
            listener.onProgress(new LegalAiProgressListener.ProgressEvent("started", Map.of()));
            this.useCase.chat(user, request, files, listener);
        }
        catch (UncheckedIOException disconnected) {
            throw disconnected.getCause();
        }
        catch (Exception exception) {
            try {
                listener.onProgress(new LegalAiProgressListener.ProgressEvent("error", Map.of("message", exception.getMessage() == null ? "Kh\u00f4ng th\u1ec3 ho\u00e0n th\u00e0nh y\u00eau c\u1ea7u AI" : exception.getMessage())));
            }
            catch (UncheckedIOException disconnected) {
                throw disconnected.getCause();
            }
        }
    }

    private void sendKickoff(OutputStream outputStream) {
        try {
            outputStream.write(BUFFER_BREAKING_KICKOFF);
            outputStream.flush();
        }
        catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    private void send(OutputStream outputStream, LegalAiProgressListener.ProgressEvent event) {
        try {
            outputStream.write(this.jsonWriter.writeSse(event).getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
        }
        catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }
}

