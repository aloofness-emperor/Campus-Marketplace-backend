package com.ruoyi.business.controller.app;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.domain.dto.app.AppPasswordDTO;
import com.ruoyi.business.domain.dto.app.AppProfileDTO;
import com.ruoyi.business.domain.dto.app.AppRegisterDTO;
import com.ruoyi.business.service.app.IAppUserService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * C端用户接口
 *
 * 登录可直接复用若依的 /login，也可以后续新增 /app/login。
 */
@RestController
@RequestMapping("/app/user")
public class AppUserController extends BaseController
{
    @Autowired
    private IAppUserService appUserService;

    @GetMapping("/profile")
    public AjaxResult profile()
    {
        return success(appUserService.getProfile());
    }

    @RepeatSubmit
    @PutMapping("/profile")
    public AjaxResult updateProfile(@Valid @RequestBody AppProfileDTO dto)
    {
        return toAjax(appUserService.updateProfile(dto));
    }

    @RepeatSubmit
    @PutMapping("/password")
    public AjaxResult updatePassword(@Valid @RequestBody AppPasswordDTO dto)
    {
        return toAjax(appUserService.updatePassword(dto));
    }

    @Anonymous
    @PostMapping("/register")
    public AjaxResult register(@Valid @RequestBody AppRegisterDTO dto)
    {
        return success(appUserService.register(dto));
    }
}
