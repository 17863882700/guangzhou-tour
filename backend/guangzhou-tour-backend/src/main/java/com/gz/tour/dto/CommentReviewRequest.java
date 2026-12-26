package com.gz.tour.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 后台评论审核请求：修改状态 / 置顶
 */
@Data
public class CommentReviewRequest {

    /** 审核状态: 1 通过 0 待审核 -1 驳回；置顶时传 1 置顶 0 普通 */
    @NotNull(message = "操作参数不能为空")
    private Integer status;
}
