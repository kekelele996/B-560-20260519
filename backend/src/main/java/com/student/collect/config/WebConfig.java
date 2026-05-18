package com.student.collect.config;

import com.student.collect.security.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Web安全配置
 */
@Configuration
public class WebConfig {
    
    @Autowired
    private JwtAuthFilter jwtAuthFilter;
    
    /**
     * 注册JWT过滤器
     */
    @Bean
    public FilterRegistrationBean<JwtAuthFilter> jwtFilterRegistration() {
        FilterRegistrationBean<JwtAuthFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(jwtAuthFilter);
        registration.addUrlPatterns("/students/*", "/templates/*", "/submissions/*", "/auth/profile");
        registration.setName("jwtAuthFilter");
        registration.setOrder(1);
        return registration;
    }
}
