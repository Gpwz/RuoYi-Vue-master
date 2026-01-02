package com.ruoyi.bms.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import com.ruoyi.bms.domain.BorrowReserve;
import com.ruoyi.bms.service.IBorrowReserveService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 读者事务预约控制器（所有用户可访问）
 */
@RestController
@RequestMapping("/bms/appointment")
public class BorrowReserveController extends BaseController {

    @Resource
    private IBorrowReserveService borrowReserveService;

    /**
     * 提交借书预约
     */
    @PostMapping("/borrow")
    public AjaxResult submitBorrow(@RequestBody BorrowReserve borrowReserve) {
        String msg = borrowReserveService.submitBorrowReserve(borrowReserve);
        return AjaxResult.success(msg);
    }

    /**
     * 提交还书预约
     */
    @PostMapping("/return")
    public AjaxResult submitReturn(@RequestBody BorrowReserve borrowReserve) {
        String msg = borrowReserveService.submitReturnReserve(borrowReserve);
        return AjaxResult.success(msg);
    }
}