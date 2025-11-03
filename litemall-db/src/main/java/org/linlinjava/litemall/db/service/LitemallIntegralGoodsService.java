package org.linlinjava.litemall.db.service;

import com.github.pagehelper.PageHelper;
import org.linlinjava.litemall.db.dao.LitemallIntegralGoodsMapper;
import org.linlinjava.litemall.db.domain.LitemallIntegralGoods;
import org.linlinjava.litemall.db.domain.LitemallIntegralGoodsExample;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallIntegralGoodsService {
    @Resource
    private LitemallIntegralGoodsMapper integralGoodsMapper;
    
    /**
     * 创建积分商品
     * @param goods 积分商品
     * @return 影响行数
     */
    public int add(LitemallIntegralGoods goods) {
        goods.setAddTime(LocalDateTime.now());
        goods.setUpdateTime(LocalDateTime.now());
        return integralGoodsMapper.insertSelective(goods);
    }
    
    /**
     * 根据ID更新积分商品
     * @param goods 积分商品
     * @return 影响行数
     */
    public int updateById(LitemallIntegralGoods goods) {
        goods.setUpdateTime(LocalDateTime.now());
        return integralGoodsMapper.updateByPrimaryKeySelective(goods);
    }
    
    /**
     * 根据ID删除积分商品
     * @param id 积分商品ID
     * @return 影响行数
     */
    public int deleteById(Integer id) {
        LitemallIntegralGoods goods = new LitemallIntegralGoods();
        goods.setId(id);
        goods.setDeleted(true);
        return integralGoodsMapper.updateByPrimaryKeySelective(goods);
    }
    
    /**
     * 根据ID查询积分商品
     * @param id 积分商品ID
     * @return 积分商品
     */
    public LitemallIntegralGoods findById(Integer id) {
        return integralGoodsMapper.selectByPrimaryKey(id);
    }
    
    /**
     * 根据商品ID查询积分商品
     * @param goodsId 商品ID
     * @return 积分商品
     */
    public LitemallIntegralGoods findByGoodsId(Integer goodsId) {
        return integralGoodsMapper.selectByGoodsId(goodsId);
    }
    
    /**
     * 扣减积分商品库存
     * @param id 积分商品ID
     * @param num 扣减数量
     * @return 影响行数
     */
    public int reduceStock(Integer id, Integer num) {
        return integralGoodsMapper.reduceStock(id, num);
    }
    
    /**
     * 查询所有上架的积分商品
     * @return 积分商品列表
     */
    public List<LitemallIntegralGoods> findAllOnSale() {
        LitemallIntegralGoodsExample example = new LitemallIntegralGoodsExample();
        example.or().andStatusEqualTo((byte) 1).andStockGreaterThan(0).andDeletedEqualTo(false);
        return integralGoodsMapper.selectByExample(example);
    }
    
    /**
     * 分页查询积分商品
     * @param goodsId 商品ID
     * @param name 商品名称
     * @param status 状态
     * @param page 页码
     * @param size 每页条数
     * @param sort 排序字段
     * @param order 排序方式
     * @return 积分商品列表
     */
    public List<LitemallIntegralGoods> querySelective(Integer goodsId, String name, Byte status, Integer page, Integer size, String sort, String order) {
        LitemallIntegralGoodsExample example = new LitemallIntegralGoodsExample();
        LitemallIntegralGoodsExample.Criteria criteria = example.createCriteria();
        
        if (goodsId != null) {
            criteria.andGoodsIdEqualTo(goodsId);
        }
        if (!StringUtils.isEmpty(name)) {
            criteria.andGoodsNameLike("%" + name + "%");
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);
        
        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }
        
        PageHelper.startPage(page, size);
        return integralGoodsMapper.selectByExample(example);
    }
    
    /**
     * 统计积分商品数量
     * @param goodsId 商品ID
     * @param name 商品名称
     * @param status 状态
     * @return 积分商品数量
     */
    public int count(Integer goodsId, String name, Byte status) {
        LitemallIntegralGoodsExample example = new LitemallIntegralGoodsExample();
        LitemallIntegralGoodsExample.Criteria criteria = example.createCriteria();
        
        if (goodsId != null) {
            criteria.andGoodsIdEqualTo(goodsId);
        }
        if (!StringUtils.isEmpty(name)) {
            criteria.andGoodsNameLike("%" + name + "%");
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);
        
        return (int) integralGoodsMapper.countByExample(example);
    }
}