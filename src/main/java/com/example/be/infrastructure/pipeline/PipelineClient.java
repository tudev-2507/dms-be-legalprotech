/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.core.io.ByteArrayResource
 *  org.springframework.http.MediaType
 *  org.springframework.http.client.ClientHttpRequestFactory
 *  org.springframework.http.client.SimpleClientHttpRequestFactory
 *  org.springframework.stereotype.Component
 *  org.springframework.util.LinkedMultiValueMap
 *  org.springframework.web.client.RestClient
 *  org.springframework.web.client.RestClient$RequestBodySpec
 */
package com.example.be.infrastructure.pipeline;

import com.example.be.application.dto.PipelineResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestClient;

@Component
public class PipelineClient {
    private final RestClient client;

    public PipelineClient(@Value(value="${app.pipeline.url:http://127.0.0.1:8300}") String baseUrl) {
        SimpleClientHttpRequestFactory f = new SimpleClientHttpRequestFactory();
        f.setConnectTimeout(5000);
        f.setReadTimeout(300000);
        this.client = RestClient.builder().baseUrl(baseUrl).requestFactory((ClientHttpRequestFactory)f).build();
    }

    public PipelineResult process(byte[] data, final String filename, String docId, boolean ocr) {
        ByteArrayResource res = new ByteArrayResource(data){

            public String getFilename() {
                return filename != null ? filename : "upload.bin";
            }
        };
        LinkedMultiValueMap body = new LinkedMultiValueMap();
        body.add((Object)"file", (Object)res);
        body.add((Object)"doc_id", (Object)docId);
        body.add((Object)"ocr", (Object)String.valueOf(ocr));
        return (PipelineResult)((RestClient.RequestBodySpec)this.client.post().uri("/process", new Object[0])).contentType(MediaType.MULTIPART_FORM_DATA).body((Object)body).retrieve().body(PipelineResult.class);
    }

    public Object suggest(String sha) {
        return ((RestClient.RequestBodySpec)this.client.post().uri("/suggest/" + sha, new Object[0])).retrieve().body(Object.class);
    }

    public Object getRule(String sha) {
        return this.client.get().uri("/rule/" + sha, new Object[0]).retrieve().body(Object.class);
    }

    public void putRule(String sha, Object rule) {
        ((RestClient.RequestBodySpec)this.client.put().uri("/rule/" + sha, new Object[0])).contentType(MediaType.APPLICATION_JSON).body(rule).retrieve().toBodilessEntity();
    }

    public PipelineResult remask(String sha) {
        return (PipelineResult)((RestClient.RequestBodySpec)this.client.post().uri("/remask/" + sha, new Object[0])).retrieve().body(PipelineResult.class);
    }

    public Object analyze(String sha) {
        return ((RestClient.RequestBodySpec)this.client.post().uri("/analyze/" + sha, new Object[0])).retrieve().body(Object.class);
    }
}

