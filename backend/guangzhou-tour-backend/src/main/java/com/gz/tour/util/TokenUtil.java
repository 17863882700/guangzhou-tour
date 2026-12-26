package com.gz.tour.util;

import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * 轻量 token 工具：无第三方依赖，格式 base64(payload).hmacSha256签名
 * payload 内含 userId、username、role、expireAt
 */
@Component
public class TokenUtil {

    /** 签名密钥（演示阶段固定，生产环境应放配置中心并定期轮换） */
    private static final String SECRET = "gz-tour-secret-2026";

    /** token 有效期：24 小时（毫秒） */
    private static final long EXPIRE_MILLIS = 24L * 60 * 60 * 1000;

    /**
     * 解析后的 token 载荷
     */
    public static class Payload {
        public Long userId;
        public String username;
        public String role;
        public long expireAt;
    }

    /**
     * 生成 token
     */
    public String generate(Long userId, String username, String role) {
        long expireAt = System.currentTimeMillis() + EXPIRE_MILLIS;
        String payload = userId + "|" + username + "|" + role + "|" + expireAt;
        String payloadBase64 = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        String sign = hmacSha256(payloadBase64);
        return payloadBase64 + "." + sign;
    }

    /**
     * 校验并解析 token；无效或过期返回 null
     */
    public Payload parse(String token) {
        if (token == null || token.isBlank()) {
            return null;
        }
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 2) {
                return null;
            }
            String payloadBase64 = parts[0];
            String sign = parts[1];
            if (!hmacSha256(payloadBase64).equals(sign)) {
                return null;
            }
            String payload = new String(Base64.getUrlDecoder().decode(payloadBase64), StandardCharsets.UTF_8);
            String[] fields = payload.split("\\|");
            if (fields.length != 4) {
                return null;
            }
            Payload p = new Payload();
            p.userId = Long.valueOf(fields[0]);
            p.username = fields[1];
            p.role = fields[2];
            p.expireAt = Long.parseLong(fields[3]);
            if (p.expireAt < System.currentTimeMillis()) {
                return null;
            }
            return p;
        } catch (Exception e) {
            return null;
        }
    }

    private String hmacSha256(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec key = new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(key);
            byte[] bytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new IllegalStateException("签名生成失败", e);
        }
    }
}
