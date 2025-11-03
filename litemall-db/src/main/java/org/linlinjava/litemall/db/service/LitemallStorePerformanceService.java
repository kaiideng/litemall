package org.linlinjava.litemall.db.service;

import org.linlinjava.litemall.db.dao.LitemallStorePerformanceMapper;
import org.linlinjava.litemall.db.domain.LitemallStorePerformance;
import org.linlinjava.litemall.db.domain.LitemallStorePerformance.Column;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallStorePerformanceService {
    Column[] columns = new Column[]{Column.id, Column.storeId, Column.date, Column.salesAmount, Column.orderCount, Column.customerCount, Column.goodsCount};
    @Resource
    private LitemallStorePerformanceMapper storePerformanceMapper;

    /**
     * 获取门店某天的绩效
     *
     * @param storeId
     * @param date
     * @return
     */
    public LitemallStorePerformance getStorePerformanceByDate(Integer storeId, LocalDate date) {
        LitemallStorePerformance.Example example = new LitemallStorePerformance.Example();
        example.or().andStoreIdEqualTo(storeId).andDateEqualTo(date).andDeletedEqualTo(false);
        return storePerformanceMapper.selectOneByExampleSelective(example, columns);
    }

    /**
     * 获取门店某段时间的绩效
     *
     * @param storeId
     * @param startDate
     * @param endDate
     * @return
     */
    public List<LitemallStorePerformance> getStorePerformanceByDateRange(Integer storeId, LocalDate startDate, LocalDate endDate) {
        return storePerformanceMapper.selectByStoreIdAndDateRange(storeId, startDate, endDate);
    }

    /**
     * 更新门店绩效
     *
     * @param performance
     * @return
     */
    @Transactional
    public int updateStorePerformance(LitemallStorePerformance performance) {
        performance.setUpdateTime(LocalDateTime.now());
        return storePerformanceMapper.updateByPrimaryKeySelective(performance);
    }

    /**
     * 增加门店绩效
     *
     * @param performance
     * @return
     */
    @Transactional
    public int addStorePerformance(LitemallStorePerformance performance) {
        performance.setAddTime(LocalDateTime.now());
        performance.setUpdateTime(LocalDateTime.now());
        performance.setDeleted(false);
        return storePerformanceMapper.insertSelective(performance);
    }

    /**
     * 统计门店绩效
     *
     * @param storeId
     * @param date
     * @param salesAmount
     * @param orderCount
     * @param customerCount
     * @param goodsCount
     * @return
     */
    @Transactional
    public int statisticsStorePerformance(Integer storeId, LocalDate date, Double salesAmount, Integer orderCount, Integer customerCount, Integer goodsCount) {
        LitemallStorePerformance performance = getStorePerformanceByDate(storeId, date);
        if (performance == null) {
            performance = new LitemallStorePerformance();
            performance.setStoreId(storeId);
            performance.setDate(date);
            performance.setSalesAmount(salesAmount);
            performance.setOrderCount(orderCount);
            performance.setCustomerCount(customerCount);
            performance.setGoodsCount(goodsCount);
            return addStorePerformance(performance);
        } else {
            performance.setSalesAmount(performance.getSalesAmount() + salesAmount);
            performance.setOrderCount(performance.getOrderCount() + orderCount);
            performance.setCustomerCount(performance.getCustomerCount() + customerCount);
            performance.setGoodsCount(performance.getGoodsCount() + goodsCount);
            return updateStorePerformance(performance);
        }
    }

    /**
     * 计算门店绩效指标
     *
     * @param storeId
     * @param startDate
     * @param endDate
     * @return
     */
    public StorePerformanceMetrics calculateStorePerformanceMetrics(Integer storeId, LocalDate startDate, LocalDate endDate) {
        List<LitemallStorePerformance> performanceList = getStorePerformanceByDateRange(storeId, startDate, endDate);
        if (performanceList.isEmpty()) {
            return new StorePerformanceMetrics();
        }

        StorePerformanceMetrics metrics = new StorePerformanceMetrics();
        metrics.setStoreId(storeId);
        metrics.setStartDate(startDate);
        metrics.setEndDate(endDate);

        for (LitemallStorePerformance performance : performanceList) {
            metrics.setTotalSalesAmount(metrics.getTotalSalesAmount() + performance.getSalesAmount());
            metrics.setTotalOrderCount(metrics.getTotalOrderCount() + performance.getOrderCount());
            metrics.setTotalCustomerCount(metrics.getTotalCustomerCount() + performance.getCustomerCount());
            metrics.setTotalGoodsCount(metrics.getTotalGoodsCount() + performance.getGoodsCount());
        }

        // 计算平均客单价
        if (metrics.getTotalCustomerCount() > 0) {
            metrics.setAverageOrderAmount(metrics.getTotalSalesAmount() / metrics.getTotalCustomerCount());
        }

        // 计算平均订单商品数量
        if (metrics.getTotalOrderCount() > 0) {
            metrics.setAverageGoodsPerOrder(metrics.getTotalGoodsCount() / metrics.getTotalOrderCount());
        }

        return metrics;
    }

    /**
     * 门店绩效指标类
     */
    public static class StorePerformanceMetrics {
        private Integer storeId;
        private LocalDate startDate;
        private LocalDate endDate;
        private Double totalSalesAmount = 0.0;
        private Integer totalOrderCount = 0;
        private Integer totalCustomerCount = 0;
        private Integer totalGoodsCount = 0;
        private Double averageOrderAmount = 0.0;
        private Double averageGoodsPerOrder = 0.0;

        // getter and setter methods
        public Integer getStoreId() {
            return storeId;
        }

        public void setStoreId(Integer storeId) {
            this.storeId = storeId;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDate startDate) {
            this.startDate = startDate;
        }

        public LocalDate getEndDate() {
            return endDate;
        }

        public void setEndDate(LocalDate endDate) {
            this.endDate = endDate;
        }

        public Double getTotalSalesAmount() {
            return totalSalesAmount;
        }

        public void setTotalSalesAmount(Double totalSalesAmount) {
            this.totalSalesAmount = totalSalesAmount;
        }

        public Integer getTotalOrderCount() {
            return totalOrderCount;
        }

        public void setTotalOrderCount(Integer totalOrderCount) {
            this.totalOrderCount = totalOrderCount;
        }

        public Integer getTotalCustomerCount() {
            return totalCustomerCount;
        }

        public void setTotalCustomerCount(Integer totalCustomerCount) {
            this.totalCustomerCount = totalCustomerCount;
        }

        public Integer getTotalGoodsCount() {
            return totalGoodsCount;
        }

        public void setTotalGoodsCount(Integer totalGoodsCount) {
            this.totalGoodsCount = totalGoodsCount;
        }

        public Double getAverageOrderAmount() {
            return averageOrderAmount;
        }

        public void setAverageOrderAmount(Double averageOrderAmount) {
            this.averageOrderAmount = averageOrderAmount;
        }

        public Double getAverageGoodsPerOrder() {
            return averageGoodsPerOrder;
        }

        public void setAverageGoodsPerOrder(Double averageGoodsPerOrder) {
            this.averageGoodsPerOrder = averageGoodsPerOrder;
        }
    }
}