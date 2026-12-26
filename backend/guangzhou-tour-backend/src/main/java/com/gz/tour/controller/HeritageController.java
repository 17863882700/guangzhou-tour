package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Heritage;
import com.gz.tour.service.HeritageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 非遗文化接口（前台）
 */
@RestController
@RequestMapping("/api/heritage")
public class HeritageController {

    @Autowired
    private HeritageService heritageService;

    @GetMapping("/list")
    public Result<List<Heritage>> list() {
        return Result.success(heritageService.list());
    }
}
