package com.ruoyi.business.controller.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.service.app.IAppFavoriteService;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * C端商品收藏接口
 */
@RestController
@RequestMapping("/app/favorite")
public class AppFavoriteController extends BaseController
{
    @Autowired
    private IAppFavoriteService appFavoriteService;

    @GetMapping("/list")
    public AjaxResult list()
    {
        return success(appFavoriteService.list());
    }

    @RepeatSubmit
    @PostMapping("/{productId}")
    public AjaxResult add(@PathVariable("productId") Long productId)
    {
        return toAjax(appFavoriteService.add(productId));
    }

    @DeleteMapping("/{productId}")
    public AjaxResult remove(@PathVariable("productId") Long productId)
    {
        return toAjax(appFavoriteService.remove(productId));
    }

    @GetMapping("/{productId}/count")
    public AjaxResult count(@PathVariable("productId") Long productId)
    {
        return success(appFavoriteService.count(productId));
    }
}
