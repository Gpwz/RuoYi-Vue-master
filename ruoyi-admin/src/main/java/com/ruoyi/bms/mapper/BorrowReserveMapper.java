package com.ruoyi.bms.mapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.bms.domain.BorrowReserve;
import com.ruoyi.bms.domain.BookCodeVo;

/**
 * 借还预约Mapper（适配现有SQL表和存储过程）
 */
@Mapper
public interface BorrowReserveMapper {
    /**
     * 新增预约记录（读者提交预约）
     */
    int insertBorrowReserve(BorrowReserve borrowReserve);

    /**
     * 查询预约列表（管理员审核用）
     */
    List<BorrowReserve> selectBorrowReserveList(BorrowReserve borrowReserve);

    /**
     * 根据预约ID查询详情
     */
    BorrowReserve selectBorrowReserveByReserveId(Long reserveId);

    /**
     * 更新预约审核状态
     */
    int updateBorrowReserveStatus(@Param("reserveId") Long reserveId,
                                  @Param("reserveStatus") String reserveStatus,
                                  @Param("auditUserId") Long auditUserId,
                                  @Param("auditDate") Date auditDate,
                                  @Param("auditRemark") String auditRemark);

    /**
     * 根据图书条码号查询图书ID和状态（用于调用存储过程前校验）
     */
    BookCodeVo selectBookByBkCode(String bkCode);
    void callProcBookBorrow(Map<String, Object> params);
    void callProcBookReturn(Map<String, Object> params);

}