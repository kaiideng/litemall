package org.linlinjava.litemall.db.domain;

import java.time.LocalDateTime;

public class LitemallCustomerBehavior {
    public static final Boolean IS_DELETED = Deleted.IS_DELETED.value();
    public static final Boolean NOT_DELETED = Deleted.NOT_DELETED.value();

    private Integer id;
    private Integer userId;
    private Integer storeId;
    private String behaviorType;
    private Integer goodsId;
    private Integer orderId;
    private LocalDateTime behaviorTime;
    private String ip;
    private String userAgent;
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

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getStoreId() {
        return storeId;
    }

    public void setStoreId(Integer storeId) {
        this.storeId = storeId;
    }

    public String getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(String behaviorType) {
        this.behaviorType = behaviorType;
    }

    public Integer getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Integer goodsId) {
        this.goodsId = goodsId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getBehaviorTime() {
        return behaviorTime;
    }

    public void setBehaviorTime(LocalDateTime behaviorTime) {
        this.behaviorTime = behaviorTime;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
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
        id, userId, storeId, behaviorType, goodsId, orderId, behaviorTime, ip, userAgent, addTime, updateTime, deleted
    }

    // Example class for query conditions
    public static class Example {
        private Boolean deleted;
        private Integer id;
        private Integer userId;
        private Integer storeId;
        private String behaviorType;
        private Integer goodsId;
        private Integer orderId;
        private LocalDateTime startBehaviorTime;
        private LocalDateTime endBehaviorTime;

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

        public Example andUserIdEqualTo(Integer userId) {
            this.userId = userId;
            return this;
        }

        public Example andStoreIdEqualTo(Integer storeId) {
            this.storeId = storeId;
            return this;
        }

        public Example andBehaviorTypeEqualTo(String behaviorType) {
            this.behaviorType = behaviorType;
            return this;
        }

        public Example andGoodsIdEqualTo(Integer goodsId) {
            this.goodsId = goodsId;
            return this;
        }

        public Example andOrderIdEqualTo(Integer orderId) {
            this.orderId = orderId;
            return this;
        }

        public Example andBehaviorTimeBetween(LocalDateTime start, LocalDateTime end) {
            this.startBehaviorTime = start;
            this.endBehaviorTime = end;
            return this;
        }

        // getter methods for query conditions
        public Boolean getDeleted() {
            return deleted;
        }

        public Integer getId() {
            return id;
        }

        public Integer getUserId() {
            return userId;
        }

        public Integer getStoreId() {
            return storeId;
        }

        public String getBehaviorType() {
            return behaviorType;
        }

        public Integer getGoodsId() {
            return goodsId;
        }

        public Integer getOrderId() {
            return orderId;
        }

        public LocalDateTime getStartBehaviorTime() {
            return startBehaviorTime;
        }

        public LocalDateTime getEndBehaviorTime() {
            return endBehaviorTime;
        }
    }
}