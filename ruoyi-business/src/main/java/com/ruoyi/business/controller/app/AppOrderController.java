package com.ruoyi.business.controller.app;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.domain.dto.app.AppOrderCreateDTO;
import com.ruoyi.business.service.app.IAppOrderService;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * C端订单接口
 */
@RestController
@RequestMapping("/app/orders")
public class AppOrderController extends BaseController
{
    @Autowired
    private IAppOrderService appOrderService;

    /**
     * 下单（买家取当前登录用户）
     */
    @RepeatSubmit
    @PostMapping
    public AjaxResult create(@Valid @RequestBody AppOrderCreateDTO dto)
    {
        return success(appOrderService.createOrder(dto));
    }

    /**
     * 我买到的订单
     */
    @GetMapping("/mine")
    public TableDataInfo mine(BizOrders query)
    {
        startPage();
        List<BizOrders> list = appOrderService.selectMyOrders(query);
        return getDataTable(list);
    }

    /**
     * 我卖出的订单
     */
    @GetMapping("/sold")
    public TableDataInfo sold(BizOrders query)
    {
        startPage();
        List<BizOrders> list = appOrderService.selectMySoldOrders(query);
        return getDataTable(list);
    }

    /**
     * 订单详情（只能看自己的订单）
     */
    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable("id") Long id)
    {
        return success(appOrderService.selectMyOrderById(id));
    }

    /**
     * 支付（待付款 -> 待发货/待面交）
     */
    @PutMapping("/{id}/pay")
    public AjaxResult pay(@PathVariable("id") Long id)
    {
        return toAjax(appOrderService.pay(id));
    }

    /**
     * 取消（买家/卖家）
     */
    @PutMapping("/{id}/cancel")
    public AjaxResult cancel(@PathVariable("id") Long id)
    {
        return toAjax(appOrderService.cancel(id));
    }

    /**
     * 确认完成（买家）
     */
    @PutMapping("/{id}/confirm")
    public AjaxResult confirm(@PathVariable("id") Long id)
    {
        return toAjax(appOrderService.confirm(id));
    }
}
