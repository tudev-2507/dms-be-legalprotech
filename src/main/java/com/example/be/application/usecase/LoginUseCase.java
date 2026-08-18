/*
 * Decompiled with CFR 0.152.
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.auth.AuthResponse;
import com.example.be.application.dto.auth.LoginRequest;
import com.example.be.application.port.out.JwtPort;
import com.example.be.application.port.out.PasswordEncoderPort;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.UserRepository;

public class LoginUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoderPort passwordEncoder;
    private final JwtPort jwtPort;

    public LoginUseCase(UserRepository userRepository, PasswordEncoderPort passwordEncoder, JwtPort jwtPort) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtPort = jwtPort;
    }

    public AuthResponse execute(LoginRequest request) {
        String st;
        User user = this.userRepository.findByWorkEmail(request.getEmail()).orElseThrow(() -> new IllegalArgumentException("Email ho\u1eb7c m\u1eadt kh\u1ea9u kh\u00f4ng ch\u00ednh x\u00e1c"));
        if (!this.passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Email ho\u1eb7c m\u1eadt kh\u1ea9u kh\u00f4ng ch\u00ednh x\u00e1c");
        }
        String string = st = user.getStatus() != null ? user.getStatus() : "ACTIVE";
        if ("PENDING".equals(st)) {
            throw new IllegalArgumentException("H\u1ed3 s\u01a1 c\u1ee7a b\u1ea1n \u0111ang ch\u1edd qu\u1ea3n tr\u1ecb vi\u00ean duy\u1ec7t. Vui l\u00f2ng quay l\u1ea1i sau.");
        }
        if ("REJECTED".equals(st)) {
            throw new IllegalArgumentException("H\u1ed3 s\u01a1 \u0111\u0103ng k\u00fd \u0111\u00e3 b\u1ecb t\u1eeb ch\u1ed1i. Li\u00ean h\u1ec7 qu\u1ea3n tr\u1ecb vi\u00ean \u0111\u1ec3 bi\u1ebft th\u00eam chi ti\u1ebft.");
        }
        if (!"ACTIVE".equals(st)) {
            throw new IllegalArgumentException("T\u00e0i kho\u1ea3n \u0111\u00e3 b\u1ecb kho\u00e1. Li\u00ean h\u1ec7 qu\u1ea3n tr\u1ecb vi\u00ean.");
        }
        String token = this.jwtPort.generateToken(user);
        return AuthResponse.builder().userId(user.getId()).accessToken(token).expiresIn(this.jwtPort.getExpirationTime()).role(user.getRole() != null ? user.getRole().getName() : null).roleCode(user.getRole() != null ? user.getRole().getCode() : null).fullName(user.getFullName()).email(user.getWorkEmail()).build();
    }
}

