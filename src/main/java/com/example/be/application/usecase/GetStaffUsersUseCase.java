/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.StaffUserDto;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.UserRepository;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GetStaffUsersUseCase {
    private final UserRepository userRepository;

    public GetStaffUsersUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Map<String, List<StaffUserDto>> execute() {
        Set<String> targetRoles = Set.of("LAWYER", "PARTNER", "INTERN_LAWYER", "TRAINEE");
        List<User> allUsers = this.userRepository.findAll();
        return allUsers.stream().filter(u -> u.getRole() != null && targetRoles.contains(u.getRole().getCode())).collect(Collectors.groupingBy(u -> u.getRole().getCode(), Collectors.mapping(u -> StaffUserDto.builder().id(u.getId()).fullName(u.getFullName()).workEmail(u.getWorkEmail()).build(), Collectors.toList())));
    }
}

