package com.zk.jiugu.common.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


/**
 * Sa-Token 配置
 *
 * @author 昭兮
 * @version 1.0
 * @date 2026-07-23
 */
@Configuration
public class SaTokenInterceptorConfig implements WebMvcConfigurer {


    @Override
    public void addInterceptors(InterceptorRegistry registry) {


        registry.addInterceptor(
                        new SaInterceptor(handle -> {
                            StpUtil.checkLogin();
                        })
                )
                // 需要登录的接口
                .addPathPatterns(
                        "/**"
                )
                // 放行接口
                .excludePathPatterns(
                        // 登录
                        "/auth/**",
                        // Swagger
                        "/swagger-ui/**",
                        "/v3/api-docs/**"
                );
    }
}