package com.gz.tour.mapper;

import com.gz.tour.entity.Banner;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BannerMapper {

    List<Banner> selectEnabledList();

    /** 后台：查询全部 */
    List<Banner> selectAll();

    Banner selectById(@Param("id") Long id);

    int insert(Banner banner);

    int update(Banner banner);

    int deleteById(@Param("id") Long id);
}
