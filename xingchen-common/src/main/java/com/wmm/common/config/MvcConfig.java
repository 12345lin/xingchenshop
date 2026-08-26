package com.wmm.common.config;

import com.wmm.common.interceptors.IdempotentInterceptor;
import com.wmm.common.interceptors.UserInfoInterceptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@ConditionalOnClass(DispatcherServlet.class)
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new UserInfoInterceptor());
        // 幂等拦截器基于单机内存，微服务下跨服务 token 不同步，暂时禁用
        // 如需防重复提交，后续改为 Redis 实现
        // registry.addInterceptor(new IdempotentInterceptor());
    }
}