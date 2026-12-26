package com.gz.tour.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码加密配置：BCrypt（自带盐值、单向哈希）。
 * 仅引入加密器，不装配完整 Spring Security 过滤链。
 */
@Configuration
public class PasswordEncoderConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        // strength=10，计算量与安全性的常用折中
        return new BCryptPasswordEncoder(10);
    }
}
