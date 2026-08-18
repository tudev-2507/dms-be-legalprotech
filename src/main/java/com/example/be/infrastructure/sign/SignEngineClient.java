/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.core.io.ByteArrayResource
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.http.client.ClientHttpRequestFactory
 *  org.springframework.http.client.ClientHttpResponse
 *  org.springframework.http.client.SimpleClientHttpRequestFactory
 *  org.springframework.stereotype.Component
 *  org.springframework.util.LinkedMultiValueMap
 *  org.springframework.util.MultiValueMap
 *  org.springframework.web.client.RestClient
 *  org.springframework.web.client.RestClient$RequestBodySpec
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.infrastructure.sign;

import com.example.be.infrastructure.sign.SignIdentity;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

@Component
public class SignEngineClient {
    private static final Set<String> SAFE_RESPONSE_HEADERS = Set.of("content-type", "content-disposition", "content-language", "cache-control");
    private final RestClient client;

    public SignEngineClient(@Value(value="${app.sign.engine-url:http://127.0.0.1:8400}") String baseUrl) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(300000);
        this.client = RestClient.builder().baseUrl(baseUrl).requestFactory((ClientHttpRequestFactory)factory).build();
    }

    public ResponseEntity<byte[]> relay(HttpMethod method, String path, Object body, SignIdentity identity) {
        RestClient.RequestBodySpec spec = (RestClient.RequestBodySpec)((RestClient.RequestBodySpec)this.client.method(method).uri(path, new Object[0])).headers(h -> this.applyIdentity((HttpHeaders)h, identity));
        RestClient.RequestBodySpec ready = body == null ? spec : spec.contentType(MediaType.APPLICATION_JSON).body(body);
        return (ResponseEntity)ready.exchange((req, res) -> this.toResponse((ClientHttpResponse)res));
    }

    public ResponseEntity<byte[]> upload(String path, String field, List<MultipartFile> files, Map<String, String> extraForm, SignIdentity identity) {
        LinkedMultiValueMap body = new LinkedMultiValueMap();
        for (MultipartFile file : files) {
            body.add((Object)field, (Object)this.toResource(file));
        }
        if (extraForm != null) {
            extraForm.forEach((arg_0, arg_1) -> ((MultiValueMap)body).add(arg_0, arg_1));
        }
        return (ResponseEntity)((RestClient.RequestBodySpec)((RestClient.RequestBodySpec)this.client.post().uri(path, new Object[0])).headers(h -> this.applyIdentity((HttpHeaders)h, identity))).contentType(MediaType.MULTIPART_FORM_DATA).body((Object)body).exchange((req, res) -> this.toResponse((ClientHttpResponse)res));
    }

    private void applyIdentity(HttpHeaders headers, SignIdentity identity) {
        headers.set("X-User-Id", String.valueOf(identity.userId()));
        headers.set("X-User-Name", identity.fullName() == null ? "" : identity.fullName());
        headers.set("X-User-Role", identity.role() == null ? "" : identity.role());
        headers.set("X-Workflow-Role", identity.workflowRole() == null ? "" : identity.workflowRole());
        if (identity.acceptLanguage() != null && !identity.acceptLanguage().isBlank()) {
            headers.set("Accept-Language", identity.acceptLanguage());
        }
    }

    private ResponseEntity<byte[]> toResponse(ClientHttpResponse response) throws IOException {
        byte[] payload;
        try (InputStream in = response.getBody();){
            payload = in == null ? new byte[]{} : in.readAllBytes();
        }
        HttpHeaders headers = new HttpHeaders();
        response.getHeaders().forEach((key, value) -> {
            if (SAFE_RESPONSE_HEADERS.contains(key.toLowerCase(Locale.ROOT))) {
                headers.put(key, value);
            }
        });
        return new ResponseEntity((Object)payload, headers, response.getStatusCode());
    }

    private ByteArrayResource toResource(final MultipartFile file) {
        try {
            return new ByteArrayResource(file.getBytes()){

                public String getFilename() {
                    return file.getOriginalFilename() == null ? "upload.bin" : file.getOriginalFilename();
                }
            };
        }
        catch (IOException e) {
            throw new IllegalArgumentException("Cannot read upload file: " + e.getMessage(), e);
        }
    }
}

