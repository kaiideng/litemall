package org.linlinjava.litemall.db.service;

import org.linlinjava.litemall.db.dao.LitemallStoreStockMapper;
import org.linlinjava.litemall.db.domain.LitemallStoreStock;
import org.linlinjava.litemall.db.domain.LitemallStoreStock.Column;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LitemallStoreStockService {
    Column[] columns = new Column[]{Column.id, Column.storeId, Column.goodsProductId, Column.stock};
    @Resource
    private LitemallStoreStockMapper storeStockMapper;

    /**
     * 根据门店ID和商品ID查询库存
     *
     * @param storeId
     * @param goodsProductId
     * @return
     */
    public LitemallStoreStock findByStoreIdAndGoodsProductId(Integer storeId, Integer goodsProductId) {
        LitemallStoreStock.Example example = new LitemallStoreStock.Example();
        example.or().andStoreIdEqualTo(storeId).andGoodsProductIdEqualTo(goodsProductId).andDeletedEqualTo(false);
        return storeStockMapper.selectOneByExampleSelective(example, columns);
    }

    /**
     * 根据门店ID查询库存列表
     *
     * @param storeId
     * @return
     */
    public List<LitemallStoreStock> findByStoreId(Integer storeId) {
        LitemallStoreStock.Example example = new LitemallStoreStock.Example();
        example.or().andStoreIdEqualTo(storeId).andDeletedEqualTo(false);
        return storeStockMapper.selectByExampleSelective(example, columns);
    }

    /**
     * 根据商品ID查询库存列表
     *
     * @param goodsProductId
     * @return
     */
    public List<LitemallStoreStock> findByGoodsProductId(Integer goodsProductId) {
        LitemallStoreStock.Example example = new LitemallStoreStock.Example();
        example.or().andGoodsProductIdEqualTo(goodsProductId).andDeletedEqualTo(false);
        return storeStockMapper.selectByExampleSelective(example, columns);
    }

    /**
     * 更新库存
     *
     * @param storeId
     * @param goodsProductId
     * @param amount
     * @return
     */
    @Transactional
    public int updateStock(Integer storeId, Integer goodsProductId, Integer amount) {
        LitemallStoreStock stock = findByStoreIdAndGoodsProductId(storeId, goodsProductId);
        if (stock == null) {
            // 如果库存记录不存在，创建新记录
            stock = new LitemallStoreStock();
            stock.setStoreId(storeId);
            stock.setGoodsProductId(goodsProductId);
            stock.setStock(amount);
            stock.setAddTime(LocalDateTime.now());
            stock.setUpdateTime(LocalDateTime.now());
            stock.setDeleted(false);
            return storeStockMapper.insertSelective(stock);
        } else {
            // 如果库存记录存在，更新库存数量
            int newStock = stock.getStock() + amount;
            if (newStock < 0) {
                throw new IllegalArgumentException("库存不能为负数");
            }
            stock.setStock(newStock);
            stock.setUpdateTime(LocalDateTime.now());
            return storeStockMapper.updateByPrimaryKeySelective(stock);
        }
    }

    /**
     * 批量更新库存
     *
     * @param stockList
     * @return
     */
    @Transactional
    public int batchUpdateStock(List<LitemallStoreStock> stockList) {
        int count = 0;
        for (LitemallStoreStock stock : stockList) {
            count += updateStock(stock.getStoreId(), stock.getGoodsProductId(), stock.getStock());
        }
        return count;
    }

    /**
     * 扣减库存
     *
     * @param storeId
     * @param goodsProductId
     * @param amount
     * @return
     */
    @Transactional
    public int deductStock(Integer storeId, Integer goodsProductId, Integer amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("扣减数量必须大于0");
        }
        return updateStock(storeId, goodsProductId, -amount);
    }

    /**
     * 增加库存
     *
     * @param storeId
     * @param goodsProductId
     * @param amount
     * @return
     */
    @Transactional
    public int addStock(Integer storeId, Integer goodsProductId, Integer amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("增加数量必须大于0");
        }
        return updateStock(storeId, goodsProductId, amount);
    }
}