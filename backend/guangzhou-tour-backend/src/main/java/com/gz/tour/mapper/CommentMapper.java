package com.gz.tour.mapper;

import com.gz.tour.entity.Comment;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CommentMapper {

    /** 按对象查询已通过审核的评论（分页），置顶优先、时间倒序 */
    List<Comment> selectListByTarget(@Param("targetType") String targetType,
                                     @Param("targetId") Long targetId,
                                     @Param("offset") int offset,
                                     @Param("size") int size);

    /** 统计某对象下已通过审核的评论条数 */
    long countByTarget(@Param("targetType") String targetType, @Param("targetId") Long targetId);

    /**
     * 后台：查询全部评论（分页），可按审核状态筛选
     *
     * @param status 状态：1 通过 0 待审核 -1 驳回；不传则全部
     */
    List<Comment> selectAll(@Param("status") Integer status,
                           @Param("offset") int offset,
                           @Param("size") int size);

    /** 后台：统计评论总条数（可按状态筛选） */
    long countAll(@Param("status") Integer status);

    /** 插入一条评论，主键回填 */
    int insert(Comment comment);

    /** 修改审核状态：1 通过 0 待审核 -1 驳回 */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    /** 置顶 / 取消置顶：1 置顶 0 普通 */
    int updateTop(@Param("id") Long id, @Param("isTop") Integer isTop);

    /** 删除评论 */
    int deleteById(@Param("id") Long id);
}
