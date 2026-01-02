package com.ruoyi.bms.service.impl;

import com.ruoyi.bms.domain.Reader;
import com.ruoyi.bms.mapper.ReaderMapper;
import com.ruoyi.bms.service.IReaderService;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.common.core.page.PageDomain;
import com.github.pagehelper.PageInfo;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 读者信息Service实现类
 *
 * @author ruoyi
 * @date 2025-12-19
 */
@Service
public class ReaderServiceImpl implements IReaderService {

    // 手动注入Mapper，无需继承ServiceImpl
    @Resource
    private ReaderMapper readerMapper;

    /**
     * 分页查询读者列表
     */

    @Override
    public TableDataInfo selectReaderPageList(Reader reader) {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        PageHelper.startPage(pageDomain.getPageNum(), pageDomain.getPageSize());
        List<Reader> list = readerMapper.selectReaderList(reader);
        PageInfo<Reader> pageInfo = new PageInfo<>(list); // 用PageInfo封装分页数据

        // 手动构建TableDataInfo
        TableDataInfo dataInfo = new TableDataInfo();
        dataInfo.setCode(200);
        dataInfo.setMsg("查询成功");
        dataInfo.setRows(list);
        dataInfo.setTotal(pageInfo.getTotal());
        return dataInfo;
    }

    /**
     * 根据编号查询详情
     */
    @Override
    public Reader selectReaderById(Integer rdId) {
        return readerMapper.selectReaderById(rdId);
    }

    /**
     * 根据系统用户ID查询读者（补充接口方法的实现）
     */
    @Override
    public Reader selectReaderBySysUserId(Long sysUserId) {
        return readerMapper.selectReaderBySysUserId(sysUserId);
    }

    /**
     * 新增读者（校验系统用户是否已绑定）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertReader(Reader reader) {
        // 1. 校验系统用户是否已绑定
        Reader existReader = readerMapper.selectReaderBySysUserId(reader.getSysUserId());
        // 1. 强制校验rdSex：非空且只能是“男”/“女”
        if (reader.getRdSex() == null || reader.getRdSex().trim().isEmpty()) {
            throw new RuntimeException("读者性别不能为空");
        }
        if (!"男".equals(reader.getRdSex()) && !"女".equals(reader.getRdSex())) {
            throw new RuntimeException("读者性别只能是“男”或“女”");
        }
        if (existReader != null) {
            throw new RuntimeException("该系统用户已绑定读者，不可重复绑定");
        }

        // 3. 新增：校验rd_type非空（关联读者类别表）
        if (reader.getRdType() == null) {
            throw new RuntimeException("请选择读者类别（如教师/本科生）");
        }

        // 4. 新增：校验rd_dept非空
        if (reader.getRdDept() == null || reader.getRdDept().trim().isEmpty()) {
            throw new RuntimeException("请填写单位/专业/班级");
        }

        // 5. 初始化默认值
        reader.setRdBorrowQty(0L);
        reader.setRdStatus("有效");
        reader.setRdPwd(reader.getRdPwd() == null ? "123" : reader.getRdPwd()); // 默认密码123
        reader.setRdAdminRoles(reader.getRdAdminRoles() == null ? 0L : reader.getRdAdminRoles()); // 默认普通读者

        return readerMapper.insertReader(reader);
    }
    /**
     * 修改读者
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateReader(Reader reader) {
        // 替换MyBatis-Plus的updateById()为原生Mapper的updateReader()
        return readerMapper.updateReader(reader);
    }

    /**
     * 删除读者（触发器会校验是否有未还图书）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteReaderById(Integer rdId) {
        // 替换MyBatis-Plus的deleteById()为原生Mapper的deleteReaderById()
        return readerMapper.deleteReaderById(rdId);
    }

    /**
     * 更新读者已借数量
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateBorrowQty(Integer rdId, Integer qty) {
        return readerMapper.updateReaderBorrowQty(rdId, qty) > 0;
    }

    @Override
    public List<Reader> selectReaderList(Reader reader) {
        return readerMapper.selectReaderList(reader);
    }

}