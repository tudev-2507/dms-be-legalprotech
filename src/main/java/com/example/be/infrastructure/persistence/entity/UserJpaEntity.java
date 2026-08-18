/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.persistence.Column
 *  jakarta.persistence.Entity
 *  jakarta.persistence.FetchType
 *  jakarta.persistence.GeneratedValue
 *  jakarta.persistence.GenerationType
 *  jakarta.persistence.Id
 *  jakarta.persistence.JoinColumn
 *  jakarta.persistence.ManyToOne
 *  jakarta.persistence.Table
 *  lombok.Generated
 *  org.hibernate.annotations.CreationTimestamp
 *  org.hibernate.annotations.UpdateTimestamp
 */
package com.example.be.infrastructure.persistence.entity;

import com.example.be.infrastructure.persistence.entity.RoleJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Generated;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="users")
public class UserJpaEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String fullName;
    @Column(unique=true, nullable=false)
    private String workEmail;
    private String position;
    @Column(unique=true, nullable=false, length=15)
    private String phoneNumber;
    @Column(nullable=false)
    private String password;
    private String invitedByCode;
    @Column(unique=true)
    private String personalReferralCode;
    @ManyToOne(fetch=FetchType.EAGER)
    @JoinColumn(name="role_id", nullable=false)
    private RoleJpaEntity role;
    private String rankLevel;
    private String specialty;
    private Integer yearsOfExperience;
    @Column(nullable=false)
    private String status;
    @CreationTimestamp
    @Column(nullable=false, updatable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    @Column(nullable=false, columnDefinition="TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private OffsetDateTime updatedAt;

    @Generated
    private static String $default$status() {
        return "ACTIVE";
    }

    @Generated
    public static UserJpaEntityBuilder builder() {
        return new UserJpaEntityBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getFullName() {
        return this.fullName;
    }

    @Generated
    public String getWorkEmail() {
        return this.workEmail;
    }

    @Generated
    public String getPosition() {
        return this.position;
    }

    @Generated
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Generated
    public String getPassword() {
        return this.password;
    }

    @Generated
    public String getInvitedByCode() {
        return this.invitedByCode;
    }

    @Generated
    public String getPersonalReferralCode() {
        return this.personalReferralCode;
    }

    @Generated
    public RoleJpaEntity getRole() {
        return this.role;
    }

    @Generated
    public String getRankLevel() {
        return this.rankLevel;
    }

    @Generated
    public String getSpecialty() {
        return this.specialty;
    }

    @Generated
    public Integer getYearsOfExperience() {
        return this.yearsOfExperience;
    }

    @Generated
    public String getStatus() {
        return this.status;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Generated
    public void setWorkEmail(String workEmail) {
        this.workEmail = workEmail;
    }

    @Generated
    public void setPosition(String position) {
        this.position = position;
    }

    @Generated
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Generated
    public void setPassword(String password) {
        this.password = password;
    }

    @Generated
    public void setInvitedByCode(String invitedByCode) {
        this.invitedByCode = invitedByCode;
    }

    @Generated
    public void setPersonalReferralCode(String personalReferralCode) {
        this.personalReferralCode = personalReferralCode;
    }

    @Generated
    public void setRole(RoleJpaEntity role) {
        this.role = role;
    }

    @Generated
    public void setRankLevel(String rankLevel) {
        this.rankLevel = rankLevel;
    }

    @Generated
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @Generated
    public void setYearsOfExperience(Integer yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    @Generated
    public void setStatus(String status) {
        this.status = status;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UserJpaEntity)) {
            return false;
        }
        UserJpaEntity other = (UserJpaEntity)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$yearsOfExperience = this.getYearsOfExperience();
        Integer other$yearsOfExperience = other.getYearsOfExperience();
        if (this$yearsOfExperience == null ? other$yearsOfExperience != null : !((Object)this$yearsOfExperience).equals(other$yearsOfExperience)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$workEmail = this.getWorkEmail();
        String other$workEmail = other.getWorkEmail();
        if (this$workEmail == null ? other$workEmail != null : !this$workEmail.equals(other$workEmail)) {
            return false;
        }
        String this$position = this.getPosition();
        String other$position = other.getPosition();
        if (this$position == null ? other$position != null : !this$position.equals(other$position)) {
            return false;
        }
        String this$phoneNumber = this.getPhoneNumber();
        String other$phoneNumber = other.getPhoneNumber();
        if (this$phoneNumber == null ? other$phoneNumber != null : !this$phoneNumber.equals(other$phoneNumber)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$invitedByCode = this.getInvitedByCode();
        String other$invitedByCode = other.getInvitedByCode();
        if (this$invitedByCode == null ? other$invitedByCode != null : !this$invitedByCode.equals(other$invitedByCode)) {
            return false;
        }
        String this$personalReferralCode = this.getPersonalReferralCode();
        String other$personalReferralCode = other.getPersonalReferralCode();
        if (this$personalReferralCode == null ? other$personalReferralCode != null : !this$personalReferralCode.equals(other$personalReferralCode)) {
            return false;
        }
        RoleJpaEntity this$role = this.getRole();
        RoleJpaEntity other$role = other.getRole();
        if (this$role == null ? other$role != null : !((Object)this$role).equals(other$role)) {
            return false;
        }
        String this$rankLevel = this.getRankLevel();
        String other$rankLevel = other.getRankLevel();
        if (this$rankLevel == null ? other$rankLevel != null : !this$rankLevel.equals(other$rankLevel)) {
            return false;
        }
        String this$specialty = this.getSpecialty();
        String other$specialty = other.getSpecialty();
        if (this$specialty == null ? other$specialty != null : !this$specialty.equals(other$specialty)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt)) {
            return false;
        }
        OffsetDateTime this$updatedAt = this.getUpdatedAt();
        OffsetDateTime other$updatedAt = other.getUpdatedAt();
        return !(this$updatedAt == null ? other$updatedAt != null : !((Object)this$updatedAt).equals(other$updatedAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UserJpaEntity;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $yearsOfExperience = this.getYearsOfExperience();
        result = result * 59 + ($yearsOfExperience == null ? 43 : ((Object)$yearsOfExperience).hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $workEmail = this.getWorkEmail();
        result = result * 59 + ($workEmail == null ? 43 : $workEmail.hashCode());
        String $position = this.getPosition();
        result = result * 59 + ($position == null ? 43 : $position.hashCode());
        String $phoneNumber = this.getPhoneNumber();
        result = result * 59 + ($phoneNumber == null ? 43 : $phoneNumber.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $invitedByCode = this.getInvitedByCode();
        result = result * 59 + ($invitedByCode == null ? 43 : $invitedByCode.hashCode());
        String $personalReferralCode = this.getPersonalReferralCode();
        result = result * 59 + ($personalReferralCode == null ? 43 : $personalReferralCode.hashCode());
        RoleJpaEntity $role = this.getRole();
        result = result * 59 + ($role == null ? 43 : ((Object)$role).hashCode());
        String $rankLevel = this.getRankLevel();
        result = result * 59 + ($rankLevel == null ? 43 : $rankLevel.hashCode());
        String $specialty = this.getSpecialty();
        result = result * 59 + ($specialty == null ? 43 : $specialty.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        OffsetDateTime $updatedAt = this.getUpdatedAt();
        result = result * 59 + ($updatedAt == null ? 43 : ((Object)$updatedAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "UserJpaEntity(id=" + this.getId() + ", fullName=" + this.getFullName() + ", workEmail=" + this.getWorkEmail() + ", position=" + this.getPosition() + ", phoneNumber=" + this.getPhoneNumber() + ", password=" + this.getPassword() + ", invitedByCode=" + this.getInvitedByCode() + ", personalReferralCode=" + this.getPersonalReferralCode() + ", role=" + String.valueOf(this.getRole()) + ", rankLevel=" + this.getRankLevel() + ", specialty=" + this.getSpecialty() + ", yearsOfExperience=" + this.getYearsOfExperience() + ", status=" + this.getStatus() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ", updatedAt=" + String.valueOf(this.getUpdatedAt()) + ")";
    }

    @Generated
    public UserJpaEntity() {
        this.status = UserJpaEntity.$default$status();
    }

    @Generated
    public UserJpaEntity(Long id, String fullName, String workEmail, String position, String phoneNumber, String password, String invitedByCode, String personalReferralCode, RoleJpaEntity role, String rankLevel, String specialty, Integer yearsOfExperience, String status, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.fullName = fullName;
        this.workEmail = workEmail;
        this.position = position;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.invitedByCode = invitedByCode;
        this.personalReferralCode = personalReferralCode;
        this.role = role;
        this.rankLevel = rankLevel;
        this.specialty = specialty;
        this.yearsOfExperience = yearsOfExperience;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Generated
    public static class UserJpaEntityBuilder {
        @Generated
        private Long id;
        @Generated
        private String fullName;
        @Generated
        private String workEmail;
        @Generated
        private String position;
        @Generated
        private String phoneNumber;
        @Generated
        private String password;
        @Generated
        private String invitedByCode;
        @Generated
        private String personalReferralCode;
        @Generated
        private RoleJpaEntity role;
        @Generated
        private String rankLevel;
        @Generated
        private String specialty;
        @Generated
        private Integer yearsOfExperience;
        @Generated
        private boolean status$set;
        @Generated
        private String status$value;
        @Generated
        private OffsetDateTime createdAt;
        @Generated
        private OffsetDateTime updatedAt;

        @Generated
        UserJpaEntityBuilder() {
        }

        @Generated
        public UserJpaEntityBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder workEmail(String workEmail) {
            this.workEmail = workEmail;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder position(String position) {
            this.position = position;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder password(String password) {
            this.password = password;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder invitedByCode(String invitedByCode) {
            this.invitedByCode = invitedByCode;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder personalReferralCode(String personalReferralCode) {
            this.personalReferralCode = personalReferralCode;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder role(RoleJpaEntity role) {
            this.role = role;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder rankLevel(String rankLevel) {
            this.rankLevel = rankLevel;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder specialty(String specialty) {
            this.specialty = specialty;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder yearsOfExperience(Integer yearsOfExperience) {
            this.yearsOfExperience = yearsOfExperience;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder status(String status) {
            this.status$value = status;
            this.status$set = true;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public UserJpaEntityBuilder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        @Generated
        public UserJpaEntity build() {
            String status$value = this.status$value;
            if (!this.status$set) {
                status$value = UserJpaEntity.$default$status();
            }
            return new UserJpaEntity(this.id, this.fullName, this.workEmail, this.position, this.phoneNumber, this.password, this.invitedByCode, this.personalReferralCode, this.role, this.rankLevel, this.specialty, this.yearsOfExperience, status$value, this.createdAt, this.updatedAt);
        }

        @Generated
        public String toString() {
            return "UserJpaEntity.UserJpaEntityBuilder(id=" + this.id + ", fullName=" + this.fullName + ", workEmail=" + this.workEmail + ", position=" + this.position + ", phoneNumber=" + this.phoneNumber + ", password=" + this.password + ", invitedByCode=" + this.invitedByCode + ", personalReferralCode=" + this.personalReferralCode + ", role=" + String.valueOf(this.role) + ", rankLevel=" + this.rankLevel + ", specialty=" + this.specialty + ", yearsOfExperience=" + this.yearsOfExperience + ", status$value=" + this.status$value + ", createdAt=" + String.valueOf(this.createdAt) + ", updatedAt=" + String.valueOf(this.updatedAt) + ")";
        }
    }
}

