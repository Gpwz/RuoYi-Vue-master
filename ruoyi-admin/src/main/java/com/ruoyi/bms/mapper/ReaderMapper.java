package com.ruoyi.bms.mapper;

// 替换为若依原生MyBatis的Mapper接口
import org.apache.ibatis.annotations.Mapper;
import com.ruoyi.bms.domain.Reader;
import org.apache.ibatis.annotations.Param;
import java.util.List;

// 用@Mapper注解标识，无需继承BaseMapper
@Mapper
public interface ReaderMapper {
    /**
     * 查询读者信息列表（分页）
     */
    List<Reader> selectReaderList(Reader reader);

    /**
     * 根据读者编号查询读者信息（含类别名称）
     */
    Reader selectReaderById(Integer rdId);

    /**
     * 根据系统用户ID查询读者（避免重复绑定）
     */
    Reader selectReaderBySysUserId(Long sysUserId);

    /**
     * 更新读者已借数量
     */
    int updateReaderBorrowQty(@Param("rdId") Integer rdId, @Param("qty") Integer qty);

    // 补充若依原生CRUD方法（与生成的BookMapper保持一致）
    int insertReader(Reader reader);
    int updateReader(Reader reader);

    int deleteReaderById(Integer rdId);
}