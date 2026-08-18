/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.persistence.repository;

import com.example.be.domain.entity.Contract;
import com.example.be.domain.repository.ContractRepository;
import com.example.be.infrastructure.persistence.entity.ContractJpaEntity;
import com.example.be.infrastructure.persistence.entity.ContractTemplateJpaEntity;
import com.example.be.infrastructure.persistence.entity.LegalCaseJpaEntity;
import com.example.be.infrastructure.persistence.entity.UserJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataContractRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataContractTemplateRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataLegalCaseRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataUserRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class ContractRepositoryImpl
implements ContractRepository {
    private final SpringDataContractRepository springDataRepository;
    private final SpringDataContractTemplateRepository templateRepository;
    private final SpringDataLegalCaseRepository legalCaseRepository;
    private final SpringDataUserRepository userRepository;

    public ContractRepositoryImpl(SpringDataContractRepository springDataRepository, SpringDataContractTemplateRepository templateRepository, SpringDataLegalCaseRepository legalCaseRepository, SpringDataUserRepository userRepository) {
        this.springDataRepository = springDataRepository;
        this.templateRepository = templateRepository;
        this.legalCaseRepository = legalCaseRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Contract save(Contract contract) {
        ContractJpaEntity jpaEntity = this.mapToJpaEntity(contract);
        ContractJpaEntity saved = (ContractJpaEntity)this.springDataRepository.save(jpaEntity);
        return this.mapToDomainEntity(saved);
    }

    @Override
    public Optional<Contract> findById(Long id) {
        return this.springDataRepository.findById(id).map(this::mapToDomainEntity);
    }

    @Override
    public boolean existsByContractNo(String contractNo) {
        return this.springDataRepository.existsByContractNo(contractNo);
    }

    @Override
    public List<Contract> findAll() {
        return this.springDataRepository.findAllByOrderByCreatedAtDesc().stream().map(this::mapToDomainEntity).toList();
    }

    @Override
    public List<Contract> findByLegalCaseId(Long legalCaseId) {
        return this.springDataRepository.findByLegalCase_IdOrderByCreatedAtDesc(legalCaseId).stream().map(this::mapToDomainEntity).toList();
    }

    @Override
    public List<Contract> findByTemplateId(Long templateId) {
        return this.springDataRepository.findByTemplate_IdOrderByCreatedAtDesc(templateId).stream().map(this::mapToDomainEntity).toList();
    }

    @Override
    public List<Contract> findByLegalCaseIdAndTemplateId(Long legalCaseId, Long templateId) {
        return this.springDataRepository.findByLegalCase_IdAndTemplate_IdOrderByCreatedAtDesc(legalCaseId, templateId).stream().map(this::mapToDomainEntity).toList();
    }

    private ContractJpaEntity mapToJpaEntity(Contract domain) {
        if (domain == null) {
            return null;
        }
        ContractJpaEntity jpa = new ContractJpaEntity();
        jpa.setId(domain.getId());
        jpa.setContractNo(domain.getContractNo());
        if (domain.getTemplateId() != null) {
            jpa.setTemplate((ContractTemplateJpaEntity)this.templateRepository.getReferenceById(domain.getTemplateId()));
        }
        jpa.setTemplateVersion(domain.getTemplateVersion());
        if (domain.getLegalCaseId() != null) {
            jpa.setLegalCase((LegalCaseJpaEntity)this.legalCaseRepository.getReferenceById(domain.getLegalCaseId()));
        }
        jpa.setStatus(domain.getStatus());
        if (domain.getCreatedBy() != null) {
            jpa.setCreatedBy((UserJpaEntity)this.userRepository.getReferenceById(domain.getCreatedBy()));
        }
        jpa.setCreatedAt(domain.getCreatedAt());
        jpa.setUpdatedAt(domain.getUpdatedAt());
        return jpa;
    }

    private Contract mapToDomainEntity(ContractJpaEntity jpa) {
        if (jpa == null) {
            return null;
        }
        Contract domain = new Contract();
        domain.setId(jpa.getId());
        domain.setContractNo(jpa.getContractNo());
        if (jpa.getTemplate() != null) {
            domain.setTemplateId(jpa.getTemplate().getId());
        }
        domain.setTemplateVersion(jpa.getTemplateVersion());
        if (jpa.getLegalCase() != null) {
            domain.setLegalCaseId(jpa.getLegalCase().getId());
        }
        domain.setStatus(jpa.getStatus());
        if (jpa.getCreatedBy() != null) {
            domain.setCreatedBy(jpa.getCreatedBy().getId());
        }
        domain.setCreatedAt(jpa.getCreatedAt());
        domain.setUpdatedAt(jpa.getUpdatedAt());
        return domain;
    }
}

