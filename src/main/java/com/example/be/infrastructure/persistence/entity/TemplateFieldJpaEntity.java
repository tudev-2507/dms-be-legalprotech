/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.EnumType
 *  jakarta.persistence.Enumerated
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  jakarta.persistence.UniqueConstraint
 *  lombok.Generated
 */
package com.example.be.infrastructure.persistence.entity;

import com.example.be.domain.entity.FieldType;
import com.example.be.infrastructure.persistence.entity.ContractTemplateJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Generated;

@Entity
@Table(name="template_fields", uniqueConstraints={@UniqueConstraint(columnNames={"template_id", "field_key"})})
public class TemplateFieldJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="template_id", nullable=false)
    private ContractTemplateJpaEntity contractTemplate;
    @Column(name="field_key", nullable=false)
    private String fieldKey;
    @Column(nullable=false)
    private String label;
    @Enumerated(value=EnumType.STRING)
    @Column(name="field_type", nullable=false)
    private FieldType fieldType;
    @Column(nullable=false)
    private boolean required;
    @Column(name="display_order", nullable=false)
    private int displayOrder;
    @Column(name="default_value")
    private String defaultValue;

    @Generated
    public static TemplateFieldJpaEntityBuilder builder() {
        return new TemplateFieldJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public ContractTemplateJpaEntity getContractTemplate() {
        return this.contractTemplate;
    }

    @Generated
    public String getFieldKey() {
        return this.fieldKey;
    }

    @Generated
    public String getLabel() {
        return this.label;
    }

    @Generated
    public FieldType getFieldType() {
        return this.fieldType;
    }

    @Generated
    public boolean isRequired() {
        return this.required;
    }

    @Generated
    public int getDisplayOrder() {
        return this.displayOrder;
    }

    @Generated
    public String getDefaultValue() {
        return this.defaultValue;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setContractTemplate(ContractTemplateJpaEntity contractTemplate) {
        this.contractTemplate = contractTemplate;
    }

    @Generated
    public void setFieldKey(String fieldKey) {
        this.fieldKey = fieldKey;
    }

    @Generated
    public void setLabel(String label) {
        this.label = label;
    }

    @Generated
    public void setFieldType(FieldType fieldType) {
        this.fieldType = fieldType;
    }

    @Generated
    public void setRequired(boolean required) {
        this.required = required;
    }

    @Generated
    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }

    @Generated
    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TemplateFieldJpaEntity)) {
            return false;
        }
        TemplateFieldJpaEntity other = (TemplateFieldJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isRequired() != other.isRequired()) {
            return false;
        }
        if (this.getDisplayOrder() != other.getDisplayOrder()) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        ContractTemplateJpaEntity this$contractTemplate = this.getContractTemplate();
        ContractTemplateJpaEntity other$contractTemplate = other.getContractTemplate();
        if (this$contractTemplate == null ? other$contractTemplate != null : !((Object)this$contractTemplate).equals(other$contractTemplate)) {
            return false;
        }
        String this$fieldKey = this.getFieldKey();
        String other$fieldKey = other.getFieldKey();
        if (this$fieldKey == null ? other$fieldKey != null : !this$fieldKey.equals(other$fieldKey)) {
            return false;
        }
        String this$label = this.getLabel();
        String other$label = other.getLabel();
        if (this$label == null ? other$label != null : !this$label.equals(other$label)) {
            return false;
        }
        FieldType this$fieldType = this.getFieldType();
        FieldType other$fieldType = other.getFieldType();
        if (this$fieldType == null ? other$fieldType != null : !((Object)((Object)this$fieldType)).equals((Object)other$fieldType)) {
            return false;
        }
        String this$defaultValue = this.getDefaultValue();
        String other$defaultValue = other.getDefaultValue();
        return !(this$defaultValue == null ? other$defaultValue != null : !this$defaultValue.equals(other$defaultValue));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof TemplateFieldJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isRequired() ? 79 : 97);
        result = result * 59 + this.getDisplayOrder();
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        ContractTemplateJpaEntity $contractTemplate = this.getContractTemplate();
        result = result * 59 + ($contractTemplate == null ? 43 : ((Object)$contractTemplate).hashCode());
        String $fieldKey = this.getFieldKey();
        result = result * 59 + ($fieldKey == null ? 43 : $fieldKey.hashCode());
        String $label = this.getLabel();
        result = result * 59 + ($label == null ? 43 : $label.hashCode());
        FieldType $fieldType = this.getFieldType();
        result = result * 59 + ($fieldType == null ? 43 : ((Object)((Object)$fieldType)).hashCode());
        String $defaultValue = this.getDefaultValue();
        result = result * 59 + ($defaultValue == null ? 43 : $defaultValue.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "TemplateFieldJpaEntity(id=" + this.getId() + ", contractTemplate=" + String.valueOf(this.getContractTemplate()) + ", fieldKey=" + this.getFieldKey() + ", label=" + this.getLabel() + ", fieldType=" + String.valueOf((Object)this.getFieldType()) + ", required=" + this.isRequired() + ", displayOrder=" + this.getDisplayOrder() + ", defaultValue=" + this.getDefaultValue() + ")";
    }

    @Generated
    public TemplateFieldJpaEntity() {
    }

    @Generated
    public TemplateFieldJpaEntity(Long id, ContractTemplateJpaEntity contractTemplate, String fieldKey, String label, FieldType fieldType, boolean required, int displayOrder, String defaultValue) {
        this.id = id;
        this.contractTemplate = contractTemplate;
        this.fieldKey = fieldKey;
        this.label = label;
        this.fieldType = fieldType;
        this.required = required;
        this.displayOrder = displayOrder;
        this.defaultValue = defaultValue;
    }

    @Generated
    public static class TemplateFieldJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private ContractTemplateJpaEntity contractTemplate;
        @Generated
        private String fieldKey;
        @Generated
        private String label;
        @Generated
        private FieldType fieldType;
        @Generated
        private boolean required;
        @Generated
        private int displayOrder;
        @Generated
        private String defaultValue;

        @Generated
        TemplateFieldJpaEntityBuilder() {
        }

        @Generated
        public TemplateFieldJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder contractTemplate(ContractTemplateJpaEntity contractTemplate) {
            this.contractTemplate = contractTemplate;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder fieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder label(String label) {
            this.label = label;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder fieldType(FieldType fieldType) {
            this.fieldType = fieldType;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder required(boolean required) {
            this.required = required;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder displayOrder(int displayOrder) {
            this.displayOrder = displayOrder;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntityBuilder defaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        @Generated
        public TemplateFieldJpaEntity build() {
            return new TemplateFieldJpaEntity(this.id, this.contractTemplate, this.fieldKey, this.label, this.fieldType, this.required, this.displayOrder, this.defaultValue);
        }

        @Generated
        public String toString() {
            return "TemplateFieldJpaEntity.TemplateFieldJpaEntityBuilder(id=" + this.id + ", contractTemplate=" + String.valueOf(this.contractTemplate) + ", fieldKey=" + this.fieldKey + ", label=" + this.label + ", fieldType=" + String.valueOf((Object)this.fieldType) + ", required=" + this.required + ", displayOrder=" + this.displayOrder + ", defaultValue=" + this.defaultValue + ")";
        }
    }
}

