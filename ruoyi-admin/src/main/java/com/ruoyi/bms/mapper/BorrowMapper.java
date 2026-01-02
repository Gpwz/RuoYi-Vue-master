package com.ruoyi.bms.mapper;

import java.util.List;
import com.ruoyi.bms.domain.Borrow;

/**
 * 借阅记录（含罚款与续借信息）Mapper接口
 * 
 * @author ruoyi
 * &#064;date  2025-12-19
 */
public interface BorrowMapper 
{
    /**
     * 查询借阅记录（含罚款与续借信息）
     * 
     * @param borrowId 借阅记录（含罚款与续借信息）主键
     * @return 借阅记录（含罚款与续借信息）
     */
    public Borrow selectBorrowByBorrowId(Long borrowId);

    /**
     * 查询借阅记录（含罚款与续借信息）列表
     * 
     * @param borrow 借阅记录（含罚款与续借信息）
     * @return 借阅记录（含罚款与续借信息）集合
     */
    public List<Borrow> selectBorrowList(Borrow borrow);

    /**
     * 新增借阅记录（含罚款与续借信息）
     * 
     * @param borrow 借阅记录（含罚款与续借信息）
     * @return 结果
     */
    public int insertBorrow(Borrow borrow);

    /**
     * 修改借阅记录（含罚款与续借信息）
     * 
     * @param borrow 借阅记录（含罚款与续借信息）
     * @return 结果
     */
    public int updateBorrow(Borrow borrow);

    /**
     * 删除借阅记录（含罚款与续借信息）
     * 
     * @param borrowId 借阅记录（含罚款与续借信息）主键
     * @return 结果
     */
    public int deleteBorrowByBorrowId(Long borrowId);

    /**
     * 批量删除借阅记录（含罚款与续借信息）
     * 
     * @param borrowIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBorrowByBorrowIds(Long[] borrowIds);
}
