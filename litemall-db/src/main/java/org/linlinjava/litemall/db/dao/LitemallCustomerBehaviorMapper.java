package org.linlinjava.litemall.db.dao;

import java.time.LocalDateTime;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallCustomerBehavior;

public interface LitemallCustomerBehaviorMapper {
    long countByExample(LitemallCustomerBehavior.Example example);
    int deleteByExample(LitemallCustomerBehavior.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallCustomerBehavior record);
    int insertSelective(LitemallCustomerBehavior record);
    LitemallCustomerBehavior selectOneByExample(LitemallCustomerBehavior.Example example);
    LitemallCustomerBehavior selectOneByExampleSelective(@Param("example") LitemallCustomerBehavior.Example example, @Param("selective") LitemallCustomerBehavior.Column ... selective);
    List<LitemallCustomerBehavior> selectByExampleSelective(@Param("example") LitemallCustomerBehavior.Example example, @Param("selective") LitemallCustomerBehavior.Column ... selective);
    List<LitemallCustomerBehavior> selectByExample(LitemallCustomerBehavior.Example example);
    LitemallCustomerBehavior selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallCustomerBehavior record, @Param("example") LitemallCustomerBehavior.Example example);
    int updateByExample(@Param("record") LitemallCustomerBehavior record, @Param("example") LitemallCustomerBehavior.Example example);
    int updateByPrimaryKeySelective(LitemallCustomerBehavior record);
    int updateByPrimaryKey(LitemallCustomerBehavior record);
    int logicalDeleteByPrimaryKey(Integer id);
    List<LitemallCustomerBehavior> selectByUserIdAndStoreId(@Param("userId") Integer userId, @Param("storeId") Integer storeId);
    List<LitemallCustomerBehavior> selectByStoreIdAndBehaviorType(@Param("storeId") Integer storeId, @Param("behaviorType") String behaviorType);
    List<LitemallCustomerBehavior> selectByStoreIdAndTimeRange(@Param("storeId") Integer storeId, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}