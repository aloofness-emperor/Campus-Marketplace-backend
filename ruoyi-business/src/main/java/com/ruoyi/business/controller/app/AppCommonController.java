package com.ruoyi.business.controller.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.domain.BizNotice;
import com.ruoyi.business.service.app.IAppCommonService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * C端公共数据接口
 */
@RestController
@RequestMapping("/app/common")
public class AppCommonController extends BaseController
{
    @Autowired
    private IAppCommonService appCommonService;

    @Anonymous
    @GetMapping("/campus")
    public AjaxResult campus()
    {
        return success(appCommonService.selectCampusList());
    }

    @Anonymous
    @GetMapping("/category")
    public AjaxResult category()
    {
        return success(appCommonService.selectCategoryTree());
    }

    @Anonymous
    @GetMapping("/notice")
    public AjaxResult notice(BizNotice query)
    {
        return success(appCommonService.selectNoticeList(query));
    }
}
