package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Banner;
import com.gz.tour.service.BannerService;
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
 * 后台轮播图管理（仅管理员）
 */
@RestController
@RequestMapping("/api/admin/banner")
public class AdminBannerController {

    @Autowired
    private BannerService bannerService;

    @GetMapping("/list")
    public Result<List<Banner>> list() {
        return Result.success(bannerService.adminList());
    }

    @GetMapping("/{id}")
    public Result<Banner> detail(@PathVariable Long id) {
        Banner banner = bannerService.adminDetail(id);
        if (banner == null) {
            return Result.fail("轮播图不存在");
        }
        return Result.success(banner);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Banner banner) {
        bannerService.add(banner);
        return Result.success("新增成功", null);
    }

    @PutMapping
    public Result<Void> update(@RequestBody Banner banner) {
        bannerService.update(banner);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        bannerService.delete(id);
        return Result.success("删除成功", null);
    }
}
