package org.linlinjava.litemall.db.dao;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallStore;

public interface LitemallStoreMapper {
    long countByExample(LitemallStore.Example example);
    int deleteByExample(LitemallStore.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallStore record);
    int insertSelective(LitemallStore record);
    LitemallStore selectOneByExample(LitemallStore.Example example);
    LitemallStore selectOneByExampleSelective(@Param("example") LitemallStore.Example example, @Param("selective") LitemallStore.Column ... selective);
    List<LitemallStore> selectByExampleSelective(@Param("example") LitemallStore.Example example, @Param("selective") LitemallStore.Column ... selective);
    List<LitemallStore> selectByExample(LitemallStore.Example example);
    LitemallStore selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallStore record, @Param("example") LitemallStore.Example example);
    int updateByExample(@Param("record") LitemallStore record, @Param("example") LitemallStore.Example example);
    int updateByPrimaryKeySelective(LitemallStore record);
    int updateByPrimaryKey(LitemallStore record);
    int logicalDeleteByPrimaryKey(Integer id);
}