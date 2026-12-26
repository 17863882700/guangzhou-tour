-- ============================================================
-- 广州旅游文化网站 数据库建表脚本
-- 数据库: guangzhou_tour  编码: utf8mb4
-- ============================================================

CREATE DATABASE IF NOT EXISTS guangzhou_tour
DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE guangzhou_tour;

-- ----------------------------
-- 1. 用户表（游客 / 管理员）
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username`      VARCHAR(50)  NOT NULL COMMENT '登录名',
    `password`      VARCHAR(100) NOT NULL COMMENT '密码（加密存储）',
    `nickname`      VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    `avatar`        VARCHAR(255) DEFAULT NULL COMMENT '头像地址',
    `role`          VARCHAR(10)  NOT NULL DEFAULT 'USER' COMMENT '角色: USER 游客 / ADMIN 管理员',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ----------------------------
-- 2. 景点表
-- ----------------------------
DROP TABLE IF EXISTS `scenic`;
CREATE TABLE `scenic` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`          VARCHAR(100) NOT NULL COMMENT '景点名称',
    `district`      VARCHAR(50)  DEFAULT NULL COMMENT '行政区: 越秀/荔湾/天河/番禺/海珠等',
    `intro`         TEXT         COMMENT '景点介绍',
    `open_time`     VARCHAR(100) DEFAULT NULL COMMENT '开放时间',
    `ticket_price`  DECIMAL(10,2) DEFAULT 0 COMMENT '门票价格（元）',
    `highlight`     VARCHAR(500) DEFAULT NULL COMMENT '游玩亮点',
    `images`        TEXT         COMMENT '图集，多张图片以逗号分隔',
    `views`         BIGINT       NOT NULL DEFAULT 0 COMMENT '访问热度（浏览量）',
    `sort`          INT          NOT NULL DEFAULT 0 COMMENT '排序权重',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_district` (`district`),
    KEY `idx_views` (`views`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='景点表';

-- ----------------------------
-- 3. 岭南美食表
-- ----------------------------
DROP TABLE IF EXISTS `food`;
CREATE TABLE `food` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`          VARCHAR(100) NOT NULL COMMENT '美食名称',
    `category`      VARCHAR(50)  DEFAULT NULL COMMENT '分类: 早茶/糖水/粤式菜品等',
    `story`         TEXT         COMMENT '美食文化故事 / 来源介绍',
    `image`         VARCHAR(255) DEFAULT NULL COMMENT '美食图片',
    `images`        TEXT         COMMENT '高清图集，逗号分隔',
    `sort`          INT          NOT NULL DEFAULT 0 COMMENT '排序权重',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='岭南美食表';

-- ----------------------------
-- 4. 非遗文化表（广绣/广彩/醒狮/粤剧）
-- ----------------------------
DROP TABLE IF EXISTS `heritage`;
CREATE TABLE `heritage` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`          VARCHAR(100) NOT NULL COMMENT '非遗名称',
    `category`      VARCHAR(50)  DEFAULT NULL COMMENT '类别: 广绣/广彩/醒狮/粤剧',
    `intro`         TEXT         COMMENT '图文科普介绍',
    `timeline`      TEXT         COMMENT '文化时间线演变（JSON 或分号分隔文本）',
    `video_url`     VARCHAR(255) DEFAULT NULL COMMENT '短视频嵌入地址',
    `image`         VARCHAR(255) DEFAULT NULL COMMENT '封面图',
    `sort`          INT          NOT NULL DEFAULT 0 COMMENT '排序权重',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='非遗文化表';

-- ----------------------------
-- 5. 游玩攻略表
-- ----------------------------
DROP TABLE IF EXISTS `strategy`;
CREATE TABLE `strategy` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `title`         VARCHAR(150) NOT NULL COMMENT '攻略标题',
    `cover`         VARCHAR(255) DEFAULT NULL COMMENT '封面图',
    `content`       TEXT         COMMENT '攻略正文',
    `author`        VARCHAR(50)  DEFAULT NULL COMMENT '作者/来源',
    `views`         BIGINT       NOT NULL DEFAULT 0 COMMENT '浏览量',
    `publish_status` TINYINT     NOT NULL DEFAULT 1 COMMENT '发布状态: 1 已发布 0 草稿',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='游玩攻略表';

-- ----------------------------
-- 6. 评论表（关联景点 / 攻略）
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`       BIGINT       DEFAULT NULL COMMENT '评论用户 ID',
    `target_type`   VARCHAR(20)  NOT NULL DEFAULT 'SCENIC' COMMENT '评论对象: SCENIC 景点 / STRATEGY 攻略',
    `target_id`     BIGINT       NOT NULL COMMENT '评论对象 ID',
    `content`       VARCHAR(500) NOT NULL COMMENT '评论内容',
    `score`         TINYINT      DEFAULT 5 COMMENT '评分 1-5',
    `is_top`        TINYINT      NOT NULL DEFAULT 0 COMMENT '是否置顶: 1 是 0 否',
    `status`        TINYINT      NOT NULL DEFAULT 1 COMMENT '审核状态: 1 通过 0 待审核 -1 驳回',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_target` (`target_type`, `target_id`),
    KEY `idx_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评论表';

-- ----------------------------
-- 7. 首页轮播图表
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `title`         VARCHAR(100) DEFAULT NULL COMMENT '轮播标题',
    `image_url`     VARCHAR(255) NOT NULL COMMENT '大图地址',
    `link_url`      VARCHAR(255) DEFAULT NULL COMMENT '跳转链接',
    `sort`          INT          NOT NULL DEFAULT 0 COMMENT '排序',
    `enabled`       TINYINT      NOT NULL DEFAULT 1 COMMENT '是否启用: 1 是 0 否',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='首页轮播图表';

