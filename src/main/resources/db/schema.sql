-- 创建数据库
DROP DATABASE IF EXISTS ticket_platform;
CREATE DATABASE IF NOT EXISTS ticket_platform DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ticket_platform;

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码',
    `phone` VARCHAR(11) NOT NULL COMMENT '手机号',
    `gender` VARCHAR(10) DEFAULT 'male' COMMENT '性别: male/female/other',
    `avatar` VARCHAR(500) COMMENT '头像地址',
    `interests` VARCHAR(500) COMMENT '感兴趣的票类，JSON格式',
    `register_date` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 票务表
CREATE TABLE IF NOT EXISTS `ticket` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '票务ID',
    `title` VARCHAR(200) NOT NULL COMMENT '票务标题',
    `category` VARCHAR(50) NOT NULL COMMENT '分类: drama/concert/sports/festival/talk/comedy/other',
    `date` DATE NOT NULL COMMENT '演出日期',
    `location` VARCHAR(200) NOT NULL COMMENT '演出地点',
    `price` DECIMAL(10,2) NOT NULL COMMENT '价格',
    `image` VARCHAR(500) COMMENT '图片地址',
    `description` TEXT COMMENT '描述',
    `is_hot` TINYINT(1) DEFAULT 0 COMMENT '是否热门: 0否 1是',
    `is_flash_sale` TINYINT(1) DEFAULT 0 COMMENT '是否秒杀: 0否 1是',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='票务表';

-- 想看表（收藏表）
CREATE TABLE IF NOT EXISTS `wishlist` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `ticket_id` BIGINT NOT NULL COMMENT '票务ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY `uk_user_ticket` (`user_id`, `ticket_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`ticket_id`) REFERENCES `ticket`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='想看表';

-- 订单表
CREATE TABLE IF NOT EXISTS `order` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '订单ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `ticket_id` BIGINT NOT NULL COMMENT '票务ID',
    `price` DECIMAL(10,2) NOT NULL COMMENT '价格',
    `seat` VARCHAR(50) COMMENT '座位信息',
    `status` VARCHAR(20) DEFAULT '已购买' COMMENT '订单状态',
    `purchase_date` DATE NOT NULL COMMENT '购买日期',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`ticket_id`) REFERENCES `ticket`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 观演人表
CREATE TABLE IF NOT EXISTS `viewer` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `id_card` VARCHAR(18) NOT NULL COMMENT '身份证号',
    `add_date` DATE NOT NULL COMMENT '添加日期',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='观演人表';

-- 地址表
CREATE TABLE IF NOT EXISTS `address` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `detail` VARCHAR(500) NOT NULL COMMENT '详细地址',
    `recipient_name` VARCHAR(50) NOT NULL COMMENT '收件人姓名',
    `recipient_phone` VARCHAR(11) NOT NULL COMMENT '收件人电话',
    `is_default` TINYINT(1) DEFAULT 0 COMMENT '是否默认地址: 0否 1是',
    `add_date` DATE NOT NULL COMMENT '添加日期',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址表';



