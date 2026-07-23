-- 首页商品推荐关系
CREATE TABLE product_recommend (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '主键',
    product_id      BIGINT          NOT NULL                 COMMENT '商品ID',
    recommend_type  VARCHAR(32)     NOT NULL                 COMMENT '推荐区域编码，如JIUGU/MOUTAI/RED_WINE',
    sort            INT             NOT NULL DEFAULT 0       COMMENT '区域内排序',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_product_recommend (product_id, recommend_type),
    KEY idx_recommend_sort (recommend_type, sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='首页商品推荐关系';

-- 首页轮播图
CREATE TABLE home_banner (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '主键',
    title           VARCHAR(100)    DEFAULT NULL             COMMENT '标题',
    image_media_id  BIGINT          NOT NULL                 COMMENT '素材图片ID',
    jump_url        VARCHAR(255)    DEFAULT NULL             COMMENT '商品详情页面地址',
    sort            INT             NOT NULL DEFAULT 0       COMMENT '排序',
    status          TINYINT         NOT NULL DEFAULT 1       COMMENT '0 隐藏，1 显示',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_status_sort (status, sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='首页轮播图';

-- 热门搜索
CREATE TABLE hot_search (
    id              BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '主键',
    keyword         VARCHAR(100)    NOT NULL                 COMMENT '热门关键词',
    product_id      BIGINT          DEFAULT NULL             COMMENT '点击后进入的商品ID',
    search_count    BIGINT          NOT NULL DEFAULT 0       COMMENT '搜索次数',
    sort            INT             NOT NULL DEFAULT 0       COMMENT '展示排序',
    status          TINYINT         NOT NULL DEFAULT 1       COMMENT '0 隐藏，1 显示',
    created_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at      DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_keyword (keyword),
    KEY idx_status_sort (status, sort)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='热门搜索';