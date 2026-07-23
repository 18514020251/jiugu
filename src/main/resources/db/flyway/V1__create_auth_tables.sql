-- 后台管理员
-- 1. 后台管理员表

CREATE TABLE `sys_admin` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username` VARCHAR(50) NOT NULL COMMENT '登录账号，唯一',
    `password_hash` VARCHAR(255) NOT NULL COMMENT '加密密码',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '管理员名称',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '0 禁用，1 正常',
    `last_login_at` DATETIME DEFAULT NULL COMMENT '最近登录时间',
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='后台管理员表';


-- 2. 小程序用户表

CREATE TABLE `app_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户 ID',
    `phone` CHAR(11) NOT NULL COMMENT '手机号，唯一',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '用户昵称，可空',
    `avatar_media_id` BIGINT DEFAULT NULL COMMENT '头像对应 media_file.id，可空',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '0 禁用，1 正常',
    `last_login_at` DATETIME DEFAULT NULL COMMENT '最近登录时间',
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='小程序用户表';



-- 3. 短信验证码表

CREATE TABLE `app_sms_code` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `phone` CHAR(11) NOT NULL COMMENT '手机号',
    `code` CHAR(6) NOT NULL COMMENT '验证码',
    `scene` VARCHAR(20) NOT NULL COMMENT '使用场景，如 LOGIN',
    `expire_at` DATETIME NOT NULL COMMENT '过期时间',
    `used` TINYINT NOT NULL DEFAULT 0 COMMENT '0 未使用，1 已使用',
    `used_at` DATETIME DEFAULT NULL COMMENT '使用时间',
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发送时间',
    PRIMARY KEY (`id`),
    KEY `idx_phone_scene_created` (`phone`, `scene`, `created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='短信验证码表';