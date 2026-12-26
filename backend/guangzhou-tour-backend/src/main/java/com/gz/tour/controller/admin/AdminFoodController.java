package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Food;
import com.gz.tour.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 后台美食管理（仅管理员）
 */
@RestController
@RequestMapping("/api/admin/food")
public class AdminFoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/list")
    public Result<List<Food>> list() {
        return Result.success(foodService.list(null));
    }

    @GetMapping("/{id}")
    public Result<Food> detail(@PathVariable Long id) {
        Food food = foodService.detail(id);
        if (food == null) {
            return Result.fail("美食不存在");
        }
        return Result.success(food);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Food food) {
        foodService.add(food);
        return Result.success("新增成功", null);
    }

    @PutMapping
    public Result<Void> update(@RequestBody Food food) {
        foodService.update(food);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        foodService.delete(id);
        return Result.success("删除成功", null);
    }
}
