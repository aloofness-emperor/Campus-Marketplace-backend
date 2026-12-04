package com.ruoyi.business.controller.app;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.business.domain.dto.app.AppCommentDTO;
import com.ruoyi.business.service.app.IAppCommentService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * C端商品评论接口
 */
@RestController
@RequestMapping("/app/comment")
public class AppCommentController extends BaseController
{
    @Autowired
    private IAppCommentService appCommentService;

    @Anonymous
    @GetMapping("/list")
    public AjaxResult list(@RequestParam("productId") Long productId)
    {
        return success(appCommentService.list(productId));
    }

    @RepeatSubmit
    @PostMapping
    public AjaxResult add(@Valid @RequestBody AppCommentDTO dto)
    {
        return success(appCommentService.add(dto));
    }

    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable("id") Long id)
    {
        return toAjax(appCommentService.delete(id));
    }
}
