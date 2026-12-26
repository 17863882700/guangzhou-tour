package com.gz.tour.dto;

import lombok.Data;

/**
 * 更新个人资料请求（昵称、头像）
 */
@Data
public class ProfileRequest {

    /** 昵称，可选 */
    private String nickname;

    /** 头像地址，可选 */
    private String avatar;
}
