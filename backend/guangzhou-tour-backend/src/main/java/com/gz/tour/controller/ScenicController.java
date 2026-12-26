package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Scenic;
import com.gz.tour.service.ScenicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 景点接口（前台游客端）
 */
@RestController
@RequestMapping("/api/scenic")
public class ScenicController {

    @Autowired
    private ScenicService scenicService;

    /**
     * 景点列表：支持行政区筛选 + 关键词搜索
     */
    @GetMapping("/list")
    public Result<List<Scenic>> list(@RequestParam(required = false) String district,
                                      @RequestParam(required = false) String keyword) {
        return Result.success(scenicService.list(district, keyword));
    }

    /**
     * 景点详情
     */
    @GetMapping("/{id}")
    public Result<Scenic> detail(@PathVariable Long id) {
        Scenic scenic = scenicService.detail(id);
        if (scenic == null) {
            return Result.fail("景点不存在");
        }
        return Result.success(scenic);
    }
}
