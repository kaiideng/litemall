-- 积分记录
CREATE TABLE `litemall_integral_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  `type` tinyint(3) NOT NULL COMMENT '积分类型：1-消费获得，2-兑换商品，3-抵扣运费，4-参与秒杀，5-过期扣除',
  `integral` int(11) NOT NULL COMMENT '积分数额，正数为增加，负数为减少',
  `order_sn` varchar(63) DEFAULT NULL COMMENT '关联订单号',
  `goods_id` int(11) DEFAULT NULL COMMENT '关联商品ID',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `expire_time` datetime DEFAULT NULL COMMENT '过期时间',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `type` (`type`),
  KEY `expire_time` (`expire_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分记录表';

-- 积分规则
CREATE TABLE `litemall_integral_rule` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(63) NOT NULL COMMENT '规则名称',
  `type` tinyint(3) NOT NULL COMMENT '规则类型：1-消费获得积分',
  `value` decimal(10,2) NOT NULL COMMENT '规则值，例如消费1元获得1积分',
  `status` tinyint(3) NOT NULL DEFAULT '1' COMMENT '状态：0-禁用，1-启用',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `type` (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分规则表';

-- 积分商品
CREATE TABLE `litemall_integral_goods` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `goods_id` int(11) NOT NULL COMMENT '商品ID',
  `integral` int(11) NOT NULL COMMENT '兑换所需积分',
  `stock` int(11) NOT NULL COMMENT '库存',
  `status` tinyint(3) NOT NULL DEFAULT '1' COMMENT '状态：0-下架，1-上架',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `goods_id` (`goods_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分商品表';

-- 积分过期提醒
CREATE TABLE `litemall_integral_expire_notice` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  `integral` int(11) NOT NULL COMMENT '过期积分数额',
  `expire_date` date NOT NULL COMMENT '过期日期',
  `notice_time` datetime DEFAULT NULL COMMENT '提醒时间',
  `status` tinyint(3) NOT NULL DEFAULT '0' COMMENT '状态：0-未提醒，1-已提醒',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `expire_date` (`expire_date`),
  KEY `status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='积分过期提醒表';

-- 用户等级特权
CREATE TABLE `litemall_user_level_privilege` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `level` tinyint(3) NOT NULL COMMENT '用户等级',
  `name` varchar(63) NOT NULL COMMENT '特权名称',
  `description` varchar(255) DEFAULT NULL COMMENT '特权描述',
  `integral_rate` decimal(4,2) NOT NULL DEFAULT '1.00' COMMENT '积分倍率',
  `free_shipping` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否免运费：0-否，1-是',
  `discount` decimal(4,2) NOT NULL DEFAULT '1.00' COMMENT '折扣率',
  `add_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `level` (`level`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户等级特权表';

-- 初始化积分规则
INSERT INTO `litemall_integral_rule` (`name`, `type`, `value`, `status`) VALUES
('消费获得积分', 1, 1.00, 1);

-- 初始化用户等级特权
INSERT INTO `litemall_user_level_privilege` (`level`, `name`, `description`, `integral_rate`, `free_shipping`, `discount`) VALUES
(0, '普通会员', '普通会员特权', 1.00, 0, 1.00),
(1, 'VIP会员', 'VIP会员特权', 1.20, 1, 0.95),
(2, '高级VIP会员', '高级VIP会员特权', 1.50, 1, 0.90);
