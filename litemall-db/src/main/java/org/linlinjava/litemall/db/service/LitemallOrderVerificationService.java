package org.linlinjava.litemall.db.service;

import org.linlinjava.litemall.db.dao.LitemallOrderVerificationMapper;
import org.linlinjava.litemall.db.domain.LitemallOrderVerification;
import org.linlinjava.litemall.db.domain.LitemallOrderVerification.Column;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class LitemallOrderVerificationService {
    Column[] columns = new Column[]{Column.id, Column.orderId, Column.storeId, Column.staffId, Column.verificationCode, Column.verificationTime};
    @Resource
    private LitemallOrderVerificationMapper orderVerificationMapper;
    @Resource
    private LitemallOrderService orderService;

    /**
     * 生成订单核销码
     *
     * @param orderId
     * @param storeId
     * @return
     */
    public LitemallOrderVerification generateVerificationCode(Integer orderId, Integer storeId) {
        LitemallOrderVerification verification = new LitemallOrderVerification();
        verification.setOrderId(orderId);
        verification.setStoreId(storeId);
        verification.setVerificationCode(generateRandomCode());
        verification.setAddTime(LocalDateTime.now());
        verification.setUpdateTime(LocalDateTime.now());
        verification.setDeleted(false);
        orderVerificationMapper.insertSelective(verification);
        return verification;
    }

    /**
     * 生成随机核销码
     *
     * @return
     */
    private String generateRandomCode() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    /**
     * 根据核销码查询核销记录
     *
     * @param verificationCode
     * @return
     */
    public LitemallOrderVerification findByVerificationCode(String verificationCode) {
        LitemallOrderVerification.Example example = new LitemallOrderVerification.Example();
        example.or().andVerificationCodeEqualTo(verificationCode).andDeletedEqualTo(false);
        return orderVerificationMapper.selectOneByExampleSelective(example, columns);
    }

    /**
     * 根据订单ID查询核销记录
     *
     * @param orderId
     * @return
     */
    public LitemallOrderVerification findByOrderId(Integer orderId) {
        LitemallOrderVerification.Example example = new LitemallOrderVerification.Example();
        example.or().andOrderIdEqualTo(orderId).andDeletedEqualTo(false);
        return orderVerificationMapper.selectOneByExampleSelective(example, columns);
    }

    /**
     * 核销订单
     *
     * @param verificationCode
     * @param staffId
     * @return
     */
    @Transactional
    public boolean verifyOrder(String verificationCode, Integer staffId) {
        LitemallOrderVerification verification = findByVerificationCode(verificationCode);
        if (verification == null) {
            return false;
        }

        // 检查订单是否已核销
        if (verification.getVerificationTime() != null) {
            return false;
        }

        // 核销订单
        verification.setStaffId(staffId);
        verification.setVerificationTime(LocalDateTime.now());
        verification.setUpdateTime(LocalDateTime.now());
        orderVerificationMapper.updateByPrimaryKeySelective(verification);

        // 更新订单状态
        return orderService.updateOrderStatus(verification.getOrderId(), (short) 401);
    }

    /**
     * 获取门店的核销记录
     *
     * @param storeId
     * @param offset
     * @param limit
     * @return
     */
    public List<LitemallOrderVerification> getVerificationRecords(Integer storeId, Integer offset, Integer limit) {
        LitemallOrderVerification.Example example = new LitemallOrderVerification.Example();
        example.or().andStoreIdEqualTo(storeId).andDeletedEqualTo(false);
        example.setOrderByClause("verification_time desc");

        if (offset != null && limit != null) {
            com.github.pagehelper.PageHelper.startPage(offset, limit);
        }

        return orderVerificationMapper.selectByExampleSelective(example, columns);
    }
}