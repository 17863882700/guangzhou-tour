package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 评论（对应 comment 表）
 */
@Data
public class Comment {

    private Long id;

    private Long userId;

    /** 评论用户昵称（关联 user 表，不落库字段） */
    private String nickname;

    /** 评论用户头像（关联 user 表，不落库字段） */
    private String avatar;

    /** 评论对象: SCENIC 景点 / STRATEGY 攻略 */
    private String targetType;

    private Long targetId;

    private String content;

    /** 评分 1-5 */
    private Integer score;

    /** 是否置顶: 1 是 0 否 */
    private Integer isTop;

    /** 审核状态: 1 通过 0 待审核 -1 驳回 */
    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
