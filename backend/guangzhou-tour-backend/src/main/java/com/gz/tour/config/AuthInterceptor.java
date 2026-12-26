package com.gz.tour.config;

import com.gz.tour.util.TokenUtil;
import com.gz.tour.util.TokenUtil.Payload;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 后台鉴权拦截器：
 * - 校验请求头 Authorization: Bearer <token> 是否有效、是否过期
 * - /admin/** 仅允许角色为 ADMIN 的访问
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private TokenUtil tokenUtil;

    public static final String CURRENT_USER = "currentPayload";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String authorization = request.getHeader("Authorization");
        String token = null;
        if (authorization != null && authorization.startsWith("Bearer ")) {
            token = authorization.substring(7);
        }

        Payload payload = tokenUtil.parse(token);
        if (payload == null) {
            throw new IllegalArgumentException("未登录或登录已过期");
        }
        if (!"ADMIN".equals(payload.role)) {
            throw new IllegalArgumentException("无后台访问权限");
        }

        request.setAttribute(CURRENT_USER, payload);
        return true;
    }
}
