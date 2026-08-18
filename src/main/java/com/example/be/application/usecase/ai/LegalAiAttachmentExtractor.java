/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.application.usecase.ai;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class LegalAiAttachmentExtractor {
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("txt", "csv", "json", "md", "docx", "pdf");
    private static final int MAX_ZIP_ENTRIES = 2000;
    private static final int MAX_DOCX_XML_BYTES = 0x500000;
    private static final int BUFFER_SIZE = 8192;
    @Value(value="${app.ai.storage-dir:./uploads/legal-ai}")
    private String storageDir;
    @Value(value="${app.ai.max-attachment-bytes:20971520}")
    private long maxAttachmentBytes;

    public AttachmentData saveAndExtract(MultipartFile file) throws IOException {
        byte[] bytes;
        this.validate(file);
        String original = this.safeOriginalName(file.getOriginalFilename());
        try (InputStream input = file.getInputStream();){
            bytes = this.readLimited(input, this.maxAttachmentBytes, "T\u1ec7p AI v\u01b0\u1ee3t qu\u00e1 dung l\u01b0\u1ee3ng cho ph\u00e9p.");
        }
        String extracted = this.extractText(original, file.getContentType(), bytes);
        Path dir = Path.of(this.storageDir, new String[0]).toAbsolutePath().normalize();
        Files.createDirectories(dir, new FileAttribute[0]);
        Path target = dir.resolve(String.valueOf(UUID.randomUUID()) + "-" + original).normalize();
        if (!target.startsWith(dir)) {
            throw new IllegalArgumentException("T\u00ean t\u1ec7p kh\u00f4ng h\u1ee3p l\u1ec7.");
        }
        try {
            Files.write(target, bytes, new OpenOption[0]);
            return new AttachmentData(original, this.normalizedContentType(file.getContentType()), target.toString(), extracted);
        }
        catch (IOException e) {
            Files.deleteIfExists(target);
            throw e;
        }
    }

    private void validate(MultipartFile file) {
        if (file == null || file.isEmpty() || file.getSize() <= 0L) {
            throw new IllegalArgumentException("T\u1ec7p AI r\u1ed7ng ho\u1eb7c kh\u00f4ng h\u1ee3p l\u1ec7.");
        }
        if (this.maxAttachmentBytes <= 0L) {
            throw new IllegalStateException("Gi\u1edbi h\u1ea1n dung l\u01b0\u1ee3ng t\u1ec7p AI ch\u01b0a \u0111\u01b0\u1ee3c c\u1ea5u h\u00ecnh h\u1ee3p l\u1ec7.");
        }
        if (file.getSize() > this.maxAttachmentBytes) {
            throw new IllegalArgumentException("T\u1ec7p AI v\u01b0\u1ee3t qu\u00e1 dung l\u01b0\u1ee3ng cho ph\u00e9p.");
        }
        String extension = this.extension(file.getOriginalFilename());
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("\u0110\u1ecbnh d\u1ea1ng t\u1ec7p AI kh\u00f4ng \u0111\u01b0\u1ee3c h\u1ed7 tr\u1ee3.");
        }
    }

    private String extractText(String fileName, String contentType, byte[] bytes) throws IOException {
        String extension = this.extension(fileName);
        if (Set.of("txt", "csv", "json", "md").contains(extension)) {
            return this.limit(new String(bytes, StandardCharsets.UTF_8), 12000);
        }
        if ("docx".equals(extension)) {
            return this.limit(this.extractDocx(bytes), 12000);
        }
        return "";
    }

    private String extractDocx(byte[] bytes) throws IOException {
        int entries = 0;
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(bytes));){
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (++entries > 2000) {
                    throw new IllegalArgumentException("T\u1ec7p DOCX ch\u1ee9a qu\u00e1 nhi\u1ec1u th\u00e0nh ph\u1ea7n.");
                }
                if (!"word/document.xml".equals(entry.getName())) continue;
                this.rejectSuspiciousCompression(entry);
                byte[] xmlBytes = this.readLimited(zis, 0x500000L, "N\u1ed9i dung DOCX sau gi\u1ea3i n\u00e9n v\u01b0\u1ee3t qu\u00e1 gi\u1edbi h\u1ea1n.");
                String xml = new String(xmlBytes, StandardCharsets.UTF_8);
                String string = xml.replaceAll("<[^>]+>", " ").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&").replaceAll("\\s+", " ").trim();
                return string;
            }
        }
        throw new IllegalArgumentException("T\u1ec7p DOCX kh\u00f4ng c\u00f3 n\u1ed9i dung t\u00e0i li\u1ec7u h\u1ee3p l\u1ec7.");
    }

    private void rejectSuspiciousCompression(ZipEntry entry) {
        long compressed = entry.getCompressedSize();
        long expanded = entry.getSize();
        if (compressed > 0L && expanded > 0x500000L) {
            throw new IllegalArgumentException("N\u1ed9i dung DOCX sau gi\u1ea3i n\u00e9n v\u01b0\u1ee3t qu\u00e1 gi\u1edbi h\u1ea1n.");
        }
        if (compressed > 0L && expanded > 0L && expanded / compressed > 100L) {
            throw new IllegalArgumentException("T\u1ec7p DOCX c\u00f3 t\u1ef7 l\u1ec7 n\u00e9n b\u1ea5t th\u01b0\u1eddng.");
        }
    }

    private byte[] readLimited(InputStream input, long maxBytes, String errorMessage) throws IOException {
        try (ByteArrayOutputStream output = new ByteArrayOutputStream();){
            int read;
            byte[] buffer = new byte[8192];
            long total = 0L;
            while ((read = input.read(buffer)) != -1) {
                if ((total += (long)read) > maxBytes) {
                    throw new IllegalArgumentException(errorMessage);
                }
                output.write(buffer, 0, read);
            }
            byte[] byArray = output.toByteArray();
            return byArray;
        }
    }

    private String safeOriginalName(String value) {
        Object name = value == null || value.isBlank() ? "attachment" : value.trim();
        if (((String)(name = ((String)name).replaceAll("[\\r\\n\\\\/:*?\"<>|]", "_"))).length() > 180) {
            String ext = this.extension((String)name);
            name = ((String)name).substring(0, 160) + (String)(ext.isBlank() ? "" : "." + ext);
        }
        return name;
    }

    private String extension(String fileName) {
        if (fileName == null) {
            return "";
        }
        String name = fileName.toLowerCase(Locale.ROOT).trim();
        int dot = name.lastIndexOf(46);
        return dot < 0 || dot == name.length() - 1 ? "" : name.substring(dot + 1);
    }

    private String normalizedContentType(String contentType) {
        return contentType == null || contentType.isBlank() ? "application/octet-stream" : contentType.trim().toLowerCase(Locale.ROOT);
    }

    private String limit(String value, int max) {
        if (value == null) {
            return "";
        }
        return value.length() <= max ? value : value.substring(0, max) + "\n...[\u0111\u00e3 r\u00fat g\u1ecdn]";
    }

    public record AttachmentData(String fileName, String contentType, String filePath, String extractedText) {
    }
}

