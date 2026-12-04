package com.ruoyi.business.controller.app;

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
import com.ruoyi.business.domain.dto.app.AppAddressDTO;
import com.ruoyi.business.service.app.IAppAddressService;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * C端收货地址接口
 */
@RestController
@RequestMapping("/app/address")
public class AppAddressController extends BaseController
{
    @Autowired
    private IAppAddressService appAddressService;

    @GetMapping("/list")
    public AjaxResult list()
    {
        return success(appAddressService.list());
    }

    @RepeatSubmit
    @PostMapping
    public AjaxResult add(@Valid @RequestBody AppAddressDTO dto)
    {
        return success(appAddressService.add(dto));
    }

    @PutMapping
    public AjaxResult update(@Valid @RequestBody AppAddressDTO dto)
    {
        return toAjax(appAddressService.update(dto));
    }

    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable("id") Long id)
    {
        return toAjax(appAddressService.delete(id));
    }

    @PutMapping("/{id}/default")
    public AjaxResult setDefault(@PathVariable("id") Long id)
    {
        return toAjax(appAddressService.setDefault(id));
    }
}
