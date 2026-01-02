package com.ruoyi.bms.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.bms.domain.Book;
import com.ruoyi.bms.service.IBookService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 图书信息控制器
 *
 * @author ruoyi
 * @date 2025-12-20
 */
@RestController
@RequestMapping("/bms/book")
public class BookController extends BaseController
{
    @Autowired
    private IBookService bookService;

    // 列表查询（分页，返回TableDataInfo）
    @GetMapping("/list")
    public TableDataInfo list(Book book) {
        return bookService.selectBookPageList(book); // 调用分页方法
    }

    // 导出接口（返回List<Book>，用于Excel）
    @PostMapping("/export")
    public void export(HttpServletResponse response, Book book) {
        List<Book> list = bookService.selectBookExportList(book); // 调用导出方法
        ExcelUtil<Book> util = new ExcelUtil<>(Book.class);
        util.exportExcel(response, list, "图书信息数据");
    }

    /**
     * 获取图书详情
     */
    @PreAuthorize("@ss.hasPermi('bms:book:query')")
    @GetMapping(value = "/{bkId}")
    public AjaxResult getInfo(@PathVariable("bkId") Long bkId) {
        return AjaxResult.success(bookService.selectBookByBkId(bkId));
    }

    /**
     * 新增图书
     */
    @PreAuthorize("@ss.hasPermi('bms:book:add')")
    @PostMapping
    public AjaxResult add(@RequestBody Book book) {
        try {
            return toAjax(bookService.insertBook(book));
        } catch (RuntimeException e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 修改图书
     */
    @PreAuthorize("@ss.hasPermi('bms:book:edit')")
    @PutMapping
    public AjaxResult edit(@RequestBody Book book) {
        try {
            return toAjax(bookService.updateBook(book));
        } catch (RuntimeException e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('bms:book:remove')")
    @DeleteMapping
    public AjaxResult remove(@RequestBody Long[] bkIds) {
        return toAjax(bookService.deleteBookByBkIds(bkIds));
    }

}