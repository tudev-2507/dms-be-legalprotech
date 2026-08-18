/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  org.springframework.stereotype.Component
 *  org.springframework.web.servlet.HandlerInterceptor
 *  org.springframework.web.servlet.ModelAndView
 */
package com.example.be.infrastructure.config;

import com.example.be.application.util.LanguageContextHolder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LanguageInterceptor
implements HandlerInterceptor {
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String lan = request.getParameter("lan");
        if (lan == null || lan.trim().isEmpty()) {
            lan = request.getHeader("Accept-Language");
        }
        if (lan != null && lan.toUpperCase().contains("TW")) {
            LanguageContextHolder.setLanguage("TW");
        } else {
            LanguageContextHolder.setLanguage("VI");
        }
        return true;
    }

    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
        LanguageContextHolder.clear();
    }
}

