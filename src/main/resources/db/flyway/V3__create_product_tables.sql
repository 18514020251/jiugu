-- 商品分类（一、二级）
CREATE TABLE product_category (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '分类ID',
    parent_id       BIGINT          NOT NULL DEFAULT 0       COMMENT '父分类ID，一级分类为0',
    name            VARCHAR(50)     NOT NULL                 COMMENT '分类名称',
    icon_media_id   BIGINT          DEFAULT NULL             COMMENT '分类图片对应media_file.id',
    sort            INT             NOT NULL DEFAULT 0       COMMENT '排序',
    status          TINYINT         NOT NULL DEFAULT 1       COMMENT '0 停用，1 正常',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_parent_name (parent_id, name),
    KEY idx_parent_status (parent_id, status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类';

-- 商品主表
CREATE TABLE product (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '商品ID',
    product_code    VARCHAR(50)     NOT NULL                 COMMENT '商品编码',
    category_id     BIGINT          NOT NULL                 COMMENT '二级商品分类ID',
    name            VARCHAR(150)    NOT NULL                 COMMENT '商品名称',
    price           DECIMAL(10,2)   NOT NULL                 COMMENT '商品价格',
    raw_material    VARCHAR(255)    DEFAULT NULL             COMMENT '原料',
    alcohol_degree  DECIMAL(5,2)    DEFAULT NULL             COMMENT '酒精度',
    origin          VARCHAR(255)    DEFAULT NULL             COMMENT '产地或厂址',
    wine_type       VARCHAR(50)     DEFAULT NULL             COMMENT '酒品类型',
    net_content     VARCHAR(50)     DEFAULT NULL             COMMENT '净含量，如500ml',
    storage_advice  VARCHAR(255)    DEFAULT NULL             COMMENT '储存建议',
    company         VARCHAR(150)    DEFAULT NULL             COMMENT '公司',
    cover_media_id  BIGINT          DEFAULT NULL             COMMENT '商品封面素材ID',
    status          TINYINT         NOT NULL DEFAULT 1       COMMENT '0 下架，1 上架',
    is_deleted      TINYINT         NOT NULL DEFAULT 0       COMMENT '0 正常，1 回收站',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_product_code (product_code),
    KEY idx_category_status_deleted (category_id, status, is_deleted),
    KEY idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品主表';

-- 商品详情图片
CREATE TABLE product_media (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '主键',
    product_id      BIGINT          NOT NULL                 COMMENT '商品ID',
    media_id        BIGINT          NOT NULL                 COMMENT '素材文件ID',
    sort            INT             NOT NULL DEFAULT 0       COMMENT '图片顺序',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_product_media (product_id, media_id),
    KEY idx_product_sort (product_id, sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品详情图片';