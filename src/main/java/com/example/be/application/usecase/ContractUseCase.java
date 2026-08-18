/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.contract.ContractDownloadUrlDto;
import com.example.be.application.dto.contract.ContractListItemResponse;
import com.example.be.application.dto.contract.ContractResponse;
import com.example.be.application.dto.contract.CreateContractRequest;
import com.example.be.application.service.CaseAccessPolicy;
import com.example.be.application.service.ContractNumberGenerator;
import com.example.be.application.service.DocxMergeService;
import com.example.be.application.service.DocxToHtmlConverter;
import com.example.be.application.service.DocxToPdfConverter;
import com.example.be.application.service.FieldDataValidator;
import com.example.be.application.service.PermissionChecker;
import com.example.be.domain.entity.Contract;
import com.example.be.domain.entity.ContractData;
import com.example.be.domain.entity.ContractSnapshot;
import com.example.be.domain.entity.ContractStatus;
import com.example.be.domain.entity.ContractTemplate;
import com.example.be.domain.entity.TemplateStatus;
import com.example.be.domain.entity.User;
import com.example.be.domain.exception.ForbiddenException;
import com.example.be.domain.repository.ContractDataRepository;
import com.example.be.domain.repository.ContractFileStorage;
import com.example.be.domain.repository.ContractRepository;
import com.example.be.domain.repository.ContractSnapshotRepository;
import com.example.be.domain.repository.ContractTemplateRepository;
import com.example.be.domain.repository.TemplateFieldRepository;
import com.example.be.domain.repository.UserRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContractUseCase {
    private final ContractRepository contractRepository;
    private final ContractDataRepository contractDataRepository;
    private final ContractSnapshotRepository contractSnapshotRepository;
    private final ContractTemplateRepository templateRepository;
    private final TemplateFieldRepository templateFieldRepository;
    private final ContractFileStorage fileStorage;
    private final UserRepository userRepository;
    private final DocxMergeService mergeService;
    private final DocxToHtmlConverter htmlConverter;
    private final DocxToPdfConverter pdfConverter;
    private final FieldDataValidator validator;
    private final ContractNumberGenerator numberGenerator;
    private final PermissionChecker permissionChecker;
    private final CaseAccessPolicy caseAccessPolicy;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ContractUseCase(ContractRepository contractRepository, ContractDataRepository contractDataRepository, ContractSnapshotRepository contractSnapshotRepository, ContractTemplateRepository templateRepository, TemplateFieldRepository templateFieldRepository, ContractFileStorage fileStorage, UserRepository userRepository, DocxMergeService mergeService, DocxToHtmlConverter htmlConverter, DocxToPdfConverter pdfConverter, FieldDataValidator validator, ContractNumberGenerator numberGenerator, PermissionChecker permissionChecker, CaseAccessPolicy caseAccessPolicy) {
        this.contractRepository = contractRepository;
        this.contractDataRepository = contractDataRepository;
        this.contractSnapshotRepository = contractSnapshotRepository;
        this.templateRepository = templateRepository;
        this.templateFieldRepository = templateFieldRepository;
        this.fileStorage = fileStorage;
        this.userRepository = userRepository;
        this.mergeService = mergeService;
        this.htmlConverter = htmlConverter;
        this.pdfConverter = pdfConverter;
        this.validator = validator;
        this.numberGenerator = numberGenerator;
        this.permissionChecker = permissionChecker;
        this.caseAccessPolicy = caseAccessPolicy;
    }

    @Transactional
    public ContractResponse create(CreateContractRequest request, Long currentUserId, String creatorName) throws Exception {
        WordprocessingMLPackage wordMLPackage;
        User user = this.userRepository.findById(currentUserId).orElseThrow(() -> new IllegalArgumentException("User kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        this.permissionChecker.requirePermission(user, "contract.create");
        ContractTemplate template = this.templateRepository.findById(request.getTemplateId()).orElseThrow(() -> new IllegalArgumentException("Template kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        if (template.getStatus() != TemplateStatus.ACTIVE) {
            throw new IllegalArgumentException("Template kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng c\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b2n ACTIVE");
        }
        template.setFields(this.templateFieldRepository.findByTemplateId(template.getId()));
        this.validator.validate(template.getFields(), request.getData());
        if (request.getLegalCaseId() != null) {
            this.caseAccessPolicy.requireAccess(request.getLegalCaseId(), user);
        }
        String contractNo = this.numberGenerator.generate(template.getCode(), creatorName);
        byte[] templateDocx = this.fileStorage.load(template.getStoragePath());
        byte[] mergedDocx = this.mergeService.merge(templateDocx, request.getData());
        String docxPath = "contracts/" + contractNo + ".docx";
        this.fileStorage.store(mergedDocx, docxPath);
        byte[] pdfBytes = this.pdfConverter.convertToPdf(mergedDocx);
        String pdfPath = "contracts/" + contractNo + ".pdf";
        this.fileStorage.store(pdfBytes, pdfPath);
        try (ByteArrayInputStream is = new ByteArrayInputStream(mergedDocx);){
            wordMLPackage = WordprocessingMLPackage.load((InputStream)is);
        }
        String html = this.htmlConverter.convertToHtml(wordMLPackage);
        Contract contract = new Contract();
        contract.setContractNo(contractNo);
        contract.setTemplateId(template.getId());
        contract.setTemplateVersion(template.getVersion());
        contract.setLegalCaseId(request.getLegalCaseId());
        contract.setStatus(ContractStatus.FINALIZED);
        contract.setCreatedBy(currentUserId);
        Contract savedContract = this.contractRepository.save(contract);
        ContractData contractData = new ContractData();
        contractData.setContractId(savedContract.getId());
        contractData.setDataJson(this.objectMapper.writeValueAsString(request.getData()));
        this.contractDataRepository.save(contractData);
        ContractSnapshot snapshot = new ContractSnapshot();
        snapshot.setContractId(savedContract.getId());
        snapshot.setRenderedHtml(html);
        snapshot.setDocxPath(docxPath);
        snapshot.setPdfPath(pdfPath);
        this.contractSnapshotRepository.save(snapshot);
        return this.buildContractResponse(savedContract, request.getData(), snapshot);
    }

    public ContractResponse getById(Long id, Long currentUserId) throws Exception {
        User user = this.userRepository.findById(currentUserId).orElseThrow(() -> new IllegalArgumentException("User kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        this.permissionChecker.requirePermission(user, "contract.view");
        Contract contract = this.contractRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("H\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u201a\u00c2\u00a3p \u00c3\u0192\u00e2\u20ac\u017e\u00c3\u00a2\u00e2\u201a\u00ac\u00cb\u0153\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cng kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        this.requireContractAccess(contract, user);
        ContractData data = this.contractDataRepository.findByContractId(id).orElse(null);
        ContractSnapshot snapshot = this.contractSnapshotRepository.findByContractId(id).orElse(null);
        Map<String, String> dataMap = new HashMap<String, String>();
        if (data != null && data.getDataJson() != null) {
            dataMap = (Map)this.objectMapper.readValue(data.getDataJson(), (TypeReference)new TypeReference<Map<String, String>>(){});
        }
        return this.buildContractResponse(contract, dataMap, snapshot);
    }

    public byte[] loadDocxBytes(Long id, Long currentUserId) throws Exception {
        User user = this.userRepository.findById(currentUserId).orElseThrow(() -> new IllegalArgumentException("User kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        this.permissionChecker.requirePermission(user, "contract.view");
        Contract contract = this.contractRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("H\u1ee3p \u0111\u1ed3ng kh\u00f4ng t\u1ed3n t\u1ea1i"));
        this.requireContractAccess(contract, user);
        ContractSnapshot snapshot = this.contractSnapshotRepository.findByContractId(id).orElseThrow(() -> new IllegalArgumentException("Snapshot kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        return this.fileStorage.load(snapshot.getDocxPath());
    }

    public byte[] loadPdfBytes(Long id, Long currentUserId) throws Exception {
        this.authorizeContractById(id, currentUserId);
        User user = this.userRepository.findById(currentUserId).orElseThrow(() -> new IllegalArgumentException("User kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        this.permissionChecker.requirePermission(user, "contract.view");
        ContractSnapshot snapshot = this.contractSnapshotRepository.findByContractId(id).orElseThrow(() -> new IllegalArgumentException("Snapshot kh\u00c3\u0192\u00c6\u2019\u00c3\u201a\u00c2\u00b4ng t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00bb\u00c3\u00a2\u00e2\u201a\u00ac\u00c5\u201cn t\u00c3\u0192\u00c2\u00a1\u00c3\u201a\u00c2\u00ba\u00c3\u201a\u00c2\u00a1i"));
        return this.fileStorage.load(snapshot.getPdfPath());
    }

    public List<ContractListItemResponse> list(Long legalCaseId, Long templateId, Long currentUserId) {
        User user = this.userRepository.findById(currentUserId).orElseThrow(() -> new IllegalArgumentException("User kh\u00f4ng t\u1ed3n t\u1ea1i"));
        this.permissionChecker.requirePermission(user, "contract.list");
        if (legalCaseId != null) {
            this.caseAccessPolicy.requireAccess(legalCaseId, user);
        }
        List<Contract> contracts = legalCaseId != null && templateId != null ? this.contractRepository.findByLegalCaseIdAndTemplateId(legalCaseId, templateId) : (legalCaseId != null ? this.contractRepository.findByLegalCaseId(legalCaseId) : (templateId != null ? this.contractRepository.findByTemplateId(templateId) : this.contractRepository.findAll()));
        boolean canViewAll = this.permissionChecker.hasPermission(user, "contract.list.all");
        return contracts.stream().filter(contract -> canViewAll || currentUserId.equals(contract.getCreatedBy())).map(this::toListItem).toList();
    }

    private void authorizeContractById(Long contractId, Long userId) {
        User user = this.userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User kh\u00f4ng t\u1ed3n t\u1ea1i"));
        Contract contract = this.contractRepository.findById(contractId).orElseThrow(() -> new IllegalArgumentException("H\u1ee3p \u0111\u1ed3ng kh\u00f4ng t\u1ed3n t\u1ea1i"));
        this.requireContractAccess(contract, user);
    }

    private void requireContractAccess(Contract contract, User user) {
        if (this.caseAccessPolicy.isPrivileged(user) || contract.getCreatedBy() != null && contract.getCreatedBy().equals(user.getId())) {
            return;
        }
        if (contract.getLegalCaseId() != null) {
            this.caseAccessPolicy.requireAccess(contract.getLegalCaseId(), user);
            return;
        }
        throw new ForbiddenException("B\u1ea1n kh\u00f4ng c\u00f3 quy\u1ec1n truy c\u1eadp h\u1ee3p \u0111\u1ed3ng n\u00e0y.");
    }

    private ContractListItemResponse toListItem(Contract contract) {
        ContractTemplate template = null;
        if (contract.getTemplateId() != null) {
            template = this.templateRepository.findById(contract.getTemplateId()).orElse(null);
        }
        User creator = null;
        if (contract.getCreatedBy() != null) {
            creator = this.userRepository.findById(contract.getCreatedBy()).orElse(null);
        }
        return ContractListItemResponse.builder().id(contract.getId()).contractNo(contract.getContractNo()).templateId(contract.getTemplateId()).templateName(template != null ? template.getName() : null).legalCaseId(contract.getLegalCaseId()).status(contract.getStatus() != null ? contract.getStatus().name() : null).createdBy(contract.getCreatedBy()).creatorName(creator != null ? creator.getFullName() : null).createdAt(contract.getCreatedAt()).build();
    }

    private ContractResponse buildContractResponse(Contract contract, Map<String, String> data, ContractSnapshot snapshot) {
        return ContractResponse.builder().id(contract.getId()).contractNo(contract.getContractNo()).templateId(contract.getTemplateId()).templateVersion(contract.getTemplateVersion()).legalCaseId(contract.getLegalCaseId()).status(contract.getStatus().name()).downloadUrl(ContractDownloadUrlDto.builder().docx("/api/v1/contracts/" + contract.getId() + "/download/docx").pdf("/api/v1/contracts/" + contract.getId() + "/download/pdf").build()).renderedHtml(snapshot != null ? snapshot.getRenderedHtml() : null).data(data).createdBy(contract.getCreatedBy()).createdAt(contract.getCreatedAt()).build();
    }
}

