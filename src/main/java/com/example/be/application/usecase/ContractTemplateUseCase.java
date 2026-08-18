/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  org.docx4j.XmlUtils
 *  org.docx4j.model.datastorage.migration.VariablePrepare
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.docx4j.wml.Document
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 *  org.springframework.web.multipart.MultipartFile
 */
package com.example.be.application.usecase;

import com.example.be.application.dto.AnalyzeTemplateResponse;
import com.example.be.application.dto.ContractTemplateResponse;
import com.example.be.application.dto.CreateTemplateRequest;
import com.example.be.application.dto.TemplateFieldDto;
import com.example.be.application.dto.UpdateTemplateRequest;
import com.example.be.application.service.DocxPlaceholderExtractor;
import com.example.be.application.service.DocxToHtmlConverter;
import com.example.be.application.service.PermissionChecker;
import com.example.be.domain.entity.ContractTemplate;
import com.example.be.domain.entity.TemplateField;
import com.example.be.domain.entity.TemplateStatus;
import com.example.be.domain.entity.User;
import com.example.be.domain.repository.ContractFileStorage;
import com.example.be.domain.repository.ContractTemplateRepository;
import com.example.be.domain.repository.TemplateFieldRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.docx4j.XmlUtils;
import org.docx4j.model.datastorage.migration.VariablePrepare;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.wml.Document;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ContractTemplateUseCase {
    private final ContractTemplateRepository contractTemplateRepository;
    private final TemplateFieldRepository templateFieldRepository;
    private final ContractFileStorage contractFileStorage;
    private final DocxPlaceholderExtractor docxPlaceholderExtractor;
    private final DocxToHtmlConverter docxToHtmlConverter;
    private final PermissionChecker permissionChecker;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ContractTemplateUseCase(ContractTemplateRepository contractTemplateRepository, TemplateFieldRepository templateFieldRepository, ContractFileStorage contractFileStorage, DocxPlaceholderExtractor docxPlaceholderExtractor, DocxToHtmlConverter docxToHtmlConverter, PermissionChecker permissionChecker) {
        this.contractTemplateRepository = contractTemplateRepository;
        this.templateFieldRepository = templateFieldRepository;
        this.contractFileStorage = contractFileStorage;
        this.docxPlaceholderExtractor = docxPlaceholderExtractor;
        this.docxToHtmlConverter = docxToHtmlConverter;
        this.permissionChecker = permissionChecker;
    }

    public AnalyzeTemplateResponse analyze(User user, MultipartFile file) throws Exception {
        this.permissionChecker.requirePermission(user, "contract_template.create");
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng");
        }
        DocxPlaceholderExtractor.ExtractedData extractedData = this.docxPlaceholderExtractor.extract(file.getInputStream());
        VariablePrepare.prepare((WordprocessingMLPackage)extractedData.wordMLPackage);
        String xml = XmlUtils.marshaltoString((Object)extractedData.wordMLPackage.getMainDocumentPart().getJaxbElement(), (boolean)true, (boolean)false);
        Pattern pattern = Pattern.compile("\\{\\{(.*?)\\}\\}");
        Matcher matcher = pattern.matcher(xml);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            String matched = matcher.group(0);
            String keyWithoutTags = matched.replaceAll("<[^>]+>", "");
            matcher.appendReplacement(sb, Matcher.quoteReplacement(keyWithoutTags));
        }
        matcher.appendTail(sb);
        Object obj = XmlUtils.unmarshalString((String)sb.toString());
        extractedData.wordMLPackage.getMainDocumentPart().setJaxbElement((Object)((Document)obj));
        String htmlContent = this.docxToHtmlConverter.convertToHtml(extractedData.wordMLPackage);
        return AnalyzeTemplateResponse.builder().previewHtml(htmlContent).fields(extractedData.fields).warnings(extractedData.warnings).build();
    }

    @Transactional
    public ContractTemplateResponse save(User user, MultipartFile file, String metadataJson) throws Exception {
        this.permissionChecker.requirePermission(user, "contract_template.create");
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng");
        }
        CreateTemplateRequest metadata = (CreateTemplateRequest)this.objectMapper.readValue(metadataJson, CreateTemplateRequest.class);
        byte[] normalizedTemplate = this.docxPlaceholderExtractor.applyMarkedVariables(file.getBytes(), metadata.getMarkers());
        DocxPlaceholderExtractor.ExtractedData extractedData = this.docxPlaceholderExtractor.extract(new ByteArrayInputStream(normalizedTemplate));
        VariablePrepare.prepare((WordprocessingMLPackage)extractedData.wordMLPackage);
        String xml = XmlUtils.marshaltoString((Object)extractedData.wordMLPackage.getMainDocumentPart().getJaxbElement(), (boolean)true, (boolean)false);
        Pattern pattern = Pattern.compile("\\{\\{(.*?)\\}\\}");
        Matcher matcher = pattern.matcher(xml);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            String matched = matcher.group(0);
            String keyWithoutTags = matched.replaceAll("<[^>]+>", "");
            matcher.appendReplacement(sb, Matcher.quoteReplacement(keyWithoutTags));
        }
        matcher.appendTail(sb);
        Object obj = XmlUtils.unmarshalString((String)sb.toString());
        extractedData.wordMLPackage.getMainDocumentPart().setJaxbElement((Object)((Document)obj));
        String htmlContent = this.docxToHtmlConverter.convertToHtml(extractedData.wordMLPackage);
        int version = this.contractTemplateRepository.findMaxVersionByCode(metadata.getCode()) + 1;
        ContractTemplate existingActive = this.contractTemplateRepository.findActiveByCode(metadata.getCode()).orElse(null);
        if (existingActive != null) {
            existingActive.setStatus(TemplateStatus.ARCHIVED);
            this.contractTemplateRepository.save(existingActive);
        }
        String storagePath = "templates/" + metadata.getCode() + "_v" + version + ".docx";
        this.contractFileStorage.store(normalizedTemplate, storagePath);
        ContractTemplate newTemplate = ContractTemplate.builder().code(metadata.getCode()).name(metadata.getName()).version(version).status(TemplateStatus.ACTIVE).originalFileName(file.getOriginalFilename()).storagePath(storagePath).htmlContent(htmlContent).createdBy(user.getId()).build();
        ContractTemplate savedTemplate = this.contractTemplateRepository.save(newTemplate);
        List<TemplateField> fields = metadata.getFields().stream().map(dto -> TemplateField.builder().templateId(savedTemplate.getId()).fieldKey(dto.getFieldKey()).label(dto.getLabel()).fieldType(dto.getFieldType()).required(dto.isRequired()).displayOrder(dto.getDisplayOrder()).defaultValue(dto.getDefaultValue()).build()).collect(Collectors.toList());
        this.templateFieldRepository.saveAll(fields);
        return this.toResponse(savedTemplate, fields);
    }

    public List<ContractTemplateResponse> listActive(User user) {
        this.permissionChecker.requirePermission(user, "contract_template.list");
        List<ContractTemplate> templates = this.contractTemplateRepository.findByStatus(TemplateStatus.ACTIVE);
        return templates.stream().map(t -> {
            ContractTemplateResponse res = this.toResponse((ContractTemplate)t, null);
            res.setHtmlContent(null);
            return res;
        }).collect(Collectors.toList());
    }

    public ContractTemplateResponse getById(User user, Long id) {
        this.permissionChecker.requirePermission(user, "contract_template.view");
        ContractTemplate template = this.contractTemplateRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Kh\u00f4ng t\u00ecm th\u1ea5y m\u1eabu h\u1ee3p \u0111\u1ed3ng: " + id));
        List<TemplateField> fields = this.templateFieldRepository.findByTemplateId(id);
        return this.toResponse(template, fields);
    }

    @Transactional
    public ContractTemplateResponse archive(User user, Long id) {
        this.permissionChecker.requirePermission(user, "contract_template.archive");
        ContractTemplate template = this.contractTemplateRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Kh\u00f4ng t\u00ecm th\u1ea5y m\u1eabu h\u1ee3p \u0111\u1ed3ng: " + id));
        template.setStatus(TemplateStatus.ARCHIVED);
        ContractTemplate saved = this.contractTemplateRepository.save(template);
        List<TemplateField> fields = this.templateFieldRepository.findByTemplateId(id);
        return this.toResponse(saved, fields);
    }

    @Transactional
    public ContractTemplateResponse update(User user, Long id, MultipartFile file, String metadataJson) throws Exception {
        this.permissionChecker.requirePermission(user, "contract_template.update");
        ContractTemplate template = this.contractTemplateRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Kh\u00f4ng t\u00ecm th\u1ea5y m\u1eabu h\u1ee3p \u0111\u1ed3ng: " + id));
        UpdateTemplateRequest metadata = null;
        if (metadataJson != null && !metadataJson.isEmpty()) {
            metadata = (UpdateTemplateRequest)this.objectMapper.readValue(metadataJson, UpdateTemplateRequest.class);
        }
        if (file != null && !file.isEmpty()) {
            List<TemplateField> newFields;
            template.setStatus(TemplateStatus.ARCHIVED);
            this.contractTemplateRepository.save(template);
            int newVersion = template.getVersion() + 1;
            DocxPlaceholderExtractor.ExtractedData extractedData = this.docxPlaceholderExtractor.extract(file.getInputStream());
            VariablePrepare.prepare((WordprocessingMLPackage)extractedData.wordMLPackage);
            String xml = XmlUtils.marshaltoString((Object)extractedData.wordMLPackage.getMainDocumentPart().getJaxbElement(), (boolean)true, (boolean)false);
            Pattern pattern = Pattern.compile("\\{\\{(.*?)\\}\\}");
            Matcher matcher = pattern.matcher(xml);
            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                String matched = matcher.group(0);
                String keyWithoutTags = matched.replaceAll("<[^>]+>", "");
                matcher.appendReplacement(sb, Matcher.quoteReplacement(keyWithoutTags));
            }
            matcher.appendTail(sb);
            Object obj = XmlUtils.unmarshalString((String)sb.toString());
            extractedData.wordMLPackage.getMainDocumentPart().setJaxbElement((Object)((Document)obj));
            String htmlContent = this.docxToHtmlConverter.convertToHtml(extractedData.wordMLPackage);
            String storagePath = "templates/" + template.getCode() + "_v" + newVersion + ".docx";
            this.contractFileStorage.store(file.getBytes(), storagePath);
            ContractTemplate newTemplate = ContractTemplate.builder().code(template.getCode()).name(metadata != null ? metadata.getName() : template.getName()).version(newVersion).status(TemplateStatus.ACTIVE).originalFileName(file.getOriginalFilename()).storagePath(storagePath).htmlContent(htmlContent).createdBy(user.getId()).build();
            ContractTemplate savedTemplate = this.contractTemplateRepository.save(newTemplate);
            if (metadata != null && metadata.getFields() != null && !metadata.getFields().isEmpty()) {
                newFields = metadata.getFields().stream().map(dto -> TemplateField.builder().templateId(savedTemplate.getId()).fieldKey(dto.getFieldKey()).label(dto.getLabel()).fieldType(dto.getFieldType()).required(dto.isRequired()).displayOrder(dto.getDisplayOrder()).defaultValue(dto.getDefaultValue()).build()).collect(Collectors.toList());
            } else {
                List<TemplateField> oldFields = this.templateFieldRepository.findByTemplateId(id);
                newFields = oldFields.stream().map(f -> {
                    TemplateField copy = TemplateField.builder().templateId(savedTemplate.getId()).fieldKey(f.getFieldKey()).label(f.getLabel()).fieldType(f.getFieldType()).required(f.isRequired()).displayOrder(f.getDisplayOrder()).defaultValue(f.getDefaultValue()).build();
                    return copy;
                }).collect(Collectors.toList());
            }
            this.templateFieldRepository.saveAll(newFields);
            return this.toResponse(savedTemplate, newFields);
        }
        if (metadata != null) {
            template.setName(metadata.getName());
            ContractTemplate savedTemplate = this.contractTemplateRepository.save(template);
            if (metadata.getFields() != null && !metadata.getFields().isEmpty()) {
                this.templateFieldRepository.deleteByTemplateId(template.getId());
                List<TemplateField> newFields = metadata.getFields().stream().map(dto -> TemplateField.builder().templateId(savedTemplate.getId()).fieldKey(dto.getFieldKey()).label(dto.getLabel()).fieldType(dto.getFieldType()).required(dto.isRequired()).displayOrder(dto.getDisplayOrder()).defaultValue(dto.getDefaultValue()).build()).collect(Collectors.toList());
                this.templateFieldRepository.saveAll(newFields);
                return this.toResponse(savedTemplate, newFields);
            }
            return this.toResponse(savedTemplate, this.templateFieldRepository.findByTemplateId(template.getId()));
        }
        return this.toResponse(template, this.templateFieldRepository.findByTemplateId(template.getId()));
    }

    private ContractTemplateResponse toResponse(ContractTemplate template, List<TemplateField> fields) {
        List<TemplateFieldDto> fieldDtos = null;
        if (fields != null) {
            fieldDtos = fields.stream().map(f -> TemplateFieldDto.builder().fieldKey(f.getFieldKey()).label(f.getLabel()).fieldType(f.getFieldType()).required(f.isRequired()).displayOrder(f.getDisplayOrder()).defaultValue(f.getDefaultValue()).build()).collect(Collectors.toList());
        }
        return ContractTemplateResponse.builder().id(template.getId()).code(template.getCode()).name(template.getName()).version(template.getVersion()).status(template.getStatus()).originalFileName(template.getOriginalFileName()).htmlContent(template.getHtmlContent()).createdBy(template.getCreatedBy()).createdAt(template.getCreatedAt()).updatedAt(template.getUpdatedAt()).fields(fieldDtos).build();
    }
}

