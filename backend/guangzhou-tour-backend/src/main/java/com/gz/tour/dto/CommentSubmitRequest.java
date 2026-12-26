package com.gz.tour.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 评论提交请求（游客发表评论，先进入待审核状态）
 */
@Data
public class CommentSubmitRequest {

    /** 评论对象类型: SCENIC 景点 / STRATEGY 攻略 / FOOD 美食 / HERITAGE 非遗 */
    @NotBlank(message = "评论对象类型不能为空")
    private String targetType;

    /** 评论对象 ID */
    @NotNull(message = "评论对象 ID 不能为空")
    private Long targetId;

    /** 评论内容 */
    @NotBlank(message = "评论内容不能为空")
    @Size(max = 500, message = "评论内容不能超过 500 字")
    private String content;

    /** 评分 1-5，可选，默认 5 */
    @Min(value = 1, message = "评分最小为 1")
    @Max(value = 5, message = "评分最大为 5")
    private Integer score;

    /** 评论用户 ID（未登录时可为空） */
    private Long userId;
}
