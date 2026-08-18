/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.boot.CommandLineRunner
 *  org.springframework.stereotype.Component
 */
package com.example.be.infrastructure.config;

import com.example.be.infrastructure.persistence.entity.PermissionJpaEntity;
import com.example.be.infrastructure.persistence.entity.RoleJpaEntity;
import com.example.be.infrastructure.persistence.repository.SpringDataPermissionRepository;
import com.example.be.infrastructure.persistence.repository.SpringDataRoleRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer
implements CommandLineRunner {
    private final SpringDataRoleRepository roleRepository;
    private final SpringDataPermissionRepository permissionRepository;

    public DataInitializer(SpringDataRoleRepository roleRepository, SpringDataPermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    public void run(String ... args) {
        this.initRoles();
        this.seedPermissions();
    }

    private void initRoles() {
        List<RoleData> roles = List.of(new RoleData("SUPER_ADMIN", "Super Admin", "Qu\u1ea3n tr\u1ecb vi\u00ean c\u1ea5p cao nh\u1ea5t h\u1ec7 th\u1ed1ng"), new RoleData("ADMIN", "Admin", "Qu\u1ea3n tr\u1ecb vi\u00ean h\u1ec7 th\u1ed1ng"), new RoleData("PARTNER", "Partner", "Lu\u1eadt s\u01b0 th\u00e0nh vi\u00ean (Partner)"), new RoleData("LAWYER", "Lawyer", "Lu\u1eadt s\u01b0"), new RoleData("INTERN_LAWYER", "Intern Lawyer", "Lu\u1eadt s\u01b0 th\u1ef1c t\u1eadp"), new RoleData("TRAINEE", "Trainee", "Th\u1ef1c t\u1eadp sinh"), new RoleData("EMPLOYEE", "K\u00fd nh\u1eadn", "Tr\u00ecnh k\u00fd: k\u00fd nh\u1eadn v\u00e0 tr\u00ecnh h\u1ed3 s\u01a1"), new RoleData("CEO", "T\u1ed5ng Gi\u00e1m \u0110\u1ed1c", "Tr\u00ecnh k\u00fd: duy\u1ec7t ho\u1eb7c t\u1eeb ch\u1ed1i h\u1ed3 s\u01a1"), new RoleData("TREASURY", "Th\u1ee7 qu\u1ef9", "Tr\u00ecnh k\u00fd: k\u00fd vai tr\u00f2 th\u1ee7 qu\u1ef9"), new RoleData("ACCOUNTING", "K\u1ebf to\u00e1n", "Tr\u00ecnh k\u00fd: k\u00fd vai tr\u00f2 k\u1ebf to\u00e1n"), new RoleData("SUB_TREASURY", "Th\u1ee7 qu\u1ef9 ph\u1ee5", "Tr\u00ecnh k\u00fd: k\u00fd vai tr\u00f2 th\u1ee7 qu\u1ef9 ph\u1ee5"));
        for (RoleData role : roles) {
            if (!this.roleRepository.findByCode(role.code()).isEmpty()) continue;
            this.roleRepository.save(RoleJpaEntity.builder().code(role.code()).name(role.name()).description(role.description()).status("ACTIVE").build());
        }
    }

    private void seedPermissions() {
        List<PermissionData> permissions = List.of(new PermissionData("contract_template.create", "Upload file Word v\u00e0 l\u01b0u m\u1eabu h\u1ee3p \u0111\u1ed3ng"), new PermissionData("contract_template.view", "Xem chi ti\u1ebft m\u1eabu v\u00e0 field schema"), new PermissionData("contract_template.list", "Xem danh s\u00e1ch m\u1eabu"), new PermissionData("contract_template.update", "S\u1eeda m\u1eabu v\u00e0 t\u1ea1o phi\u00ean b\u1ea3n m\u1edbi"), new PermissionData("contract_template.archive", "Chuy\u1ec3n m\u1eabu sang ARCHIVED"), new PermissionData("contract.create", "T\u1ea1o h\u1ee3p \u0111\u1ed3ng t\u1eeb m\u1eabu"), new PermissionData("contract.view", "Xem chi ti\u1ebft h\u1ee3p \u0111\u1ed3ng"), new PermissionData("contract.list", "Xem danh s\u00e1ch h\u1ee3p \u0111\u1ed3ng"), new PermissionData("contract.list.all", "Xem to\u00e0n b\u1ed9 h\u1ee3p \u0111\u1ed3ng h\u1ec7 th\u1ed1ng"), new PermissionData("contract.update", "C\u1eadp nh\u1eadt h\u1ee3p \u0111\u1ed3ng"), new PermissionData("contract.delete", "X\u00f3a h\u1ee3p \u0111\u1ed3ng"), new PermissionData("user.create", "T\u1ea1o t\u00e0i kho\u1ea3n m\u1edbi"), new PermissionData("user.update", "C\u1eadp nh\u1eadt t\u00e0i kho\u1ea3n"), new PermissionData("user.view", "Xem chi ti\u1ebft t\u00e0i kho\u1ea3n"), new PermissionData("user.list", "Xem danh s\u00e1ch t\u00e0i kho\u1ea3n"), new PermissionData("user.update_status", "Kh\u00f3a ho\u1eb7c m\u1edf kh\u00f3a t\u00e0i kho\u1ea3n"), new PermissionData("user.delete", "X\u00f3a t\u00e0i kho\u1ea3n"), new PermissionData("ai.assistant.use", "S\u1eed d\u1ee5ng tr\u1ee3 l\u00fd AI ph\u00e1p l\u00fd"), new PermissionData("ai.analysis.run", "Ch\u1ea1y ph\u00e2n t\u00edch AI cho t\u00e0i li\u1ec7u ho\u1eb7c v\u1ee5 vi\u1ec7c"), new PermissionData("ai.config.view", "Xem c\u1ea5u h\u00ecnh AI"), new PermissionData("ai.config.update", "S\u1eeda c\u1ea5u h\u00ecnh AI"), new PermissionData("sign.scan.view", "Tr\u00ecnh k\u00fd: xem h\u1ed3 s\u01a1"), new PermissionData("sign.scan.upload", "Tr\u00ecnh k\u00fd: t\u1ea3i t\u00e0i li\u1ec7u"), new PermissionData("sign.scan.update", "Tr\u00ecnh k\u00fd: s\u1eeda OCR/HTML/JSON"), new PermissionData("sign.scan.approve", "Tr\u00ecnh k\u00fd: duy\u1ec7t v\u00e0 k\u00fd"), new PermissionData("sign.scan.reject", "Tr\u00ecnh k\u00fd: t\u1eeb ch\u1ed1i"), new PermissionData("sign.signature.manage", "Tr\u00ecnh k\u00fd: qu\u1ea3n l\u00fd ch\u1eef k\u00fd c\u00e1 nh\u00e2n"), new PermissionData("sign.pdf.export", "Tr\u00ecnh k\u00fd: xu\u1ea5t PDF \u0111\u00e3 k\u00fd"), new PermissionData("sign.workflow.employee", "Tr\u00ecnh k\u00fd: k\u00fd nh\u1eadn v\u00e0 tr\u00ecnh h\u1ed3 s\u01a1"), new PermissionData("sign.workflow.ceo", "Tr\u00ecnh k\u00fd: k\u00fd duy\u1ec7t vai tr\u00f2 T\u1ed5ng Gi\u00e1m \u0110\u1ed1c"), new PermissionData("sign.workflow.treasury", "Tr\u00ecnh k\u00fd: k\u00fd duy\u1ec7t vai tr\u00f2 Th\u1ee7 qu\u1ef9"), new PermissionData("sign.workflow.accounting", "Tr\u00ecnh k\u00fd: k\u00fd duy\u1ec7t vai tr\u00f2 K\u1ebf to\u00e1n"), new PermissionData("sign.workflow.sub_treasury", "Tr\u00ecnh k\u00fd: k\u00fd duy\u1ec7t vai tr\u00f2 Th\u1ee7 qu\u1ef9 ph\u1ee5"), new PermissionData("sign.admin.manage", "Tr\u00ecnh k\u00fd: qu\u1ea3n tr\u1ecb to\u00e0n b\u1ed9"));
        for (PermissionData permission : permissions) {
            if (!this.permissionRepository.findByCode(permission.code()).isEmpty()) continue;
            this.permissionRepository.save(PermissionJpaEntity.builder().code(permission.code()).description(permission.description()).build());
        }
    }

    private record RoleData(String code, String name, String description) {
    }

    private record PermissionData(String code, String description) {
    }
}

