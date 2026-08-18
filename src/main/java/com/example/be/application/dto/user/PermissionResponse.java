/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import lombok.Generated;

public class PermissionResponse {
    private String code;
    private String description;
    private boolean isGranted;

    @Generated
    public static PermissionResponseBuilder builder() {
        return new PermissionResponseBuilder();
    }

    @Generated
    public String getCode() {
        return this.code;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public boolean isGranted() {
        return this.isGranted;
    }

    @Generated
    public void setCode(String code) {
        this.code = code;
    }

    @Generated
    public void setDescription(String description) {
        this.description = description;
    }

    @Generated
    public void setGranted(boolean isGranted) {
        this.isGranted = isGranted;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PermissionResponse)) {
            return false;
        }
        PermissionResponse other = (PermissionResponse)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isGranted() != other.isGranted()) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        return !(this$description == null ? other$description != null : !this$description.equals(other$description));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof PermissionResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isGranted() ? 79 : 97);
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "PermissionResponse(code=" + this.getCode() + ", description=" + this.getDescription() + ", isGranted=" + this.isGranted() + ")";
    }

    @Generated
    public PermissionResponse() {
    }

    @Generated
    public PermissionResponse(String code, String description, boolean isGranted) {
        this.code = code;
        this.description = description;
        this.isGranted = isGranted;
    }

    @Generated
    public static class PermissionResponseBuilder {
        @Generated
        private String code;
        @Generated
        private String description;
        @Generated
        private boolean isGranted;

        @Generated
        PermissionResponseBuilder() {
        }

        @Generated
        public PermissionResponseBuilder code(String code) {
            this.code = code;
            return this;
        }

        @Generated
        public PermissionResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public PermissionResponseBuilder isGranted(boolean isGranted) {
            this.isGranted = isGranted;
            return this;
        }

        @Generated
        public PermissionResponse build() {
            return new PermissionResponse(this.code, this.description, this.isGranted);
        }

        @Generated
        public String toString() {
            return "PermissionResponse.PermissionResponseBuilder(code=" + this.code + ", description=" + this.description + ", isGranted=" + this.isGranted + ")";
        }
    }
}

