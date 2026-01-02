package com.ruoyi.bms.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.bms.mapper.BorrowMapper;
import com.ruoyi.bms.domain.Borrow;
import com.ruoyi.bms.service.IBorrowService;

/**
 * 借阅记录（含罚款与续借信息）Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-19
 */
@Service
public class BorrowServiceImpl implements IBorrowService 
{
    @Autowired
    private BorrowMapper borrowMapper;

    /**
     * 查询借阅记录（含罚款与续借信息）
     * 
     * @param borrowId 借阅记录（含罚款与续借信息）主键
     * @return 借阅记录（含罚款与续借信息）
     */
    @Override
    public Borrow selectBorrowByBorrowId(Long borrowId)
    {
        return borrowMapper.selectBorrowByBorrowId(borrowId);
    }

    /**
     * 查询借阅记录（含罚款与续借信息）列表
     * 
     * @param borrow 借阅记录（含罚款与续借信息）
     * @return 借阅记录（含罚款与续借信息）
     */
    @Override
    public List<Borrow> selectBorrowList(Borrow borrow)
    {
        return borrowMapper.selectBorrowList(borrow);
    }

    /**
     * 新增借阅记录（含罚款与续借信息）
     * 
     * @param borrow 借阅记录（含罚款与续借信息）
     * @return 结果
     */
    @Override
    public int insertBorrow(Borrow borrow)
    {
        borrow.setCreateTime(DateUtils.getNowDate());
        return borrowMapper.insertBorrow(borrow);
    }

    /**
     * 修改借阅记录（含罚款与续借信息）
     * 
     * @param borrow 借阅记录（含罚款与续借信息）
     * @return 结果
     */
    @Override
    public int updateBorrow(Borrow borrow)
    {
        borrow.setUpdateTime(DateUtils.getNowDate());
        return borrowMapper.updateBorrow(borrow);
    }

    /**
     * 批量删除借阅记录（含罚款与续借信息）
     * 
     * @param borrowIds 需要删除的借阅记录（含罚款与续借信息）主键
     * @return 结果
     */
    @Override
    public int deleteBorrowByBorrowIds(Long[] borrowIds)
    {
        return borrowMapper.deleteBorrowByBorrowIds(borrowIds);
    }

    /**
     * 删除借阅记录（含罚款与续借信息）信息
     * 
     * @param borrowId 借阅记录（含罚款与续借信息）主键
     * @return 结果
     */
    @Override
    public int deleteBorrowByBorrowId(Long borrowId)
    {
        return borrowMapper.deleteBorrowByBorrowId(borrowId);
    }
}
