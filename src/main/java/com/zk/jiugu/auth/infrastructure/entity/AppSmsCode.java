package com.zk.jiugu.auth.infrastructure.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 短信验证码表
 * </p>
 *
 * @author 昭兮
 * @since 2026-07-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("app_sms_code")
public class AppSmsCode implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 验证码
     */
    private String code;

    /**
     * 使用场景，如 LOGIN
     */
    private String scene;

    /**
     * 过期时间
     */
    private LocalDateTime expireAt;

    /**
     * 0 未使用，1 已使用
     */
    private Integer used;

    /**
     * 使用时间
     */
    private LocalDateTime usedAt;

    /**
     * 发送时间
     */
    private LocalDateTime createdAt;


}
