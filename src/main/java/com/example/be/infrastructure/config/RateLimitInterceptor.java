/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.github.bucket4j.Bandwidth
 *  io.github.bucket4j.Bucket
 *  io.github.bucket4j.Refill
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.HttpStatus
 *  org.springframework.stereotype.Component
 *  org.springframework.web.servlet.HandlerInterceptor
 */
package com.example.be.infrastructure.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.Collections;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RateLimitInterceptor
implements HandlerInterceptor {
    private final Map<String, Bucket> buckets;
    private final int capacity;
    private final int minutes;
    private final boolean trustForwardedHeaders;

    public RateLimitInterceptor(@Value(value="${app.rate-limit.capacity:3}") int capacity, @Value(value="${app.rate-limit.minutes:1}") int minutes, @Value(value="${app.rate-limit.trust-forwarded-headers:false}") boolean trustForwardedHeaders, @Value(value="${app.rate-limit.max-buckets:10000}") int maxBuckets) {
        this.capacity = Math.max(1, capacity);
        this.minutes = Math.max(1, minutes);
        this.trustForwardedHeaders = trustForwardedHeaders;
        final int boundedMaxBuckets = Math.max(1, maxBuckets);
        this.buckets = Collections.synchronizedMap(new LinkedHashMap<String, Bucket>(128, 0.75f, true){

            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Bucket> eldest) {
                return this.size() > boundedMaxBuckets;
            }
        });
    }

    private Bucket createNewBucket() {
        Refill refill = Refill.intervally((long)this.capacity, (Duration)Duration.ofMinutes(this.minutes));
        Bandwidth limit = Bandwidth.classic((long)this.capacity, (Refill)refill);
        return Bucket.builder().addLimit(limit).build();
    }

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }
        String key = this.getBucketKey(request);
        Bucket requestBucket = this.buckets.computeIfAbsent(key, k -> this.createNewBucket());
        if (requestBucket.tryConsume(1L)) {
            return true;
        }
        response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
        response.getWriter().write("Too many requests. Please try again later.");
        return false;
    }

    private String getBucketKey(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return "token:" + this.tokenFingerprint(authHeader.substring(7));
        }
        return "ip:" + this.getClientIP(request);
    }

    private String tokenFingerprint(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest, 0, 16);
        }
        catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }

    private String getClientIP(HttpServletRequest request) {
        String xfHeader;
        if (this.trustForwardedHeaders && (xfHeader = request.getHeader("X-Forwarded-For")) != null && !xfHeader.isBlank()) {
            return xfHeader.split(",", 2)[0].trim();
        }
        return request.getRemoteAddr();
    }
}

