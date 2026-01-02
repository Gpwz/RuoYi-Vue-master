package com.ruoyi.bms.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 读者信息（关联用户体系）对象 bms_reader
 * 
 * @author ruoyi
 * @date 2025-12-19
 */
public class Reader extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 读者编号/借书证号（主键） */
    private Long rdId;

    /** 关联若依sys_user表的用户ID（外键） */
    @Excel(name = "关联若依sys_user表的用户ID", readConverterExp = "外=键")
    private Long sysUserId;

    /** 读者姓名 */
    @Excel(name = "读者姓名")
    private String rdName;

    /** 性别 */
    @Excel(name = "性别")
    private String rdSex;

    /** 读者类别（外键，关联bms_reader_type.rd_type） */
    @Excel(name = "读者类别", readConverterExp = "外=键，关联bms_reader_type.rd_type")
    private Integer rdType;

    /** 单位/专业/班级 */
    @Excel(name = "单位/专业/班级")
    private String rdDept;

    /** 联系电话（11位手机号） */
    @Excel(name = "联系电话", readConverterExp = "1=1位手机号")
    private String rdPhone;

    /** 电子邮箱 */
    @Excel(name = "电子邮箱")
    private String rdEmail;

    /** 办证日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "办证日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date rdDateReg;

    /** 读者照片（二进制） */
    @Excel(name = "读者照片", readConverterExp = "二=进制")
    private String rdPhoto;

    /** 证件状态 */
    @Excel(name = "证件状态")
    private String rdStatus;

    /** 已借书数量（初始0） */
    @Excel(name = "已借书数量", readConverterExp = "初=始0")
    private Long rdBorrowQty;

    /** 读者登录密码（初始123，可加密存储） */
    @Excel(name = "读者登录密码", readConverterExp = "初=始123，可加密存储")
    private String rdPwd;

    /** 管理角色：0-普通读者，1-借书证管理，2-图书管理，4-借阅管理，8-系统管理（可组合） */
    @Excel(name = "管理角色：0-普通读者，1-借书证管理，2-图书管理，4-借阅管理，8-系统管理", readConverterExp = "可=组合")
    private Long rdAdminRoles;

    public void setRdId(Long rdId) 
    {
        this.rdId = rdId;
    }

    public Long getRdId() 
    {
        return rdId;
    }

    public void setSysUserId(Long sysUserId) 
    {
        this.sysUserId = sysUserId;
    }

    public Long getSysUserId() 
    {
        return sysUserId;
    }

    public void setRdName(String rdName) 
    {
        this.rdName = rdName;
    }

    public String getRdName() 
    {
        return rdName;
    }

    public void setRdSex(String rdSex) 
    {
        this.rdSex = rdSex;
    }

    public String getRdSex() 
    {
        return rdSex;
    }

    public void setRdType(Integer rdType)
    {
        this.rdType = rdType;
    }

    public Integer getRdType()
    {
        return rdType;
    }

    public void setRdDept(String rdDept) 
    {
        this.rdDept = rdDept;
    }

    public String getRdDept() 
    {
        return rdDept;
    }

    public void setRdPhone(String rdPhone) 
    {
        this.rdPhone = rdPhone;
    }

    public String getRdPhone() 
    {
        return rdPhone;
    }

    public void setRdEmail(String rdEmail) 
    {
        this.rdEmail = rdEmail;
    }

    public String getRdEmail() 
    {
        return rdEmail;
    }

    public void setRdDateReg(Date rdDateReg) 
    {
        this.rdDateReg = rdDateReg;
    }

    public Date getRdDateReg() 
    {
        return rdDateReg;
    }

    public void setRdPhoto(String rdPhoto) 
    {
        this.rdPhoto = rdPhoto;
    }

    public String getRdPhoto() 
    {
        return rdPhoto;
    }

    public void setRdStatus(String rdStatus) 
    {
        this.rdStatus = rdStatus;
    }

    public String getRdStatus() 
    {
        return rdStatus;
    }

    public void setRdBorrowQty(Long rdBorrowQty) 
    {
        this.rdBorrowQty = rdBorrowQty;
    }

    public Long getRdBorrowQty() 
    {
        return rdBorrowQty;
    }

    public void setRdPwd(String rdPwd) 
    {
        this.rdPwd = rdPwd;
    }

    public String getRdPwd() 
    {
        return rdPwd;
    }

    public void setRdAdminRoles(Long rdAdminRoles) 
    {
        this.rdAdminRoles = rdAdminRoles;
    }

    public Long getRdAdminRoles() 
    {
        return rdAdminRoles;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("rdId", getRdId())
            .append("sysUserId", getSysUserId())
            .append("rdName", getRdName())
            .append("rdSex", getRdSex())
            .append("rdType", getRdType())
            .append("rdDept", getRdDept())
            .append("rdPhone", getRdPhone())
            .append("rdEmail", getRdEmail())
            .append("rdDateReg", getRdDateReg())
            .append("rdPhoto", getRdPhoto())
            .append("rdStatus", getRdStatus())
            .append("rdBorrowQty", getRdBorrowQty())
            .append("rdPwd", getRdPwd())
            .append("rdAdminRoles", getRdAdminRoles())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
