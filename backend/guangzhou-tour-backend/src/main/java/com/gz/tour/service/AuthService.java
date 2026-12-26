package com.gz.tour.service;

import com.gz.tour.dto.LoginRequest;
import com.gz.tour.dto.LoginResponse;
import com.gz.tour.dto.ProfileRequest;
import com.gz.tour.dto.RegisterRequest;

public interface AuthService {

    /**
     * 账号密码登录
     *
     * @return 登录成功信息（含 token）
     */
    LoginResponse login(LoginRequest request);

    /**
     * 游客自助注册，注册后直接返回登录信息
     */
    LoginResponse register(RegisterRequest request);

    /**
     * 根据 token 解析当前登录用户
     */
    LoginResponse currentUser(Long userId);

    /**
     * 更新当前用户个人资料（昵称、头像）
     */
    LoginResponse updateProfile(Long userId, ProfileRequest request);
}
