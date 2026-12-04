package com.ruoyi.business.controller.app;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.domain.dto.app.AppProductDTO;
import com.ruoyi.business.service.app.IAppProductService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * C端商品接口
 */
@RestController
@RequestMapping("/app/product")
public class AppProductController extends BaseController
{
    @Autowired
    private IAppProductService appProductService;

    /**
     * 商品列表（公开）
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(BizProduct query)
    {
        startPage();
        List<BizProduct> list = appProductService.selectAppProductList(query);
        return getDataTable(list);
    }

    /**
     * 我的商品（登录）
     */
    @GetMapping("/mine")
    public TableDataInfo mine(BizProduct query)
    {
        startPage();
        List<BizProduct> list = appProductService.selectMyProductList(query);
        return getDataTable(list);
    }

    /**
     * 商品详情（公开）
     */
    @Anonymous
    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable("id") Long id)
    {
        return success(appProductService.selectAppProductById(id));
    }

    /**
     * 发布商品（登录）
     */
    @RepeatSubmit
    @PostMapping
    public AjaxResult publish(@Valid @RequestBody AppProductDTO dto)
    {
        return success(appProductService.publishProduct(dto));
    }

    /**
     * 编辑自己的商品（登录）
     */
    @PutMapping
    public AjaxResult update(@Valid @RequestBody AppProductDTO dto)
    {
        return toAjax(appProductService.updateProduct(dto));
    }

    /**
     * 删除自己的商品（登录，软删除）
     */
    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable("id") Long id)
    {
        return toAjax(appProductService.deleteProduct(id));
    }

    /**
     * 下架自己的商品（登录）
     */
    @PutMapping("/{id}/off-shelf")
    public AjaxResult offShelf(@PathVariable("id") Long id)
    {
        return toAjax(appProductService.updateProductStatus(id, 0));
    }

    /**
     * 重新上架自己的商品（登录）
     */
    @PutMapping("/{id}/on-shelf")
    public AjaxResult onShelf(@PathVariable("id") Long id)
    {
        return toAjax(appProductService.updateProductStatus(id, 1));
    }
}
