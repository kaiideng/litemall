package org.linlinjava.litemall.db.domain;

import java.time.LocalDateTime;

public class LitemallOrderVerification {
    public static final Boolean IS_DELETED = Deleted.IS_DELETED.value();
    public static final Boolean NOT_DELETED = Deleted.NOT_DELETED.value();

    private Integer id;
    private Integer orderId;
    private Integer storeId;
    private Integer staffId;
    private String verificationCode;
    private LocalDateTime verificationTime;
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

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getStoreId() {
        return storeId;
    }

    public void setStoreId(Integer storeId) {
        this.storeId = storeId;
    }

    public Integer getStaffId() {
        return staffId;
    }

    public void setStaffId(Integer staffId) {
        this.staffId = staffId;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public void setVerificationCode(String verificationCode) {
        this.verificationCode = verificationCode;
    }

    public LocalDateTime getVerificationTime() {
        return verificationTime;
    }

    public void setVerificationTime(LocalDateTime verificationTime) {
        this.verificationTime = verificationTime;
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
        id, orderId, storeId, staffId, verificationCode, verificationTime, addTime, updateTime, deleted
    }

    // Example class for query conditions
    public static class Example {
        private Boolean deleted;
        private Integer id;
        private Integer orderId;
        private Integer storeId;
        private Integer staffId;
        private String verificationCode;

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

        public Example andOrderIdEqualTo(Integer orderId) {
            this.orderId = orderId;
            return this;
        }

        public Example andStoreIdEqualTo(Integer storeId) {
            this.storeId = storeId;
            return this;
        }

        public Example andStaffIdEqualTo(Integer staffId) {
            this.staffId = staffId;
            return this;
        }

        public Example andVerificationCodeEqualTo(String verificationCode) {
            this.verificationCode = verificationCode;
            return this;
        }

        // getter methods for query conditions
        public Boolean getDeleted() {
            return deleted;
        }

        public Integer getId() {
            return id;
        }

        public Integer getOrderId() {
            return orderId;
        }

        public Integer getStoreId() {
            return storeId;
        }

        public Integer getStaffId() {
            return staffId;
        }

        public String getVerificationCode() {
            return verificationCode;
        }
    }
}