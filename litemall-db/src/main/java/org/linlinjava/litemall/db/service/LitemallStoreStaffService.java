package org.linlinjava.litemall.db.service;

import com.github.pagehelper.PageHelper;
import org.linlinjava.litemall.db.dao.LitemallStoreStaffMapper;
import org.linlinjava.litemall.db.domain.LitemallStoreStaff;
import org.linlinjava.litemall.db.domain.LitemallStoreStaff.Column;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallStoreStaffService {
    Column[] columns = new Column[]{Column.id, Column.storeId, Column.userId, Column.name, Column.phone, Column.position, Column.status};
    @Resource
    private LitemallStoreStaffMapper storeStaffMapper;

    /**
     * 获取所有店员信息
     *
     * @param name
     * @param phone
     * @param storeId
     * @param status
     * @param offset
     * @param limit
     * @return
     */
    public List<LitemallStoreStaff> querySelective(String name, String phone, Integer storeId, Boolean status, Integer offset, Integer limit, String sort, String order) {
        LitemallStoreStaff.Example example = new LitemallStoreStaff.Example();
        LitemallStoreStaff.Example criteria = example.or();

        if (!StringUtils.isEmpty(name)) {
            criteria.andNameLike("%" + name + "%");
        }
        if (!StringUtils.isEmpty(phone)) {
            criteria.andPhoneLike("%" + phone + "%");
        }
        if (storeId != null) {
            criteria.andStoreIdEqualTo(storeId);
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);

        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }

        PageHelper.startPage(offset, limit);
        return storeStaffMapper.selectByExampleSelective(example, columns);
    }

    /**
     * 获取某个店员信息
     *
     * @param id
     * @return
     */
    public LitemallStoreStaff findById(Integer id) {
        LitemallStoreStaff.Example example = new LitemallStoreStaff.Example();
        example.or().andIdEqualTo(id).andDeletedEqualTo(false);
        return storeStaffMapper.selectOneByExampleSelective(example, columns);
    }

    public int updateById(LitemallStoreStaff storeStaff) {
        storeStaff.setUpdateTime(LocalDateTime.now());
        return storeStaffMapper.updateByPrimaryKeySelective(storeStaff);
    }

    public void deleteById(Integer id) {
        storeStaffMapper.logicalDeleteByPrimaryKey(id);
    }

    public void add(LitemallStoreStaff storeStaff) {
        storeStaff.setAddTime(LocalDateTime.now());
        storeStaff.setUpdateTime(LocalDateTime.now());
        storeStaff.setDeleted(false);
        storeStaffMapper.insertSelective(storeStaff);
    }
}