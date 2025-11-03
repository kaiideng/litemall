package org.linlinjava.litemall.db.service;

import org.linlinjava.litemall.db.dao.LitemallUserLevelPrivilegeMapper;
import org.linlinjava.litemall.db.domain.LitemallUserLevelPrivilege;
import org.linlinjava.litemall.db.domain.LitemallUserLevelPrivilegeExample;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallUserLevelPrivilegeService {
    @Resource
    private LitemallUserLevelPrivilegeMapper userLevelPrivilegeMapper;
    
    /**
     * 创建用户等级特权
     * @param privilege 用户等级特权
     * @return 影响行数
     */
    public int add(LitemallUserLevelPrivilege privilege) {
        privilege.setAddTime(LocalDateTime.now());
        privilege.setUpdateTime(LocalDateTime.now());
        return userLevelPrivilegeMapper.insertSelective(privilege);
    }
    
    /**
     * 根据ID更新用户等级特权
     * @param privilege 用户等级特权
     * @return 影响行数
     */
    public int updateById(LitemallUserLevelPrivilege privilege) {
        privilege.setUpdateTime(LocalDateTime.now());
        return userLevelPrivilegeMapper.updateByPrimaryKeySelective(privilege);
    }
    
    /**
     * 根据ID删除用户等级特权
     * @param id 用户等级特权ID
     * @return 影响行数
     */
    public int deleteById(Integer id) {
        LitemallUserLevelPrivilege privilege = new LitemallUserLevelPrivilege();
        privilege.setId(id);
        privilege.setDeleted(true);
        return userLevelPrivilegeMapper.updateByPrimaryKeySelective(privilege);
    }
    
    /**
     * 根据ID查询用户等级特权
     * @param id 用户等级特权ID
     * @return 用户等级特权
     */
    public LitemallUserLevelPrivilege findById(Integer id) {
        return userLevelPrivilegeMapper.selectByPrimaryKey(id);
    }
    
    /**
     * 根据等级查询用户特权
     * @param level 用户等级
     * @return 用户等级特权
     */
    public LitemallUserLevelPrivilege findByLevel(Byte level) {
        return userLevelPrivilegeMapper.selectByLevel(level);
    }
    
    /**
     * 查询所有有效用户等级特权
     * @return 用户等级特权列表
     */
    public List<LitemallUserLevelPrivilege> findAllValid() {
        return userLevelPrivilegeMapper.selectAllValid();
    }
    
    /**
     * 分页查询用户等级特权
     * @param level 用户等级
     * @param name 特权名称
     * @param page 页码
     * @param size 每页条数
     * @param sort 排序字段
     * @param order 排序方式
     * @return 用户等级特权列表
     */
    public List<LitemallUserLevelPrivilege> querySelective(Byte level, String name, Integer page, Integer size, String sort, String order) {
        LitemallUserLevelPrivilegeExample example = new LitemallUserLevelPrivilegeExample();
        LitemallUserLevelPrivilegeExample.Criteria criteria = example.createCriteria();
        
        if (level != null) {
            criteria.andLevelEqualTo(level);
        }
        if (!StringUtils.isEmpty(name)) {
            criteria.andNameLike("%" + name + "%");
        }
        criteria.andDeletedEqualTo(false);
        
        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }
        
        return userLevelPrivilegeMapper.selectByExample(example);
    }
    
    /**
     * 统计用户等级特权数量
     * @param level 用户等级
     * @param name 特权名称
     * @return 用户等级特权数量
     */
    public int count(Byte level, String name) {
        LitemallUserLevelPrivilegeExample example = new LitemallUserLevelPrivilegeExample();
        LitemallUserLevelPrivilegeExample.Criteria criteria = example.createCriteria();
        
        if (level != null) {
            criteria.andLevelEqualTo(level);
        }
        if (!StringUtils.isEmpty(name)) {
            criteria.andNameLike("%" + name + "%");
        }
        criteria.andDeletedEqualTo(false);
        
        return (int) userLevelPrivilegeMapper.countByExample(example);
    }
}