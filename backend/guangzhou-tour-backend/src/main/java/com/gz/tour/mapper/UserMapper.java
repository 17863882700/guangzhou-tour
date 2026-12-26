package com.gz.tour.mapper;

import com.gz.tour.entity.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {

    /**
     * 根据登录名查询用户
     */
    User selectByUsername(@Param("username") String username);

    /**
     * 根据主键查询用户
     */
    User selectById(@Param("id") Long id);

    /**
     * 新增用户，主键回填
     */
    int insert(User user);

    /**
     * 查询全部用户（用于密码加密迁移等场景）
     */
    java.util.List<User> selectAll();

    /**
     * 更新用户密码（存加密后的哈希）
     */
    int updatePassword(@Param("id") Long id, @Param("password") String password);

    /**
     * 更新个人资料（昵称、头像）
     */
    int updateProfile(@Param("id") Long id, @Param("nickname") String nickname, @Param("avatar") String avatar);
}
