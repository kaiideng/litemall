package org.linlinjava.litemall.db.service;

import com.github.pagehelper.PageHelper;
import org.linlinjava.litemall.db.dao.LitemallIntegralRecordMapper;
import org.linlinjava.litemall.db.domain.LitemallIntegralRecord;
import org.linlinjava.litemall.db.domain.LitemallIntegralRecordExample;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallIntegralRecordService {
    @Resource
    private LitemallIntegralRecordMapper integralRecordMapper;
    
    /**
     * 创建积分记录
     * @param record 积分记录
     * @return 影响行数
     */
    public int add(LitemallIntegralRecord record) {
        record.setAddTime(LocalDateTime.now());
        record.setUpdateTime(LocalDateTime.now());
        return integralRecordMapper.insertSelective(record);
    }
    
    /**
     * 根据ID更新积分记录
     * @param record 积分记录
     * @return 影响行数
     */
    public int updateById(LitemallIntegralRecord record) {
        record.setUpdateTime(LocalDateTime.now());
        return integralRecordMapper.updateByPrimaryKeySelective(record);
    }
    
    /**
     * 根据ID删除积分记录
     * @param id 积分记录ID
     * @return 影响行数
     */
    public int deleteById(Integer id) {
        LitemallIntegralRecord record = new LitemallIntegralRecord();
        record.setId(id);
        record.setDeleted(true);
        return integralRecordMapper.updateByPrimaryKeySelective(record);
    }
    
    /**
     * 根据ID查询积分记录
     * @param id 积分记录ID
     * @return 积分记录
     */
    public LitemallIntegralRecord findById(Integer id) {
        return integralRecordMapper.selectByPrimaryKey(id);
    }
    
    /**
     * 查询用户可用积分
     * @param userId 用户ID
     * @return 可用积分
     */
    public Integer getAvailableIntegral(Integer userId) {
        return integralRecordMapper.selectAvailableIntegralByUserId(userId);
    }
    
    /**
     * 查询用户即将过期的积分
     * @param userId 用户ID
     * @param days 天数
     * @return 即将过期的积分记录列表
     */
    public List<LitemallIntegralRecord> getExpiringIntegral(Integer userId, Integer days) {
        return integralRecordMapper.selectExpiringIntegralByUserId(userId, days);
    }
    
    /**
     * 查询用户已过期的积分
     * @param userId 用户ID
     * @return 已过期的积分记录列表
     */
    public List<LitemallIntegralRecord> getExpiredIntegral(Integer userId) {
        return integralRecordMapper.selectExpiredIntegralByUserId(userId);
    }
    
    /**
     * 分页查询用户积分记录
     * @param userId 用户ID
     * @param type 积分类型
     * @param page 页码
     * @param size 每页条数
     * @param sort 排序字段
     * @param order 排序方式
     * @return 积分记录列表
     */
    public List<LitemallIntegralRecord> querySelective(Integer userId, Byte type, Integer page, Integer size, String sort, String order) {
        LitemallIntegralRecordExample example = new LitemallIntegralRecordExample();
        LitemallIntegralRecordExample.Criteria criteria = example.createCriteria();
        
        if (userId != null) {
            criteria.andUserIdEqualTo(userId);
        }
        if (type != null) {
            criteria.andTypeEqualTo(type);
        }
        criteria.andDeletedEqualTo(false);
        
        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }
        
        PageHelper.startPage(page, size);
        return integralRecordMapper.selectByExample(example);
    }
    
    /**
     * 统计用户积分记录数量
     * @param userId 用户ID
     * @param type 积分类型
     * @return 积分记录数量
     */
    public int count(Integer userId, Byte type) {
        LitemallIntegralRecordExample example = new LitemallIntegralRecordExample();
        LitemallIntegralRecordExample.Criteria criteria = example.createCriteria();
        
        if (userId != null) {
            criteria.andUserIdEqualTo(userId);
        }
        if (type != null) {
            criteria.andTypeEqualTo(type);
        }
        criteria.andDeletedEqualTo(false);
        
        return (int) integralRecordMapper.countByExample(example);
    }
}