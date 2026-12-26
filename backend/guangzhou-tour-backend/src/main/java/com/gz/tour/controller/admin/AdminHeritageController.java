package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Heritage;
import com.gz.tour.service.HeritageService;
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
 * 后台非遗管理（仅管理员）
 */
@RestController
@RequestMapping("/api/admin/heritage")
public class AdminHeritageController {

    @Autowired
    private HeritageService heritageService;

    @GetMapping("/list")
    public Result<List<Heritage>> list() {
        return Result.success(heritageService.list());
    }

    @GetMapping("/{id}")
    public Result<Heritage> detail(@PathVariable Long id) {
        Heritage heritage = heritageService.detail(id);
        if (heritage == null) {
            return Result.fail("非遗记录不存在");
        }
        return Result.success(heritage);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Heritage heritage) {
        heritageService.add(heritage);
        return Result.success("新增成功", null);
    }

    @PutMapping
    public Result<Void> update(@RequestBody Heritage heritage) {
        heritageService.update(heritage);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        heritageService.delete(id);
        return Result.success("删除成功", null);
    }
}
