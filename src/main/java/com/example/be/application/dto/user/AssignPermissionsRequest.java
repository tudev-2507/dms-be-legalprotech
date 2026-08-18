/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.NotNull
 *  lombok.Generated
 */
package com.example.be.application.dto.user;

import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Generated;

public class AssignPermissionsRequest {
    @NotNull(message="Danh s\u00e1ch quy\u1ec1n kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 null")
    private @NotNull(message="Danh s\u00e1ch quy\u1ec1n kh\u00f4ng \u0111\u01b0\u1ee3c \u0111\u1ec3 null") List<String> permissionCodes;

    @Generated
    public AssignPermissionsRequest() {
    }

    @Generated
    public List<String> getPermissionCodes() {
        return this.permissionCodes;
    }

    @Generated
    public void setPermissionCodes(List<String> permissionCodes) {
        this.permissionCodes = permissionCodes;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AssignPermissionsRequest)) {
            return false;
        }
        AssignPermissionsRequest other = (AssignPermissionsRequest)o;
        if (!other.canEqual(this)) {
            return false;
        }
        List<String> this$permissionCodes = this.getPermissionCodes();
        List<String> other$permissionCodes = other.getPermissionCodes();
        return !(this$permissionCodes == null ? other$permissionCodes != null : !((Object)this$permissionCodes).equals(other$permissionCodes));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AssignPermissionsRequest;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        List<String> $permissionCodes = this.getPermissionCodes();
        result = result * 59 + ($permissionCodes == null ? 43 : ((Object)$permissionCodes).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "AssignPermissionsRequest(permissionCodes=" + String.valueOf(this.getPermissionCodes()) + ")";
    }
}

