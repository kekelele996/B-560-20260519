package com.student.collect.service;

import com.student.collect.dto.LoginRequest;
import com.student.collect.dto.RegisterRequest;
import com.student.collect.entity.User;
import com.student.collect.exception.BusinessException;
import com.student.collect.mapper.UserMapper;
import com.student.collect.security.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 认证服务
 */
@Service
public class AuthService {
    
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    /**
     * 用户登录
     */
    public Map<String, Object> login(LoginRequest request) {
        log.info("用户登录: username={}", request.getUsername());
        
        // 查询用户
        User user = userMapper.selectByUsername(request.getUsername());
        if (user == null) {
            throw BusinessException.of(401, "用户名或密码错误");
        }
        
        // 验证密码
        String encryptedPassword = encryptPassword(request.getPassword());
        if (!encryptedPassword.equals(user.getPassword())) {
            throw BusinessException.of(401, "用户名或密码错误");
        }
        
        // 检查用户状态
        if (user.getStatus() == 0) {
            throw BusinessException.of(403, "账号已被禁用");
        }
        
        // 生成Token
        String token = jwtUtils.generateToken(user.getId(), user.getUsername(), user.getRole());
        
        // 构建返回数据
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("userId", user.getId());
        result.put("username", user.getUsername());
        result.put("nickname", user.getNickname());
        result.put("role", user.getRole());
        result.put("avatar", user.getAvatar());
        
        log.info("用户登录成功: userId={}", user.getId());
        return result;
    }
    
    /**
     * 用户注册
     */
    public void register(RegisterRequest request) {
        log.info("用户注册: username={}", request.getUsername());
        
        // 检查用户名是否已存在
        User existUser = userMapper.selectByUsername(request.getUsername());
        if (existUser != null) {
            throw BusinessException.of(400, "用户名已存在");
        }
        
        // 创建用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encryptPassword(request.getPassword()));
        user.setNickname(request.getNickname() != null ? request.getNickname() : request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setRole("USER");
        user.setStatus(1);
        user.setDeleted(0);
        
        userMapper.insert(user);
        log.info("用户注册成功: userId={}", user.getId());
    }
    
    /**
     * 获取用户信息
     */
    public User getProfile(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw BusinessException.notFound("用户不存在");
        }
        // 清除密码
        user.setPassword(null);
        return user;
    }
    
    /**
     * 密码加密
     */
    private String encryptPassword(String password) {
        return DigestUtils.md5DigestAsHex(("student_salt_" + password).getBytes(StandardCharsets.UTF_8));
    }
}
