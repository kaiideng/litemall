package org.linlinjava.litemall.wx.web;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.linlinjava.litemall.core.service.IntegralService;
import org.linlinjava.litemall.core.util.ResponseUtil;
import org.linlinjava.litemall.db.domain.LitemallIntegralGoods;
import org.linlinjava.litemall.db.domain.LitemallIntegralRecord;
import org.linlinjava.litemall.db.domain.LitemallUserLevelPrivilege;
import org.linlinjava.litemall.db.service.LitemallIntegralGoodsService;
import org.linlinjava.litemall.db.service.LitemallIntegralRecordService;
import org.linlinjava.litemall.db.service.LitemallUserLevelPrivilegeService;
import org.linlinjava.litemall.wx.annotation.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 积分服务
 */
@RestController
@RequestMapping("/wx/integral")
@Validated
public class WxIntegralController {
    private final Log logger = LogFactory.getLog(WxIntegralController.class);

    @Autowired
    private LitemallIntegralRecordService integralRecordService;
    
    @Autowired
    private LitemallIntegralGoodsService integralGoodsService;
    
    @Autowired
    private LitemallUserLevelPrivilegeService userLevelPrivilegeService;
    
    @Autowired
    private IntegralService integralService;

    /**
     * 用户积分首页数据
     * <p>
     * 包含用户积分余额、等级特权、即将过期积分等信息
     *
     * @param userId 用户ID
     * @return 用户积分首页数据
     */
    @GetMapping("index")
    public Object index(@LoginUser Integer userId) {
        if (userId == null) {
            return ResponseUtil.unlogin();
        }

        Map<Object, Object> data = new HashMap<Object, Object>();
        
        // 获取用户积分余额
        Integer availableIntegral = integralRecordService.getAvailableIntegral(userId);
        data.put("availableIntegral", availableIntegral != null ? availableIntegral : 0);
        
        // 获取用户等级特权
        Integer userLevel = integralRecordService.getUserLevel(userId);
        LitemallUserLevelPrivilege privilege = userLevelPrivilegeService.findByLevel(userLevel.byteValue());
        data.put("levelPrivilege", privilege);
        
        // 获取即将过期的积分
        Integer expiringIntegral = integralRecordService.getExpiringIntegral(userId);
        data.put("expiringIntegral", expiringIntegral != null ? expiringIntegral : 0);
        
        return ResponseUtil.ok(data);
    }
    
    /**
     * 获取积分记录列表
     *
     * @param userId 用户ID
     * @param page 页码
     * @param size 每页记录数
     * @return 积分记录列表
     */
    @GetMapping("list")
    public Object list(@LoginUser Integer userId, @RequestParam(defaultValue = "1") Integer page, 
                       @RequestParam(defaultValue = "10") Integer size) {
        if (userId == null) {
            return ResponseUtil.unlogin();
        }
        
        List<LitemallIntegralRecord> records = integralRecordService.querySelective(userId, page, size);
        return ResponseUtil.okList(records);
    }
    
    /**
     * 获取积分商品列表
     *
     * @param page 页码
     * @param size 每页记录数
     * @return 积分商品列表
     */
    @GetMapping("goods/list")
    public Object goodsList(@RequestParam(defaultValue = "1") Integer page, 
                           @RequestParam(defaultValue = "10") Integer size) {
        List<LitemallIntegralGoods> goods = integralGoodsService.findAllOnSale(page, size);
        return ResponseUtil.okList(goods);
    }
    
    /**
     * 积分兑换商品
     *
     * @param userId 用户ID
     * @param goodsId 商品ID
     * @param num 数量
     * @return 兑换结果
     */
    @PostMapping("goods/exchange")
    public Object exchangeGoods(@LoginUser Integer userId, @RequestParam Integer goodsId, 
                               @RequestParam(defaultValue = "1") Integer num) {
        if (userId == null) {
            return ResponseUtil.unlogin();
        }
        
        try {
            LitemallIntegralRecord record = integralService.exchangeGoods(userId, goodsId, num);
            return ResponseUtil.ok(record);
        } catch (RuntimeException e) {
            return ResponseUtil.fail(e.getMessage());
        }
    }
    
    /**
     * 积分抵扣运费
     *
     * @param userId 用户ID
     * @param freightPrice 运费金额
     * @param orderSn 订单号
     * @return 抵扣结果
     */
    @PostMapping("freight/deduct")
    public Object deductFreight(@LoginUser Integer userId, @RequestParam Double freightPrice, 
                               @RequestParam String orderSn) {
        if (userId == null) {
            return ResponseUtil.unlogin();
        }
        
        LitemallIntegralRecord record = integralService.deductFreight(userId, freightPrice, orderSn);
        return ResponseUtil.ok(record);
    }
    
    /**
     * 积分参与秒杀
     *
     * @param userId 用户ID
     * @param goodsId 商品ID
     * @param orderSn 订单号
     * @return 参与结果
     */
    @PostMapping("seckill/participate")
    public Object participateSeckill(@LoginUser Integer userId, @RequestParam Integer goodsId, 
                                    @RequestParam String orderSn) {
        if (userId == null) {
            return ResponseUtil.unlogin();
        }
        
        try {
            LitemallIntegralRecord record = integralService.participateSeckill(userId, goodsId, orderSn);
            return ResponseUtil.ok(record);
        } catch (RuntimeException e) {
            return ResponseUtil.fail(e.getMessage());
        }
    }
    
    /**
     * 获取用户等级特权列表
     *
     * @return 用户等级特权列表
     */
    @GetMapping("level/privileges")
    public Object levelPrivileges() {
        List<LitemallUserLevelPrivilege> privileges = userLevelPrivilegeService.findAllValid();
        return ResponseUtil.okList(privileges);
    }
}