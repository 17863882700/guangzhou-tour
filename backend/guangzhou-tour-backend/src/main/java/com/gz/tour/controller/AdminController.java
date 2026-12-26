package com.gz.tour.controller;

import com.gz.tour.common.Result;
import com.gz.tour.config.AuthInterceptor;
import com.gz.tour.util.TokenUtil.Payload;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 后台自检接口（验证登录鉴权是否生效），后续业务 CRUD 接口也放在 /admin 下
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/me")
    public Result<Map<String, Object>> me(HttpServletRequest request) {
        Payload payload = (Payload) request.getAttribute(AuthInterceptor.CURRENT_USER);
        Map<String, Object> data = new HashMap<>();
        data.put("userId", payload.userId);
        data.put("username", payload.username);
        data.put("role", payload.role);
        return Result.success(data);
    }
}
