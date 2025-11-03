package org.linlinjava.litemall.db.service;

import org.linlinjava.litemall.db.dao.LitemallCustomerBehaviorMapper;
import org.linlinjava.litemall.db.domain.LitemallCustomerBehavior;
import org.linlinjava.litemall.db.domain.LitemallCustomerBehavior.Column;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallCustomerBehaviorService {
    Column[] columns = new Column[]{Column.id, Column.userId, Column.storeId, Column.behaviorType, Column.goodsId, Column.orderId, Column.behaviorTime};
    @Resource
    private LitemallCustomerBehaviorMapper customerBehaviorMapper;

    /**
     * 记录用户行为
     *
     * @param behavior
     * @return
     */
    @Transactional
    public int recordCustomerBehavior(LitemallCustomerBehavior behavior) {
        behavior.setBehaviorTime(LocalDateTime.now());
        behavior.setAddTime(LocalDateTime.now());
        behavior.setUpdateTime(LocalDateTime.now());
        behavior.setDeleted(false);
        return customerBehaviorMapper.insertSelective(behavior);
    }

    /**
     * 根据用户ID和门店ID查询行为记录
     *
     * @param userId
     * @param storeId
     * @return
     */
    public List<LitemallCustomerBehavior> getCustomerBehaviorByUserIdAndStoreId(Integer userId, Integer storeId) {
        return customerBehaviorMapper.selectByUserIdAndStoreId(userId, storeId);
    }

    /**
     * 根据门店ID和行为类型查询行为记录
     *
     * @param storeId
     * @param behaviorType
     * @return
     */
    public List<LitemallCustomerBehavior> getCustomerBehaviorByStoreIdAndBehaviorType(Integer storeId, String behaviorType) {
        return customerBehaviorMapper.selectByStoreIdAndBehaviorType(storeId, behaviorType);
    }

    /**
     * 根据门店ID和时间范围查询行为记录
     *
     * @param storeId
     * @param startTime
     * @param endTime
     * @return
     */
    public List<LitemallCustomerBehavior> getCustomerBehaviorByStoreIdAndTimeRange(Integer storeId, LocalDateTime startTime, LocalDateTime endTime) {
        return customerBehaviorMapper.selectByStoreIdAndTimeRange(storeId, startTime, endTime);
    }

    /**
     * 分析门店客户行为
     *
     * @param storeId
     * @param startTime
     * @param endTime
     * @return
     */
    public CustomerBehaviorAnalysis analyzeCustomerBehavior(Integer storeId, LocalDateTime startTime, LocalDateTime endTime) {
        List<LitemallCustomerBehavior> behaviorList = getCustomerBehaviorByStoreIdAndTimeRange(storeId, startTime, endTime);
        if (behaviorList.isEmpty()) {
            return new CustomerBehaviorAnalysis();
        }

        CustomerBehaviorAnalysis analysis = new CustomerBehaviorAnalysis();
        analysis.setStoreId(storeId);
        analysis.setStartTime(startTime);
        analysis.setEndTime(endTime);

        for (LitemallCustomerBehavior behavior : behaviorList) {
            // 统计不同行为类型的次数
            switch (behavior.getBehaviorType()) {
                case "view_goods":
                    analysis.setViewGoodsCount(analysis.getViewGoodsCount() + 1);
                    break;
                case "add_cart":
                    analysis.setAddCartCount(analysis.getAddCartCount() + 1);
                    break;
                case "place_order":
                    analysis.setPlaceOrderCount(analysis.getPlaceOrderCount() + 1);
                    break;
                case "verify_order":
                    analysis.setVerifyOrderCount(analysis.getVerifyOrderCount() + 1);
                    break;
                case "evaluate_goods":
                    analysis.setEvaluateGoodsCount(analysis.getEvaluateGoodsCount() + 1);
                    break;
            }

            // 统计不同商品的浏览次数
            if (behavior.getGoodsId() != null && behavior.getBehaviorType().equals("view_goods")) {
                Integer goodsId = behavior.getGoodsId();
                if (analysis.getGoodsViewCount().containsKey(goodsId)) {
                    analysis.getGoodsViewCount().put(goodsId, analysis.getGoodsViewCount().get(goodsId) + 1);
                } else {
                    analysis.getGoodsViewCount().put(goodsId, 1);
                }
            }
        }

        // 计算转化率
        if (analysis.getViewGoodsCount() > 0) {
            analysis.setAddCartConversionRate((double) analysis.getAddCartCount() / analysis.getViewGoodsCount());
            analysis.setOrderConversionRate((double) analysis.getPlaceOrderCount() / analysis.getViewGoodsCount());
        }

        if (analysis.getPlaceOrderCount() > 0) {
            analysis.setVerificationConversionRate((double) analysis.getVerifyOrderCount() / analysis.getPlaceOrderCount());
        }

        return analysis;
    }

    /**
     * 客户行为分析类
     */
    public static class CustomerBehaviorAnalysis {
        private Integer storeId;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private Integer viewGoodsCount = 0;
        private Integer addCartCount = 0;
        private Integer placeOrderCount = 0;
        private Integer verifyOrderCount = 0;
        private Integer evaluateGoodsCount = 0;
        private Map<Integer, Integer> goodsViewCount = new HashMap<>();
        private Double addCartConversionRate = 0.0;
        private Double orderConversionRate = 0.0;
        private Double verificationConversionRate = 0.0;

        // getter and setter methods
        public Integer getStoreId() {
            return storeId;
        }

        public void setStoreId(Integer storeId) {
            this.storeId = storeId;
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

        public Integer getViewGoodsCount() {
            return viewGoodsCount;
        }

        public void setViewGoodsCount(Integer viewGoodsCount) {
            this.viewGoodsCount = viewGoodsCount;
        }

        public Integer getAddCartCount() {
            return addCartCount;
        }

        public void setAddCartCount(Integer addCartCount) {
            this.addCartCount = addCartCount;
        }

        public Integer getPlaceOrderCount() {
            return placeOrderCount;
        }

        public void setPlaceOrderCount(Integer placeOrderCount) {
            this.placeOrderCount = placeOrderCount;
        }

        public Integer getVerifyOrderCount() {
            return verifyOrderCount;
        }

        public void setVerifyOrderCount(Integer verifyOrderCount) {
            this.verifyOrderCount = verifyOrderCount;
        }

        public Integer getEvaluateGoodsCount() {
            return evaluateGoodsCount;
        }

        public void setEvaluateGoodsCount(Integer evaluateGoodsCount) {
            this.evaluateGoodsCount = evaluateGoodsCount;
        }

        public Map<Integer, Integer> getGoodsViewCount() {
            return goodsViewCount;
        }

        public void setGoodsViewCount(Map<Integer, Integer> goodsViewCount) {
            this.goodsViewCount = goodsViewCount;
        }

        public Double getAddCartConversionRate() {
            return addCartConversionRate;
        }

        public void setAddCartConversionRate(Double addCartConversionRate) {
            this.addCartConversionRate = addCartConversionRate;
        }

        public Double getOrderConversionRate() {
            return orderConversionRate;
        }

        public void setOrderConversionRate(Double orderConversionRate) {
            this.orderConversionRate = orderConversionRate;
        }

        public Double getVerificationConversionRate() {
            return verificationConversionRate;
        }

        public void setVerificationConversionRate(Double verificationConversionRate) {
            this.verificationConversionRate = verificationConversionRate;
        }
    }
}