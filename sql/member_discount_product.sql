-- 创建会员表
CREATE TABLE `member` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `level` int(11) NOT NULL,
  `points` int(11) NOT NULL,
  `registration_time` datetime NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建优惠商品表
CREATE TABLE `discount_product` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_name` varchar(100) NOT NULL,
  `original_price` decimal(10,2) NOT NULL,
  `discount_price` decimal(10,2) NOT NULL,
  `applicable_level` int(11) NOT NULL,
  `description` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 插入会员数据
INSERT INTO `member` (`username`, `email`, `phone`, `level`, `points`, `registration_time`) VALUES
('张三', 'zhangsan@example.com', '13800138000', 2, 300, '2023-01-01 00:00:00'),
('李四', 'lisi@example.com', '13900139000', 2, 300, '2023-02-01 00:00:00'),
('王五', 'wangwu@example.com', '13700137000', 2, 300, '2023-03-01 00:00:00'),
('赵六', 'zhaoliu@example.com', '13600136000', 2, 300, '2023-04-01 00:00:00'),
('孙七', 'sunqi@example.com', '13500135000', 2, 300, '2023-05-01 00:00:00');

-- 插入优惠商品数据
INSERT INTO `discount_product` (`product_name`, `original_price`, `discount_price`, `applicable_level`, `description`) VALUES
('基础会员专享商品', 100.00, 90.00, 1, '这是1级会员专享的优惠商品'),
('中级会员专享商品', 200.00, 170.00, 2, '这是2级会员专享的优惠商品'),
('高级会员专享商品', 300.00, 240.00, 3, '这是3级会员专享的优惠商品'),
('中级会员额外优惠商品', 150.00, 130.00, 2, '这是2级会员额外享有的优惠商品'),
('高级会员额外优惠商品1', 250.00, 210.00, 3, '这是3级会员额外享有的优惠商品1'),
('高级会员额外优惠商品2', 350.00, 290.00, 3, '这是3级会员额外享有的优惠商品2');