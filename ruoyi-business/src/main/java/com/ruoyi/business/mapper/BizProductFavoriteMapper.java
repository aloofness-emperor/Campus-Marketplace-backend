package com.ruoyi.business.mapper;

import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.domain.BizProductFavorite;

/**
 * 商品收藏Mapper接口
 *
 * @author ruoyi
 * @date 2026-12-04
 */
public interface BizProductFavoriteMapper
{
    /**
     * 收藏（insert ignore，重复收藏返回 0）
     */
    public int insertFavorite(BizProductFavorite favorite);

    /**
     * 取消收藏
     */
    public int deleteByUserAndProduct(@Param("userId") Long userId, @Param("productId") Long productId);

    /**
     * 是否已收藏
     */
    public int countByUserAndProduct(@Param("userId") Long userId, @Param("productId") Long productId);
}
