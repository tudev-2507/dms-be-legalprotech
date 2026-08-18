/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotNull
 *  lombok.Generated
 */
package com.example.be.application.dto.contract;

import jakarta.validation.constraints.NotNull;
import java.util.Map;
import lombok.Generated;

public class PreviewContractRequest {
    @NotNull(message="templateId kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotNull(message="templateId kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") Long templateId;
    @NotNull(message="data kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng")
    private @NotNull(message="data kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 tr\u1ed1ng") Map<String, String> data;

    @Generated
    public PreviewContractRequest() {
    }

    @Generated
    public Long getTemplateId() {
        return this.templateId;
    }

    @Generated
    public Map<String, String> getData() {
        return this.data;
    }

    @Generated
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    @Generated
    public void setData(Map<String, String> data) {
        this.data = data;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PreviewContractRequest)) {
            return false;
        }
        PreviewContractRequest other = (PreviewContractRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$templateId = this.getTemplateId();
        Long other$templateId = other.getTemplateId();
        if (this$templateId == null ? other$templateId != null : !((Object)this$templateId).equals(other$templateId)) {
            return false;
        }
        Map<String, String> this$data = this.getData();
        Map<String, String> other$data = other.getData();
        return !(this$data == null ? other$data != null : !((Object)this$data).equals(other$data));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof PreviewContractRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $templateId = this.getTemplateId();
        result = result * 59 + ($templateId == null ? 43 : ((Object)$templateId).hashCode());
        Map<String, String> $data = this.getData();
        result = result * 59 + ($data == null ? 43 : ((Object)$data).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "PreviewContractRequest(templateId=" + this.getTemplateId() + ", data=" + String.valueOf(this.getData()) + ")";
    }
}

