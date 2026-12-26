package com.gz.tour.controller.admin;

import com.gz.tour.common.Result;
import com.gz.tour.dto.CommentReviewRequest;
import com.gz.tour.dto.PageResult;
import com.gz.tour.entity.Comment;
import com.gz.tour.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 后台评论管理（仅管理员）：审核、置顶、删除
 */
@RestController
@RequestMapping("/api/admin/comment")
public class AdminCommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 评论列表，可按状态筛选：1 通过 0 待审核 -1 驳回；不传则全部
     */
    @GetMapping("/list")
    public Result<PageResult<Comment>> list(@RequestParam(required = false) Integer status,
                                           @RequestParam(defaultValue = "1") Integer page,
                                           @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(commentService.adminList(status, page, size));
    }

    /** 审核：通过 / 驳回 / 退回待审核 */
    @PutMapping("/{id}/review")
    public Result<Void> review(@PathVariable Long id, @Valid @RequestBody CommentReviewRequest request) {
        commentService.review(id, request.getStatus());
        return Result.success("审核操作成功", null);
    }

    /** 置顶 / 取消置顶：status 传 1 置顶，0 普通 */
    @PutMapping("/{id}/top")
    public Result<Void> toggleTop(@PathVariable Long id, @Valid @RequestBody CommentReviewRequest request) {
        commentService.toggleTop(id, request.getStatus());
        return Result.success("置顶操作成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return Result.success("删除成功", null);
    }
}
