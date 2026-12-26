package com.gz.tour.dto;

import lombok.Data;

/**
 * 登录成功响应
 */
@Data
public class LoginResponse {

    /** 访问令牌，后续请求放入 Header: Authorization: Bearer <token> */
    private String token;

    private Long userId;

    private String username;

    private String nickname;

    /** 头像地址 */
    private String avatar;

    /** 角色: USER / ADMIN */
    private String role;
}
