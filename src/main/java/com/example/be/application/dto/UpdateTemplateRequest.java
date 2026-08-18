/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.NotEmpty
 *  lombok.Generated
 */
package com.example.be.application.dto;

import com.example.be.application.dto.TemplateFieldDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.Generated;

public class UpdateTemplateRequest {
    @NotBlank(message="T\u00ean m\u1eabu h\u1ee3p \u0111\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotBlank(message="T\u00ean m\u1eabu h\u1ee3p \u0111\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") String name;
    @NotEmpty(message="Danh s\u00e1ch tr\u01b0\u1eddng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotEmpty(message="Danh s\u00e1ch tr\u01b0\u1eddng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") List<TemplateFieldDto> fields;

    @Generated
    public static UpdateTemplateRequestBuilder builder() {
        return new UpdateTemplateRequestBuilder();
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public List<TemplateFieldDto> getFields() {
        return this.fields;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setFields(List<TemplateFieldDto> fields) {
        this.fields = fields;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UpdateTemplateRequest)) {
            return false;
        }
        UpdateTemplateRequest other = (UpdateTemplateRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        List<TemplateFieldDto> this$fields = this.getFields();
        List<TemplateFieldDto> other$fields = other.getFields();
        return !(this$fields == null ? other$fields != null : !((Object)this$fields).equals(other$fields));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UpdateTemplateRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        List<TemplateFieldDto> $fields = this.getFields();
        result = result * 59 + ($fields == null ? 43 : ((Object)$fields).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UpdateTemplateRequest(name=" + this.getName() + ", fields=" + String.valueOf(this.getFields()) + ")";
    }

    @Generated
    public UpdateTemplateRequest() {
    }

    @Generated
    public UpdateTemplateRequest(String name, List<TemplateFieldDto> fields) {
        this.name = name;
        this.fields = fields;
    }

    @Generated
    public static class UpdateTemplateRequestBuilder {
        @Generated
        private String name;
        @Generated
        private List<TemplateFieldDto> fields;

        @Generated
        UpdateTemplateRequestBuilder() {
        }

        @Generated
        public UpdateTemplateRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public UpdateTemplateRequestBuilder fields(List<TemplateFieldDto> fields) {
            this.fields = fields;
            return this;
        }

        @Generated
        public UpdateTemplateRequest build() {
            return new UpdateTemplateRequest(this.name, this.fields);
        }

        @Generated
        public String toString() {
            return "UpdateTemplateRequest.UpdateTemplateRequestBuilder(name=" + this.name + ", fields=" + String.valueOf(this.fields) + ")";
        }
    }
}

