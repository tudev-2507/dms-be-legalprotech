/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.criteria.Expression
 *  jakarta.persistence.criteria.Join
 *  jakarta.persistence.criteria.Predicate
 *  org.springframework.data.domain.Page
 *  org.springframework.data.domain.Pageable
 *  org.springframework.data.jpa.domain.Specification
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.Role;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.UserRepository;
import com.example.be.infrastructure.persistence.entity.RoleJpaEntity;
import com.example.be.infrastructure.persistence.entity.UserJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataUserRepository;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class JpaUserRepositoryImpl
implements UserRepository {
    private final SpringDataUserRepository springDataUserRepository;

    public JpaUserRepositoryImpl(SpringDataUserRepository springDataUserRepository) {
        this.springDataUserRepository = springDataUserRepository;
    }

    @Override
    public User save(User user) {
        UserJpaEntity entity = this.toJpaEntity(user);
        UserJpaEntity savedEntity = (UserJpaEntity)this.springDataUserRepository.save(entity);
        return this.toDomainEntity(savedEntity);
    }

    @Override
    public Optional<User> findByWorkEmail(String email) {
        return this.springDataUserRepository.findByWorkEmail(email).map(this::toDomainEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return this.springDataUserRepository.findById(id).map(this::toDomainEntity);
    }

    @Override
    public Optional<User> findByPhoneNumber(String phoneNumber) {
        return this.springDataUserRepository.findByPhoneNumber(phoneNumber).map(this::toDomainEntity);
    }

    @Override
    public boolean existsByWorkEmail(String email) {
        return this.springDataUserRepository.existsByWorkEmail(email);
    }

    @Override
    public boolean existsByPhoneNumber(String phoneNumber) {
        return this.springDataUserRepository.existsByPhoneNumber(phoneNumber);
    }

    @Override
    public boolean existsByPersonalReferralCode(String personalReferralCode) {
        return this.springDataUserRepository.existsByPersonalReferralCode(personalReferralCode);
    }

    @Override
    public List<User> findByInvitedByCode(String invitedByCode) {
        return this.springDataUserRepository.findByInvitedByCode(invitedByCode).stream().map(this::toDomainEntity).collect(Collectors.toList());
    }

    @Override
    public List<User> findAll() {
        return this.springDataUserRepository.findAll().stream().map(this::toDomainEntity).collect(Collectors.toList());
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return this.springDataUserRepository.findAll(pageable).map(this::toDomainEntity);
    }

    @Override
    public void deleteById(Long id) {
        this.springDataUserRepository.deleteById(id);
    }

    @Override
    public Page<User> searchLawyers(String keyword, String rankLevel, String specialty, Integer yearsOfExperience, Pageable pageable) {
        Specification<UserJpaEntity> spec = (root, query, cb) -> {
            ArrayList<Predicate> predicates = new ArrayList<Predicate>();
            Join roleJoin = root.join("role");
            predicates.add(cb.notEqual((Expression)roleJoin.get("code"), (Object)"SUPER_ADMIN"));
            predicates.add(cb.notEqual((Expression)roleJoin.get("code"), (Object)"ADMIN"));
            if (keyword != null && !keyword.trim().isEmpty()) {
                String likeKeyword = "%" + keyword.trim().toLowerCase() + "%";
                predicates.add(cb.or(new Predicate[]{cb.like(cb.lower((Expression)root.get("fullName")), likeKeyword), cb.like(cb.lower((Expression)root.get("workEmail")), likeKeyword), cb.like(cb.lower((Expression)root.get("phoneNumber")), likeKeyword)}));
            }
            if (rankLevel != null && !rankLevel.trim().isEmpty()) {
                predicates.add(cb.equal((Expression)root.get("rankLevel"), (Object)rankLevel.trim()));
            }
            if (specialty != null && !specialty.trim().isEmpty()) {
                predicates.add(cb.equal((Expression)root.get("specialty"), (Object)specialty.trim()));
            }
            if (yearsOfExperience != null) {
                predicates.add(cb.equal((Expression)root.get("yearsOfExperience"), (Object)yearsOfExperience));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return this.springDataUserRepository.findAll(spec, pageable).map(this::toDomainEntity);
    }

    private UserJpaEntity toJpaEntity(User user) {
        RoleJpaEntity roleJpa = null;
        if (user.getRole() != null) {
            roleJpa = RoleJpaEntity.builder().id(user.getRole().getId()).code(user.getRole().getCode()).name(user.getRole().getName()).description(user.getRole().getDescription()).status(user.getRole().getStatus()).createdAt(user.getRole().getCreatedAt()).updatedAt(user.getRole().getUpdatedAt()).build();
        }
        return UserJpaEntity.builder().id(user.getId()).fullName(user.getFullName()).workEmail(user.getWorkEmail()).position(user.getPosition()).phoneNumber(user.getPhoneNumber()).password(user.getPassword()).invitedByCode(user.getInvitedByCode()).personalReferralCode(user.getPersonalReferralCode()).role(roleJpa).rankLevel(user.getRankLevel()).specialty(user.getSpecialty()).yearsOfExperience(user.getYearsOfExperience()).status(user.getStatus() != null ? user.getStatus() : "ACTIVE").createdAt(user.getCreatedAt()).updatedAt(user.getUpdatedAt()).build();
    }

    private User toDomainEntity(UserJpaEntity entity) {
        Role role = null;
        if (entity.getRole() != null) {
            role = Role.builder().id(entity.getRole().getId()).code(entity.getRole().getCode()).name(entity.getRole().getName()).description(entity.getRole().getDescription()).status(entity.getRole().getStatus()).createdAt(entity.getRole().getCreatedAt()).updatedAt(entity.getRole().getUpdatedAt()).build();
        }
        return User.builder().id(entity.getId()).fullName(entity.getFullName()).workEmail(entity.getWorkEmail()).position(entity.getPosition()).phoneNumber(entity.getPhoneNumber()).password(entity.getPassword()).invitedByCode(entity.getInvitedByCode()).personalReferralCode(entity.getPersonalReferralCode()).role(role).rankLevel(entity.getRankLevel()).specialty(entity.getSpecialty()).yearsOfExperience(entity.getYearsOfExperience()).status(entity.getStatus()).createdAt(entity.getCreatedAt()).updatedAt(entity.getUpdatedAt()).build();
    }
}
