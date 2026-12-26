package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.dto.CommentSubmitRequest;
import com.gz.tour.dto.PageResult;
import com.gz.tour.entity.Comment;
import com.gz.tour.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 评论接口（前台：查询已通过审核评论 + 提交待审核评论）
 */
@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 查询某对象下已通过审核的评论
     *
     * @param targetType 对象类型：SCENIC / FOOD / HERITAGE / STRATEGY
     * @param targetId   对象主键
     */
    @GetMapping("/list")
    public Result<PageResult<Comment>> list(@RequestParam String targetType,
                                            @RequestParam Long targetId,
                                            @RequestParam(defaultValue = "1") Integer page,
                                            @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(commentService.list(targetType, targetId, page, size));
    }

    /**
     * 提交评论（先进入待审核状态，审核通过后前台才可见）
     */
    @PostMapping("/submit")
    public Result<Comment> submit(@Valid @RequestBody CommentSubmitRequest request) {
        return Result.success("评论提交成功，等待审核", commentService.submit(request));
    }
}
