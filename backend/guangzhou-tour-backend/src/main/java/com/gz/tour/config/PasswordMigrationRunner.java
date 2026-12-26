package com.gz.tour.config;

import com.gz.tour.entity.User;
import com.gz.tour.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 启动时一次性迁移：历史明文密码转为 BCrypt 哈希。
 * BCrypt 哈希以 $2 开头（$2a/$2b/$2y），据此识别仍为明文的记录。
 */
@Component
public class PasswordMigrationRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(PasswordMigrationRunner.class);

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        List<User> users = userMapper.selectAll();
        int migrated = 0;
        for (User user : users) {
            String raw = user.getPassword();
            if (raw == null || raw.startsWith("$2")) {
                continue;
            }
            userMapper.updatePassword(user.getId(), passwordEncoder.encode(raw));
            migrated++;
        }
        if (migrated > 0) {
            log.info("密码加密迁移完成，共处理 {} 个旧明文账号", migrated);
        }
    }
}
