package com.gz.tour.mapper;

import com.gz.tour.entity.Strategy;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StrategyMapper {

    List<Strategy> selectPublishedList();

    /** 后台：查询全部（含草稿） */
    List<Strategy> selectAll();

    Strategy selectById(@Param("id") Long id);

    int incrementViews(@Param("id") Long id);

    int insert(Strategy strategy);

    int update(Strategy strategy);

    int deleteById(@Param("id") Long id);
}
