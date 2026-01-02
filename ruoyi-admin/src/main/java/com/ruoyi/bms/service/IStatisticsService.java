package com.ruoyi.bms.service;

import com.ruoyi.bms.domain.*;
import java.util.List;
import java.util.Map;

public interface IStatisticsService {
    List<Map<String, Object>> bookLanguageStat();
    List<Map<String, Object>> bookCatalogStat();
    List<BorrowStatVo> borrowStatByBookName(String bookName,String catalog);
    List<BorrowPeriodStatVo> borrowPeriodStat();
}
