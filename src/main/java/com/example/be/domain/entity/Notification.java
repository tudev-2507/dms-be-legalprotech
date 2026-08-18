/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.example.be.domain.entity;

import java.time.OffsetDateTime;
import lombok.Generated;

public class Notification {
    private Long id;
    private Long userId;
    private String type;
    private String title;
    private String message;
    private String link;
    private boolean read;
    private OffsetDateTime createdAt;

    @Generated
    public static NotificationBuilder builder() {
        return new NotificationBuilder();
    }

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public Long getUserId() {
        return this.userId;
    }

    @Generated
    public String getType() {
        return this.type;
    }

    @Generated
    public String getTitle() {
        return this.title;
    }

    @Generated
    public String getMessage() {
        return this.message;
    }

    @Generated
    public String getLink() {
        return this.link;
    }

    @Generated
    public boolean isRead() {
        return this.read;
    }

    @Generated
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Generated
    public void setId(Long id) {
        this.id = id;
    }

    @Generated
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Generated
    public void setType(String type) {
        this.type = type;
    }

    @Generated
    public void setTitle(String title) {
        this.title = title;
    }

    @Generated
    public void setMessage(String message) {
        this.message = message;
    }

    @Generated
    public void setLink(String link) {
        this.link = link;
    }

    @Generated
    public void setRead(boolean read) {
        this.read = read;
    }

    @Generated
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Notification)) {
            return false;
        }
        Notification other = (Notification)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isRead() != other.isRead()) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$userId = this.getUserId();
        Long other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !((Object)this$userId).equals(other$userId)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
            return false;
        }
        String this$link = this.getLink();
        String other$link = other.getLink();
        if (this$link == null ? other$link != null : !this$link.equals(other$link)) {
            return false;
        }
        OffsetDateTime this$createdAt = this.getCreatedAt();
        OffsetDateTime other$createdAt = other.getCreatedAt();
        return !(this$createdAt == null ? other$createdAt != null : !((Object)this$createdAt).equals(other$createdAt));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof Notification;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isRead() ? 79 : 97);
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : ((Object)$userId).hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        String $link = this.getLink();
        result = result * 59 + ($link == null ? 43 : $link.hashCode());
        OffsetDateTime $createdAt = this.getCreatedAt();
        result = result * 59 + ($createdAt == null ? 43 : ((Object)$createdAt).hashCode());
        return result;
    }

    @Generated
    public String toString() {
        return "Notification(id=" + this.getId() + ", userId=" + this.getUserId() + ", type=" + this.getType() + ", title=" + this.getTitle() + ", message=" + this.getMessage() + ", link=" + this.getLink() + ", read=" + this.isRead() + ", createdAt=" + String.valueOf(this.getCreatedAt()) + ")";
    }

    @Generated
    public Notification() {
    }

    @Generated
    public Notification(Long id, Long userId, String type, String title, String message, String link, boolean read, OffsetDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.message = message;
        this.link = link;
        this.read = read;
        this.createdAt = createdAt;
    }

    @Generated
    public static class NotificationBuilder {
        @Generated
        private Long id;
        @Generated
        private Long userId;
        @Generated
        private String type;
        @Generated
        private String title;
        @Generated
        private String message;
        @Generated
        private String link;
        @Generated
        private boolean read;
        @Generated
        private OffsetDateTime createdAt;

        @Generated
        NotificationBuilder() {
        }

        @Generated
        public NotificationBuilder id(Long id) {
            this.id = id;
            return this;
        }

        @Generated
        public NotificationBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        @Generated
        public NotificationBuilder type(String type) {
            this.type = type;
            return this;
        }

        @Generated
        public NotificationBuilder title(String title) {
            this.title = title;
            return this;
        }

        @Generated
        public NotificationBuilder message(String message) {
            this.message = message;
            return this;
        }

        @Generated
        public NotificationBuilder link(String link) {
            this.link = link;
            return this;
        }

        @Generated
        public NotificationBuilder read(boolean read) {
            this.read = read;
            return this;
        }

        @Generated
        public NotificationBuilder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        @Generated
        public Notification build() {
            return new Notification(this.id, this.userId, this.type, this.title, this.message, this.link, this.read, this.createdAt);
        }

        @Generated
        public String toString() {
            return "Notification.NotificationBuilder(id=" + this.id + ", userId=" + this.userId + ", type=" + this.type + ", title=" + this.title + ", message=" + this.message + ", link=" + this.link + ", read=" + this.read + ", createdAt=" + String.valueOf(this.createdAt) + ")";
        }
    }
}

