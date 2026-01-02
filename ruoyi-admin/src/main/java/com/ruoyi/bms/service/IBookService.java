package com.ruoyi.bms.service;

import java.util.List;
import com.ruoyi.bms.domain.Book;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.transaction.annotation.Transactional;

/**
 * 图书信息Service接口
 * 
 * @author ruoyi
 * &#064;date  2025-12-19
 */
public interface IBookService {
    // 统一参数类型为Long，删除重复方法，接口方法无主体
    Book selectBookByBkId(Long bkId);
    // 分页查询（返回TableDataInfo，给前端列表用）
    TableDataInfo selectBookPageList(Book book);
    // 导出查询（返回List<Book>，给Excel导出用）
    List<Book> selectBookExportList(Book book);
    int insertBook(Book book);
    int updateBook(Book book);
    int deleteBookByBkIds(Long[] bkIds);
//    int deleteBookByBkId(Long bkId);
    // 仅保留方法签名，无实现逻辑
    int updateBookStatus(Long bkId, String bkStatus, String updateBy);
}
