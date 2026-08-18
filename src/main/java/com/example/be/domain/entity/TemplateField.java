/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import com.example.be.domain.entity.FieldType;
import lombok.Generated;

public class TemplateField {
    private Long id;
    private Long templateId;
    private String fieldKey;
    private String label;
    private FieldType fieldType;
    private boolean required;
    private int displayOrder;
    private String defaultValue;

    @Generated
    private static boolean $default$required() {
        return true;
    }

    @Generated
    public static TemplateFieldBuilder builder() {
        return new TemplateFieldBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getTemplateId() {
        return this.templateId;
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
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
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
        if (!(o instanceof TemplateField)) {
            return false;
        }
        TemplateField other = (TemplateField)o;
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
        Long this$templateId = this.getTemplateId();
        Long other$templateId = other.getTemplateId();
        if (this$templateId == null ? other$templateId != null : !((Object)this$templateId).equals(other$templateId)) {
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
        return other instanceof TemplateField;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isRequired() ? 79 : 97);
        result = result * 59 + this.getDisplayOrder();
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $templateId = this.getTemplateId();
        result = result * 59 + ($templateId == null ? 43 : ((Object)$templateId).hashCode());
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
        return "TemplateField(id=" + this.getId() + ", templateId=" + this.getTemplateId() + ", fieldKey=" + this.getFieldKey() + ", label=" + this.getLabel() + ", fieldType=" + String.valueOf((Object)this.getFieldType()) + ", required=" + this.isRequired() + ", displayOrder=" + this.getDisplayOrder() + ", defaultValue=" + this.getDefaultValue() + ")";
    }

    @Generated
    public TemplateField() {
        this.required = TemplateField.$default$required();
    }

    @Generated
    public TemplateField(Long id, Long templateId, String fieldKey, String label, FieldType fieldType, boolean required, int displayOrder, String defaultValue) {
        this.id = id;
        this.templateId = templateId;
        this.fieldKey = fieldKey;
        this.label = label;
        this.fieldType = fieldType;
        this.required = required;
        this.displayOrder = displayOrder;
        this.defaultValue = defaultValue;
    }

    @Generated
    public static class TemplateFieldBuilder {
        @Generated
        private Long id;
        @Generated
        private Long templateId;
        @Generated
        private String fieldKey;
        @Generated
        private String label;
        @Generated
        private FieldType fieldType;
        @Generated
        private boolean required$set;
        @Generated
        private boolean required$value;
        @Generated
        private int displayOrder;
        @Generated
        private String defaultValue;

        @Generated
        TemplateFieldBuilder() {
        }

        @Generated
        public TemplateFieldBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public TemplateFieldBuilder templateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }

        @Generated
        public TemplateFieldBuilder fieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
            return this;
        }

        @Generated
        public TemplateFieldBuilder label(String label) {
            this.label = label;
            return this;
        }

        @Generated
        public TemplateFieldBuilder fieldType(FieldType fieldType) {
            this.fieldType = fieldType;
            return this;
        }

        @Generated
        public TemplateFieldBuilder required(boolean required) {
            this.required$value = required;
            this.required$set = true;
            return this;
        }

        @Generated
        public TemplateFieldBuilder displayOrder(int displayOrder) {
            this.displayOrder = displayOrder;
            return this;
        }

        @Generated
        public TemplateFieldBuilder defaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        @Generated
        public TemplateField build() {
            boolean required$value = this.required$value;
            if (!this.required$set) {
                required$value = TemplateField.$default$required();
            }
            return new TemplateField(this.id, this.templateId, this.fieldKey, this.label, this.fieldType, required$value, this.displayOrder, this.defaultValue);
        }

        @Generated
        public String toString() {
            return "TemplateField.TemplateFieldBuilder(id=" + this.id + ", templateId=" + this.templateId + ", fieldKey=" + this.fieldKey + ", label=" + this.label + ", fieldType=" + String.valueOf((Object)this.fieldType) + ", required$value=" + this.required$value + ", displayOrder=" + this.displayOrder + ", defaultValue=" + this.defaultValue + ")";
        }
    }
}

