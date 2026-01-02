package com.ruoyi.bms.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.bms.domain.Book;

/**
 * 图书信息Mapper接口
 *
 * @author ruoyi
 * &#064;date  2025-12-20
 */
@Mapper
public interface BookMapper
{
    /**
     * 查询图书列表（分页）
     */
    public List<Book> selectBookList(Book book);

    /**
     * 根据图书序号查询详情
     */
    public Book selectBookByBkId(Long bkId);

    /**
     * 根据图书条码号查询（避免重复）
     */
    public Book selectBookByBkCode(String bkCode);

    /**
     * 新增图书
     */
    public int insertBook(Book book);

    /**
     * 修改图书
     */
    public int updateBook(Book book);

    /**
     * 批量删除图书
     */
    int deleteBookByBkIds(Long[] bkIds);

    /**
     * 更新图书状态（借阅/还书时使用）
     */
    public int updateBookStatus(@Param("bkId") Long bkId, @Param("bkStatus") String bkStatus, String updateBy);
}