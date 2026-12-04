package com.ruoyi.business.service.app;

import java.util.List;
import com.ruoyi.business.domain.BizProductComment;
import com.ruoyi.business.domain.dto.app.AppCommentDTO;

/**
 * C端评论Service
 */
public interface IAppCommentService
{
    List<BizProductComment> list(Long productId);

    Long add(AppCommentDTO dto);

    int delete(Long id);
}
