package com.zk.jiugu.common.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


/**
 * Sa-Token 配置
 *
 * @author 昭兮
 * @version 1.0
 * @date  2026-07-23 16:50
 */
@Configuration
public class SaTokenInterceptorConfig implements WebMvcConfigurer {

    /**
     * 注册 Sa-Token 注解拦截器。
     *
     * 未标注 Sa-Token 鉴权注解的接口默认公开访问；
     * 标注 @SaCheckLogin、@SaCheckPermission 等注解的接口执行鉴权。
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SaInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/error",
                        "/favicon.ico",
                        "/swagger-ui/**",
                        "/v3/api-docs/**"
                );
    }
}