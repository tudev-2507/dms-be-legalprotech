/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.Permission;
import com.example.be.domain.repository.PermissionRepository;
import com.example.be.infrastructure.persistence.entity.PermissionJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataPermissionRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class JpaPermissionRepositoryImpl
implements PermissionRepository {
    private final SpringDataPermissionRepository springDataPermissionRepository;

    public JpaPermissionRepositoryImpl(SpringDataPermissionRepository springDataPermissionRepository) {
        this.springDataPermissionRepository = springDataPermissionRepository;
    }

    @Override
    public Optional<Permission> findByCode(String code) {
        return this.springDataPermissionRepository.findByCode(code).map(this::toDomainEntity);
    }

    @Override
    public Permission save(Permission permission) {
        PermissionJpaEntity entity = PermissionJpaEntity.builder().id(permission.getId()).code(permission.getCode()).description(permission.getDescription()).build();
        return this.toDomainEntity((PermissionJpaEntity)this.springDataPermissionRepository.save(entity));
    }

    @Override
    public List<Permission> findAll() {
        return this.springDataPermissionRepository.findAll().stream().map(this::toDomainEntity).collect(Collectors.toList());
    }

    private Permission toDomainEntity(PermissionJpaEntity jpaEntity) {
        return Permission.builder().id(jpaEntity.getId()).code(jpaEntity.getCode()).description(jpaEntity.getDescription()).createdAt(jpaEntity.getCreatedAt()).updatedAt(jpaEntity.getUpdatedAt()).build();
    }
}

