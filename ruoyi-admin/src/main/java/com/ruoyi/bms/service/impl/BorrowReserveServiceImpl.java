package com.ruoyi.bms.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import javax.annotation.Resource;
import com.ruoyi.bms.domain.BorrowReserve;
import com.ruoyi.bms.domain.BookCodeVo;
import com.ruoyi.bms.mapper.BorrowReserveMapper;
import com.ruoyi.bms.service.IBorrowReserveService;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 借还预约Service实现（适配存储过程调用）
 */
@Service
public class BorrowReserveServiceImpl implements IBorrowReserveService {

    @Resource
    private BorrowReserveMapper borrowReserveMapper;

    /**
     * 读者提交借书预约
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String submitBorrowReserve(BorrowReserve borrowReserve) {
        // 1. 校验图书是否存在
        BookCodeVo book = borrowReserveMapper.selectBookByBkCode(borrowReserve.getBkCode());
        if (book == null) {
            return "图书条码号不存在";
        }

        // 2. 填充默认值
        borrowReserve.setReserveType("借书");
        borrowReserve.setReduceMoney(BigDecimal.ZERO); // 借书时减免金额为0
        borrowReserve.setIsLost(0); // 借书时默认不遗失
        borrowReserve.setCreateBy(SecurityUtils.getUsername()); // 创建者为当前登录用户

        // 3. 插入预约记录（状态：待审核）
        int count = borrowReserveMapper.insertBorrowReserve(borrowReserve);
        return count > 0 ? "借书预约提交成功，等待管理员审核" : "预约提交失败";
    }

    /**
     * 读者提交还书预约
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String submitReturnReserve(BorrowReserve borrowReserve) {
        // 1. 校验图书是否存在
        BookCodeVo book = borrowReserveMapper.selectBookByBkCode(borrowReserve.getBkCode());
        if (book == null) {
            return "图书条码号不存在";
        }

        // 2. 填充默认值
        borrowReserve.setReserveType("还书");
        if (borrowReserve.getReduceMoney() == null) {
            borrowReserve.setReduceMoney(BigDecimal.ZERO);
        }
        if (borrowReserve.getIsLost() == null) {
            borrowReserve.setIsLost(0);
        }
        borrowReserve.setCreateBy(SecurityUtils.getUsername());

        // 3. 插入预约记录（状态：待审核）
        int count = borrowReserveMapper.insertBorrowReserve(borrowReserve);
        return count > 0 ? "还书预约提交成功，等待管理员审核" : "预约提交失败";
    }

    /**
     * 分页查询预约列表
     */
    @Override
    public TableDataInfo selectBorrowReservePageList(BorrowReserve borrowReserve) {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        PageHelper.startPage(pageDomain.getPageNum(), pageDomain.getPageSize());
        List<BorrowReserve> list = borrowReserveMapper.selectBorrowReserveList(borrowReserve);
        PageInfo<BorrowReserve> pageInfo = new PageInfo<>(list);

        TableDataInfo dataInfo = new TableDataInfo();
        dataInfo.setCode(200);
        dataInfo.setMsg("查询成功");
        dataInfo.setRows(list);
        dataInfo.setTotal(pageInfo.getTotal());
        return dataInfo;
    }

    /**
     * 管理员审核预约
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String auditBorrowReserve(Long reserveId, String status, Long auditUserId, String auditRemark)
    {
        BorrowReserve reserve = borrowReserveMapper.selectBorrowReserveByReserveId(reserveId);
        if (reserve == null)
            return "预约记录不存在";

        if (!"待审核".equals(reserve.getReserveStatus()))
            return "该预约已审核，无需重复操作";

        // 1. 驳回：只改状态，不执行业务
        if ("驳回".equals(status)) {
            int count = borrowReserveMapper.updateBorrowReserveStatus(reserveId, "驳回", auditUserId, new Date(), auditRemark);
            return count > 0 ? "驳回成功" : "驳回失败";
        }

        // 2. 通过：先执行业务
        if ("通过".equals(status)) {

            if ("借书".equals(reserve.getReserveType())) {
                Map<String, Object> params = new HashMap<>();
                params.put("p_rd_id", reserve.getRdId());
                params.put("p_bk_code", reserve.getBkCode());
                params.put("p_sys_user_id", auditUserId);
                params.put("p_result", null);

                borrowReserveMapper.callProcBookBorrow(params);

                String result = (String) params.get("p_result");
                if (!"借书成功".equals(result))
                    throw new RuntimeException(result);

            } else if ("还书".equals(reserve.getReserveType())) {
                Map<String, Object> params = new HashMap<>();
                params.put("p_bk_code", reserve.getBkCode());
                params.put("p_sys_user_id", auditUserId);
                params.put("p_reduce_money", reserve.getReduceMoney());
                params.put("p_is_lost", reserve.getIsLost());
                params.put("p_result", null);
                params.put("p_actual_punish", null);

                borrowReserveMapper.callProcBookReturn(params);

                String result = (String) params.get("p_result");
                if (!result.startsWith("还书成功"))
                    throw new RuntimeException(result);
            }

            // 3. 业务成功后，再更新状态
            int count = borrowReserveMapper.updateBorrowReserveStatus(reserveId, "通过", auditUserId, new Date(), auditRemark);
            if (count == 0)
                throw new RuntimeException("预约状态更新失败");
            return "审核通过成功";
        }
        return "非法审核状态";
    }
}