/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.Role;
import com.example.be.domain.repository.RoleRepository;
import com.example.be.infrastructure.persistence.entity.RoleJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataRoleRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class JpaRoleRepositoryImpl
implements RoleRepository {
    private final SpringDataRoleRepository springDataRoleRepository;

    public JpaRoleRepositoryImpl(SpringDataRoleRepository springDataRoleRepository) {
        this.springDataRoleRepository = springDataRoleRepository;
    }

    @Override
    public Optional<Role> findByName(String name) {
        return this.springDataRoleRepository.findByName(name).map(this::toDomainEntity);
    }

    @Override
    public Optional<Role> findByCode(String code) {
        return this.springDataRoleRepository.findByCode(code).map(this::toDomainEntity);
    }

    @Override
    public List<Role> findAll() {
        return this.springDataRoleRepository.findAll().stream().map(this::toDomainEntity).collect(Collectors.toList());
    }

    private Role toDomainEntity(RoleJpaEntity jpaEntity) {
        return Role.builder().id(jpaEntity.getId()).code(jpaEntity.getCode()).name(jpaEntity.getName()).description(jpaEntity.getDescription()).status(jpaEntity.getStatus()).createdAt(jpaEntity.getCreatedAt()).updatedAt(jpaEntity.getUpdatedAt()).build();
    }
}

