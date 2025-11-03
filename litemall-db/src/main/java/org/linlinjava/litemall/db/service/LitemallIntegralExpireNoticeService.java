package org.linlinjava.litemall.db.service;

import com.github.pagehelper.PageHelper;
import org.linlinjava.litemall.db.dao.LitemallIntegralExpireNoticeMapper;
import org.linlinjava.litemall.db.domain.LitemallIntegralExpireNotice;
import org.linlinjava.litemall.db.domain.LitemallIntegralExpireNoticeExample;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallIntegralExpireNoticeService {
    @Resource
    private LitemallIntegralExpireNoticeMapper integralExpireNoticeMapper;
    
    /**
     * 创建积分过期提醒
     * @param notice 积分过期提醒
     * @return 影响行数
     */
    public int add(LitemallIntegralExpireNotice notice) {
        notice.setAddTime(LocalDateTime.now());
        notice.setUpdateTime(LocalDateTime.now());
        return integralExpireNoticeMapper.insertSelective(notice);
    }
    
    /**
     * 根据ID更新积分过期提醒
     * @param notice 积分过期提醒
     * @return 影响行数
     */
    public int updateById(LitemallIntegralExpireNotice notice) {
        notice.setUpdateTime(LocalDateTime.now());
        return integralExpireNoticeMapper.updateByPrimaryKeySelective(notice);
    }
    
    /**
     * 根据ID删除积分过期提醒
     * @param id 积分过期提醒ID
     * @return 影响行数
     */
    public int deleteById(Integer id) {
        LitemallIntegralExpireNotice notice = new LitemallIntegralExpireNotice();
        notice.setId(id);
        notice.setDeleted(true);
        return integralExpireNoticeMapper.updateByPrimaryKeySelective(notice);
    }
    
    /**
     * 根据ID查询积分过期提醒
     * @param id 积分过期提醒ID
     * @return 积分过期提醒
     */
    public LitemallIntegralExpireNotice findById(Integer id) {
        return integralExpireNoticeMapper.selectByPrimaryKey(id);
    }
    
    /**
     * 查询未提醒的过期通知
     * @param days 提前提醒天数
     * @return 未提醒的过期通知列表
     */
    public List<LitemallIntegralExpireNotice> findUnnotifiedNotices(Integer days) {
        return integralExpireNoticeMapper.selectUnnotifiedNotices(days);
    }
    
    /**
     * 标记通知为已提醒
     * @param id 通知ID
     * @return 影响行数
     */
    public int markAsNotified(Integer id) {
        LitemallIntegralExpireNotice notice = new LitemallIntegralExpireNotice();
        notice.setId(id);
        notice.setStatus((byte) 1);
        notice.setNoticeTime(LocalDateTime.now());
        return updateById(notice);
    }
    
    /**
     * 分页查询积分过期提醒
     * @param userId 用户ID
     * @param expireDate 过期日期
     * @param status 状态
     * @param page 页码
     * @param size 每页条数
     * @param sort 排序字段
     * @param order 排序方式
     * @return 积分过期提醒列表
     */
    public List<LitemallIntegralExpireNotice> querySelective(Integer userId, String expireDate, Byte status, Integer page, Integer size, String sort, String order) {
        LitemallIntegralExpireNoticeExample example = new LitemallIntegralExpireNoticeExample();
        LitemallIntegralExpireNoticeExample.Criteria criteria = example.createCriteria();
        
        if (userId != null) {
            criteria.andUserIdEqualTo(userId);
        }
        if (!StringUtils.isEmpty(expireDate)) {
            criteria.andExpireDateEqualTo(java.time.LocalDate.parse(expireDate));
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);
        
        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }
        
        PageHelper.startPage(page, size);
        return integralExpireNoticeMapper.selectByExample(example);
    }
    
    /**
     * 统计积分过期提醒数量
     * @param userId 用户ID
     * @param expireDate 过期日期
     * @param status 状态
     * @return 积分过期提醒数量
     */
    public int count(Integer userId, String expireDate, Byte status) {
        LitemallIntegralExpireNoticeExample example = new LitemallIntegralExpireNoticeExample();
        LitemallIntegralExpireNoticeExample.Criteria criteria = example.createCriteria();
        
        if (userId != null) {
            criteria.andUserIdEqualTo(userId);
        }
        if (!StringUtils.isEmpty(expireDate)) {
            criteria.andExpireDateEqualTo(java.time.LocalDate.parse(expireDate));
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);
        
        return (int) integralExpireNoticeMapper.countByExample(example);
    }
}