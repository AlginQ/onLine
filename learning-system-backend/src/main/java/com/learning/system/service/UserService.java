package com.learning.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learning.system.dto.LoginDTO;
import com.learning.system.dto.RegisterDTO;
import com.learning.system.entity.User;

/**
 * 用户服务接口
 *
 * @author AlginQ
 * @since 2026-02-15
 */
public interface UserService extends IService<User> {
    
    /**
     * 用户登录
     */
    String login(LoginDTO loginDTO);
    
    /**
     * 用户注册
     */
    boolean register(RegisterDTO registerDTO);
    
    /**
     * 根据用户名获取用户信息
     */
    User getUserByUsername(String username);
    
    /**
     * 根据邮箱获取用户信息
     */
    User getUserByEmail(String email);
    
    /**
     * 验证用户密码
     */
    boolean validatePassword(String rawPassword, String encodedPassword);
    
    /**
     * 加密密码
     */
    String encodePassword(String password);
}