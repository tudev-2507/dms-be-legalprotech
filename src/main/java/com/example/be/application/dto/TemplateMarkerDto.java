/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import lombok.Generated;

public class TemplateMarkerDto {
    private String sourceText;
    private String fieldKey;

    @Generated
    public String getSourceText() {
        return this.sourceText;
    }

    @Generated
    public String getFieldKey() {
        return this.fieldKey;
    }

    @Generated
    public void setSourceText(String sourceText) {
        this.sourceText = sourceText;
    }

    @Generated
    public void setFieldKey(String fieldKey) {
        this.fieldKey = fieldKey;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TemplateMarkerDto)) {
            return false;
        }
        TemplateMarkerDto other = (TemplateMarkerDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$sourceText = this.getSourceText();
        String other$sourceText = other.getSourceText();
        if (this$sourceText == null ? other$sourceText != null : !this$sourceText.equals(other$sourceText)) {
            return false;
        }
        String this$fieldKey = this.getFieldKey();
        String other$fieldKey = other.getFieldKey();
        return !(this$fieldKey == null ? other$fieldKey != null : !this$fieldKey.equals(other$fieldKey));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof TemplateMarkerDto;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $sourceText = this.getSourceText();
        result = result * 59 + ($sourceText == null ? 43 : $sourceText.hashCode());
        String $fieldKey = this.getFieldKey();
        result = result * 59 + ($fieldKey == null ? 43 : $fieldKey.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "TemplateMarkerDto(sourceText=" + this.getSourceText() + ", fieldKey=" + this.getFieldKey() + ")";
    }

    @Generated
    public TemplateMarkerDto() {
    }

    @Generated
    public TemplateMarkerDto(String sourceText, String fieldKey) {
        this.sourceText = sourceText;
        this.fieldKey = fieldKey;
    }
}

