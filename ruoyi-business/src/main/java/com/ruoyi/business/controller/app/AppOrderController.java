package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端订单接口（骨架）
 *
 * 建议接口：
 * - POST /app/orders                 下单（登录，buyerId 取当前用户）
 * - GET  /app/orders/mine            我的订单（登录，按买家/卖家过滤）
 * - GET  /app/orders/{id}            订单详情（登录，只能看自己的订单）
 * - PUT  /app/orders/{id}/cancel     取消订单（登录，校验归属和状态）
 * - PUT  /app/orders/{id}/confirm    确认收货/完成（登录，校验归属和状态）
 *
 * 注意：
 * 1. 订单金额、商品标题/主图必须由服务端从商品带出，不能由前端传。
 * 2. 下单时使用商品锁定（status=1 -> status=2），取消时释放。
 * 3. 只能查看/操作 buyerId 或 sellerId 等于当前用户的订单。
 */
@RestController
@RequestMapping("/app/orders")
public class AppOrderController
{
    // TODO 下单、我的订单、详情、取消、确认完成
}
