package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Scenic;
import com.gz.tour.service.ScenicService;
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
 * 后台景点管理（仅管理员，已由 AuthInterceptor 保护）
 */
@RestController
@RequestMapping("/api/admin/scenic")
public class AdminScenicController {

    @Autowired
    private ScenicService scenicService;

    @GetMapping("/list")
    public Result<List<Scenic>> list() {
        return Result.success(scenicService.list(null, null));
    }

    @GetMapping("/{id}")
    public Result<Scenic> detail(@PathVariable Long id) {
        Scenic scenic = scenicService.adminDetail(id);
        if (scenic == null) {
            return Result.fail("景点不存在");
        }
        return Result.success(scenic);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Scenic scenic) {
        scenicService.add(scenic);
        return Result.success("新增成功", null);
    }

    @PutMapping
    public Result<Void> update(@RequestBody Scenic scenic) {
        scenicService.update(scenic);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        scenicService.delete(id);
        return Result.success("删除成功", null);
    }
}
