package org.linlinjava.litemall.core.service;

import org.linlinjava.litemall.db.domain.*;
import org.linlinjava.litemall.db.service.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IntegralService {
    @Resource
    private LitemallIntegralRecordService integralRecordService;
    
    @Resource
    private LitemallIntegralRuleService integralRuleService;
    
    @Resource
    private LitemallIntegralGoodsService integralGoodsService;
    
    @Resource
    private LitemallIntegralExpireNoticeService integralExpireNoticeService;
    
    @Resource
    private LitemallUserLevelPrivilegeService userLevelPrivilegeService;
    
    @Resource
    private LitemallUserService userService;
    
    /**
     * 计算用户消费获得的积分
     * @param userId 用户ID
     * @param amount 消费金额
     * @return 获得的积分
     */
    public int calculateIntegralByConsumption(Integer userId, double amount) {
        // 获取消费获得积分的规则
        LitemallIntegralRule rule = integralRuleService.findByType((byte) 1);
        if (rule == null || rule.getStatus() != 1) {
            return 0;
        }
        
        // 获取用户等级特权
        LitemallUser user = userService.findById(userId);
        LitemallUserLevelPrivilege privilege = userLevelPrivilegeService.findByLevel(user.getUserLevel());
        double rate = privilege != null ? privilege.getIntegralRate() : 1.0;
        
        // 计算积分
        int integral = (int) (amount * rule.getValue() * rate);
        return Math.max(integral, 0);
    }
    
    /**
     * 处理用户消费获得积分
     * @param userId 用户ID
     * @param amount 消费金额
     * @param orderSn 订单号
     * @return 积分记录
     */
    public LitemallIntegralRecord gainIntegralByConsumption(Integer userId, double amount, String orderSn) {
        int integral = calculateIntegralByConsumption(userId, amount);
        if (integral <= 0) {
            return null;
        }
        
        // 创建积分记录
        LitemallIntegralRecord record = new LitemallIntegralRecord();
        record.setUserId(userId);
        record.setType((byte) 1); // 消费获得
        record.setIntegral(integral);
        record.setOrderSn(orderSn);
        record.setRemark("消费获得积分: " + integral);
        // 设置积分过期时间，默认1年
        record.setExpireTime(LocalDateTime.now().plusYears(1));
        
        integralRecordService.add(record);
        
        // 检查用户等级是否需要升级
        checkUserLevelUpgrade(userId);
        
        return record;
    }
    
    /**
     * 处理积分兑换商品
     * @param userId 用户ID
     * @param goodsId 商品ID
     * @param num 数量
     * @return 积分记录
     */
    public LitemallIntegralRecord exchangeGoods(Integer userId, Integer goodsId, Integer num) {
        // 查询积分商品
        LitemallIntegralGoods integralGoods = integralGoodsService.findByGoodsId(goodsId);
        if (integralGoods == null || integralGoods.getStatus() != 1 || integralGoods.getStock() < num) {
            throw new RuntimeException("积分商品不存在或库存不足");
        }
        
        // 计算所需积分
        int requiredIntegral = integralGoods.getIntegral() * num;
        
        // 检查用户积分是否足够
        Integer availableIntegral = integralRecordService.getAvailableIntegral(userId);
        if (availableIntegral == null || availableIntegral < requiredIntegral) {
            throw new RuntimeException("积分不足");
        }
        
        // 扣减积分商品库存
        int affectedRows = integralGoodsService.reduceStock(integralGoods.getId(), num);
        if (affectedRows == 0) {
            throw new RuntimeException("商品库存不足");
        }
        
        // 创建积分记录
        LitemallIntegralRecord record = new LitemallIntegralRecord();
        record.setUserId(userId);
        record.setType((byte) 2); // 兑换商品
        record.setIntegral(-requiredIntegral);
        record.setGoodsId(goodsId);
        record.setRemark("兑换商品消耗积分: " + requiredIntegral);
        
        integralRecordService.add(record);
        
        return record;
    }
    
    /**
     * 处理积分抵扣运费
     * @param userId 用户ID
     * @param freightPrice 运费金额
     * @param orderSn 订单号
     * @return 积分记录
     */
    public LitemallIntegralRecord deductFreight(Integer userId, double freightPrice, String orderSn) {
        // 获取用户等级特权，检查是否免运费
        LitemallUser user = userService.findById(userId);
        LitemallUserLevelPrivilege privilege = userLevelPrivilegeService.findByLevel(user.getUserLevel());
        if (privilege != null && privilege.getFreeShipping()) {
            return null; // 免运费，不抵扣积分
        }
        
        // 计算可抵扣的积分（1积分抵扣1分）
        int maxDeductIntegral = (int) (freightPrice * 100);
        
        // 检查用户积分是否足够
        Integer availableIntegral = integralRecordService.getAvailableIntegral(userId);
        if (availableIntegral == null || availableIntegral <= 0) {
            return null;
        }
        
        // 实际抵扣积分
        int deductIntegral = Math.min(availableIntegral, maxDeductIntegral);
        
        // 创建积分记录
        LitemallIntegralRecord record = new LitemallIntegralRecord();
        record.setUserId(userId);
        record.setType((byte) 3); // 抵扣运费
        record.setIntegral(-deductIntegral);
        record.setOrderSn(orderSn);
        record.setRemark("抵扣运费消耗积分: " + deductIntegral);
        
        integralRecordService.add(record);
        
        return record;
    }
    
    /**
     * 处理积分参与秒杀
     * @param userId 用户ID
     * @param goodsId 商品ID
     * @param orderSn 订单号
     * @return 积分记录
     */
    public LitemallIntegralRecord participateSeckill(Integer userId, Integer goodsId, String orderSn) {
        // 假设参与秒杀需要消耗100积分
        int requiredIntegral = 100;
        
        // 检查用户积分是否足够
        Integer availableIntegral = integralRecordService.getAvailableIntegral(userId);
        if (availableIntegral == null || availableIntegral < requiredIntegral) {
            throw new RuntimeException("积分不足，无法参与秒杀");
        }
        
        // 创建积分记录
        LitemallIntegralRecord record = new LitemallIntegralRecord();
        record.setUserId(userId);
        record.setType((byte) 4); // 参与秒杀
        record.setIntegral(-requiredIntegral);
        record.setGoodsId(goodsId);
        record.setOrderSn(orderSn);
        record.setRemark("参与秒杀消耗积分: " + requiredIntegral);
        
        integralRecordService.add(record);
        
        return record;
    }
    
    /**
     * 处理积分过期
     * @param userId 用户ID
     * @return 过期积分总数
     */
    public int processIntegralExpiration(Integer userId) {
        // 查询用户已过期的积分
        List<LitemallIntegralRecord> expiredRecords = integralRecordService.getExpiredIntegral(userId);
        if (expiredRecords.isEmpty()) {
            return 0;
        }
        
        int totalExpiredIntegral = 0;
        for (LitemallIntegralRecord record : expiredRecords) {
            // 创建积分过期记录
            LitemallIntegralRecord expireRecord = new LitemallIntegralRecord();
            expireRecord.setUserId(userId);
            expireRecord.setType((byte) 5); // 过期扣除
            expireRecord.setIntegral(-record.getIntegral());
            expireRecord.setRemark("积分过期扣除: " + record.getIntegral());
            
            integralRecordService.add(expireRecord);
            
            totalExpiredIntegral += record.getIntegral();
        }
        
        return totalExpiredIntegral;
    }
    
    /**
     * 检查用户等级是否需要升级
     * @param userId 用户ID
     */
    public void checkUserLevelUpgrade(Integer userId) {
        LitemallUser user = userService.findById(userId);
        if (user == null) {
            return;
        }
        
        // 查询用户当前等级的下一个等级
        List<LitemallUserLevelPrivilege> privileges = userLevelPrivilegeService.findAllValid();
        if (privileges.isEmpty()) {
            return;
        }
        
        // 假设等级越高，level值越大
        Byte currentLevel = user.getUserLevel();
        Byte nextLevel = null;
        for (LitemallUserLevelPrivilege privilege : privileges) {
            if (privilege.getLevel() > currentLevel) {
                if (nextLevel == null || privilege.getLevel() < nextLevel) {
                    nextLevel = privilege.getLevel();
                }
            }
        }
        
        if (nextLevel == null) {
            return; // 已经是最高等级
        }
        
        // 假设积分达到1000升级到VIP，达到5000升级到高级VIP
        Integer availableIntegral = integralRecordService.getAvailableIntegral(userId);
        if (availableIntegral == null) {
            return;
        }
        
        if ((nextLevel == 1 && availableIntegral >= 1000) || (nextLevel == 2 && availableIntegral >= 5000)) {
            // 更新用户等级
            user.setUserLevel(nextLevel);
            userService.updateById(user);
            
            // 创建积分记录，记录等级升级
            LitemallIntegralRecord record = new LitemallIntegralRecord();
            record.setUserId(userId);
            record.setType((byte) 6); // 等级升级
            record.setIntegral(0);
            record.setRemark("用户等级升级到: " + nextLevel);
            
            integralRecordService.add(record);
        }
    }
    
    /**
     * 发送积分过期提醒
     * @param days 提前提醒天数
     */
    public void sendIntegralExpireNotice(Integer days) {
        // 查询所有未提醒的过期通知
        List<LitemallIntegralExpireNotice> notices = integralExpireNoticeService.findUnnotifiedNotices(days);
        if (notices.isEmpty()) {
            return;
        }
        
        for (LitemallIntegralExpireNotice notice : notices) {
            // 这里应该调用消息通知服务发送提醒
            // 例如：sendMessage(notice.getUserId(), "您有" + notice.getIntegral() + "积分将在" + notice.getExpireDate() + "过期，请及时使用");
            
            // 标记通知为已提醒
            integralExpireNoticeService.markAsNotified(notice.getId());
        }
    }
}