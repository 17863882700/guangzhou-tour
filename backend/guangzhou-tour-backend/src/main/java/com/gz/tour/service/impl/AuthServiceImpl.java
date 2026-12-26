package com.gz.tour.service.impl;

import com.gz.tour.dto.LoginRequest;
import com.gz.tour.dto.LoginResponse;
import com.gz.tour.dto.ProfileRequest;
import com.gz.tour.dto.RegisterRequest;
import com.gz.tour.entity.User;
import com.gz.tour.mapper.UserMapper;
import com.gz.tour.service.AuthService;
import com.gz.tour.util.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private TokenUtil tokenUtil;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userMapper.selectByUsername(request.getUsername().trim());
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        return toResponse(user);
    }

    @Override
    public LoginResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();
        User exist = userMapper.selectByUsername(username);
        if (exist != null) {
            throw new IllegalArgumentException("用户名已被注册");
        }

        User user = new User();
        user.setUsername(username);
        // 密码仅存储 BCrypt 哈希，不保存明文
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        String nickname = request.getNickname() == null || request.getNickname().isBlank()
                ? username : request.getNickname().trim();
        user.setNickname(nickname);
        user.setRole("USER");
        userMapper.insert(user);

        return toResponse(user);
    }

    @Override
    public LoginResponse currentUser(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        return toResponse(user);
    }

    @Override
    public LoginResponse updateProfile(Long userId, ProfileRequest request) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new IllegalArgumentException("用户不存在");
        }
        if (request.getNickname() != null && !request.getNickname().isBlank()) {
            user.setNickname(request.getNickname().trim());
        }
        if (request.getAvatar() != null) {
            user.setAvatar(request.getAvatar().trim());
        }
        userMapper.updateProfile(user.getId(), user.getNickname(), user.getAvatar());
        return toResponse(user);
    }

    private LoginResponse toResponse(User user) {
        LoginResponse resp = new LoginResponse();
        resp.setToken(tokenUtil.generate(user.getId(), user.getUsername(), user.getRole()));
        resp.setUserId(user.getId());
        resp.setUsername(user.getUsername());
        resp.setNickname(user.getNickname());
        resp.setAvatar(user.getAvatar());
        resp.setRole(user.getRole());
        return resp;
    }
}
