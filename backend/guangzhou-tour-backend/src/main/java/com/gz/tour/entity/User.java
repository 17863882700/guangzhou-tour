package com.gz.tour.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户（对应 user 表）：游客 USER / 管理员 ADMIN
 */
@Data
public class User {

    private Long id;

    /** 登录名 */
    private String username;

    /** 密码（BCrypt 哈希存储，不落明文） */
    private String password;

    /** 昵称 */
    private String nickname;

    /** 头像地址 */
    private String avatar;

    /** 角色: USER 游客 / ADMIN 管理员 */
    private String role;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
