package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Strategy;
import com.gz.tour.service.StrategyService;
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
 * 后台攻略管理（仅管理员）
 */
@RestController
@RequestMapping("/api/admin/strategy")
public class AdminStrategyController {

    @Autowired
    private StrategyService strategyService;

    @GetMapping("/list")
    public Result<List<Strategy>> list() {
        return Result.success(strategyService.adminList());
    }

    @GetMapping("/{id}")
    public Result<Strategy> detail(@PathVariable Long id) {
        Strategy strategy = strategyService.adminDetail(id);
        if (strategy == null) {
            return Result.fail("攻略不存在");
        }
        return Result.success(strategy);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Strategy strategy) {
        strategyService.add(strategy);
        return Result.success("新增成功", null);
    }

    @PutMapping
    public Result<Void> update(@RequestBody Strategy strategy) {
        strategyService.update(strategy);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        strategyService.delete(id);
        return Result.success("删除成功", null);
    }
}
