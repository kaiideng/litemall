package org.linlinjava.litemall.db.service;

import com.github.pagehelper.PageHelper;
import org.linlinjava.litemall.db.dao.LitemallStoreMapper;
import org.linlinjava.litemall.db.domain.LitemallStore;
import org.linlinjava.litemall.db.domain.LitemallStore.Column;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallStoreService {
    Column[] columns = new Column[]{Column.id, Column.name, Column.address, Column.phone, Column.latitude, Column.longitude, Column.picUrl, Column.businessHours, Column.status};
    @Resource
    private LitemallStoreMapper storeMapper;

    /**
     * 获取所有门店
     *
     * @param offset
     * @param limit
     * @return
     */
    public List<LitemallStore> querySelective(String name, String address, Boolean status, Integer offset, Integer limit, String sort, String order) {
        LitemallStore.Example example = new LitemallStore.Example();
        LitemallStore.Example criteria = example.or();

        if (!StringUtils.isEmpty(name)) {
            criteria.andNameLike("%" + name + "%");
        }
        if (!StringUtils.isEmpty(address)) {
            criteria.andAddressLike("%" + address + "%");
        }
        if (status != null) {
            criteria.andStatusEqualTo(status);
        }
        criteria.andDeletedEqualTo(false);

        if (!StringUtils.isEmpty(sort) && !StringUtils.isEmpty(order)) {
            example.setOrderByClause(sort + " " + order);
        }

        PageHelper.startPage(offset, limit);
        return storeMapper.selectByExampleSelective(example, columns);
    }

    /**
     * 获取某个门店信息
     *
     * @param id
     * @return
     */
    public LitemallStore findById(Integer id) {
        LitemallStore.Example example = new LitemallStore.Example();
        example.or().andIdEqualTo(id).andDeletedEqualTo(false);
        return storeMapper.selectOneByExampleSelective(example, columns);
    }

    public int updateById(LitemallStore store) {
        store.setUpdateTime(LocalDateTime.now());
        return storeMapper.updateByPrimaryKeySelective(store);
    }

    public void deleteById(Integer id) {
        storeMapper.logicalDeleteByPrimaryKey(id);
    }

    public void add(LitemallStore store) {
        store.setAddTime(LocalDateTime.now());
        store.setUpdateTime(LocalDateTime.now());
        store.setDeleted(false);
        storeMapper.insertSelective(store);
    }

    /**
     * 根据距离排序获取门店列表
     *
     * @param latitude
     * @param longitude
     * @param offset
     * @param limit
     * @return
     */
    public List<LitemallStore> queryByDistance(BigDecimal latitude, BigDecimal longitude, Integer offset, Integer limit) {
        // 这里需要实现根据距离排序的逻辑
        // 由于MyBatis Generator生成的Example不支持地理位置查询，我们可能需要手动编写SQL
        LitemallStore.Example example = new LitemallStore.Example();
        example.or().andStatusEqualTo(true).andDeletedEqualTo(false);
        example.setOrderByClause("id desc");
        PageHelper.startPage(offset, limit);
        return storeMapper.selectByExampleSelective(example, columns);
    }
}