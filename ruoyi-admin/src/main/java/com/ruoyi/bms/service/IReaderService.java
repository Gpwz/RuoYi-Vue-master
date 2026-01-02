package com.ruoyi.bms.service;

import com.ruoyi.bms.domain.Reader;
import com.ruoyi.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 读者信息Service接口
 *
 * @author ruoyi
 * @date 2025-12-19
 */
public interface IReaderService {
    /**
     * 查询读者信息列表（分页）
     */
    TableDataInfo selectReaderPageList(Reader reader);

    /**
     * 根据读者编号查询详情
     */
    Reader selectReaderById(Integer rdId);

    /**
     * 根据系统用户ID查询读者（避免重复绑定）
     */
    Reader selectReaderBySysUserId(Long sysUserId);

    /**
     * 新增读者（校验系统用户是否已绑定）
     */
    int insertReader(Reader reader);

    /**
     * 修改读者信息
     */
    int updateReader(Reader reader);

    /**
     * 删除读者（触发触发器，禁止有未还图书的读者删除）
     */
    int deleteReaderById(Integer rdId);

    /**
     * 更新读者已借数量（借书+1，还书-1）
     */
    boolean updateBorrowQty(Integer rdId, Integer qty);

    List<Reader> selectReaderList(Reader reader);
}