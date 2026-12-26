package com.gz.tour.mapper;

import com.gz.tour.entity.Scenic;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 景点 Mapper
 */
public interface ScenicMapper {

    /**
     * 条件查询景点列表，按热度/排序排序
     *
     * @param district 行政区（可选）
     * @param keyword  关键词（可选，匹配名称/介绍）
     * @return 景点列表
     */
    List<Scenic> selectList(@Param("district") String district, @Param("keyword") String keyword);

    /**
     * 根据主键查询景点详情
     */
    Scenic selectById(@Param("id") Long id);

    /**
     * 浏览量 +1
     */
    int incrementViews(@Param("id") Long id);

    /** 新增景点，主键回填 */
    int insert(Scenic scenic);

    /** 更新景点 */
    int update(Scenic scenic);

    /** 删除景点 */
    int deleteById(@Param("id") Long id);
}
