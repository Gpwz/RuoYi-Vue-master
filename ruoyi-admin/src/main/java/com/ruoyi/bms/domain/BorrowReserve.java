package com.ruoyi.bms.domain;

import java.math.BigDecimal;
import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 借还预约对象 bms_borrow_reserve
 * 完全映射数据库表结构
 */
public class BorrowReserve extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 预约ID（主键） */
    private Long reserveId;

    /** 读者编号（关联bms_reader.rd_id） */
    private Long rdId;

    /** 图书条码号（关联bms_book.bk_code） */
    private String bkCode;

    /** 预约类型：借书/还书 */
    private String reserveType;

    /** 还书时的罚款减免金额（借书时默认为0） */
    private BigDecimal reduceMoney;

    /** 还书时是否遗失（0=正常，1=遗失；借书时默认为0） */
    private Integer isLost;

    /** 预约状态：待审核/通过/驳回 */
    private String reserveStatus;

    /** 预约说明（读者填写） */
    private String reason;

    /** 审核备注（管理员填写） */
    private String auditRemark;

    /** 预约提交日期 */
    private Date reserveDate;

    /** 审核日期 */
    private Date auditDate;

    /** 审核人ID（关联sys_user.user_id） */
    private Long auditUserId;

    // 扩展字段（用于前端显示）
    private String rdName; // 读者姓名
    private String bkName; // 图书名称
    private String auditUserName; // 审核人姓名

    // getter/setter方法
    public Long getReserveId() { return reserveId; }
    public void setReserveId(Long reserveId) { this.reserveId = reserveId; }
    public Long getRdId() { return rdId; }
    public void setRdId(Long rdId) { this.rdId = rdId; }
    public String getBkCode() { return bkCode; }
    public void setBkCode(String bkCode) { this.bkCode = bkCode; }
    public String getReserveType() { return reserveType; }
    public void setReserveType(String reserveType) { this.reserveType = reserveType; }
    public BigDecimal getReduceMoney() { return reduceMoney; }
    public void setReduceMoney(BigDecimal reduceMoney) { this.reduceMoney = reduceMoney; }
    public Integer getIsLost() { return isLost; }
    public void setIsLost(Integer isLost) { this.isLost = isLost; }
    public String getReserveStatus() { return reserveStatus; }
    public void setReserveStatus(String reserveStatus) { this.reserveStatus = reserveStatus; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getAuditRemark() { return auditRemark; }
    public void setAuditRemark(String auditRemark) { this.auditRemark = auditRemark; }
    public Date getReserveDate() { return reserveDate; }
    public void setReserveDate(Date reserveDate) { this.reserveDate = reserveDate; }
    public Date getAuditDate() { return auditDate; }
    public void setAuditDate(Date auditDate) { this.auditDate = auditDate; }
    public Long getAuditUserId() { return auditUserId; }
    public void setAuditUserId(Long auditUserId) { this.auditUserId = auditUserId; }
    public String getRdName() { return rdName; }
    public void setRdName(String rdName) { this.rdName = rdName; }
    public String getBkName() { return bkName; }
    public void setBkName(String bkName) { this.bkName = bkName; }
    public String getAuditUserName() { return auditUserName; }
    public void setAuditUserName(String auditUserName) { this.auditUserName = auditUserName; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("reserveId", getReserveId())
                .append("rdId", getRdId())
                .append("bkCode", getBkCode())
                .append("reserveType", getReserveType())
                .append("reduceMoney", getReduceMoney())
                .append("isLost", getIsLost())
                .append("reserveStatus", getReserveStatus())
                .append("reason", getReason())
                .append("auditRemark", getAuditRemark())
                .append("reserveDate", getReserveDate())
                .append("auditDate", getAuditDate())
                .append("auditUserId", getAuditUserId())
                .toString();
    }
}