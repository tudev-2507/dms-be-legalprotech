/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.Table
 *  jakarta.persistence.UniqueConstraint
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import com.example.be.domain.entity.TemplateStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.OffsetDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="contract_templates", uniqueConstraints={@UniqueConstraint(columnNames={"code", "version"})})
public class ContractTemplateJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String code;
    @Column(nullable=false)
    private String name;
    @Column(nullable=false)
    private int version;
    @Enumerated(value=EnumType.STRING)
    @Column(nullable=false)
    private TemplateStatus status;
    @Column(name="original_file_name", nullable=false)
    private String originalFileName;
    @Column(name="storage_path", nullable=false)
    private String storagePath;
    @Column(name="html_content", columnDefinition="LONGTEXT")
    private String htmlContent;
    @Column(name="created_by", nullable=false)
    private Long createdBy;
    @CreationTimestamp
    @Column(name="created_at", nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    @Column(name="updated_at", nullable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime updatedAt;

    @Generated
    public static ContractTemplateJpaEntityBuilder builder() {
        return new ContractTemplateJpaEntityBuilder();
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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ContractTemplateJpaEntity)) {
            return false;
        }
        ContractTemplateJpaEntity other = (ContractTemplateJpaEntity)o;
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
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ContractTemplateJpaEntity;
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
        return result;
    }

    @Generated
    public String toString() {
        return "ContractTemplateJpaEntity(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", version=" + this.getVersion() + ", status=" + String.valueOf((Object)this.getStatus()) + ", originalFileName=" + this.getOriginalFileName() + ", storagePath=" + this.getStoragePath() + ", htmlContent=" + this.getHtmlContent() + ", createdBy=" + this.getCreatedBy() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public ContractTemplateJpaEntity() {
    }

    @Generated
    public ContractTemplateJpaEntity(Long id, String code, String name, int version, TemplateStatus status, String originalFileName, String storagePath, String htmlContent, Long createdBy, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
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
    }

    @Generated
    public static class ContractTemplateJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private String code;
        @Generated
        private String name;
        @Generated
        private int version;
        @Generated
        private TemplateStatus status;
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
        ContractTemplateJpaEntityBuilder() {
        }

        @Generated
        public ContractTemplateJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder code(String code) {
            this.code = code;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder version(int version) {
            this.version = version;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder status(TemplateStatus status) {
            this.status = status;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder originalFileName(String originalFileName) {
            this.originalFileName = originalFileName;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder storagePath(String storagePath) {
            this.storagePath = storagePath;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder htmlContent(String htmlContent) {
            this.htmlContent = htmlContent;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder createdBy(Long createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public ContractTemplateJpaEntity build() {
            return new ContractTemplateJpaEntity(this.id, this.code, this.name, this.version, this.status, this.originalFileName, this.storagePath, this.htmlContent, this.createdBy, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "ContractTemplateJpaEntity.ContractTemplateJpaEntityBuilder(id=" + this.id + ", code=" + this.code + ", name=" + this.name + ", version=" + this.version + ", status=" + String.valueOf((Object)this.status) + ", originalFileName=" + this.originalFileName + ", storagePath=" + this.storagePath + ", htmlContent=" + this.htmlContent + ", createdBy=" + this.createdBy + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

