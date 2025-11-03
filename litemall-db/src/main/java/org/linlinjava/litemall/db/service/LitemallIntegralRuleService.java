package org.linlinjava.litemall.db.service;

import org.linlinjava.litemall.db.dao.LitemallIntegralRuleMapper;
import org.linlinjava.litemall.db.domain.LitemallIntegralRule;
import org.linlinjava.litemall.db.domain.LitemallIntegralRuleExample;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallIntegralRuleService {
    @Resource
    private LitemallIntegralRuleMapper integralRuleMapper;
    
    /**
     * 创建积分规则
     * @param rule 积分规则
     * @return 影响行数
     */
    public int add(LitemallIntegralRule rule) {
        rule.setAddTime(LocalDateTime.now());
        rule.setUpdateTime(LocalDateTime.now());
        return integralRuleMapper.insertSelective(rule);
    }
    
    /**
     * 根据ID更新积分规则
     * @param rule 积分规则
     * @return 影响行数
     */
    public int updateById(LitemallIntegralRule rule) {
        rule.setUpdateTime(LocalDateTime.now());
        return integralRuleMapper.updateByPrimaryKeySelective(rule);
    }
    
    /**
     * 根据ID删除积分规则
     * @param id 积分规则ID
     * @return 影响行数
     */
    public int deleteById(Integer id) {
        LitemallIntegralRule rule = new LitemallIntegralRule();
        rule.setId(id);
        rule.setDeleted(true);
        return integralRuleMapper.updateByPrimaryKeySelective(rule);
    }
    
    /**
     * 根据ID查询积分规则
     * @param id 积分规则ID
     * @return 积分规则
     */
    public LitemallIntegralRule findById(Integer id) {
        return integralRuleMapper.selectByPrimaryKey(id);
    }
    
    /**
     * 根据类型查询积分规则
     * @param type 规则类型
     * @return 积分规则
     */
    public LitemallIntegralRule findByType(Byte type) {
        return integralRuleMapper.selectByType(type);
    }
    
    /**
     * 查询所有有效积分规则
     * @return 积分规则列表
     */
    public List<LitemallIntegralRule> findAllValid() {
        LitemallIntegralRuleExample example = new LitemallIntegralRuleExample();
        example.or().andStatusEqualTo((byte) 1).andDeletedEqualTo(false);
        return integralRuleMapper.selectByExample(example);
    }
    
    /**
     * 分页查询积分规则
     * @param name 规则名称
     * @param type 规则类型
     * @param status 状态
     * @param page 页码
     * @param size 每页条数
     * @param sort 排序字段
     * @param order 排序方式
     * @return 积分规则列表
     */
    public List<LitemallIntegralRule> querySelective(String name, Byte type, Byte status, Integer page, Integer size, String sort, String order) {
        LitemallIntegralRuleExample example = new LitemallIntegralRuleExample();
        LitemallIntegralRuleExample.Criteria criteria = example.createCriteria();
        
        if (!StringUtils.isEmpty(name)) {
            criteria.andNameLike("%" + name + "%");
        }
        if (type != null) {
            criteria.andTypeEqualTo(type);
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);
        
        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }
        
        return integralRuleMapper.selectByExample(example);
    }
    
    /**
     * 统计积分规则数量
     * @param name 规则名称
     * @param type 规则类型
     * @param status 状态
     * @return 积分规则数量
     */
    public int count(String name, Byte type, Byte status) {
        LitemallIntegralRuleExample example = new LitemallIntegralRuleExample();
        LitemallIntegralRuleExample.Criteria criteria = example.createCriteria();
        
        if (!StringUtils.isEmpty(name)) {
            criteria.andNameLike("%" + name + "%");
        }
        if (type != null) {
            criteria.andTypeEqualTo(type);
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);
        
        return (int) integralRuleMapper.countByExample(example);
    }
}