/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import lombok.Generated;

public class RoleResponse {
    private String code;
    private String name;
    private String description;

    @Generated
    public static RoleResponseBuilder builder() {
        return new RoleResponseBuilder();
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
    public String getDescription() {
        return this.description;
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
    public void setDescription(String description) {
        this.description = description;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RoleResponse)) {
            return false;
        }
        RoleResponse other = (RoleResponse)o;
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
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        return !(this$description == null ? other$description != null : !this$description.equals(other$description));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof RoleResponse;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "RoleResponse(code=" + this.getCode() + ", name=" + this.getName() + ", description=" + this.getDescription() + ")";
    }

    @Generated
    public RoleResponse() {
    }

    @Generated
    public RoleResponse(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

    @Generated
    public static class RoleResponseBuilder {
        @Generated
        private String code;
        @Generated
        private String name;
        @Generated
        private String description;

        @Generated
        RoleResponseBuilder() {
        }

        @Generated
        public RoleResponseBuilder code(String code) {
            this.code = code;
            return this;
        }

        @Generated
        public RoleResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public RoleResponseBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public RoleResponse build() {
            return new RoleResponse(this.code, this.name, this.description);
        }

        @Generated
        public String toString() {
            return "RoleResponse.RoleResponseBuilder(code=" + this.code + ", name=" + this.name + ", description=" + this.description + ")";
        }
    }
}

