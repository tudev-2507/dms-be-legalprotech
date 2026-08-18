/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.web.servlet.HandlerInterceptor
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistry
 *  org.springframework.web.servlet.config.annotation.WebMvcConfigurer
 */
package com.example.be.infrastructure.config;

import com.example.be.infrastructure.config.LanguageInterceptor;
import com.example.be.infrastructure.config.RateLimitInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig
implements WebMvcConfigurer {
    private final RateLimitInterceptor rateLimitInterceptor;
    private final LanguageInterceptor languageInterceptor;

    public WebMvcConfig(RateLimitInterceptor rateLimitInterceptor, LanguageInterceptor languageInterceptor) {
        this.rateLimitInterceptor = rateLimitInterceptor;
        this.languageInterceptor = languageInterceptor;
    }

    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor((HandlerInterceptor)this.rateLimitInterceptor).addPathPatterns(new String[]{"/api/**"});
        registry.addInterceptor((HandlerInterceptor)this.languageInterceptor).addPathPatterns(new String[]{"/api/**"});
    }
}

