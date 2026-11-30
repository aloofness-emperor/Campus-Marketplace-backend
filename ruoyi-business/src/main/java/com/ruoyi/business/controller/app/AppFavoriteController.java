package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端商品收藏接口（骨架）
 *
 * 建议接口：
 * - GET    /app/favorite/list          我的收藏（登录）
 * - POST   /app/favorite/{productId}   收藏（登录）
 * - DELETE /app/favorite/{productId}   取消收藏（登录）
 *
 * 注意：
 * 1. user_id 取当前用户，不能由前端传。
 * 2. (user_id, product_id) 需要唯一约束，避免重复收藏。
 */
@RestController
@RequestMapping("/app/favorite")
public class AppFavoriteController
{
    // TODO 收藏列表、收藏、取消收藏
}
