package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Strategy;
import com.gz.tour.service.StrategyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 游玩攻略接口（前台）
 */
@RestController
@RequestMapping("/api/strategy")
public class StrategyController {

    @Autowired
    private StrategyService strategyService;

    @GetMapping("/list")
    public Result<List<Strategy>> list() {
        return Result.success(strategyService.list());
    }

    @GetMapping("/{id}")
    public Result<Strategy> detail(@PathVariable Long id) {
        Strategy strategy = strategyService.detail(id);
        if (strategy == null) {
            return Result.fail("攻略不存在");
        }
        return Result.success(strategy);
    }
}
