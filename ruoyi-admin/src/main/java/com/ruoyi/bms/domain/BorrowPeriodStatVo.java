package com.ruoyi.bms.domain;

import lombok.Data;

@Data
public class BorrowPeriodStatVo {
    private String period;
    private Integer borrowCount;
    private Integer returnCount;
}

