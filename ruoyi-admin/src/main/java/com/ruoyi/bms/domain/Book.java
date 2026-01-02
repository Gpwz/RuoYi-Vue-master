package com.ruoyi.bms.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 图书信息对象 bms_book
 *
 * @author ruoyi
 * @date 2025-12-20
 */
public class Book extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 图书序号（自增主键） */
    private Long bkId;

    /** 图书编号/条码号（业务唯一标识） */
    @Excel(name = "图书条码号")
    private String bkCode;

    /** 书名 */
    @Excel(name = "书名")
    private String bkName;

    /** 作者 */
    @Excel(name = "作者")
    private String bkAuthor;

    /** 出版社 */
    @Excel(name = "出版社")
    private String bkPress;

    /** 出版日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出版日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date bkDatePress;

    /** ISBN书号 */
    @Excel(name = "ISBN书号")
    private String bkIsbn;

    /** 分类号（如TP311.13） */
    @Excel(name = "分类号")
    private String bkCatalog;

    /** 语言：0-中文，1-英文，2-日文，3-俄文，4-德文，5-法文 */
    @Excel(name = "语言", readConverterExp = "0=中文,1=英文,2=日文,3=俄文,4=德文,5=法文")
    private Integer bkLanguage;

    /** 页数 */
    @Excel(name = "页数")
    private Integer bkPages;

    /** 单价（如59.5） */
    @Excel(name = "单价")
    private BigDecimal bkPrice;

    /** 入馆日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入馆日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date bkDateIn;

    /** 内容简介 */
    @Excel(name = "内容简介")
    private String bkBrief;

    /** 图书封面（二进制） */
    @Excel(name = "图书封面")
    private String bkCover;

    /** 图书状态：在馆/借出/遗失/变卖/销毁 */
    @Excel(name = "图书状态")
    private String bkStatus;

    public void setBkId(Long bkId)
    {
        this.bkId = bkId;
    }

    public Long getBkId()
    {
        return bkId;
    }

    public void setBkCode(String bkCode)
    {
        this.bkCode = bkCode;
    }

    public String getBkCode()
    {
        return bkCode;
    }

    public void setBkName(String bkName)
    {
        this.bkName = bkName;
    }

    public String getBkName()
    {
        return bkName;
    }

    public void setBkAuthor(String bkAuthor)
    {
        this.bkAuthor = bkAuthor;
    }

    public String getBkAuthor()
    {
        return bkAuthor;
    }

    public void setBkPress(String bkPress)
    {
        this.bkPress = bkPress;
    }

    public String getBkPress()
    {
        return bkPress;
    }

    public void setBkDatePress(Date bkDatePress)
    {
        this.bkDatePress = bkDatePress;
    }

    public Date getBkDatePress()
    {
        return bkDatePress;
    }

    public void setBkIsbn(String bkIsbn)
    {
        this.bkIsbn = bkIsbn;
    }

    public String getBkIsbn()
    {
        return bkIsbn;
    }

    public void setBkCatalog(String bkCatalog)
    {
        this.bkCatalog = bkCatalog;
    }

    public String getBkCatalog()
    {
        return bkCatalog;
    }

    public void setBkLanguage(Integer bkLanguage)
    {
        this.bkLanguage = bkLanguage;
    }

    public Integer getBkLanguage()
    {
        return bkLanguage;
    }

    public void setBkPages(Integer bkPages)
    {
        this.bkPages = bkPages;
    }

    public Integer getBkPages()
    {
        return bkPages;
    }

    public void setBkPrice(BigDecimal bkPrice)
    {
        this.bkPrice = bkPrice;
    }

    public BigDecimal getBkPrice()
    {
        return bkPrice;
    }

    public void setBkDateIn(Date bkDateIn)
    {
        this.bkDateIn = bkDateIn;
    }

    public Date getBkDateIn()
    {
        return bkDateIn;
    }

    public void setBkBrief(String bkBrief)
    {
        this.bkBrief = bkBrief;
    }

    public String getBkBrief()
    {
        return bkBrief;
    }

    public void setBkCover(String bkCover)
    {
        this.bkCover = bkCover;
    }

    public String getBkCover()
    {
        return bkCover;
    }

    public void setBkStatus(String bkStatus)
    {
        this.bkStatus = bkStatus;
    }

    public String getBkStatus()
    {
        return bkStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("bkId", getBkId())
                .append("bkCode", getBkCode())
                .append("bkName", getBkName())
                .append("bkAuthor", getBkAuthor())
                .append("bkPress", getBkPress())
                .append("bkDatePress", getBkDatePress())
                .append("bkIsbn", getBkIsbn())
                .append("bkCatalog", getBkCatalog())
                .append("bkLanguage", getBkLanguage())
                .append("bkPages", getBkPages())
                .append("bkPrice", getBkPrice())
                .append("bkDateIn", getBkDateIn())
                .append("bkBrief", getBkBrief())
                .append("bkCover", getBkCover())
                .append("bkStatus", getBkStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}