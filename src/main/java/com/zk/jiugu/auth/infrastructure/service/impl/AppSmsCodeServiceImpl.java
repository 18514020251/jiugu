package com.zk.jiugu.auth.infrastructure.service.impl;

import com.zk.jiugu.auth.infrastructure.entity.AppSmsCode;
import com.zk.jiugu.auth.infrastructure.mapper.AppSmsCodeMapper;
import com.zk.jiugu.auth.infrastructure.service.IAppSmsCodeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 短信验证码表 服务实现类
 * </p>
 *
 * @author 昭兮
 * @since 2026-07-23
 */
@Service
public class AppSmsCodeServiceImpl extends ServiceImpl<AppSmsCodeMapper, AppSmsCode> implements IAppSmsCodeService {

}
