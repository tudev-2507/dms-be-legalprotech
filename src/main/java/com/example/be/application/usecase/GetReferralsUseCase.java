/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.NetworkNodeDto;
import com.example.be.application.dto.ReferralDataResponse;
import com.example.be.application.dto.ReferredUserDto;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.UserRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GetReferralsUseCase {
    private final UserRepository userRepository;
    @Value(value="${app.frontend.url:http://localhost:3000}")
    private String frontendUrl;

    public GetReferralsUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ReferralDataResponse execute(User currentUser) {
        String myCode = currentUser.getPersonalReferralCode();
        List<User> referredUsers = this.userRepository.findByInvitedByCode(myCode);
        List<ReferredUserDto> dtos = referredUsers.stream().map(u -> ReferredUserDto.builder().id(u.getId()).fullName(u.getFullName()).email(u.getWorkEmail()).referralCode(u.getPersonalReferralCode()).createdAt(u.getCreatedAt()).build()).collect(Collectors.toList());
        String referralLink = this.frontendUrl + "/register?ref=" + myCode;
        return ReferralDataResponse.builder().myReferralCode(myCode).referralLink(referralLink).totalReferred(dtos.size()).referredUsers(dtos).build();
    }

    public NetworkNodeDto getNetwork(User currentUser) {
        List<User> all = this.userRepository.findAll();
        Map<String, List<User>> byInviter = all.stream().filter(u -> u.getInvitedByCode() != null && !u.getInvitedByCode().isBlank()).collect(Collectors.groupingBy(User::getInvitedByCode));
        byInviter.values().forEach(users -> users.sort(this.userOrder()));
        if (this.isAdmin(currentUser)) {
            HashSet<Long> visited = new HashSet<Long>();
            NetworkNodeDto adminRoot = this.buildNode(currentUser, byInviter, visited);
            ArrayList<NetworkNodeDto> children = new ArrayList<NetworkNodeDto>(adminRoot.getChildren());
            Set knownReferralCodes = all.stream().map(User::getPersonalReferralCode).filter(code -> code != null && !code.isBlank()).collect(Collectors.toSet());
            List<User> detachedRoots = all.stream().filter(user -> !visited.contains(user.getId())).filter(user -> user.getInvitedByCode() == null || user.getInvitedByCode().isBlank() || !knownReferralCodes.contains(user.getInvitedByCode())).sorted(this.userOrder()).toList();
            detachedRoots.forEach(root -> {
                if (!visited.contains(root.getId())) {
                    children.add(this.buildNode((User)root, byInviter, (Set<Long>)visited));
                }
            });
            all.stream().filter(user -> !visited.contains(user.getId())).sorted(this.userOrder()).forEach(root -> children.add(this.buildNode((User)root, byInviter, (Set<Long>)visited)));
            adminRoot.setChildren(children);
            return adminRoot;
        }
        return this.buildNode(currentUser, byInviter, new HashSet<Long>());
    }

    private boolean isAdmin(User user) {
        if (user == null || user.getRole() == null) {
            return false;
        }
        return "SUPER_ADMIN".equals(user.getRole().getCode()) || "ADMIN".equals(user.getRole().getCode());
    }

    private Comparator<User> userOrder() {
        return Comparator.comparing(User::getFullName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)).thenComparing(User::getId, Comparator.nullsLast(Comparator.naturalOrder()));
    }

    private NetworkNodeDto buildNode(User u, Map<String, List<User>> byInviter, Set<Long> visited) {
        visited.add(u.getId());
        String code = u.getPersonalReferralCode();
        List kids = code == null ? List.of() : byInviter.getOrDefault(code, List.of());
        List<NetworkNodeDto> children = kids.stream().filter(k -> !visited.contains(k.getId())).map(k -> this.buildNode((User)k, byInviter, visited)).collect(Collectors.toList());
        return NetworkNodeDto.builder().id(u.getId()).fullName(u.getFullName()).email(u.getWorkEmail()).roleCode(u.getRole() != null ? u.getRole().getCode() : null).referralCode(code).children(children).build();
    }
}

