package com.gz.tour.service;

import com.gz.tour.entity.Food;

import java.util.List;

public interface FoodService {

    List<Food> list(String category);

    Food detail(Long id);

    void add(Food food);

    void update(Food food);

    void delete(Long id);
}
