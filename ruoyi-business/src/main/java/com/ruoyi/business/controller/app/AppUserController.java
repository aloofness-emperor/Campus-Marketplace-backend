package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端用户接口（骨架）
 *
 * 建议接口：
 * - GET /app/user/profile      我的资料（登录）
 * - PUT /app/user/profile      修改资料（登录，只能改自己的昵称/头像/简介等）
 * - PUT /app/user/password     修改密码（登录）
 *
 * 登录/注册建议：
 * - 复用 /login，或新增 /app/login；
 * - 注册接口单独做 /app/register，写 user_type='01' 并分配 common 角色。
 *
 * 注意：C端接口不要使用 SysUser 实体直接接收参数，避免 password/role 被绑定。
 */
@RestController
@RequestMapping("/app/user")
public class AppUserController
{
    // TODO 资料、修改资料、修改密码、注册
}
