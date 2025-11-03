package org.linlinjava.litemall.db.dao;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallStoreStaff;

public interface LitemallStoreStaffMapper {
    long countByExample(LitemallStoreStaff.Example example);
    int deleteByExample(LitemallStoreStaff.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallStoreStaff record);
    int insertSelective(LitemallStoreStaff record);
    LitemallStoreStaff selectOneByExample(LitemallStoreStaff.Example example);
    LitemallStoreStaff selectOneByExampleSelective(@Param("example") LitemallStoreStaff.Example example, @Param("selective") LitemallStoreStaff.Column ... selective);
    List<LitemallStoreStaff> selectByExampleSelective(@Param("example") LitemallStoreStaff.Example example, @Param("selective") LitemallStoreStaff.Column ... selective);
    List<LitemallStoreStaff> selectByExample(LitemallStoreStaff.Example example);
    LitemallStoreStaff selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallStoreStaff record, @Param("example") LitemallStoreStaff.Example example);
    int updateByExample(@Param("record") LitemallStoreStaff record, @Param("example") LitemallStoreStaff.Example example);
    int updateByPrimaryKeySelective(LitemallStoreStaff record);
    int updateByPrimaryKey(LitemallStoreStaff record);
    int logicalDeleteByPrimaryKey(Integer id);
}