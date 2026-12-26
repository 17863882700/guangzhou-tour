-- ============================================================
-- 广州旅游文化网站  PostgreSQL 建表与种子数据脚本（Render 线上环境使用）
-- 说明：Render 已提供空数据库，本脚本不再 CREATE DATABASE / USE
-- 表名与 MySQL 版保持一致；用户表使用 users 避开保留字
-- ============================================================

-- ----------------------------
-- 1. 用户表（游客 / 管理员）
-- ----------------------------
DROP TABLE IF EXISTS users CASCADE;
CREATE TABLE users (
    id            BIGSERIAL    PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL,
    password      VARCHAR(100) NOT NULL,
    nickname      VARCHAR(50)  DEFAULT NULL,
    avatar        VARCHAR(255) DEFAULT NULL,
    role          VARCHAR(10)  NOT NULL DEFAULT 'USER',
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (username)
);

-- ----------------------------
-- 2. 景点表
-- ----------------------------
DROP TABLE IF EXISTS scenic CASCADE;
CREATE TABLE scenic (
    id            BIGSERIAL    PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    district      VARCHAR(50)  DEFAULT NULL,
    intro         TEXT,
    open_time     VARCHAR(100) DEFAULT NULL,
    ticket_price  DECIMAL(10,2) DEFAULT 0,
    highlight     VARCHAR(500) DEFAULT NULL,
    images        TEXT,
    views         BIGINT       NOT NULL DEFAULT 0,
    sort          INT          NOT NULL DEFAULT 0,
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX idx_scenic_district ON scenic (district);
CREATE INDEX idx_scenic_views ON scenic (views);

-- ----------------------------
-- 3. 岭南美食表
-- ----------------------------
DROP TABLE IF EXISTS food CASCADE;
CREATE TABLE food (
    id            BIGSERIAL    PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    category      VARCHAR(50)  DEFAULT NULL,
    story         TEXT,
    image         VARCHAR(255) DEFAULT NULL,
    images        TEXT,
    sort          INT          NOT NULL DEFAULT 0,
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 4. 非遗文化表
-- ----------------------------
DROP TABLE IF EXISTS heritage CASCADE;
CREATE TABLE heritage (
    id            BIGSERIAL    PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    category      VARCHAR(50)  DEFAULT NULL,
    intro         TEXT,
    timeline      TEXT,
    video_url     VARCHAR(255) DEFAULT NULL,
    image         VARCHAR(255) DEFAULT NULL,
    sort          INT          NOT NULL DEFAULT 0,
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 5. 游玩攻略表
-- ----------------------------
DROP TABLE IF EXISTS strategy CASCADE;
CREATE TABLE strategy (
    id              BIGSERIAL    PRIMARY KEY,
    title           VARCHAR(150) NOT NULL,
    cover           VARCHAR(255) DEFAULT NULL,
    content         TEXT,
    author          VARCHAR(50)  DEFAULT NULL,
    views           BIGINT       NOT NULL DEFAULT 0,
    publish_status  SMALLINT     NOT NULL DEFAULT 1,
    create_time     TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time     TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 6. 评论表
-- ----------------------------
DROP TABLE IF EXISTS comment CASCADE;
CREATE TABLE comment (
    id            BIGSERIAL    PRIMARY KEY,
    user_id       BIGINT       DEFAULT NULL,
    target_type   VARCHAR(20)  NOT NULL DEFAULT 'SCENIC',
    target_id     BIGINT       NOT NULL,
    content       VARCHAR(500) NOT NULL,
    score         SMALLINT     DEFAULT 5,
    is_top        SMALLINT     NOT NULL DEFAULT 0,
    status        SMALLINT     NOT NULL DEFAULT 1,
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX idx_comment_target ON comment (target_type, target_id);
CREATE INDEX idx_comment_user ON comment (user_id);

-- ----------------------------
-- 7. 首页轮播图表
-- ----------------------------
DROP TABLE IF EXISTS banner CASCADE;
CREATE TABLE banner (
    id            BIGSERIAL    PRIMARY KEY,
    title         VARCHAR(100) DEFAULT NULL,
    image_url     VARCHAR(255) NOT NULL,
    link_url      VARCHAR(255) DEFAULT NULL,
    sort          INT          NOT NULL DEFAULT 0,
    enabled       SMALLINT     NOT NULL DEFAULT 1,
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 8. 活动公告表
-- ----------------------------
DROP TABLE IF EXISTS notice CASCADE;
CREATE TABLE notice (
    id            BIGSERIAL    PRIMARY KEY,
    title         VARCHAR(150) NOT NULL,
    content       TEXT,
    publish_time  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    enabled       SMALLINT     NOT NULL DEFAULT 1,
    create_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ----------------------------
-- 初始化种子数据（明文密码由后端 PasswordMigrationRunner 启动时转 BCrypt）
-- ----------------------------
INSERT INTO users (username, password, nickname, role) VALUES
('admin', '123456', '管理员', 'ADMIN'),
('guest', '123456', '广州游客', 'USER');

INSERT INTO scenic (name, district, intro, open_time, ticket_price, highlight, images, views, sort) VALUES
('广州塔', '海珠', '广州地标性建筑，昵称“小蛮腰”，可登高俯瞰珠江两岸城市夜景。', '09:30-22:30', 150.00, '夜景灯光秀、高空摩天轮、珠江观景', '/uploads/scenic_gzt1.jpg,/uploads/scenic_gzt2.jpg', 1280, 1),
('越秀公园', '越秀', '广州老牌综合性公园，园内有五羊石像、镇海楼等知名景点，绿树成荫。', '全天开放', 0.00, '五羊石像、镇海楼、古城墙', '/uploads/scenic_yx.jpg', 860, 2),
('沙面岛', '荔湾', '欧陆风情历史文化街区，保留大量近代西洋建筑，适合散步拍照。', '全天开放', 0.00, '欧式建筑群、临江步道、历史建筑', '/uploads/scenic_sm.jpg', 640, 3),
('上下九步行街', '荔湾', '西关风情商业街，骑楼建筑连绵，汇聚地道粤式小吃与手信。', '全天开放', 0.00, '骑楼街景、西关小吃、手信购物', '/uploads/scenic_sxj.jpg', 520, 4);

INSERT INTO food (name, category, story, image, sort) VALUES
('虾饺', '早茶', '广式早茶四大天王之一，皮薄馅靓，鲜虾饱满鲜甜，是饮茶必点。', '/uploads/food_xj.jpg', 1),
('双皮奶', '糖水', '源自顺德的经典甜品，奶白嫩滑、奶香浓郁，冷热皆宜。', '/uploads/food_spn.jpg', 2),
('白切鸡', '粤式菜品', '粤菜代表之一，皮爽肉嫩，原汁原味，常配姜葱蘸料食用。', '/uploads/food_bqj.jpg', 3),
('云吞面', '早茶', '竹升面配鲜虾云吞，汤清味鲜，是广州街头经典面食。', '/uploads/food_ytm.jpg', 4);

INSERT INTO heritage (name, category, intro, timeline, image, sort) VALUES
('广绣', '广绣', '中国四大名绣之一，构图饱满、色彩艳丽，针法细腻，题材多为花鸟龙凤。', '唐代 → 明清鼎盛 → 近现代传承创新', '/uploads/heritage_gx.jpg', 1),
('广彩', '广彩', '广州织金彩瓷，色彩华丽、金碧辉煌，是岭南传统工艺珍品。', '清代康熙年间兴起 → 外销兴盛 → 当代非遗保护', '/uploads/heritage_gc.jpg', 2),
('醒狮', '醒狮', '岭南传统民俗舞蹈，配以锣鼓镲，寓意驱邪纳福，节庆常见表演。', '汉代北狮传入 → 岭南演化成南派醒狮 → 现代民俗赛事', '/uploads/heritage_xs.jpg', 3),
('粤剧', '粤剧', '岭南戏曲瑰宝，唱做念打俱全，唱腔婉转，2009 年列入人类非遗名录。', '明清形成 → 民国繁荣 → 当代传承发展', '/uploads/heritage_yj.jpg', 4);

INSERT INTO strategy (title, cover, content, author, views, publish_status) VALUES
('广州一日游经典路线：老城与珠江夜景', '/uploads/strategy_s1.jpg', '上午越秀公园感受羊城历史，中午西关品尝早茶，下午沙面岛漫步，傍晚登广州塔看珠江夜景。', '文旅小编', 980, 1),
('岭南美食寻味指南：早茶到糖水', '/uploads/strategy_s2.jpg', '从虾饺、烧卖等早茶点心，到双皮奶、杨枝甘露等糖水，按片区梳理地道粤味。', '美食侦探', 760, 1);

INSERT INTO comment (user_id, target_type, target_id, content, score, is_top, status) VALUES
(2, 'SCENIC', 1, '夜景非常漂亮，建议傍晚上去看日落和灯光秀。', 5, 1, 1),
(2, 'SCENIC', 2, '绿树成荫很适合散步，五羊石像值得打卡。', 4, 0, 1);

INSERT INTO banner (title, image_url, link_url, sort, enabled) VALUES
('广州塔城市风光', '/uploads/banner1.jpg', '/scenic/1', 1, 1),
('岭南美食文化节', '/uploads/banner2.jpg', '/food', 2, 1);

INSERT INTO notice (title, content, enabled) VALUES
('广州文旅惠民活动季开启', '近期多家景点推出优惠票务与主题活动，具体以各景区公告为准。', 1),
('端午醒狮文化展演预告', '端午期间将在荔湾广场举行醒狮非遗展演，欢迎市民游客到场观赏。', 1);
