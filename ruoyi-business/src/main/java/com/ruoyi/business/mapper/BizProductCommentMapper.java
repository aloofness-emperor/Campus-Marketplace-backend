package com.ruoyi.business.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.domain.BizProductComment;

/**
 * 商品评论Mapper接口
 *
 * @author ruoyi
 * @date 2026-12-04
 */
public interface BizProductCommentMapper
{
    public List<BizProductComment> selectByProductId(Long productId);

    public BizProductComment selectById(Long id);

    public int insertComment(BizProductComment comment);

    public int deleteById(@Param("id") Long id, @Param("userId") Long userId);

    public int countTopLevelByUserAndProduct(@Param("userId") Long userId, @Param("productId") Long productId);
}