-- ----------------------------
-- 8. 活动公告表
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice` (
    `id`            BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `title`         VARCHAR(150) NOT NULL COMMENT '公告标题',
    `content`       TEXT         COMMENT '公告内容',
    `publish_time`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    `enabled`       TINYINT      NOT NULL DEFAULT 1 COMMENT '是否展示: 1 是 0 否',
    `create_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动公告表';

-- ----------------------------
-- 初始化测试数据
-- 说明：种子脚本先写初始明文，后端启动时 PasswordMigrationRunner 会自动转为 BCrypt 哈希；
-- 后续新注册账号在代码层直接加密入库。
-- ----------------------------
INSERT INTO `user` (`username`, `password`, `nickname`, `role`) VALUES
('admin', '123456', '管理员', 'ADMIN'),
('guest', '123456', '广州游客', 'USER');

INSERT INTO `scenic` (`name`, `district`, `intro`, `open_time`, `ticket_price`, `highlight`, `images`, `views`, `sort`) VALUES
('广州塔', '海珠', '广州地标性建筑，昵称“小蛮腰”，可登高俯瞰珠江两岸城市夜景。', '09:30-22:30', 150.00, '夜景灯光秀、高空摩天轮、珠江观景', '/uploads/scenic_gzt1.png,/uploads/scenic_gzt2.png', 1280, 1),
('越秀公园', '越秀', '广州老牌综合性公园，园内有五羊石像、镇海楼等知名景点，绿树成荫。', '全天开放', 0.00, '五羊石像、镇海楼、古城墙', '/uploads/scenic_yx.png', 860, 2),
('沙面岛', '荔湾', '欧陆风情历史文化街区，保留大量近代西洋建筑，适合散步拍照。', '全天开放', 0.00, '欧式建筑群、临江步道、历史建筑', '/uploads/scenic_sm.png', 640, 3),
('上下九步行街', '荔湾', '西关风情商业街，骑楼建筑连绵，汇聚地道粤式小吃与手信。', '全天开放', 0.00, '骑楼街景、西关小吃、手信购物', '/uploads/scenic_sxj.png', 520, 4);

INSERT INTO `food` (`name`, `category`, `story`, `image`, `sort`) VALUES
('虾饺', '早茶', '广式早茶四大天王之一，皮薄馅靓，鲜虾饱满鲜甜，是饮茶必点。', '/uploads/food_xj.png', 1),
('双皮奶', '糖水', '源自顺德的经典甜品，奶白嫩滑、奶香浓郁，冷热皆宜。', '/uploads/food_spn.png', 2),
('白切鸡', '粤式菜品', '粤菜代表之一，皮爽肉嫩，原汁原味，常配姜葱蘸料食用。', '/uploads/food_bqj.png', 3),
('云吞面', '早茶', '竹升面配鲜虾云吞，汤清味鲜，是广州街头经典面食。', '/uploads/food_ytm.png', 4);

INSERT INTO `heritage` (`name`, `category`, `intro`, `timeline`, `image`, `sort`) VALUES
('广绣', '广绣', '中国四大名绣之一，构图饱满、色彩艳丽，针法细腻，题材多为花鸟龙凤。', '唐代起源 → 明清鼎盛 → 近现代传承创新', '/uploads/heritage_gx.png', 1),
('广彩', '广彩', '广州织金彩瓷，色彩华丽、金碧辉煌，是岭南传统工艺珍品。', '清代康熙年间兴起 → 外销兴盛 → 当代非遗保护', '/uploads/heritage_gc.png', 2),
('醒狮', '醒狮', '岭南传统民俗舞蹈，配以锣鼓镲，寓意驱邪纳福，节庆常见表演。', '汉代北狮传入 → 岭南演化成南派醒狮 → 现代民俗赛事', '/uploads/heritage_xs.png', 3),
('粤剧', '粤剧', '岭南戏曲瑰宝，唱做念打俱全，唱腔婉转，2009 年列入人类非遗名录。', '明清形成 → 民国繁荣 → 当代传承发展', '/uploads/heritage_yj.png', 4);

INSERT INTO `strategy` (`title`, `cover`, `content`, `author`, `views`, `publish_status`) VALUES
('广州一日游经典路线：老城与珠江夜景', '/uploads/strategy_s1.png', '上午越秀公园感受羊城历史，中午西关品尝早茶，下午沙面岛漫步，傍晚登广州塔看珠江夜景。', '文旅小编', 980, 1),
('岭南美食寻味指南：早茶到糖水', '/uploads/strategy_s2.png', '从虾饺、烧卖等早茶点心，到双皮奶、杨枝甘露等糖水，按片区梳理地道粤味。', '美食侦探', 760, 1);

INSERT INTO `comment` (`user_id`, `target_type`, `target_id`, `content`, `score`, `is_top`, `status`) VALUES
(2, 'SCENIC', 1, '夜景非常漂亮，建议傍晚上去看日落和灯光秀。', 5, 1, 1),
(2, 'SCENIC', 2, '绿树成荫很适合散步，五羊石像值得打卡。', 4, 0, 1);

INSERT INTO `banner` (`title`, `image_url`, `link_url`, `sort`, `enabled`) VALUES
('广州塔城市风光', '/uploads/banner1.png', '/scenic/1', 1, 1),
('岭南美食文化节', '/uploads/banner2.png', '/food', 2, 1);

INSERT INTO `notice` (`title`, `content`, `enabled`) VALUES
('广州文旅惠民活动季开启', '近期多家景点推出优惠票务与主题活动，具体以各景区公告为准。', 1),
('端午醒狮文化展演预告', '端午期间将在荔湾广场举行醒狮非遗展演，欢迎市民游客到场观赏。', 1);
