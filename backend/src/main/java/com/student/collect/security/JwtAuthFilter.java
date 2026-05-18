package com.student.collect.security;

import com.alibaba.fastjson2.JSON;
import com.student.collect.common.Result;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.IOException;

/**
 * JWT认证过滤器
 */
@Component
public class JwtAuthFilter implements Filter {
    
    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
    private static final String AUTH_HEADER = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // 获取Token
        String authHeader = httpRequest.getHeader(AUTH_HEADER);
        
        if (!StringUtils.hasText(authHeader) || !authHeader.startsWith(TOKEN_PREFIX)) {
            sendUnauthorized(httpResponse, "请先登录");
            return;
        }
        
        String token = authHeader.substring(TOKEN_PREFIX.length());
        
        try {
            // 验证Token
            if (!jwtUtils.validateToken(token)) {
                sendUnauthorized(httpResponse, "Token无效");
                return;
            }
            
            // 将用户信息存入请求属性
            Long userId = jwtUtils.getUserId(token);
            String username = jwtUtils.getUsername(token);
            String role = jwtUtils.getRole(token);
            
            httpRequest.setAttribute("userId", userId);
            httpRequest.setAttribute("username", username);
            httpRequest.setAttribute("role", role);
            
            log.debug("用户认证成功: userId={}, username={}, role={}", userId, username, role);
            
            chain.doFilter(request, response);
            
        } catch (ExpiredJwtException e) {
            sendUnauthorized(httpResponse, "Token已过期，请重新登录");
        } catch (Exception e) {
            log.error("Token验证失败", e);
            sendUnauthorized(httpResponse, "Token验证失败");
        }
    }
    
    private void sendUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.getWriter().write(JSON.toJSONString(Result.unauthorized(message)));
    }
}
