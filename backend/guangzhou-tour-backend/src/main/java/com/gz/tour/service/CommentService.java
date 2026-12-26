package com.gz.tour.service;

import com.gz.tour.dto.CommentSubmitRequest;
import com.gz.tour.dto.PageResult;
import com.gz.tour.entity.Comment;

public interface CommentService {

    /** 前台：按对象分页查询已通过审核的评论 */
    PageResult<Comment> list(String targetType, Long targetId, int page, int size);

    /** 提交评论（先进入待审核状态） */
    Comment submit(CommentSubmitRequest request);

    /** 后台：评论分页列表，可按状态筛选 */
    PageResult<Comment> adminList(Integer status, int page, int size);

    /** 后台：审核通过 / 驳回 */
    void review(Long id, Integer status);

    /** 后台：置顶 / 取消置顶 */
    void toggleTop(Long id, Integer isTop);

    /** 后台：删除评论 */
    void delete(Long id);
}
