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
import com.example.be.application.dto.TemplateMarkerDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.Generated;

public class CreateTemplateRequest {
    @NotBlank(message="M\u00e3 m\u1eabu h\u1ee3p \u0111\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotBlank(message="M\u00e3 m\u1eabu h\u1ee3p \u0111\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") String code;
    @NotBlank(message="T\u00ean m\u1eabu h\u1ee3p \u0111\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotBlank(message="T\u00ean m\u1eabu h\u1ee3p \u0111\u1ed3ng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") String name;
    @NotEmpty(message="Danh s\u00e1ch tr\u01b0\u1eddng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotEmpty(message="Danh s\u00e1ch tr\u01b0\u1eddng kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") List<TemplateFieldDto> fields;
    private List<TemplateMarkerDto> markers;

    @Generated
    public static CreateTemplateRequestBuilder builder() {
        return new CreateTemplateRequestBuilder();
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
    public List<TemplateFieldDto> getFields() {
        return this.fields;
    }

    @Generated
    public List<TemplateMarkerDto> getMarkers() {
        return this.markers;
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
    public void setFields(List<TemplateFieldDto> fields) {
        this.fields = fields;
    }

    @Generated
    public void setMarkers(List<TemplateMarkerDto> markers) {
        this.markers = markers;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CreateTemplateRequest)) {
            return false;
        }
        CreateTemplateRequest other = (CreateTemplateRequest)o;
        if (!other.canEqual(this)) {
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
        List<TemplateFieldDto> this$fields = this.getFields();
        List<TemplateFieldDto> other$fields = other.getFields();
        if (this$fields == null ? other$fields != null : !((Object)this$fields).equals(other$fields)) {
            return false;
        }
        List<TemplateMarkerDto> this$markers = this.getMarkers();
        List<TemplateMarkerDto> other$markers = other.getMarkers();
        return !(this$markers == null ? other$markers != null : !((Object)this$markers).equals(other$markers));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof CreateTemplateRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        List<TemplateFieldDto> $fields = this.getFields();
        result = result * 59 + ($fields == null ? 43 : ((Object)$fields).hashCode());
        List<TemplateMarkerDto> $markers = this.getMarkers();
        result = result * 59 + ($markers == null ? 43 : ((Object)$markers).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "CreateTemplateRequest(code=" + this.getCode() + ", name=" + this.getName() + ", fields=" + String.valueOf(this.getFields()) + ", markers=" + String.valueOf(this.getMarkers()) + ")";
    }

    @Generated
    public CreateTemplateRequest() {
    }

    @Generated
    public CreateTemplateRequest(String code, String name, List<TemplateFieldDto> fields, List<TemplateMarkerDto> markers) {
        this.code = code;
        this.name = name;
        this.fields = fields;
        this.markers = markers;
    }

    @Generated
    public static class CreateTemplateRequestBuilder {
        @Generated
        private String code;
        @Generated
        private String name;
        @Generated
        private List<TemplateFieldDto> fields;
        @Generated
        private List<TemplateMarkerDto> markers;

        @Generated
        CreateTemplateRequestBuilder() {
        }

        @Generated
        public CreateTemplateRequestBuilder code(String code) {
            this.code = code;
            return this;
        }

        @Generated
        public CreateTemplateRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public CreateTemplateRequestBuilder fields(List<TemplateFieldDto> fields) {
            this.fields = fields;
            return this;
        }

        @Generated
        public CreateTemplateRequestBuilder markers(List<TemplateMarkerDto> markers) {
            this.markers = markers;
            return this;
        }

        @Generated
        public CreateTemplateRequest build() {
            return new CreateTemplateRequest(this.code, this.name, this.fields, this.markers);
        }

        @Generated
        public String toString() {
            return "CreateTemplateRequest.CreateTemplateRequestBuilder(code=" + this.code + ", name=" + this.name + ", fields=" + String.valueOf(this.fields) + ", markers=" + String.valueOf(this.markers) + ")";
        }
    }
}

