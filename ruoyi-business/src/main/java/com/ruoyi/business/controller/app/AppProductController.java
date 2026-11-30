package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端商品接口（骨架）
 *
 * 建议接口：
 * - GET    /app/product/list      商品列表（@Anonymous）
 * - GET    /app/product/{id}      商品详情（@Anonymous）
 * - POST   /app/product           发布商品（登录）
 * - GET    /app/product/mine      我的商品（登录）
 * - PUT    /app/product           编辑自己的商品（登录）
 * - DELETE /app/product/{id}      删除自己的商品（登录）
 *
 * 注意：
 * 1. sellerId 必须从 SecurityUtils.getUserId() 获取，不能由前端传。
 * 2. 公开浏览接口使用 @Anonymous，写接口必须登录。
 * 3. C端只能查 status=1、del_flag=0 的商品。
 */
@RestController
@RequestMapping("/app/product")
public class AppProductController
{
    // TODO 商品列表、详情、发布、我的商品、编辑、删除
}
