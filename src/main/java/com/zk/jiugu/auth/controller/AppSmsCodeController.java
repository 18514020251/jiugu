package com.zk.jiugu.auth.controller;

import com.zk.jiugu.auth.infrastructure.service.IAppSmsCodeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 短信验证码表 前端控制器
 * </p>
 *
 * @author 昭兮
 * @since 2026-07-23
 */
@RestController
@RequestMapping("/app-sms-code")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "验证码相关接口")
public class AppSmsCodeController {

    private final IAppSmsCodeService service;


}
