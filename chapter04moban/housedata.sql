-- ============================================
-- 房屋出租管理系统数据库 (housedata)
-- ============================================

CREATE DATABASE IF NOT EXISTS housedata
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE housedata;

-- ============================================
-- 1. 用户表
-- ============================================
CREATE TABLE users (
  id         INT UNSIGNED   NOT NULL AUTO_INCREMENT,
  username   VARCHAR(50)    NOT NULL,
  password   VARCHAR(255)   NOT NULL,
  real_name  VARCHAR(50)    DEFAULT NULL,
  phone      VARCHAR(20)    NOT NULL,
  email      VARCHAR(100)   DEFAULT NULL,
  role       ENUM('admin','landlord','tenant') NOT NULL DEFAULT 'tenant',
  avatar     VARCHAR(255)   DEFAULT NULL,
  status     TINYINT(1)     NOT NULL DEFAULT 1,
  created_at DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_username (username),
  UNIQUE KEY uk_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 2. 房屋表
-- ============================================
CREATE TABLE houses (
  id            INT UNSIGNED    NOT NULL AUTO_INCREMENT,
  title         VARCHAR(200)    NOT NULL,
  house_no      VARCHAR(32)     NOT NULL,
  type          ENUM('公寓','普通住宅','别墅','合租','loft') NOT NULL,
  area          DECIMAL(6,2)    NOT NULL                COMMENT '面积(m²)',
  bedrooms      TINYINT         NOT NULL DEFAULT 1      COMMENT '卧室数',
  living_rooms  TINYINT         NOT NULL DEFAULT 1      COMMENT '客厅数',
  floor         TINYINT         DEFAULT NULL            COMMENT '所在楼层',
  total_floors  TINYINT         DEFAULT NULL            COMMENT '总楼层',
  rent_price    DECIMAL(8,2)    NOT NULL                COMMENT '月租金',
  deposit       DECIMAL(8,2)    NOT NULL                COMMENT '押金',
  province      VARCHAR(50)     NOT NULL,
  city          VARCHAR(50)     NOT NULL,
  district      VARCHAR(50)     NOT NULL,
  address       VARCHAR(255)    NOT NULL,
  orientation   VARCHAR(10)     DEFAULT NULL            COMMENT '朝向',
  decoration    VARCHAR(10)     DEFAULT '简装'          COMMENT '装修:豪装/精装/简装/毛坯',
  has_elevator  TINYINT(1)      DEFAULT 0,
  has_parking   TINYINT(1)      DEFAULT 0,
  has_heating   TINYINT(1)      DEFAULT 0,
  has_ac        TINYINT(1)      DEFAULT 0,
  has_wifi      TINYINT(1)      DEFAULT 0,
  has_balcony   TINYINT(1)      DEFAULT 0,
  description   VARCHAR(1000)   DEFAULT NULL,
  cover_image   VARCHAR(255)    DEFAULT NULL,
  status        ENUM('待租','已租','下架') NOT NULL DEFAULT '待租',
  landlord_id   INT UNSIGNED    NOT NULL,
  created_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_house_no (house_no),
  KEY idx_city (city),
  KEY idx_district (district),
  KEY idx_rent_price (rent_price),
  KEY idx_type (type),
  KEY idx_status (status),
  CONSTRAINT fk_house_landlord FOREIGN KEY (landlord_id) REFERENCES users(id)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='房屋表';

-- ============================================
-- 3. 租赁订单表
-- ============================================
CREATE TABLE orders (
  id          INT UNSIGNED    NOT NULL AUTO_INCREMENT,
  order_no    VARCHAR(32)     NOT NULL,
  house_id    INT UNSIGNED    NOT NULL,
  tenant_id   INT UNSIGNED    NOT NULL,
  landlord_id INT UNSIGNED    NOT NULL,
  start_date  DATE            NOT NULL,
  end_date    DATE            NOT NULL,
  rent_price  DECIMAL(8,2)    NOT NULL,
  deposit     DECIMAL(8,2)    NOT NULL,
  status      ENUM('进行中','已退租','已取消') NOT NULL DEFAULT '进行中',
  created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_order_no (order_no),
  KEY idx_house_id (house_id),
  KEY idx_tenant_id (tenant_id),
  KEY idx_landlord_id (landlord_id),
  CONSTRAINT fk_order_house FOREIGN KEY (house_id) REFERENCES houses(id)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_order_tenant FOREIGN KEY (tenant_id) REFERENCES users(id)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_order_landlord FOREIGN KEY (landlord_id) REFERENCES users(id)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租赁订单表';

-- ============================================
-- 4. 收藏表
-- ============================================
CREATE TABLE favorites (
  id        INT UNSIGNED NOT NULL AUTO_INCREMENT,
  user_id   INT UNSIGNED NOT NULL,
  house_id  INT UNSIGNED NOT NULL,
  created_at DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_user_house (user_id, house_id),
  CONSTRAINT fk_fav_user FOREIGN KEY (user_id) REFERENCES users(id)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_fav_house FOREIGN KEY (house_id) REFERENCES houses(id)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';

-- ============================================
-- 5. 看房预约表
-- ============================================
CREATE TABLE viewings (
  id          INT UNSIGNED   NOT NULL AUTO_INCREMENT,
  house_id    INT UNSIGNED   NOT NULL,
  tenant_id   INT UNSIGNED   NOT NULL,
  view_time   DATETIME       NOT NULL,
  phone       VARCHAR(20)    NOT NULL,
  remark      VARCHAR(500)   DEFAULT NULL,
  status      ENUM('待确认','已确认','已看房','已取消') NOT NULL DEFAULT '待确认',
  created_at  DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  KEY idx_house_id (house_id),
  CONSTRAINT fk_view_house FOREIGN KEY (house_id) REFERENCES houses(id)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_view_tenant FOREIGN KEY (tenant_id) REFERENCES users(id)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='看房预约表';

-- ============================================
-- 初始化数据
-- ============================================

-- 用户（房东 5人 + 租客 5人 + 管理员 1人）
INSERT INTO users (id, username, password, real_name, phone, email, role) VALUES
(1,  'admin',       'admin123', '系统管理员', '13800000000', 'admin@house.com',   'admin'),
(2,  'zhangsan',    '123456',   '张三',       '13811111111', 'zhangsan@qq.com',   'landlord'),
(3,  'lisi',        '123456',   '李四',       '13822222222', 'lisi@qq.com',       'landlord'),
(4,  'wangwu',      '123456',   '王五',       '13833333333', 'wangwu@qq.com',     'landlord'),
(5,  'zhaoliu',     '123456',   '赵六',       '13844444444', 'zhaoliu@qq.com',    'landlord'),
(6,  'sunqi',       '123456',   '孙七',       '13855555555', 'sunqi@qq.com',      'landlord'),
(7,  'zhouyi',      '123456',   '周怡',       '13911111111', 'zhouyi@qq.com',     'tenant'),
(8,  'wujiu',       '123456',   '吴九',       '13922222222', 'wujiu@qq.com',      'tenant'),
(9,  'zhengshi',    '123456',   '郑十',       '13933333333', 'zhengshi@qq.com',   'tenant'),
(10, 'liuyi',       '123456',   '刘毅',       '13944444444', 'liuyi@qq.com',      'tenant'),
(11, 'chenxin',     '123456',   '陈欣',       '13955555555', 'chenxin@qq.com',    'tenant');

-- 房屋（30条）
INSERT INTO houses (id, title, house_no, type, area, bedrooms, living_rooms, floor, total_floors, rent_price, deposit, province, city, district, address, orientation, decoration, has_elevator, has_parking, has_heating, has_ac, has_wifi, has_balcony, description, status, landlord_id) VALUES
(1,  '阳光花园精致两居室',       'H20250001', '普通住宅', 78.50,  2, 1, 12, 28, 3200.00,  3200.00,  '广东省', '深圳市', '南山区', '科技园路128号阳光花园3栋1202', '南', '精装', 1, 1, 0, 1, 1, 1, '全明户型，南北通透，小区环境优美，紧邻地铁2号线，周边配套齐全，拎包入住。', '待租', 2),
(2,  '青年公社精装Loft',         'H20250002', 'loft',     45.00,  1, 1, 8,  18, 2800.00,  2800.00,  '广东省', '深圳市', '宝安区', '西乡大道300号青年公社B座808', '东', '精装', 1, 0, 0, 1, 1, 0, '上下两层LOFT设计，空间利用率高，适合年轻白领，楼下就是购物中心。', '待租', 2),
(3,  '翠竹苑别墅整租',           'H20250003', '别墅',     220.00, 4, 2, 1,  3,  15000.00, 30000.00, '广东省', '深圳市', '龙华区', '民治街道翠竹路88号翠竹苑16栋', '南北', '豪装', 0, 1, 0, 1, 1, 1, '独栋别墅，带200平私家花园，双车位车库，全屋智能家居，私密性极佳。', '待租', 3),
(4,  '天河城景公寓',             'H20250004', '公寓',     55.00,  1, 1, 22, 35, 4500.00,  4500.00,  '广东省', '广州市', '天河区', '体育西路100号天河公馆A座2206', '南', '精装', 1, 0, 0, 1, 1, 1, '高层城景公寓，俯瞰天河体育中心，步行到太古汇5分钟，地铁上盖。', '待租', 2),
(5,  '珠江帝景大三房',           'H20250005', '普通住宅', 135.00, 3, 2, 18, 32, 8500.00,  17000.00, '广东省', '广州市', '海珠区', '阅江西路222号珠江帝景C座1801', '北', '豪装', 1, 1, 0, 1, 1, 1, '一线江景豪宅，三房两厅两卫，主卧带衣帽间，小区配有游泳池健身房。', '已租', 3),
(6,  '华师地铁口合租单间',       'H20250006', '合租',     18.00,  1, 0, 5,  9,  1500.00,  1500.00,  '广东省', '广州市', '天河区', '五山路168号华师教师村2栋501', '东', '简装', 0, 0, 0, 1, 1, 0, '紧邻华师地铁站，四室合租中的主卧，室友均为IT男，安静整洁。', '待租', 4),
(7,  '江南西老城区温馨小屋',     'H20250007', '普通住宅', 62.00,  2, 1, 2,  7,  2600.00,  2600.00,  '广东省', '广州市', '海珠区', '江南西路55号杏园小区7栋203', '南', '简装', 0, 0, 0, 1, 0, 1, '老城区生活便利，楼下就是江南西步行街，菜市场超市一应俱全。', '待租', 4),
(8,  '浦东陆家嘴金融公寓',       'H20250008', '公寓',     72.00,  1, 1, 38, 52, 12000.00, 24000.00, '上海市', '上海市', '浦东新区', '陆家嘴环路958号金茂大厦公寓3802', '东南', '豪装', 1, 1, 1, 1, 1, 1, '陆家嘴核心地段，金融白领首选，全景落地窗，可看外滩夜景，五星级物业。', '待租', 5),
(9,  '静安寺老洋房次卧',         'H20250009', '合租',     22.00,  1, 0, 2,  3,  3500.00,  3500.00,  '上海市', '上海市', '静安区', '愚园路388号静安里弄5号202', '西', '精装', 0, 0, 1, 1, 1, 0, '法租界老洋房，梧桐树下的小资生活，距离静安寺步行8分钟。', '待租', 5),
(10, '徐汇滨江花园全明户型',     'H20250010', '普通住宅', 98.00,  2, 1, 15, 26, 6800.00,  6800.00,  '上海市', '上海市', '徐汇区', '龙腾大道668号滨江花园8栋1503', '南', '精装', 1, 1, 1, 1, 1, 1, '滨江板块品质小区，全明户型，主卧带飘窗，对口重点小学，适合家庭居住。', '待租', 6),
(11, '虹桥枢纽短租公寓',         'H20250011', '公寓',     42.00,  1, 1, 11, 20, 3800.00,  3800.00,  '上海市', '上海市', '闵行区', '申长路990号虹桥天地6栋1105', '南', '精装', 1, 0, 1, 1, 1, 0, '紧邻虹桥火车站和虹桥机场，出差党首选，楼下商业体完备。', '已租', 6),
(12, '朝阳大悦城时尚一居',       'H20250012', '公寓',     50.00,  1, 1, 26, 30, 6500.00,  6500.00,  '北京市', '北京市', '朝阳区', '朝阳北路101号大悦城公寓2606', '东', '精装', 1, 1, 1, 1, 1, 1, '朝阳大悦城楼上，下楼就是商场和地铁6号线，年轻人聚集地。', '待租', 2),
(13, '海淀中关村学区两居',       'H20250013', '普通住宅', 82.00,  2, 1, 6,  18, 7500.00,  7500.00,  '北京市', '北京市', '海淀区', '中关村南大街42号科育小区12栋602', '南北', '精装', 0, 0, 1, 1, 1, 1, '中关村核心地段，对口人大附小，步行至地铁4号线5分钟，学区首选。', '待租', 3),
(14, '望京SOHO精装三居',        'H20250014', '普通住宅', 118.00, 3, 1, 20, 28, 9500.00,  19000.00, '北京市', '北京市', '朝阳区', '望京东路88号望京花园15栋2003', '南', '豪装', 1, 1, 1, 1, 1, 1, '望京核心区位，阿里美团总部旁，三室两厅两卫，全屋品牌家电，拎包入住。', '待租', 5),
(15, '回龙观经济实惠合租房',     'H20250015', '合租',     16.00,  1, 0, 4,  6,  1200.00,  1200.00,  '北京市', '北京市', '昌平区', '回龙观西大街35号龙泽苑3栋401', '北', '简装', 0, 0, 1, 0, 1, 0, '回龙观地铁站步行10分钟，三室合租中的次卧，月租便宜适合实习生。', '待租', 4),
(16, '武林广场地铁口整租',       'H20250016', '普通住宅', 76.00,  2, 1, 9,  24, 4200.00,  4200.00,  '浙江省', '杭州市', '拱墅区', '武林路288号武林公寓9栋902', '南', '精装', 1, 0, 0, 1, 1, 1, '武林广场商圈核心，地铁1号线武林广场站上盖，生活交通极便利。', '待租', 2),
(17, '滨江高新区程序员之家',     'H20250017', '普通住宅', 88.00,  2, 1, 16, 22, 5000.00,  5000.00,  '浙江省', '杭州市', '滨江区', '网商路699号滨江国际16栋1601', '南', '精装', 1, 1, 0, 1, 1, 1, '阿里网易华为园区环绕，步行上班，小区带跑道和篮球场，程序员首选。', '待租', 6),
(18, '西湖边老房子整租',         'H20250018', '普通住宅', 55.00,  1, 1, 1,  3,  3800.00,  3800.00,  '浙江省', '杭州市', '上城区', '南山路156号清波门社区2栋101', '南', '简装', 0, 0, 0, 1, 0, 0, '步行至西湖仅300米，老杭州味道，周边有中国美院和南山路酒吧街。', '待租', 3),
(19, '武侯区地铁精装两居',       'H20250019', '普通住宅', 81.00,  2, 1, 13, 26, 3200.00,  3200.00,  '四川省', '成都市', '武侯区', '科华北路168号棕北小区8栋1304', '南', '精装', 1, 0, 0, 1, 1, 1, '川大望江校区旁，科华北路美食街就在楼下，吃货天堂，地铁8号线直达。', '待租', 4),
(20, '天府新区精装大平层',       'H20250020', '普通住宅', 145.00, 3, 2, 25, 33, 5500.00,  11000.00, '四川省', '成都市', '武侯区', '天府大道南段888号天府国际25栋2503', '南北', '豪装', 1, 1, 0, 1, 1, 1, '天府新区CBD核心，三室两厅两卫，全景落地窗俯瞰天府公园，品质生活。', '待租', 5),
(21, '春熙路青年公寓',           'H20250021', '公寓',     38.00,  1, 0, 12, 20, 2200.00,  2200.00,  '四川省', '成都市', '锦江区', '东大街99号春熙公寓B座1208', '东', '精装', 1, 0, 0, 1, 1, 0, '春熙路太古里旁，网红打卡地环绕，小户型功能齐全，单身贵族首选。', '待租', 2),
(22, '江北嘴CBD江景房',         'H20250022', '普通住宅', 105.00, 2, 1, 33, 42, 5500.00,  5500.00,  '重庆市', '重庆市', '江北区', '江北嘴金融街200号寰宇天下33栋3302', '北', '豪装', 1, 1, 0, 1, 1, 1, '江北嘴CBD核心，一线嘉陵江江景，周边IFS国金中心，高端商务配套。', '待租', 3),
(23, '渝中区解放碑老小区两居',   'H20250023', '普通住宅', 68.00,  2, 1, 5,  8,  2000.00,  2000.00,  '重庆市', '重庆市', '渝中区', '解放碑民权路55号较场口社区5栋502', '南', '简装', 0, 0, 0, 1, 0, 1, '解放碑商圈步行可达，洪崖洞步行10分钟，生活气息浓厚，性价比高。', '待租', 4),
(24, '沙坪坝大学城合租单间',     'H20250024', '合租',     15.00,  1, 0, 7,  12, 800.00,   800.00,   '重庆市', '重庆市', '沙坪坝区', '大学城中路66号大学城青年公寓7栋705', '南', '简装', 1, 0, 0, 0, 1, 0, '重庆大学城核心，三室合租中的小次卧，学生价，楼下小吃街物美价廉。', '待租', 6),
(25, '洪山区地铁口精装两居',     'H20250025', '普通住宅', 85.00,  2, 1, 20, 33, 2800.00,  2800.00,  '湖北省', '武汉市', '洪山区', '珞喻路1037号华科南苑12栋2004', '南', '精装', 1, 0, 0, 1, 1, 1, '华中科技大学旁，地铁2号线珞雄路站步行5分钟，光谷广场商圈10分钟。', '待租', 2),
(26, '武昌江边整租三居',         'H20250026', '普通住宅', 120.00, 3, 1, 28, 38, 5200.00,  10400.00, '湖北省', '武汉市', '武昌区', '临江大道688号武昌滨江花园28栋2801', '西', '豪装', 1, 1, 0, 1, 1, 1, '一线长江江景，超大阳台，三室两厅两卫，全屋品牌家电，品质之选。', '已租', 3),
(27, '鼓楼区新街口地铁公寓',     'H20250027', '公寓',     48.00,  1, 1, 25, 30, 3800.00,  3800.00,  '江苏省', '南京市', '鼓楼区', '中山北路88号新街口公寓C座2506', '东南', '精装', 1, 0, 1, 1, 1, 0, '新街口商圈核心，德基广场旁，地铁1号线和4号线交汇，出行无忧。', '待租', 4),
(28, '江宁大学城学生公寓',       'H20250028', '公寓',     35.00,  1, 0, 5,  12, 1500.00,  1500.00,  '江苏省', '南京市', '江宁区', '文鼎路8号江宁大学城青年汇5栋512', '南', '简装', 0, 0, 0, 1, 1, 0, '江宁大学城核心地段，高校环绕，独立厨卫，学生和考研党最佳选择。', '待租', 6),
(29, '二七万达精装一室',         'H20250029', '公寓',     52.00,  1, 1, 18, 25, 2200.00,  2200.00,  '河南省', '郑州市', '二七区', '大学路与航海路交叉口万达广场公寓A座1805', '南', '精装', 1, 1, 1, 1, 1, 1, '二七万达楼上，商场就在楼下，地铁5号线直达，生活娱乐一站式。', '待租', 2),
(30, '郑东新区CBD大平层',       'H20250030', '普通住宅', 140.00, 3, 2, 22, 28, 6000.00,  12000.00, '河南省', '郑州市', '金水区', 'CBD商务内环路66号绿地中心22栋2202', '南', '豪装', 1, 1, 1, 1, 1, 1, '郑东新区CBD核心区，大玉米旁，三室两厅两卫，全屋地暖新风系统。', '待租', 5);

-- 租赁订单（10条）
INSERT INTO orders (id, order_no, house_id, tenant_id, landlord_id, start_date, end_date, rent_price, deposit, status) VALUES
(1, 'ORD202503001', 5,  7,  3, '2025-03-01', '2026-02-28', 8500.00,  17000.00, '进行中'),
(2, 'ORD202504001', 11, 8,  6, '2025-04-15', '2025-10-14', 3800.00,  3800.00,  '进行中'),
(3, 'ORD202505001', 26, 9,  3, '2025-05-01', '2026-04-30', 5200.00,  10400.00, '进行中'),
(4, 'ORD202501001', 3,  10, 3, '2025-01-01', '2025-12-31', 15000.00, 30000.00, '进行中'),
(5, 'ORD202411001', 20, 11, 5, '2024-11-01', '2025-10-31', 5500.00,  11000.00, '进行中'),
(6, 'ORD202409001', 4,  7,  2, '2024-09-01', '2025-08-31', 4500.00,  4500.00,  '进行中'),
(7, 'ORD202412001', 14, 8,  5, '2024-12-01', '2025-06-30', 9500.00,  19000.00, '已退租'),
(8, 'ORD202502001', 2,  9,  2, '2025-02-01', '2025-07-31', 2800.00,  2800.00,  '已取消'),
(9, 'ORD202503002', 8,  10, 5, '2025-03-15', '2026-03-14', 12000.00, 24000.00, '进行中'),
(10,'ORD202504002', 16, 11, 2, '2025-04-01', '2026-03-31', 4200.00,  4200.00,  '进行中');

-- 收藏
INSERT INTO favorites (id, user_id, house_id) VALUES
(1, 7,  1), (2, 7,  2), (3, 7,  8),
(4, 8,  3), (5, 8,  8), (6, 8,  12),
(7, 9,  5), (8, 9,  10),(9, 9,  22),
(10,10, 16),(11,10, 19),(12,10, 21),
(13,11, 25),(14,11, 27),(15,11, 29);

-- 看房预约
INSERT INTO viewings (id, house_id, tenant_id, view_time, phone, status) VALUES
(1, 1,  7,  '2025-06-06 10:00:00', '13911111111', '待确认'),
(2, 19, 7,  '2025-06-06 14:00:00', '13911111111', '待确认'),
(3, 10, 8,  '2025-06-07 09:00:00', '13922222222', '已确认'),
(4, 21, 9,  '2025-06-07 15:30:00', '13933333333', '待确认'),
(5, 22, 10, '2025-06-08 11:00:00', '13944444444', '已看房'),
(6, 17, 11, '2025-06-08 16:00:00', '13955555555', '已取消');
