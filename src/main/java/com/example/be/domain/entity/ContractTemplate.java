/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import com.example.be.domain.entity.TemplateField;
import com.example.be.domain.entity.TemplateStatus;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Generated;

public class ContractTemplate {
    private Long id;
    private String code;
    private String name;
    private int version;
    private TemplateStatus status;
    private String originalFileName;
    private String storagePath;
    private String htmlContent;
    private Long createdBy;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<TemplateField> fields;

    @Generated
    private static TemplateStatus $default$status() {
        return TemplateStatus.ACTIVE;
    }

    @Generated
    public static ContractTemplateBuilder builder() {
        return new ContractTemplateBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getCode() {
        return this.code;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public int getVersion() {
        return this.version;
    }

    @Generated
    public TemplateStatus getStatus() {
        return this.status;
    }

    @Generated
    public String getOriginalFileName() {
        return this.originalFileName;
    }

    @Generated
    public String getStoragePath() {
        return this.storagePath;
    }

    @Generated
    public String getHtmlContent() {
        return this.htmlContent;
    }

    @Generated
    public Long getCreatedBy() {
        return this.createdBy;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Generated
    public List<TemplateField> getFields() {
        return this.fields;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setCode(String code) {
        this.code = code;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setVersion(int version) {
        this.version = version;
    }

    @Generated
    public void setStatus(TemplateStatus status) {
        this.status = status;
    }

    @Generated
    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    @Generated
    public void setStoragePath(String storagePath) {
        this.storagePath = storagePath;
    }

    @Generated
    public void setHtmlContent(String htmlContent) {
        this.htmlContent = htmlContent;
    }

    @Generated
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Generated
    public void setFields(List<TemplateField> fields) {
        this.fields = fields;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ContractTemplate)) {
            return false;
        }
        ContractTemplate other = (ContractTemplate)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getVersion() != other.getVersion()) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$createdBy = this.getCreatedBy();
        Long other$createdBy = other.getCreatedBy();
        if (this$createdBy == null ? other$createdBy != null : !((Object)this$createdBy).equals(other$createdBy)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        TemplateStatus this$status = this.getStatus();
        TemplateStatus other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)((Object)this$status)).equals((Object)other$status)) {
            return false;
        }
        String this$originalFileName = this.getOriginalFileName();
        String other$originalFileName = other.getOriginalFileName();
        if (this$originalFileName == null ? other$originalFileName != null : !this$originalFileName.equals(other$originalFileName)) {
            return false;
        }
        String this$storagePath = this.getStoragePath();
        String other$storagePath = other.getStoragePath();
        if (this$storagePath == null ? other$storagePath != null : !this$storagePath.equals(other$storagePath)) {
            return false;
        }
        String this$htmlContent = this.getHtmlContent();
        String other$htmlContent = other.getHtmlContent();
        if (this$htmlContent == null ? other$htmlContent != null : !this$htmlContent.equals(other$htmlContent)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        OffsetDateTime this$updatedAt = this.getUpdatedAt();
        OffsetDateTime other$updatedAt = other.getUpdatedAt();
        if (this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt)) {
            return false;
        }
        List<TemplateField> this$fields = this.getFields();
        List<TemplateField> other$fields = other.getFields();
        return !(this$fields == null ? other$fields != null : !((Object)this$fields).equals(other$fields));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractTemplate;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getVersion();
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : ((Object)$createdBy).hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        TemplateStatus $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)((Object)$status)).hashCode());
        String $originalFileName = this.getOriginalFileName();
        result = result * 59 + ($originalFileName == null ? 43 : $originalFileName.hashCode());
        String $storagePath = this.getStoragePath();
        result = result * 59 + ($storagePath == null ? 43 : $storagePath.hashCode());
        String $htmlContent = this.getHtmlContent();
        result = result * 59 + ($htmlContent == null ? 43 : $htmlContent.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        List<TemplateField> $fields = this.getFields();
        result = result * 59 + ($fields == null ? 43 : ((Object)$fields).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "ContractTemplate(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", version=" + this.getVersion() + ", status=" + String.valueOf((Object)this.getStatus()) + ", originalFileName=" + this.getOriginalFileName() + ", storagePath=" + this.getStoragePath() + ", htmlContent=" + this.getHtmlContent() + ", createdBy=" + this.getCreatedBy() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ", fields=" + String.valueOf(this.getFields()) + ")";
    }

    @Generated
    public ContractTemplate() {
        this.status = ContractTemplate.$default$status();
    }

    @Generated
    public ContractTemplate(Long id, String code, String name, int version, TemplateStatus status, String originalFileName, String storagePath, String htmlContent, Long createdBy, OffsetDateTime createdAt, OffsetDateTime updatedAt, List<TemplateField> fields) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.version = version;
        this.status = status;
        this.originalFileName = originalFileName;
        this.storagePath = storagePath;
        this.htmlContent = htmlContent;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.fields = fields;
    }

    @Generated
    public static class ContractTemplateBuilder {
        @Generated
        private Long id;
        @Generated
        private String code;
        @Generated
        private String name;
        @Generated
        private int version;
        @Generated
        private boolean status$set;
        @Generated
        private TemplateStatus status$value;
        @Generated
        private String originalFileName;
        @Generated
        private String storagePath;
        @Generated
        private String htmlContent;
        @Generated
        private Long createdBy;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;
        @Generated
        private List<TemplateField> fields;

        @Generated
        ContractTemplateBuilder() {
        }

        @Generated
        public ContractTemplateBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractTemplateBuilder code(String code) {
            this.code = code;
            return this;
        }

        @Generated
        public ContractTemplateBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public ContractTemplateBuilder version(int version) {
            this.version = version;
            return this;
        }

        @Generated
        public ContractTemplateBuilder status(TemplateStatus status) {
            this.status$value = status;
            this.status$set = true;
            return this;
        }

        @Generated
        public ContractTemplateBuilder originalFileName(String originalFileName) {
            this.originalFileName = originalFileName;
            return this;
        }

        @Generated
        public ContractTemplateBuilder storagePath(String storagePath) {
            this.storagePath = storagePath;
            return this;
        }

        @Generated
        public ContractTemplateBuilder htmlContent(String htmlContent) {
            this.htmlContent = htmlContent;
            return this;
        }

        @Generated
        public ContractTemplateBuilder createdBy(Long createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public ContractTemplateBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractTemplateBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public ContractTemplateBuilder fields(List<TemplateField> fields) {
            this.fields = fields;
            return this;
        }

        @Generated
        public ContractTemplate build() {
            TemplateStatus status$value = this.status$value;
            if (!this.status$set) {
                status$value = ContractTemplate.$default$status();
            }
            return new ContractTemplate(this.id, this.code, this.name, this.version, status$value, this.originalFileName, this.storagePath, this.htmlContent, this.createdBy, this.createdAt, this.updatedAt, this.fields);
        }

        @Generated
        public String toString() {
            return "ContractTemplate.ContractTemplateBuilder(id=" + this.id + ", code=" + this.code + ", name=" + this.name + ", version=" + this.version + ", status$value=" + String.valueOf((Object)this.status$value) + ", originalFileName=" + this.originalFileName + ", storagePath=" + this.storagePath + ", htmlContent=" + this.htmlContent + ", createdBy=" + this.createdBy + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ", fields=" + String.valueOf(this.fields) + ")";
        }
    }
}

