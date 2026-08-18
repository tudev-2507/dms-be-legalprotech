/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.example.be.domain.entity.FieldType;
import lombok.Generated;

public class TemplateFieldDto {
    private String fieldKey;
    private String label;
    private FieldType fieldType;
    private boolean required;
    private int displayOrder;
    private String defaultValue;

    @Generated
    public static TemplateFieldDtoBuilder builder() {
        return new TemplateFieldDtoBuilder();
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
        if (!(o instanceof TemplateFieldDto)) {
            return false;
        }
        TemplateFieldDto other = (TemplateFieldDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isRequired() != other.isRequired()) {
            return false;
        }
        if (this.getDisplayOrder() != other.getDisplayOrder()) {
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
        return other instanceof TemplateFieldDto;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isRequired() ? 79 : 97);
        result = result * 59 + this.getDisplayOrder();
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
        return "TemplateFieldDto(fieldKey=" + this.getFieldKey() + ", label=" + this.getLabel() + ", fieldType=" + String.valueOf((Object)this.getFieldType()) + ", required=" + this.isRequired() + ", displayOrder=" + this.getDisplayOrder() + ", defaultValue=" + this.getDefaultValue() + ")";
    }

    @Generated
    public TemplateFieldDto() {
    }

    @Generated
    public TemplateFieldDto(String fieldKey, String label, FieldType fieldType, boolean required, int displayOrder, String defaultValue) {
        this.fieldKey = fieldKey;
        this.label = label;
        this.fieldType = fieldType;
        this.required = required;
        this.displayOrder = displayOrder;
        this.defaultValue = defaultValue;
    }

    @Generated
    public static class TemplateFieldDtoBuilder {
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
        TemplateFieldDtoBuilder() {
        }

        @Generated
        public TemplateFieldDtoBuilder fieldKey(String fieldKey) {
            this.fieldKey = fieldKey;
            return this;
        }

        @Generated
        public TemplateFieldDtoBuilder label(String label) {
            this.label = label;
            return this;
        }

        @Generated
        public TemplateFieldDtoBuilder fieldType(FieldType fieldType) {
            this.fieldType = fieldType;
            return this;
        }

        @Generated
        public TemplateFieldDtoBuilder required(boolean required) {
            this.required = required;
            return this;
        }

        @Generated
        public TemplateFieldDtoBuilder displayOrder(int displayOrder) {
            this.displayOrder = displayOrder;
            return this;
        }

        @Generated
        public TemplateFieldDtoBuilder defaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        @Generated
        public TemplateFieldDto build() {
            return new TemplateFieldDto(this.fieldKey, this.label, this.fieldType, this.required, this.displayOrder, this.defaultValue);
        }

        @Generated
        public String toString() {
            return "TemplateFieldDto.TemplateFieldDtoBuilder(fieldKey=" + this.fieldKey + ", label=" + this.label + ", fieldType=" + String.valueOf((Object)this.fieldType) + ", required=" + this.required + ", displayOrder=" + this.displayOrder + ", defaultValue=" + this.defaultValue + ")";
        }
    }
}

