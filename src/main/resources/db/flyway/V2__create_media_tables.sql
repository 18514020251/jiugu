-- 素材分类
CREATE TABLE media_category (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '分类ID',
    name            VARCHAR(50)     NOT NULL                 COMMENT '分类名称',
    sort            INT             NOT NULL DEFAULT 0       COMMENT '排序',
    status          TINYINT         NOT NULL DEFAULT 1       COMMENT '0 停用，1 正常',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_status_sort (status, sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='素材分类';

-- 素材文件
CREATE TABLE media_file (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '文件ID',
    category_id     BIGINT          NOT NULL                 COMMENT '素材分类ID',
    bucket_name     VARCHAR(63)     NOT NULL                 COMMENT 'MinIO bucket',
    object_key      VARCHAR(255)    NOT NULL                 COMMENT 'MinIO对象键',
    original_name   VARCHAR(255)    DEFAULT NULL             COMMENT '原始文件名',
    content_type    VARCHAR(100)    DEFAULT NULL             COMMENT 'MIME类型',
    file_size       BIGINT          NOT NULL DEFAULT 0       COMMENT '文件大小，字节',
    is_deleted      TINYINT         NOT NULL DEFAULT 0       COMMENT '0 正常，1 已删除',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_category_deleted (category_id, is_deleted),
    UNIQUE KEY uk_bucket_object (bucket_name, object_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='素材文件';