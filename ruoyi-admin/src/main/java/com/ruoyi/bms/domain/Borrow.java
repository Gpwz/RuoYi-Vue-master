package com.ruoyi.bms.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 借阅记录（含罚款与续借信息）对象 bms_borrow
 * 
 * @author ruoyi
 * &#064;date  2025-12-19
 */
public class Borrow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 借阅顺序号（自增主键） */
    private Long borrowId;

    /** 读者编号（外键，关联bms_reader.rd_id） */
    @Excel(name = "读者编号", readConverterExp = "外=键，关联bms_reader.rd_id")
    private Long rdId;

    /** 图书序号（外键，关联bms_book.bk_id） */
    @Excel(name = "图书序号", readConverterExp = "外=键，关联bms_book.bk_id")
    private Long bkId;

    /** 操作人ID（外键，关联若依sys_user.user_id） */
    @Excel(name = "操作人ID", readConverterExp = "外=键，关联若依sys_user.user_id")
    private Long sysUserId;

    /** 续借次数（初始0） */
    @Excel(name = "续借次数", readConverterExp = "初=始0")
    private Long ldContinueTimes;

    /** 借书日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "借书日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ldDateOut;

    /** 应还日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "应还日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ldDateRetPlan;

    /** 实际还书日期（NULL表示未还） */
    @Excel(name = "实际还书日期", readConverterExp = "N=ULL表示未还")
    private Date ldDateRetAct;

    /** 超期天数（初始0） */
    @Excel(name = "超期天数", readConverterExp = "初=始0")
    private Long ldOverDay;

    /** 应罚款金额（超期金额） */
    @Excel(name = "应罚款金额", readConverterExp = "超=期金额")
    private BigDecimal ldOverMoney;

    /** 实际罚款金额（可减免） */
    @Excel(name = "实际罚款金额", readConverterExp = "可=减免")
    private BigDecimal ldPunishMoney;

    /** 是否已还：0-未还，1-已还 */
    @Excel(name = "是否已还：0-未还，1-已还")
    private Integer lsHasReturn;

    /** 借书操作员（外键，关联若依sys_user.username） */
    @Excel(name = "借书操作员", readConverterExp = "外=键，关联若依sys_user.username")
    private String operatorBorrow;

    /** 还书操作员（外键，关联若依sys_user.username） */
    @Excel(name = "还书操作员", readConverterExp = "外=键，关联若依sys_user.username")
    private String operatorReturn;

    public void setBorrowId(Long borrowId) 
    {
        this.borrowId = borrowId;
    }

    public Long getBorrowId() 
    {
        return borrowId;
    }

    public void setRdId(Long rdId) 
    {
        this.rdId = rdId;
    }

    public Long getRdId() 
    {
        return rdId;
    }

    public void setBkId(Long bkId) 
    {
        this.bkId = bkId;
    }

    public Long getBkId() 
    {
        return bkId;
    }

    public void setSysUserId(Long sysUserId) 
    {
        this.sysUserId = sysUserId;
    }

    public Long getSysUserId() 
    {
        return sysUserId;
    }

    public void setLdContinueTimes(Long ldContinueTimes) 
    {
        this.ldContinueTimes = ldContinueTimes;
    }

    public Long getLdContinueTimes() 
    {
        return ldContinueTimes;
    }

    public void setLdDateOut(Date ldDateOut) 
    {
        this.ldDateOut = ldDateOut;
    }

    public Date getLdDateOut() 
    {
        return ldDateOut;
    }

    public void setLdDateRetPlan(Date ldDateRetPlan) 
    {
        this.ldDateRetPlan = ldDateRetPlan;
    }

    public Date getLdDateRetPlan() 
    {
        return ldDateRetPlan;
    }

    public void setLdDateRetAct(Date ldDateRetAct) 
    {
        this.ldDateRetAct = ldDateRetAct;
    }

    public Date getLdDateRetAct() 
    {
        return ldDateRetAct;
    }

    public void setLdOverDay(Long ldOverDay) 
    {
        this.ldOverDay = ldOverDay;
    }

    public Long getLdOverDay() 
    {
        return ldOverDay;
    }

    public void setLdOverMoney(BigDecimal ldOverMoney) 
    {
        this.ldOverMoney = ldOverMoney;
    }

    public BigDecimal getLdOverMoney() 
    {
        return ldOverMoney;
    }

    public void setLdPunishMoney(BigDecimal ldPunishMoney) 
    {
        this.ldPunishMoney = ldPunishMoney;
    }

    public BigDecimal getLdPunishMoney() 
    {
        return ldPunishMoney;
    }

    public void setLsHasReturn(Integer lsHasReturn) 
    {
        this.lsHasReturn = lsHasReturn;
    }

    public Integer getLsHasReturn() 
    {
        return lsHasReturn;
    }

    public void setOperatorBorrow(String operatorBorrow) 
    {
        this.operatorBorrow = operatorBorrow;
    }

    public String getOperatorBorrow() 
    {
        return operatorBorrow;
    }

    public void setOperatorReturn(String operatorReturn) 
    {
        this.operatorReturn = operatorReturn;
    }

    public String getOperatorReturn() 
    {
        return operatorReturn;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("borrowId", getBorrowId())
            .append("rdId", getRdId())
            .append("bkId", getBkId())
            .append("sysUserId", getSysUserId())
            .append("ldContinueTimes", getLdContinueTimes())
            .append("ldDateOut", getLdDateOut())
            .append("ldDateRetPlan", getLdDateRetPlan())
            .append("ldDateRetAct", getLdDateRetAct())
            .append("ldOverDay", getLdOverDay())
            .append("ldOverMoney", getLdOverMoney())
            .append("ldPunishMoney", getLdPunishMoney())
            .append("lsHasReturn", getLsHasReturn())
            .append("operatorBorrow", getOperatorBorrow())
            .append("operatorReturn", getOperatorReturn())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
