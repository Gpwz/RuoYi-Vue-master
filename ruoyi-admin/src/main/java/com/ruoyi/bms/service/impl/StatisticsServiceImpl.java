package com.ruoyi.bms.service.impl;

import com.ruoyi.bms.domain.*;
import com.ruoyi.bms.mapper.StatisticsMapper;
import com.ruoyi.bms.service.IStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class StatisticsServiceImpl implements IStatisticsService {

    @Resource
    private StatisticsMapper statisticsMapper;

    @Override
    public List<Map<String, Object>> bookLanguageStat() {
        return statisticsMapper.selectBookLanguageStat();
    }

    @Override
    public List<Map<String, Object>> bookCatalogStat() {
        return statisticsMapper.selectBookCatalogStat();
    }

    @Override
    public List<BorrowStatVo> borrowStatByBookName(String bookName,String catalog) {
        return statisticsMapper.selectBorrowStatByBookName(bookName,catalog);
    }

    @Override
    public List<BorrowPeriodStatVo> borrowPeriodStat() {
        return statisticsMapper.selectBorrowPeriodStat();
    }
}
