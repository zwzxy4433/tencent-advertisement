-- Database: tencent_advertisement

-- 广告账户主表，记录账户基本信息
CREATE TABLE ad_account (
    id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    account_id VARCHAR(64) NOT NULL COMMENT '账户唯一标识',
    advertiser_id VARCHAR(64) NOT NULL COMMENT '广告主标识',
    account_name VARCHAR(128) COMMENT '账户名称',
    status TINYINT DEFAULT 1 COMMENT '账户状态：1启用 0停用',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uniq_account_id (account_id),
    KEY idx_advertiser (advertiser_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='广告账户';

-- 每日投放指标表，记录账户各指标
CREATE TABLE ad_account_daily_stats (
    id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    account_id VARCHAR(64) NOT NULL COMMENT '广告账户ID',
    stat_date DATE NOT NULL COMMENT '统计日期',
    cost DECIMAL(18, 2) NOT NULL DEFAULT 0 COMMENT '广告花费',
    view_count BIGINT NOT NULL DEFAULT 0 COMMENT '曝光量',
    click_count BIGINT NOT NULL DEFAULT 0 COMMENT '点击量',
    register_count BIGINT NOT NULL DEFAULT 0 COMMENT '注册量',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uniq_account_date (account_id, stat_date),
    KEY idx_stat_date (stat_date),
    CONSTRAINT fk_stats_account FOREIGN KEY (account_id) REFERENCES ad_account (account_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='广告账户每日统计';

-- 用户注册表，记录投放带来的注册用户
CREATE TABLE user_register (
    id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    open_id VARCHAR(128) NOT NULL COMMENT '用户标识',
    account_id VARCHAR(64) NOT NULL COMMENT '对应广告账户ID',
    register_time DATETIME NOT NULL COMMENT '用户注册时间',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    KEY idx_open_id (open_id),
    KEY idx_account_register_time (account_id, register_time),
    KEY idx_register_time (register_time),
    CONSTRAINT fk_register_account FOREIGN KEY (account_id) REFERENCES ad_account (account_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='投放注册用户';

-- 用户订单表，记录注册用户的付费行为
CREATE TABLE user_order (
    id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    open_id VARCHAR(128) NOT NULL COMMENT '用户标识',
    order_time DATETIME NOT NULL COMMENT '下单时间',
    pay_time DATETIME COMMENT '付款时间',
    order_amount DECIMAL(18, 2) NOT NULL DEFAULT 0 COMMENT '订单金额',
    order_status TINYINT DEFAULT 1 COMMENT '订单状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    KEY idx_open_order_time (open_id, order_time),
    KEY idx_order_time (order_time),
    KEY idx_pay_time (pay_time),
    CONSTRAINT fk_order_user FOREIGN KEY (open_id) REFERENCES user_register (open_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='注册用户订单';

