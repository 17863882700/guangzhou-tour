package com.gz.tour.service.impl;

import com.gz.tour.dto.CommentSubmitRequest;
import com.gz.tour.dto.PageResult;
import com.gz.tour.entity.Comment;
import com.gz.tour.mapper.CommentMapper;
import com.gz.tour.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class CommentServiceImpl implements CommentService {

    /** 允许评论的对象类型 */
    private static final Set<String> ALLOWED_TARGET_TYPES = Set.of("SCENIC", "STRATEGY", "FOOD", "HERITAGE");

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public PageResult<Comment> list(String targetType, Long targetId, int page, int size) {
        int offset = (page - 1) * size;
        List<Comment> records = commentMapper.selectListByTarget(targetType, targetId, offset, size);
        long total = commentMapper.countByTarget(targetType, targetId);
        return new PageResult<>(records, total, page, size);
    }

    @Override
    public Comment submit(CommentSubmitRequest request) {
        String targetType = request.getTargetType().toUpperCase();
        if (!ALLOWED_TARGET_TYPES.contains(targetType)) {
            throw new IllegalArgumentException("评论对象类型不合法");
        }

        Comment comment = new Comment();
        comment.setUserId(request.getUserId());
        comment.setTargetType(targetType);
        comment.setTargetId(request.getTargetId());
        comment.setContent(request.getContent().trim());
        comment.setScore(request.getScore() == null ? 5 : request.getScore());
        comment.setIsTop(0);
        // 0 待审核，1 通过，-1 驳回
        comment.setStatus(0);

        commentMapper.insert(comment);
        return comment;
    }

    @Override
    public PageResult<Comment> adminList(Integer status, int page, int size) {
        int offset = (page - 1) * size;
        List<Comment> records = commentMapper.selectAll(status, offset, size);
        long total = commentMapper.countAll(status);
        return new PageResult<>(records, total, page, size);
    }

    @Override
    public void review(Long id, Integer status) {
        if (status == null || !Set.of(-1, 0, 1).contains(status)) {
            throw new IllegalArgumentException("审核状态不合法");
        }
        if (commentMapper.updateStatus(id, status) == 0) {
            throw new IllegalArgumentException("评论不存在或已被删除");
        }
    }

    @Override
    public void toggleTop(Long id, Integer isTop) {
        if (isTop == null || !Set.of(0, 1).contains(isTop)) {
            throw new IllegalArgumentException("置顶参数不合法");
        }
        if (commentMapper.updateTop(id, isTop) == 0) {
            throw new IllegalArgumentException("评论不存在或已被删除");
        }
    }

    @Override
    public void delete(Long id) {
        if (commentMapper.deleteById(id) == 0) {
            throw new IllegalArgumentException("评论不存在或已被删除");
        }
    }
}
