-- ----------------------------
-- 校园二手交易平台 - C端基础表
-- 适用：MySQL 8.x
-- 说明：已有库可直接执行，create table if not exists 不会破坏已有数据。
-- ----------------------------

-- 收货地址
create table if not exists biz_user_address (
  id          bigint       not null auto_increment comment '地址ID',
  user_id     bigint       not null                comment '用户ID',
  receiver    varchar(20)  not null                comment '收货人',
  phone       varchar(11)  not null                comment '联系电话',
  address     varchar(255) not null                comment '详细地址',
  is_default  tinyint      default 0               comment '是否默认（0否 1是）',
  create_time datetime     default null            comment '创建时间',
  update_time datetime     default null            comment '更新时间',
  del_flag    tinyint      default 0               comment '删除标志（0未删除 1已删除）',
  primary key (id),
  key idx_user_id (user_id)
) engine=innodb default charset=utf8mb4 comment='收货地址表';

-- 商品收藏
create table if not exists biz_product_favorite (
  id          bigint   not null auto_increment comment '收藏ID',
  user_id     bigint   not null                comment '用户ID',
  product_id  bigint   not null                comment '商品ID',
  create_time datetime default null            comment '收藏时间',
  primary key (id),
  unique key uk_user_product (user_id, product_id),
  key idx_product_id (product_id)
) engine=innodb default charset=utf8mb4 comment='商品收藏表';

-- 商品评论
create table if not exists biz_product_comment (
  id            bigint       not null auto_increment comment '评论ID',
  product_id    bigint       not null                comment '商品ID',
  user_id       bigint       not null                comment '评论用户ID',
  content       varchar(500) not null                comment '评论内容',
  parent_id     bigint       default 0               comment '父评论ID（0为一级评论）',
  reply_user_id bigint       default null            comment '被回复用户ID',
  create_by     varchar(64)  default ''              comment '创建者',
  create_time   datetime     default null            comment '创建时间',
  update_by     varchar(64)  default ''              comment '更新者',
  update_time   datetime     default null            comment '更新时间',
  del_flag      tinyint      default 0               comment '删除标志（0未删除 1已删除）',
  primary key (id),
  key idx_product_id (product_id),
  key idx_parent_id (parent_id)
) engine=innodb default charset=utf8mb4 comment='商品评论表';

-- 平台公告
create table if not exists biz_notice (
  id           bigint       not null auto_increment comment '公告ID',
  title        varchar(100) not null                comment '公告标题',
  content      text         not null                comment '公告内容',
  publisher_id bigint       not null                comment '发布人ID',
  sort         int          default 0               comment '排序',
  status       tinyint      default 1               comment '状态（0隐藏 1显示）',
  create_by    varchar(64)  default ''              comment '创建者',
  create_time  datetime     default null            comment '创建时间',
  update_by    varchar(64)  default ''              comment '更新者',
  update_time  datetime     default null            comment '更新时间',
  remark       varchar(500) default null            comment '备注',
  del_flag     tinyint      default 0               comment '删除标志（0未删除 1已删除）',
  primary key (id),
  key idx_status (status)
) engine=innodb default charset=utf8mb4 comment='平台公告表';
