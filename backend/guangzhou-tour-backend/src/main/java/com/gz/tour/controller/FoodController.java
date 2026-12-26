package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Food;
import com.gz.tour.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 岭南美食接口（前台）
 */
@RestController
@RequestMapping("/api/food")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/list")
    public Result<List<Food>> list(@RequestParam(required = false) String category) {
        return Result.success(foodService.list(category));
    }

    @GetMapping("/{id}")
    public Result<Food> detail(@PathVariable Long id) {
        Food food = foodService.detail(id);
        if (food == null) {
            throw new IllegalArgumentException("美食不存在或已被删除");
        }
        return Result.success(food);
    }
}
