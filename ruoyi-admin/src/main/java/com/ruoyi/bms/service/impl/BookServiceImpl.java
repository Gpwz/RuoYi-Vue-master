package com.ruoyi.bms.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import javax.annotation.Resource;
import com.ruoyi.bms.domain.Book;
import com.ruoyi.bms.mapper.BookMapper;
import com.ruoyi.bms.service.IBookService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.core.page.PageDomain;

/**
 * 图书信息Service实现类
 *
 * @author ruoyi
 * @date 2025-12-20
 */
@Service
public class BookServiceImpl implements IBookService
{
    @Resource
    private BookMapper bookMapper;

    // 分页查询（返回TableDataInfo）
    @Override
    public TableDataInfo selectBookPageList(Book book) {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        PageHelper.startPage(pageDomain.getPageNum(), pageDomain.getPageSize());
        List<Book> list = bookMapper.selectBookList(book); // 调用Mapper的通用查询
        PageInfo<Book> pageInfo = new PageInfo<>(list);

        TableDataInfo dataInfo = new TableDataInfo();
        dataInfo.setCode(200);
        dataInfo.setMsg("查询成功");
        dataInfo.setRows(list); // 数据列表
        dataInfo.setTotal(pageInfo.getTotal()); // 总条数
        return dataInfo;
    }

    // 导出查询（返回List<Book>，不分页）
    @Override
    public List<Book> selectBookExportList(Book book) {
        return bookMapper.selectBookList(book); // 直接查全量，不加分页
    }
    /**
     * 根据图书序号查询详情
     */
    @Override
    public Book selectBookByBkId(Long bkId) {
        return bookMapper.selectBookByBkId(bkId);
    }

    /**
     * 新增图书（校验条码号唯一性）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBook(Book book) {
        // 1. 校验图书条码号是否已存在
        Book existBook = bookMapper.selectBookByBkCode(book.getBkCode());
        if (existBook != null) {
            throw new RuntimeException("图书条码号已存在，不可重复添加");
        }
        // 2. 初始化默认值
        if (book.getBkStatus() == null || book.getBkStatus().trim().isEmpty()) {
            book.setBkStatus("在馆");
        }
        if (book.getBkLanguage() == null) {
            book.setBkLanguage(0); // 默认中文
        }
        // 3. 执行新增
        return bookMapper.insertBook(book);
    }

    /**
     * 修改图书
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBook(Book book) {
        // 校验修改后的条码号是否与其他图书重复
        Book existBook = bookMapper.selectBookByBkCode(book.getBkCode());
        if (existBook != null && !existBook.getBkId().equals(book.getBkId())) {
            throw new RuntimeException("图书条码号已存在，不可修改为该条码号");
        }
        return bookMapper.updateBook(book);
    }

    /**
     * 批量删除图书
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int deleteBookByBkIds(Long[] bkIds) {
        return bookMapper.deleteBookByBkIds(bkIds);
    }

    /**
     * 更新图书状态（借阅/还书时使用）
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int updateBookStatus(Long bkId, String bkStatus, String updateBy) { // 返回值改为int
        // 调用Mapper时传递3个参数
        return bookMapper.updateBookStatus(bkId, bkStatus, updateBy);
    }
}