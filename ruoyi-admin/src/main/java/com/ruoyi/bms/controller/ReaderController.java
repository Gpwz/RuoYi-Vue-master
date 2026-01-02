package com.ruoyi.bms.controller;

import com.ruoyi.bms.domain.Reader;
import com.ruoyi.bms.service.IReaderService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import com.ruoyi.common.utils.poi.ExcelUtil;


/**
 * 读者信息控制器
 *
 * @author ruoyi
 * @date 2025-12-19
 */
@RestController
@RequestMapping("/bms/reader")
public class ReaderController extends BaseController {
    @Autowired
    private IReaderService readerService;

    /**
     * 查询读者信息列表
     */
    @PreAuthorize("@ss.hasPermi('bms:reader:list')")
    @GetMapping("/list")
    public TableDataInfo list(Reader reader) {
        // 直接调用服务层分页查询方法，复用Service中已实现的分页逻辑
        return readerService.selectReaderPageList(reader);
    }

    /**
     * 获取读者信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('bms:reader:query')")
    @GetMapping(value = "/{rdId}")
    public AjaxResult getInfo(@PathVariable("rdId") Integer rdId) {
        return AjaxResult.success(readerService.selectReaderById(rdId));
    }

    /**
     * 新增读者信息
     */
    @PreAuthorize("@ss.hasPermi('bms:reader:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Reader reader) {
        try {
            return toAjax(readerService.insertReader(reader));
        } catch (RuntimeException e) {
            // 捕获服务层抛出的重复绑定异常
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 修改读者信息
     */
    @PreAuthorize("@ss.hasPermi('bms:reader:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Reader reader) {
        return toAjax(readerService.updateReader(reader));
    }

    /**
     * 删除读者信息
     */
    @PreAuthorize("@ss.hasPermi('bms:reader:remove')")
    @DeleteMapping("/{rdId}")
    public AjaxResult remove(@PathVariable Integer rdId) {
        return toAjax(readerService.deleteReaderById(rdId));
    }
    /**
     * 导出读者信息
     */
    @PreAuthorize("@ss.hasPermi('bms:reader:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, Reader reader) {
        List<Reader> list = readerService.selectReaderList(reader);
        ExcelUtil<Reader> util = new ExcelUtil<>(Reader.class);
        util.exportExcel(response, list, "读者信息数据");
    }

}