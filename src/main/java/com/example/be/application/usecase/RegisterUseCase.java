/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.auth.RegisterRequest;
import com.example.be.application.port.out.PasswordEncoderPort;
import com.example.be.domain.entity.Role;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.InvalidReferralCodeException;
import com.example.be.domain.exception.InvalidRoleException;
import com.example.be.domain.exception.UserAlreadyExistsException;
import com.example.be.domain.repository.RoleRepository;
import com.example.be.domain.repository.UserRepository;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class RegisterUseCase {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoderPort passwordEncoder;
    private static final Set<String> PUBLIC_REGISTRATION_ROLES = Set.of("LAWYER", "PARTNER", "INTERN_LAWYER", "TRAINEE");

    public RegisterUseCase(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoderPort passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User execute(RegisterRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("D\u1eef li\u1ec7u \u0111\u0103ng k\u00fd kh\u00f4ng h\u1ee3p l\u1ec7");
        }
        if (request.getPassword() == null || !Objects.equals(request.getPassword(), request.getConfirmPassword())) {
            throw new IllegalArgumentException("M\u1eadt kh\u1ea9u v\u00e0 x\u00e1c nh\u1eadn m\u1eadt kh\u1ea9u kh\u00f4ng kh\u1edbp");
        }
        String roleCode = this.normalizeRole(request.getRole());
        if (!PUBLIC_REGISTRATION_ROLES.contains(roleCode)) {
            throw new InvalidRoleException("Kh\u00f4ng th\u1ec3 \u0111\u0103ng k\u00fd v\u1edbi vai tr\u00f2 n\u00e0y");
        }
        if (this.userRepository.existsByWorkEmail(this.normalizeEmail(request.getWorkEmail()))) {
            throw new UserAlreadyExistsException("Email \u0111\u00e3 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng");
        }
        if (this.userRepository.existsByPhoneNumber(this.trimToNull(request.getPhoneNumber()))) {
            throw new UserAlreadyExistsException("S\u1ed1 \u0111i\u1ec7n tho\u1ea1i \u0111\u00e3 \u0111\u01b0\u1ee3c s\u1eed d\u1ee5ng");
        }
        if (request.getInvitedByCode() != null && !request.getInvitedByCode().trim().isEmpty() && !this.userRepository.existsByPersonalReferralCode(request.getInvitedByCode())) {
            throw new InvalidReferralCodeException("M\u00e3 gi\u1edbi thi\u1ec7u kh\u00f4ng t\u1ed3n t\u1ea1i trong h\u1ec7 th\u1ed1ng");
        }
        Role role = this.roleRepository.findByCode(roleCode).orElseThrow(() -> new InvalidRoleException("Vai tr\u00f2 kh\u00f4ng t\u1ed3n t\u1ea1i"));
        String personalReferralCode = this.generateUniqueReferralCode();
        User newUser = User.builder().fullName(this.trimToNull(request.getFullName())).workEmail(this.normalizeEmail(request.getWorkEmail())).position(this.trimToNull(request.getPosition())).phoneNumber(this.trimToNull(request.getPhoneNumber())).password(this.passwordEncoder.encode(request.getPassword())).invitedByCode(this.trimToNull(request.getInvitedByCode())).personalReferralCode(personalReferralCode).role(role).status("PENDING").build();
        return this.userRepository.save(newUser);
    }

    private String normalizeRole(String value) {
        String role = this.trimToNull(value);
        return role == null ? "" : role.toUpperCase(Locale.ROOT);
    }

    private String normalizeEmail(String value) {
        String email = this.trimToNull(value);
        return email == null ? null : email.toLowerCase(Locale.ROOT);
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private String generateUniqueReferralCode() {
        String code;
        while (this.userRepository.existsByPersonalReferralCode(code = UUID.randomUUID().toString().substring(0, 8).toUpperCase())) {
        }
        return code;
    }
}

