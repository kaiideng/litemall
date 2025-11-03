package org.linlinjava.litemall.db.domain;

import java.time.LocalDateTime;

public class LitemallStoreStaff {
    public static final Boolean IS_DELETED = Deleted.IS_DELETED.value();
    public static final Boolean NOT_DELETED = Deleted.NOT_DELETED.value();

    private Integer id;
    private Integer storeId;
    private Integer userId;
    private String name;
    private String phone;
    private String position;
    private Boolean status;
    private LocalDateTime addTime;
    private LocalDateTime updateTime;
    private Boolean deleted;

    // getter and setter methods
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getStoreId() {
        return storeId;
    }

    public void setStoreId(Integer storeId) {
        this.storeId = storeId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public LocalDateTime getAddTime() {
        return addTime;
    }

    public void setAddTime(LocalDateTime addTime) {
        this.addTime = addTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    // Column enum for selective queries
    public enum Column {
        id, storeId, userId, name, phone, position, status, addTime, updateTime, deleted
    }

    // Example class for query conditions
    public static class Example {
        private Boolean deleted;
        private Integer id;
        private Integer storeId;
        private Integer userId;
        private String name;
        private String phone;
        private Boolean status;

        public Example() {
            this.deleted = NOT_DELETED;
        }

        public Example or() {
            return this;
        }

        public Example andDeletedEqualTo(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        public Example andIdEqualTo(Integer id) {
            this.id = id;
            return this;
        }

        public Example andStoreIdEqualTo(Integer storeId) {
            this.storeId = storeId;
            return this;
        }

        public Example andUserIdEqualTo(Integer userId) {
            this.userId = userId;
            return this;
        }

        public Example andNameLike(String name) {
            this.name = name;
            return this;
        }

        public Example andPhoneLike(String phone) {
            this.phone = phone;
            return this;
        }

        public Example andStatusEqualTo(Boolean status) {
            this.status = status;
            return this;
        }

        // getter methods for query conditions
        public Boolean getDeleted() {
            return deleted;
        }

        public Integer getId() {
            return id;
        }

        public Integer getStoreId() {
            return storeId;
        }

        public Integer getUserId() {
            return userId;
        }

        public String getName() {
            return name;
        }

        public String getPhone() {
            return phone;
        }

        public Boolean getStatus() {
            return status;
        }
    }
}