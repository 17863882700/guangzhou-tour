package com.gz.tour.mapper;

import com.gz.tour.entity.Heritage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface HeritageMapper {

    List<Heritage> selectList();

    Heritage selectById(@Param("id") Long id);

    int insert(Heritage heritage);

    int update(Heritage heritage);

    int deleteById(@Param("id") Long id);
}
