package com.ruoyi.business.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.service.admin.IAdminDashboardService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 管理后台首页统计
 */
@RestController
@RequestMapping("/business/dashboard")
public class AdminDashboardController extends BaseController
{
    @Autowired
    private IAdminDashboardService adminDashboardService;

    @PreAuthorize("@ss.hasAnyPermi('business:product:list,business:orders:list,business:category:list')")
    @GetMapping
    public AjaxResult dashboard()
    {
        return success(adminDashboardService.getDashboard());
    }
}
