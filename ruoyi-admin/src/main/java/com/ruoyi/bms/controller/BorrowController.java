package com.ruoyi.bms.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import com.ruoyi.bms.domain.BorrowReserve;
import com.ruoyi.bms.service.IBorrowReserveService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 借阅事务管理控制器（仅借阅管理员和admin可访问）
 */
@RestController
@RequestMapping("/bms/borrow")
public class BorrowController extends BaseController {

    @Resource
    private IBorrowReserveService borrowReserveService;

    /**
     * 查询预约列表（分页）
     */
    @PreAuthorize("@ss.hasPermi('bms:borrow:manage')")
    @GetMapping("/list")
    public TableDataInfo list(BorrowReserve borrowReserve) {
        return borrowReserveService.selectBorrowReservePageList(borrowReserve);
    }

    /**
     * 审核预约
     */
    @PreAuthorize("@ss.hasPermi('bms:borrow:manage')")
    @PostMapping("/audit")
    public AjaxResult audit(@RequestParam Long reserveId,
                            @RequestParam String status,
                            @RequestParam String auditRemark) {
        String msg = borrowReserveService.auditBorrowReserve(reserveId, status, getUserId(), auditRemark);
        return AjaxResult.success(msg);
    }
}