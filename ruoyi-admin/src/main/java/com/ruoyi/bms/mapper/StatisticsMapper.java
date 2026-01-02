package com.ruoyi.bms.mapper;

import com.ruoyi.bms.domain.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface StatisticsMapper {

    List<Map<String, Object>> selectBookLanguageStat();

    List<Map<String, Object>> selectBookCatalogStat();

    List<BorrowStatVo> selectBorrowStatByBookName(
            @Param("bookName") String bookName,
            @Param("catalog") String catalog
    );

    List<BorrowPeriodStatVo> selectBorrowPeriodStat();
}

