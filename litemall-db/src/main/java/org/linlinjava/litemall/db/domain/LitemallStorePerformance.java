package org.linlinjava.litemall.db.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class LitemallStorePerformance {
    public static final Boolean IS_DELETED = Deleted.IS_DELETED.value();
    public static final Boolean NOT_DELETED = Deleted.NOT_DELETED.value();

    private Integer id;
    private Integer storeId;
    private LocalDate date;
    private Double salesAmount;
    private Integer orderCount;
    private Integer customerCount;
    private Integer goodsCount;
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getSalesAmount() {
        return salesAmount;
    }

    public void setSalesAmount(Double salesAmount) {
        this.salesAmount = salesAmount;
    }

    public Integer getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(Integer orderCount) {
        this.orderCount = orderCount;
    }

    public Integer getCustomerCount() {
        return customerCount;
    }

    public void setCustomerCount(Integer customerCount) {
        this.customerCount = customerCount;
    }

    public Integer getGoodsCount() {
        return goodsCount;
    }

    public void setGoodsCount(Integer goodsCount) {
        this.goodsCount = goodsCount;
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
        id, storeId, date, salesAmount, orderCount, customerCount, goodsCount, addTime, updateTime, deleted
    }

    // Example class for query conditions
    public static class Example {
        private Boolean deleted;
        private Integer id;
        private Integer storeId;
        private LocalDate date;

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

        public Example andDateEqualTo(LocalDate date) {
            this.date = date;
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

        public LocalDate getDate() {
            return date;
        }
    }
}