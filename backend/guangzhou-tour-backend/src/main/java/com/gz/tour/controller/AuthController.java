package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.dto.LoginRequest;
import com.gz.tour.dto.LoginResponse;
import com.gz.tour.dto.ProfileRequest;
import com.gz.tour.dto.RegisterRequest;
import com.gz.tour.service.AuthService;
import com.gz.tour.service.UploadService;
import com.gz.tour.util.TokenUtil;
import com.gz.tour.util.TokenUtil.Payload;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 登录认证接口
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UploadService uploadService;

    @Autowired
    private TokenUtil tokenUtil;

    /**
     * 账号密码登录，成功返回 token 与用户信息
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return Result.success("登录成功", authService.login(request));
    }

    /**
     * 游客自助注册，注册成功直接返回登录信息
     */
    @PostMapping("/register")
    public Result<LoginResponse> register(@Valid @RequestBody RegisterRequest request) {
        return Result.success("注册成功", authService.register(request));
    }

    /**
     * 获取当前登录用户（根据请求头 token 解析）
     */
    @GetMapping("/me")
    public Result<LoginResponse> me(HttpServletRequest request) {
        Payload payload = parsePayload(request);
        return Result.success(authService.currentUser(payload.userId));
    }

    /**
     * 更新当前用户个人资料（昵称、头像）
     */
    @PutMapping("/profile")
    public Result<LoginResponse> updateProfile(@RequestBody ProfileRequest request, HttpServletRequest httpRequest) {
        Payload payload = parsePayload(httpRequest);
        return Result.success("资料已更新", authService.updateProfile(payload.userId, request));
    }

    /**
     * 当前登录用户上传头像，返回相对路径
     */
    @PostMapping("/upload/avatar")
    public Result<String> uploadAvatar(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException {
        parsePayload(request);
        return Result.success(uploadService.saveImage(file));
    }

    private Payload parsePayload(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        String token = null;
        if (authorization != null && authorization.startsWith("Bearer ")) {
            token = authorization.substring(7);
        }
        Payload payload = tokenUtil.parse(token);
        if (payload == null) {
            throw new IllegalArgumentException("未登录或登录已过期");
        }
        return payload;
    }
}
