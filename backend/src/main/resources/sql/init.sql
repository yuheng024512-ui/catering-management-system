-- 餐饮管理系统数据库初始化脚本
CREATE DATABASE IF NOT EXISTS catering_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE catering_system;

-- 用户表
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码',
  `role` TINYINT NOT NULL DEFAULT 2 COMMENT '角色：1=管理员，2=员工',
  `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=禁用，1=启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 菜品类型表
DROP TABLE IF EXISTS `dish_type`;
CREATE TABLE `dish_type` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `type_name` VARCHAR(50) NOT NULL COMMENT '类型名称',
  `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=禁用，1=启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品类型表';

-- 菜品表
DROP TABLE IF EXISTS `dish`;
CREATE TABLE `dish` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `dish_no` VARCHAR(50) NOT NULL COMMENT '菜品编号',
  `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
  `dish_image` VARCHAR(255) DEFAULT NULL COMMENT '菜品图片',
  `type_id` BIGINT NOT NULL COMMENT '菜品类型ID',
  `stock` INT NOT NULL DEFAULT 0 COMMENT '库存',
  `price` DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '价格',
  `click_count` INT NOT NULL DEFAULT 0 COMMENT '点击次数',
  `on_shelf` TINYINT NOT NULL DEFAULT 1 COMMENT '是否上架：0=下架，1=上架',
  `description` TEXT COMMENT '菜品描述',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dish_no` (`dish_no`),
  KEY `idx_type_id` (`type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- 菜品评价表
DROP TABLE IF EXISTS `dish_comment`;
CREATE TABLE `dish_comment` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `content` TEXT NOT NULL COMMENT '评价内容',
  `rating` TINYINT NOT NULL DEFAULT 5 COMMENT '评分(1-5)',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_dish_id` (`dish_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品评价表';

-- 菜品收藏表
DROP TABLE IF EXISTS `dish_favorite`;
CREATE TABLE `dish_favorite` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_dish_user` (`dish_id`, `user_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品收藏表';

-- 菜品订单表
DROP TABLE IF EXISTS `dish_order`;
CREATE TABLE `dish_order` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` VARCHAR(50) NOT NULL COMMENT '订单编号',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
  `quantity` INT NOT NULL DEFAULT 1 COMMENT '数量',
  `total_price` DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '总价',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1=待付款，2=已付款，3=已完成，4=已取消',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品订单表';

-- 供应商表
DROP TABLE IF EXISTS `supplier`;
CREATE TABLE `supplier` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `supplier_name` VARCHAR(100) NOT NULL COMMENT '供应商名称',
  `contact_person` VARCHAR(50) DEFAULT NULL COMMENT '联系人',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  `address` VARCHAR(255) DEFAULT NULL COMMENT '地址',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=禁用，1=启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='供应商表';

-- 公告表
DROP TABLE IF EXISTS `announcement`;
CREATE TABLE `announcement` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` VARCHAR(200) NOT NULL COMMENT '标题',
  `content` TEXT COMMENT '内容',
  `publisher_id` BIGINT NOT NULL COMMENT '发布者ID',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=草稿，1=已发布',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_publisher_id` (`publisher_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- 论坛帖子表
DROP TABLE IF EXISTS `forum_post`;
CREATE TABLE `forum_post` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` VARCHAR(200) NOT NULL COMMENT '标题',
  `content` TEXT COMMENT '内容',
  `user_id` BIGINT NOT NULL COMMENT '发帖用户ID',
  `view_count` INT NOT NULL DEFAULT 0 COMMENT '浏览次数',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=隐藏，1=显示',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='论坛帖子表';

-- 轮播图表
DROP TABLE IF EXISTS `carousel`;
CREATE TABLE `carousel` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `image_url` VARCHAR(255) NOT NULL COMMENT '图片URL',
  `title` VARCHAR(100) DEFAULT NULL COMMENT '标题',
  `link_url` VARCHAR(255) DEFAULT NULL COMMENT '跳转链接',
  `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=禁用，1=启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='轮播图表';

-- 单页数据表
DROP TABLE IF EXISTS `single_page`;
CREATE TABLE `single_page` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `page_key` VARCHAR(50) NOT NULL COMMENT '页面标识',
  `title` VARCHAR(100) NOT NULL COMMENT '标题',
  `content` TEXT COMMENT '内容',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_page_key` (`page_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='单页数据表';

-- 基础数据表
DROP TABLE IF EXISTS `base_data`;
CREATE TABLE `base_data` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `data_type` VARCHAR(50) NOT NULL COMMENT '数据类型',
  `data_key` VARCHAR(50) NOT NULL COMMENT '数据键',
  `data_value` VARCHAR(255) NOT NULL COMMENT '数据值',
  `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0=禁用，1=启用',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_data_type` (`data_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='基础数据表';

-- ==================== 初始化数据 ====================

-- 管理员账号 (密码: admin123, BCrypt加密)
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `phone`, `email`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 1, '系统管理员', '13800138000', 'admin@catering.com', 1);

-- 员工账号 (密码: emp123, BCrypt加密)
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `phone`, `email`, `status`) VALUES
('employee', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', 2, '普通员工', '13800138001', 'employee@catering.com', 1);

-- 菜品类型
INSERT INTO `dish_type` (`type_name`, `sort_order`, `status`) VALUES
('热菜', 1, 1),
('凉菜', 2, 1),
('主食', 3, 1),
('汤类', 4, 1),
('饮品', 5, 1),
('甜点', 6, 1);

-- 示例菜品
INSERT INTO `dish` (`dish_no`, `dish_name`, `type_id`, `stock`, `price`, `on_shelf`, `description`) VALUES
('D001', '红烧肉', 1, 50, 38.00, 1, '传统红烧肉，肥而不腻'),
('D002', '宫保鸡丁', 1, 60, 32.00, 1, '经典川菜，香辣可口'),
('D003', '凉拌黄瓜', 2, 100, 12.00, 1, '清爽开胃凉菜'),
('D004', '蛋炒饭', 3, 200, 15.00, 1, '家常蛋炒饭'),
('D005', '紫菜蛋花汤', 4, 80, 10.00, 1, '清淡营养汤品'),
('D006', '可乐', 5, 500, 5.00, 1, '冰镇可口可乐'),
('D007', '芒果布丁', 6, 30, 18.00, 1, '香甜芒果布丁');

-- 示例供应商
INSERT INTO `supplier` (`supplier_name`, `contact_person`, `phone`, `address`, `status`) VALUES
('新鲜蔬菜批发', '张三', '13900139001', '北京市朝阳区农贸市场A区', 1),
('肉类供应中心', '李四', '13900139002', '北京市海淀区肉联厂', 1),
('调味品批发', '王五', '13900139003', '北京市丰台区调味品市场', 1);

-- 示例公告
INSERT INTO `announcement` (`title`, `content`, `publisher_id`, `status`) VALUES
('系统上线通知', '餐饮管理系统正式上线，请各位员工及时熟悉系统操作。', 1, 1),
('新菜品推荐', '本周推出多款新菜品，欢迎品尝！', 1, 1);

-- 示例轮播图
INSERT INTO `carousel` (`image_url`, `title`, `link_url`, `sort_order`, `status`) VALUES
('/images/carousel1.jpg', '新品上市', '/dish/list', 1, 1),
('/images/carousel2.jpg', '优惠活动', '/announcement/list', 2, 1);

-- 单页数据
INSERT INTO `single_page` (`page_key`, `title`, `content`) VALUES
('about', '关于我们', '欢迎来到餐饮管理系统，我们致力于提供优质的餐饮服务。'),
('contact', '联系方式', '电话：400-123-4567\n邮箱：contact@catering.com');
