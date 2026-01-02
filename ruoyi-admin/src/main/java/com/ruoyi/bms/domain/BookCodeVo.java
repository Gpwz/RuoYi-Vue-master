package com.ruoyi.bms.domain;

import lombok.Data;

/**
 * 图书条码号-ID映射VO
 */
@Data
public class BookCodeVo {
    private Long bkId; // 图书ID
    private String bkCode; // 图书条码号
    private String bkName; // 图书名称
    private String bkStatus; // 图书状态（在馆/借出等）
}