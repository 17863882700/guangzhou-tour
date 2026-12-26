package com.gz.tour.mapper;

import com.gz.tour.entity.Food;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FoodMapper {

    List<Food> selectList(@Param("category") String category);

    Food selectById(@Param("id") Long id);

    int insert(Food food);

    int update(Food food);

    int deleteById(@Param("id") Long id);
}
