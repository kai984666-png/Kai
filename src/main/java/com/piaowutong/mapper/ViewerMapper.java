package com.piaowutong.mapper;

import com.piaowutong.entity.Viewer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 观演人Mapper接口
 */
@Mapper
public interface ViewerMapper {

    /**
     * 根据ID查询观演人
     */
    Viewer findById(@Param("id") Long id);

    /**
     * 根据用户ID查询所有观演人
     */
    List<Viewer> findByUserId(@Param("userId") Long userId);

    /**
     * 插入观演人
     */
    int insert(Viewer viewer);

    /**
     * 更新观演人
     */
    int update(Viewer viewer);

    /**
     * 删除观演人
     */
    int deleteById(@Param("id") Long id);

    /**
     * 检查身份证号是否已存在（同一用户下，排除指定ID）
     */
    int countByIdCardAndUserId(@Param("idCard") String idCard, @Param("userId") Long userId, @Param("excludeId") Long excludeId);
}

