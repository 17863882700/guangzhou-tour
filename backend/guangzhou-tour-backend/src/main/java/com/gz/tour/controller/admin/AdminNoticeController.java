package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.entity.Notice;
import com.gz.tour.service.NoticeService;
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
 * 后台公告管理（仅管理员）
 */
@RestController
@RequestMapping("/api/admin/notice")
public class AdminNoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping("/list")
    public Result<List<Notice>> list() {
        return Result.success(noticeService.adminList());
    }

    @GetMapping("/{id}")
    public Result<Notice> detail(@PathVariable Long id) {
        Notice notice = noticeService.adminDetail(id);
        if (notice == null) {
            return Result.fail("公告不存在");
        }
        return Result.success(notice);
    }

    @PostMapping
    public Result<Void> add(@RequestBody Notice notice) {
        noticeService.add(notice);
        return Result.success("新增成功", null);
    }

    @PutMapping
    public Result<Void> update(@RequestBody Notice notice) {
        noticeService.update(notice);
        return Result.success("更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        noticeService.delete(id);
        return Result.success("删除成功", null);
    }
}
