package com.ruoyi.bms.controller;

import com.ruoyi.bms.service.IStatisticsService;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/bms/statistics")
public class StatisticsController {

    @Resource
    private IStatisticsService statisticsService;

    //馆藏图书统计（语言 + 分类）
    @GetMapping("/book")
    public AjaxResult bookStat() {
        Map<String, Object> result = new HashMap<>();
        result.put("language", statisticsService.bookLanguageStat());
        result.put("catalog", statisticsService.bookCatalogStat());
        return AjaxResult.success(result);
    }

    //借阅情况统计（按书名）
    @GetMapping("/borrow")
    public AjaxResult borrowStatByBookName(
            @RequestParam(required = false) String bookName,
            @RequestParam(required = false) String catalog) {
        return AjaxResult.success(
                statisticsService.borrowStatByBookName(bookName, catalog));
    }

    //借阅时段统计（借书 / 还书）
    @GetMapping("/period")
    public AjaxResult periodStat() {
        return AjaxResult.success(statisticsService.borrowPeriodStat());
    }
}