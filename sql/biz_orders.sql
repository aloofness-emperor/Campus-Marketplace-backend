-- ----------------------------
-- 校园二手交易平台 - 订单模块初始化脚本
-- 适用：MySQL 8.x
-- 说明：已有库可直接执行，create table if not exists / insert ignore 不会破坏已有数据。
-- ----------------------------

-- 1. 订单表
create table if not exists biz_orders (
  id            bigint        not null auto_increment comment '订单ID',
  order_no      varchar(32)   not null                comment '订单号',
  buyer_id      bigint        not null                comment '买家ID',
  seller_id     bigint        not null                comment '卖家ID',
  product_id    bigint        not null                comment '商品ID',
  product_title varchar(100)  not null                comment '商品标题快照',
  product_image varchar(255)  default null            comment '商品主图快照',
  total_amount  decimal(10,2) not null                comment '订单金额',
  status        tinyint       default 1               comment '订单状态（1待付款 2待发货/待面交 3已完成 4已取消 5退款中）',
  trade_type    tinyint       not null                comment '交易方式（1自提 2邮寄）',
  address_id    bigint        default null            comment '收货地址ID（邮寄时填写）',
  remark        varchar(200)  default null            comment '订单备注',
  pay_time      datetime      default null            comment '付款时间',
  finish_time   datetime      default null            comment '完成时间',
  cancel_time   datetime      default null            comment '取消时间',
  create_time   datetime      default null            comment '下单时间',
  update_time   datetime      default null            comment '更新时间',
  del_flag      tinyint       default 0               comment '删除标志（0未删除 1已删除）',
  primary key (id),
  unique key uk_order_no (order_no),
  key idx_buyer_id (buyer_id),
  key idx_seller_id (seller_id),
  key idx_product_id (product_id),
  key idx_status_create (status, create_time)
) engine=innodb default charset=utf8mb4 comment='订单表';

-- 已有库补索引（只执行一次；重复执行会报 Duplicate key name，可忽略）
-- alter table biz_orders add index idx_product_id (product_id);
-- alter table biz_orders add index idx_status_create (status, create_time);

-- 2. 字典类型
insert ignore into sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark) values
('订单状态', 'orders_status',     '0', 'admin', sysdate(), '订单状态'),
('交易方式', 'order_trade_type',  '0', 'admin', sysdate(), '订单交易方式');

-- 3. 字典数据
insert ignore into sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) values
(1, '待付款',        '1', 'orders_status',    '', 'warning', 'Y', '0', 'admin', sysdate(), '待付款'),
(2, '待发货/待面交', '2', 'orders_status',    '', 'primary', 'N', '0', 'admin', sysdate(), '待发货/待面交'),
(3, '已完成',        '3', 'orders_status',    '', 'success', 'N', '0', 'admin', sysdate(), '已完成'),
(4, '已取消',        '4', 'orders_status',    '', 'info',    'N', '0', 'admin', sysdate(), '已取消'),
(5, '退款中',        '5', 'orders_status',    '', 'danger',  'N', '0', 'admin', sysdate(), '退款中'),
(1, '自提',          '1', 'order_trade_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '自提'),
(2, '邮寄',          '2', 'order_trade_type', '', 'success', 'N', '0', 'admin', sysdate(), '邮寄');

-- 4. 菜单与按钮权限
insert ignore into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark) values
(2018, '订单管理', 1, 12, 'orders', 'business/orders/index', '', '', 1, 0, 'C', '0', '0', 'business:orders:list',   'money', 'admin', sysdate(), '', null, '订单管理菜单'),
(2019, '订单查询', 2018, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'business:orders:query',  '#', 'admin', sysdate(), '', null, ''),
(2020, '订单新增', 2018, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'business:orders:add',    '#', 'admin', sysdate(), '', null, ''),
(2021, '订单修改', 2018, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'business:orders:edit',   '#', 'admin', sysdate(), '', null, ''),
(2022, '订单删除', 2018, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'business:orders:remove', '#', 'admin', sysdate(), '', null, ''),
(2023, '订单导出', 2018, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'business:orders:export', '#', 'admin', sysdate(), '', null, '');

-- 5. 菜单授权
-- role_id=1 为 admin 角色；超级管理员 userId=1 不受此限制。
insert ignore into sys_role_menu (role_id, menu_id) values
(1, 2018), (1, 2019), (1, 2020), (1, 2021), (1, 2022), (1, 2023);
