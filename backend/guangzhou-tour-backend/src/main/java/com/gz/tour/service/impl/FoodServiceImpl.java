package com.gz.tour.service.impl;

import com.gz.tour.entity.Food;
import com.gz.tour.mapper.FoodMapper;
import com.gz.tour.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodMapper foodMapper;

    @Override
    public List<Food> list(String category) {
        return foodMapper.selectList(category);
    }

    @Override
    public Food detail(Long id) {
        return foodMapper.selectById(id);
    }

    @Override
    public void add(Food food) {
        foodMapper.insert(food);
    }

    @Override
    public void update(Food food) {
        if (foodMapper.update(food) == 0) {
            throw new IllegalArgumentException("美食不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (foodMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("美食不存在或已被删除");
        }
    }
}
