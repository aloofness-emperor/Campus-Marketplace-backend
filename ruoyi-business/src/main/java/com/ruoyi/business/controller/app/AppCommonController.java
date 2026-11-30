package com.ruoyi.business.controller.app;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * C端公共数据接口（骨架）
 *
 * 建议接口：
 * - GET /app/common/campus     启用校区列表（@Anonymous）
 * - GET /app/common/category   启用分类树（@Anonymous）
 * - GET /app/common/notice     公告列表（@Anonymous）
 *
 * 这些数据可以复用后台 Mapper，但 C端只查 status=1、del_flag=0。
 */
@RestController
@RequestMapping("/app/common")
public class AppCommonController
{
    // TODO 校区、分类、公告
}
