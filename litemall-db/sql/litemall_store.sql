-- 门店信息表
DROP TABLE IF EXISTS `litemall_store`;
CREATE TABLE `litemall_store` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(63) NOT NULL DEFAULT '' COMMENT '门店名称',
  `address` varchar(127) NOT NULL DEFAULT '' COMMENT '门店地址',
  `phone` varchar(20) NOT NULL DEFAULT '' COMMENT '门店电话',
  `latitude` decimal(10,8) DEFAULT NULL COMMENT '门店纬度',
  `longitude` decimal(11,8) DEFAULT NULL COMMENT '门店经度',
  `description` varchar(255) DEFAULT '' COMMENT '门店描述',
  `pic_url` varchar(255) DEFAULT '' COMMENT '门店图片',
  `business_hours` varchar(127) DEFAULT '' COMMENT '营业时间',
  `status` tinyint(1) DEFAULT '1' COMMENT '门店状态：0关闭，1正常',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店信息表';

-- 店员信息表
DROP TABLE IF EXISTS `litemall_store_staff`;
CREATE TABLE `litemall_store_staff` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `user_id` int(11) NOT NULL DEFAULT '0' COMMENT '用户ID',
  `name` varchar(63) NOT NULL DEFAULT '' COMMENT '店员姓名',
  `phone` varchar(20) NOT NULL DEFAULT '' COMMENT '店员电话',
  `position` varchar(31) DEFAULT '' COMMENT '职位',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0离职，1在职',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店员信息表';

-- 门店库存表
DROP TABLE IF EXISTS `litemall_store_inventory`;
CREATE TABLE `litemall_store_inventory` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `product_id` int(11) NOT NULL DEFAULT '0' COMMENT '商品货品ID',
  `quantity` int(11) NOT NULL DEFAULT '0' COMMENT '库存数量',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店库存表';

-- 核销记录表
DROP TABLE IF EXISTS `litemall_store_verification`;
CREATE TABLE `litemall_store_verification` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `staff_id` int(11) DEFAULT '0' COMMENT '核销店员ID',
  `user_id` int(11) NOT NULL DEFAULT '0' COMMENT '用户ID',
  `type` tinyint(1) NOT NULL DEFAULT '0' COMMENT '核销类型：0订单自提，1优惠券，2促销活动',
  `target_id` int(11) NOT NULL DEFAULT '0' COMMENT '核销目标ID：订单ID、优惠券ID或活动ID',
  `code` varchar(63) DEFAULT NULL COMMENT '核销码',
  `status` tinyint(1) DEFAULT '1' COMMENT '核销状态：0失败，1成功',
  `add_time` datetime DEFAULT NULL COMMENT '核销时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `staff_id` (`staff_id`),
  KEY `user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='核销记录表';

-- 店员绩效表
DROP TABLE IF EXISTS `litemall_store_performance`;
CREATE TABLE `litemall_store_performance` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `staff_id` int(11) NOT NULL DEFAULT '0' COMMENT '店员ID',
  `month` varchar(7) NOT NULL DEFAULT '' COMMENT '统计月份，格式：YYYY-MM',
  `order_count` int(11) DEFAULT '0' COMMENT '核销订单数',
  `coupon_count` int(11) DEFAULT '0' COMMENT '核销优惠券数',
  `activity_count` int(11) DEFAULT '0' COMMENT '核销活动数',
  `sales_amount` decimal(10,2) DEFAULT '0.00' COMMENT '销售金额',
  `commission` decimal(10,2) DEFAULT '0.00' COMMENT '佣金',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `staff_id` (`staff_id`),
  KEY `month` (`month`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店员绩效表';

-- 门店促销活动表
DROP TABLE IF EXISTS `litemall_store_activity`;
CREATE TABLE `litemall_store_activity` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `name` varchar(63) NOT NULL DEFAULT '' COMMENT '活动名称',
  `description` varchar(255) DEFAULT '' COMMENT '活动描述',
  `start_time` datetime DEFAULT NULL COMMENT '活动开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '活动结束时间',
  `type` tinyint(1) DEFAULT '0' COMMENT '活动类型：0满减，1折扣，2买赠',
  `rules` varchar(1023) DEFAULT NULL COMMENT '活动规则，JSON格式',
  `status` tinyint(1) DEFAULT '1' COMMENT '活动状态：0未开始，1进行中，2已结束',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店促销活动表';

-- 门店优惠券表
DROP TABLE IF EXISTS `litemall_store_coupon`;
CREATE TABLE `litemall_store_coupon` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `name` varchar(63) NOT NULL DEFAULT '' COMMENT '优惠券名称',
  `description` varchar(255) DEFAULT '' COMMENT '优惠券描述',
  `type` tinyint(1) DEFAULT '0' COMMENT '优惠券类型：0满减券，1折扣券，2代金券',
  `value` decimal(10,2) DEFAULT '0.00' COMMENT '优惠券价值',
  `min_amount` decimal(10,2) DEFAULT '0.00' COMMENT '使用门槛金额',
  `start_time` datetime DEFAULT NULL COMMENT '有效期开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '有效期结束时间',
  `total` int(11) DEFAULT '0' COMMENT '总发行量',
  `used` int(11) DEFAULT '0' COMMENT '已使用数量',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0未开始，1进行中，2已结束',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店优惠券表';

-- 用户到店消费行为表
DROP TABLE IF EXISTS `litemall_store_behavior`;
CREATE TABLE `litemall_store_behavior` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `store_id` int(11) NOT NULL DEFAULT '0' COMMENT '门店ID',
  `user_id` int(11) NOT NULL DEFAULT '0' COMMENT '用户ID',
  `type` tinyint(1) NOT NULL DEFAULT '0' COMMENT '行为类型：0到店，1浏览商品，2购买商品，3参与活动，4使用优惠券',
  `target_id` int(11) DEFAULT '0' COMMENT '行为目标ID：商品ID、活动ID或优惠券ID',
  `duration` int(11) DEFAULT '0' COMMENT '停留时长（秒）',
  `add_time` datetime DEFAULT NULL COMMENT '行为时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `store_id` (`store_id`),
  KEY `user_id` (`user_id`),
  KEY `type` (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户到店消费行为表';

-- 修改订单表，添加门店相关字段
ALTER TABLE `litemall_order` ADD COLUMN `store_id` int(11) DEFAULT '0' COMMENT '门店ID';
ALTER TABLE `litemall_order` ADD COLUMN `pickup_type` tinyint(1) DEFAULT '0' COMMENT '提货方式：0快递配送，1到店自提';
ALTER TABLE `litemall_order` ADD COLUMN `verification_code` varchar(63) DEFAULT NULL COMMENT '自提核销码';
ALTER TABLE `litemall_order` ADD COLUMN `verification_time` datetime DEFAULT NULL COMMENT '核销时间';
ALTER TABLE `litemall_order` ADD COLUMN `verification_staff_id` int(11) DEFAULT '0' COMMENT '核销店员ID';

-- 修改商品货品表，添加默认库存字段
ALTER TABLE `litemall_goods_product` ADD COLUMN `default_stock` int(11) DEFAULT '0' COMMENT '默认库存';
