package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端收货地址接口（骨架）
 *
 * 建议接口：
 * - GET    /app/address/list      我的地址（登录）
 * - POST   /app/address           新增地址（登录）
 * - PUT    /app/address           修改自己的地址（登录）
 * - DELETE /app/address/{id}      删除自己的地址（登录）
 *
 * 注意：所有操作都必须校验 address.user_id = 当前用户。
 */
@RestController
@RequestMapping("/app/address")
public class AppAddressController
{
    // TODO 收货地址 CRUD + 默认地址
}
