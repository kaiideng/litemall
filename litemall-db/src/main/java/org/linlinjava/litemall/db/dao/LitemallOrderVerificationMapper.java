package org.linlinjava.litemall.db.dao;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.linlinjava.litemall.db.domain.LitemallOrderVerification;

public interface LitemallOrderVerificationMapper {
    long countByExample(LitemallOrderVerification.Example example);
    int deleteByExample(LitemallOrderVerification.Example example);
    int deleteByPrimaryKey(Integer id);
    int insert(LitemallOrderVerification record);
    int insertSelective(LitemallOrderVerification record);
    LitemallOrderVerification selectOneByExample(LitemallOrderVerification.Example example);
    LitemallOrderVerification selectOneByExampleSelective(@Param("example") LitemallOrderVerification.Example example, @Param("selective") LitemallOrderVerification.Column ... selective);
    List<LitemallOrderVerification> selectByExampleSelective(@Param("example") LitemallOrderVerification.Example example, @Param("selective") LitemallOrderVerification.Column ... selective);
    List<LitemallOrderVerification> selectByExample(LitemallOrderVerification.Example example);
    LitemallOrderVerification selectByPrimaryKey(Integer id);
    int updateByExampleSelective(@Param("record") LitemallOrderVerification record, @Param("example") LitemallOrderVerification.Example example);
    int updateByExample(@Param("record") LitemallOrderVerification record, @Param("example") LitemallOrderVerification.Example example);
    int updateByPrimaryKeySelective(LitemallOrderVerification record);
    int updateByPrimaryKey(LitemallOrderVerification record);
    int logicalDeleteByPrimaryKey(Integer id);
}