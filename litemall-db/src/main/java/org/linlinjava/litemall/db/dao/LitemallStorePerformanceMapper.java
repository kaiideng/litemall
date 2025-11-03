package org.linlinjava.litemall.db.dao;

import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallStorePerformance;

public interface LitemallStorePerformanceMapper {
    long countByExample(LitemallStorePerformance.Example example);
    int deleteByExample(LitemallStorePerformance.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallStorePerformance record);
    int insertSelective(LitemallStorePerformance record);
    LitemallStorePerformance selectOneByExample(LitemallStorePerformance.Example example);
    LitemallStorePerformance selectOneByExampleSelective(@Param("example") LitemallStorePerformance.Example example, @Param("selective") LitemallStorePerformance.Column ... selective);
    List<LitemallStorePerformance> selectByExampleSelective(@Param("example") LitemallStorePerformance.Example example, @Param("selective") LitemallStorePerformance.Column ... selective);
    List<LitemallStorePerformance> selectByExample(LitemallStorePerformance.Example example);
    LitemallStorePerformance selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallStorePerformance record, @Param("example") LitemallStorePerformance.Example example);
    int updateByExample(@Param("record") LitemallStorePerformance record, @Param("example") LitemallStorePerformance.Example example);
    int updateByPrimaryKeySelective(LitemallStorePerformance record);
    int updateByPrimaryKey(LitemallStorePerformance record);
    int logicalDeleteByPrimaryKey(Integer id);
    List<LitemallStorePerformance> selectByStoreIdAndDateRange(@Param("storeId") Integer storeId, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}