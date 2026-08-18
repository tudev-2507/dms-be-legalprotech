/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.example.be.application.dto.TemplateFieldDto;
import java.util.List;
import lombok.Generated;

public class AnalyzeTemplateResponse {
    private String previewHtml;
    private List<TemplateFieldDto> fields;
    private List<String> warnings;

    @Generated
    public static AnalyzeTemplateResponseBuilder builder() {
        return new AnalyzeTemplateResponseBuilder();
    }

    @Generated
    public String getPreviewHtml() {
        return this.previewHtml;
    }

    @Generated
    public List<TemplateFieldDto> getFields() {
        return this.fields;
    }

    @Generated
    public List<String> getWarnings() {
        return this.warnings;
    }

    @Generated
    public void setPreviewHtml(String previewHtml) {
        this.previewHtml = previewHtml;
    }

    @Generated
    public void setFields(List<TemplateFieldDto> fields) {
        this.fields = fields;
    }

    @Generated
    public void setWarnings(List<String> warnings) {
        this.warnings = warnings;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AnalyzeTemplateResponse)) {
            return false;
        }
        AnalyzeTemplateResponse other = (AnalyzeTemplateResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$previewHtml = this.getPreviewHtml();
        String other$previewHtml = other.getPreviewHtml();
        if (this$previewHtml == null ? other$previewHtml != null : !this$previewHtml.equals(other$previewHtml)) {
            return false;
        }
        List<TemplateFieldDto> this$fields = this.getFields();
        List<TemplateFieldDto> other$fields = other.getFields();
        if (this$fields == null ? other$fields != null : !((Object)this$fields).equals(other$fields)) {
            return false;
        }
        List<String> this$warnings = this.getWarnings();
        List<String> other$warnings = other.getWarnings();
        return !(this$warnings == null ? other$warnings != null : !((Object)this$warnings).equals(other$warnings));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AnalyzeTemplateResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $previewHtml = this.getPreviewHtml();
        result = result * 59 + ($previewHtml == null ? 43 : $previewHtml.hashCode());
        List<TemplateFieldDto> $fields = this.getFields();
        result = result * 59 + ($fields == null ? 43 : ((Object)$fields).hashCode());
        List<String> $warnings = this.getWarnings();
        result = result * 59 + ($warnings == null ? 43 : ((Object)$warnings).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "AnalyzeTemplateResponse(previewHtml=" + this.getPreviewHtml() + ", fields=" + String.valueOf(this.getFields()) + ", warnings=" + String.valueOf(this.getWarnings()) + ")";
    }

    @Generated
    public AnalyzeTemplateResponse() {
    }

    @Generated
    public AnalyzeTemplateResponse(String previewHtml, List<TemplateFieldDto> fields, List<String> warnings) {
        this.previewHtml = previewHtml;
        this.fields = fields;
        this.warnings = warnings;
    }

    @Generated
    public static class AnalyzeTemplateResponseBuilder {
        @Generated
        private String previewHtml;
        @Generated
        private List<TemplateFieldDto> fields;
        @Generated
        private List<String> warnings;

        @Generated
        AnalyzeTemplateResponseBuilder() {
        }

        @Generated
        public AnalyzeTemplateResponseBuilder previewHtml(String previewHtml) {
            this.previewHtml = previewHtml;
            return this;
        }

        @Generated
        public AnalyzeTemplateResponseBuilder fields(List<TemplateFieldDto> fields) {
            this.fields = fields;
            return this;
        }

        @Generated
        public AnalyzeTemplateResponseBuilder warnings(List<String> warnings) {
            this.warnings = warnings;
            return this;
        }

        @Generated
        public AnalyzeTemplateResponse build() {
            return new AnalyzeTemplateResponse(this.previewHtml, this.fields, this.warnings);
        }

        @Generated
        public String toString() {
            return "AnalyzeTemplateResponse.AnalyzeTemplateResponseBuilder(previewHtml=" + this.previewHtml + ", fields=" + String.valueOf(this.fields) + ", warnings=" + String.valueOf(this.warnings) + ")";
        }
    }
}

