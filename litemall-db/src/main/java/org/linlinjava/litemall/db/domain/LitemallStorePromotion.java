package org.linlinjava.litemall.db.domain;

import java.time.LocalDateTime;

public class LitemallStorePromotion {
    public static final Boolean IS_DELETED = Deleted.IS_DELETED.value();
    public static final Boolean NOT_DELETED = Deleted.NOT_DELETED.value();

    private Integer id;
    private Integer storeId;
    private String name;
    private String type;
    private Double discount;
    private Integer fullMinus;
    private Integer fullMinusThreshold;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String description;
    private String picUrl;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Integer getFullMinus() {
        return fullMinus;
    }

    public void setFullMinus(Integer fullMinus) {
        this.fullMinus = fullMinus;
    }

    public Integer getFullMinusThreshold() {
        return fullMinusThreshold;
    }

    public void setFullMinusThreshold(Integer fullMinusThreshold) {
        this.fullMinusThreshold = fullMinusThreshold;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPicUrl() {
        return picUrl;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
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
        id, storeId, name, type, discount, fullMinus, fullMinusThreshold, startTime, endTime, description, picUrl, status, addTime, updateTime, deleted
    }

    // Example class for query conditions
    public static class Example {
        private Boolean deleted;
        private Integer id;
        private Integer storeId;
        private String name;
        private String type;
        private Boolean status;
        private LocalDateTime startStartTime;
        private LocalDateTime endStartTime;
        private LocalDateTime startEndTime;
        private LocalDateTime endEndTime;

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

        public Example andNameLike(String name) {
            this.name = name;
            return this;
        }

        public Example andTypeEqualTo(String type) {
            this.type = type;
            return this;
        }

        public Example andStatusEqualTo(Boolean status) {
            this.status = status;
            return this;
        }

        public Example andStartTimeBetween(LocalDateTime start, LocalDateTime end) {
            this.startStartTime = start;
            this.endStartTime = end;
            return this;
        }

        public Example andEndTimeBetween(LocalDateTime start, LocalDateTime end) {
            this.startEndTime = start;
            this.endEndTime = end;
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

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public Boolean getStatus() {
            return status;
        }

        public LocalDateTime getStartStartTime() {
            return startStartTime;
        }

        public LocalDateTime getEndStartTime() {
            return endStartTime;
        }

        public LocalDateTime getStartEndTime() {
            return startEndTime;
        }

        public LocalDateTime getEndEndTime() {
            return endEndTime;
        }
    }
}