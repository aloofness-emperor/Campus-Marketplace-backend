package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端商品评论接口（骨架）
 *
 * 建议接口：
 * - GET  /app/comment/list?productId=  商品评论（@Anonymous）
 * - POST /app/comment                  发表评论（登录，必须校验订单已完成）
 * - DELETE /app/comment/{id}           删除自己的评论（登录）
 *
 * 注意：
 * 1. 评论必须绑定 order_id，避免未购买也能评价。
 * 2. user_id 取当前用户，不能由前端传。
 * 3. 同一订单只允许评价一次。
 */
@RestController
@RequestMapping("/app/comment")
public class AppCommentController
{
    // TODO 评论列表、发表评论、删除评论
}
