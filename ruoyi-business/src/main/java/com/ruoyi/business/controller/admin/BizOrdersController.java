package com.ruoyi.business.controller.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.service.IBizOrdersService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 订单管理Controller
 * 
 * @author ruoyi
 * @date 2026-11-30
 */
@Validated
@RestController
@RequestMapping("/business/orders")
public class BizOrdersController extends BaseController
{
    @Autowired
    private IBizOrdersService bizOrdersService;

    /**
     * 查询订单管理列表
     */
    @PreAuthorize("@ss.hasPermi('business:orders:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizOrders bizOrders)
    {
        startPage();
        List<BizOrders> list = bizOrdersService.selectBizOrdersList(bizOrders);
        return getDataTable(list);
    }

    /**
     * 导出订单管理列表
     */
    @PreAuthorize("@ss.hasPermi('business:orders:export')")
    @Log(title = "订单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizOrders bizOrders)
    {
        List<BizOrders> list = bizOrdersService.selectBizOrdersList(bizOrders);
        ExcelUtil<BizOrders> util = new ExcelUtil<BizOrders>(BizOrders.class);
        util.exportExcel(response, list, "订单管理数据");
    }

    /**
     * 获取订单管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:orders:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        BizOrders bizOrders = bizOrdersService.selectBizOrdersById(id);
        return bizOrders == null ? error("订单不存在或已删除") : success(bizOrders);
    }

    /**
     * 新增订单管理
     */
    @PreAuthorize("@ss.hasPermi('business:orders:add')")
    @Log(title = "订单管理", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping
    public AjaxResult add(@Valid @RequestBody BizOrders bizOrders)
    {
        return toAjax(bizOrdersService.insertBizOrders(bizOrders));
    }

    /**
     * 修改订单管理
     */
    @PreAuthorize("@ss.hasPermi('business:orders:edit')")
    @Log(title = "订单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizOrders bizOrders)
    {
        return toAjax(bizOrdersService.updateBizOrders(bizOrders));
    }

    /**
     * 删除订单管理
     */
    @PreAuthorize("@ss.hasPermi('business:orders:remove')")
    @Log(title = "订单管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizOrdersService.deleteBizOrdersByIds(ids));
    }
}
