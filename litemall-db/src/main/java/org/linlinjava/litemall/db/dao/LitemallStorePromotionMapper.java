package org.linlinjava.litemall.db.dao;

import java.time.LocalDateTime;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallStorePromotion;

public interface LitemallStorePromotionMapper {
    long countByExample(LitemallStorePromotion.Example example);
    int deleteByExample(LitemallStorePromotion.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallStorePromotion record);
    int insertSelective(LitemallStorePromotion record);
    LitemallStorePromotion selectOneByExample(LitemallStorePromotion.Example example);
    LitemallStorePromotion selectOneByExampleSelective(@Param("example") LitemallStorePromotion.Example example, @Param("selective") LitemallStorePromotion.Column ... selective);
    List<LitemallStorePromotion> selectByExampleSelective(@Param("example") LitemallStorePromotion.Example example, @Param("selective") LitemallStorePromotion.Column ... selective);
    List<LitemallStorePromotion> selectByExample(LitemallStorePromotion.Example example);
    LitemallStorePromotion selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallStorePromotion record, @Param("example") LitemallStorePromotion.Example example);
    int updateByExample(@Param("record") LitemallStorePromotion record, @Param("example") LitemallStorePromotion.Example example);
    int updateByPrimaryKeySelective(LitemallStorePromotion record);
    int updateByPrimaryKey(LitemallStorePromotion record);
    int logicalDeleteByPrimaryKey(Integer id);
    List<LitemallStorePromotion> selectByStoreIdAndStatus(@Param("storeId") Integer storeId, @Param("status") Boolean status);
    List<LitemallStorePromotion> selectByStoreIdAndTimeRange(@Param("storeId") Integer storeId, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}