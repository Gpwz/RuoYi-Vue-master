package com.ruoyi.bms.service;

import java.util.List;
import com.ruoyi.bms.domain.BorrowReserve;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 借还预约Service接口
 */
public interface IBorrowReserveService {
    /**
     * 读者提交借书预约
     */
    String submitBorrowReserve(BorrowReserve borrowReserve);

    /**
     * 读者提交还书预约
     */
    String submitReturnReserve(BorrowReserve borrowReserve);

    /**
     * 管理员查询预约列表（分页）
     */
    TableDataInfo selectBorrowReservePageList(BorrowReserve borrowReserve);

    /**
     * 管理员审核预约（通过/驳回）
     */
    String auditBorrowReserve(Long reserveId, String status, Long auditUserId, String auditRemark);
}