package org.linlinjava.litemall.db.dao;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallStoreStock;

public interface LitemallStoreStockMapper {
    long countByExample(LitemallStoreStock.Example example);
    int deleteByExample(LitemallStoreStock.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallStoreStock record);
    int insertSelective(LitemallStoreStock record);
    LitemallStoreStock selectOneByExample(LitemallStoreStock.Example example);
    LitemallStoreStock selectOneByExampleSelective(@Param("example") LitemallStoreStock.Example example, @Param("selective") LitemallStoreStock.Column ... selective);
    List<LitemallStoreStock> selectByExampleSelective(@Param("example") LitemallStoreStock.Example example, @Param("selective") LitemallStoreStock.Column ... selective);
    List<LitemallStoreStock> selectByExample(LitemallStoreStock.Example example);
    LitemallStoreStock selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallStoreStock record, @Param("example") LitemallStoreStock.Example example);
    int updateByExample(@Param("record") LitemallStoreStock record, @Param("example") LitemallStoreStock.Example example);
    int updateByPrimaryKeySelective(LitemallStoreStock record);
    int updateByPrimaryKey(LitemallStoreStock record);
    int logicalDeleteByPrimaryKey(Integer id);
    int updateStock(@Param("storeId") Integer storeId, @Param("goodsProductId") Integer goodsProductId, @Param("amount") Integer amount);
}