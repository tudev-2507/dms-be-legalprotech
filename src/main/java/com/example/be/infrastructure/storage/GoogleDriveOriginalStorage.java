/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.google.auth.oauth2.GoogleCredentials
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.storage;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.auth.oauth2.GoogleCredentials;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GoogleDriveOriginalStorage {
    private static final String DRIVE_SCOPE = "https://www.googleapis.com/auth/drive";
    private static final String UPLOAD_URL = "https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart&supportsAllDrives=true&fields=id,name,webViewLink";
    private final String credentialsPath;
    private final String folderId;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;
    private volatile GoogleCredentials credentials;

    public GoogleDriveOriginalStorage(@Value(value="${app.original-storage.google-drive.credentials-path:}") String credentialsPath, @Value(value="${app.original-storage.google-drive.folder-id:}") String folderId, ObjectMapper objectMapper) {
        this.credentialsPath = credentialsPath == null ? "" : credentialsPath.trim();
        this.folderId = folderId == null ? "" : folderId.trim();
        this.objectMapper = objectMapper;
        this.httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).build();
    }

    public StoredFile store(String fileName, String contentType, byte[] data, String sha256) throws IOException {
        this.requireConfiguration();
        String safeName = fileName == null || fileName.isBlank() ? "document" : fileName;
        String mime = contentType == null || contentType.isBlank() ? "application/octet-stream" : contentType;
        String boundary = "dms-" + String.valueOf(UUID.randomUUID());
        Map<String, Map<String, String>> metadata = Map.of("name", safeName, "parents", List.of(this.folderId), "appProperties", Map.of("sha256", sha256 == null ? "" : sha256));
        ByteArrayOutputStream body = new ByteArrayOutputStream();
        GoogleDriveOriginalStorage.writePart(body, boundary, "application/json; charset=UTF-8", this.objectMapper.writeValueAsBytes(metadata));
        GoogleDriveOriginalStorage.writePart(body, boundary, mime, data);
        body.write(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
        HttpRequest request = this.authorizedRequest(URI.create(UPLOAD_URL)).header("Content-Type", "multipart/related; boundary=" + boundary).timeout(Duration.ofMinutes(3L)).POST(HttpRequest.BodyPublishers.ofByteArray(body.toByteArray())).build();
        HttpResponse<byte[]> response = this.send(request);
        this.requireSuccess(response, "upload");
        JsonNode json = this.objectMapper.readTree(response.body());
        String id = json.path("id").asText();
        if (id.isBlank()) {
            throw new IOException("Google Drive upload did not return a file id");
        }
        String webViewLink = json.path("webViewLink").asText("https://drive.google.com/file/d/" + id + "/view");
        return new StoredFile(id, webViewLink);
    }

    public byte[] load(String fileId) throws IOException {
        this.requireFileId(fileId);
        String encoded = URLEncoder.encode(fileId, StandardCharsets.UTF_8);
        URI uri = URI.create("https://www.googleapis.com/drive/v3/files/" + encoded + "?alt=media&supportsAllDrives=true");
        HttpRequest request = this.authorizedRequest(uri).timeout(Duration.ofMinutes(3L)).GET().build();
        HttpResponse<byte[]> response = this.send(request);
        this.requireSuccess(response, "download");
        return response.body();
    }

    public void delete(String fileId) throws IOException {
        if (fileId == null || fileId.isBlank()) {
            return;
        }
        String encoded = URLEncoder.encode(fileId, StandardCharsets.UTF_8);
        URI uri = URI.create("https://www.googleapis.com/drive/v3/files/" + encoded + "?supportsAllDrives=true");
        HttpRequest request = this.authorizedRequest(uri).timeout(Duration.ofSeconds(45L)).DELETE().build();
        HttpResponse<byte[]> response = this.send(request);
        if (response.statusCode() != 404) {
            this.requireSuccess(response, "delete");
        }
    }

    private HttpRequest.Builder authorizedRequest(URI uri) throws IOException {
        return HttpRequest.newBuilder(uri).header("Authorization", "Bearer " + this.accessToken()).header("Accept", "application/json");
    }

    private synchronized String accessToken() throws IOException {
        if (this.credentials == null) {
            try (InputStream input = Files.newInputStream(Path.of(this.credentialsPath, new String[0]), new OpenOption[0]);){
                this.credentials = GoogleCredentials.fromStream((InputStream)input).createScoped(List.of(DRIVE_SCOPE));
            }
        }
        this.credentials.refreshIfExpired();
        if (this.credentials.getAccessToken() == null) {
            this.credentials.refresh();
        }
        return this.credentials.getAccessToken().getTokenValue();
    }

    private HttpResponse<byte[]> send(HttpRequest request) throws IOException {
        try {
            return this.httpClient.send(request, HttpResponse.BodyHandlers.ofByteArray());
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Google Drive request was interrupted", e);
        }
    }

    private void requireSuccess(HttpResponse<byte[]> response, String operation) throws IOException {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return;
        }
        String body = new String(response.body(), StandardCharsets.UTF_8);
        throw new IOException("Google Drive " + operation + " failed (HTTP " + response.statusCode() + "): " + body);
    }

    private void requireConfiguration() {
        if (this.credentialsPath.isBlank() || this.folderId.isBlank()) {
            throw new IllegalStateException("Google Drive original storage is not configured");
        }
        if (!Files.isRegularFile(Path.of(this.credentialsPath, new String[0]), new LinkOption[0])) {
            throw new IllegalStateException("Google Drive credentials file not found: " + this.credentialsPath);
        }
    }

    private void requireFileId(String fileId) {
        if (fileId == null || fileId.isBlank()) {
            throw new IllegalArgumentException("Google Drive file id is empty");
        }
        this.requireConfiguration();
    }

    private static void writePart(ByteArrayOutputStream body, String boundary, String contentType, byte[] content) throws IOException {
        body.write(("--" + boundary + "\r\nContent-Type: " + contentType + "\r\n\r\n").getBytes(StandardCharsets.UTF_8));
        body.write(content);
        body.write("\r\n".getBytes(StandardCharsets.UTF_8));
    }

    public record StoredFile(String fileId, String webViewLink) {
    }
}

