package com.ruoyi.business.service.app.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.domain.BizProductFavorite;
import com.ruoyi.business.mapper.BizProductFavoriteMapper;
import com.ruoyi.business.mapper.BizProductMapper;
import com.ruoyi.business.service.app.IAppFavoriteService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * C端收藏Service实现
 */
@Service
public class AppFavoriteServiceImpl implements IAppFavoriteService
{
    @Autowired
    private BizProductFavoriteMapper bizProductFavoriteMapper;

    @Autowired
    private BizProductMapper bizProductMapper;

    @Override
    public List<BizProduct> list()
    {
        return bizProductMapper.selectFavoriteProductsByUserId(SecurityUtils.getUserId());
    }

    @Override
    public int add(Long productId)
    {
        if (productId == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        BizProduct product = bizProductMapper.selectBizProductById(productId);
        if (product == null)
        {
            throw new ServiceException("商品不存在或已删除");
        }
        BizProductFavorite favorite = new BizProductFavorite();
        favorite.setUserId(SecurityUtils.getUserId());
        favorite.setProductId(productId);
        int rows = bizProductFavoriteMapper.insertFavorite(favorite);
        if (rows == 0)
        {
            throw new ServiceException("已经收藏过该商品");
        }
        return rows;
    }

    @Override
    public int remove(Long productId)
    {
        if (productId == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        return bizProductFavoriteMapper.deleteByUserAndProduct(SecurityUtils.getUserId(), productId);
    }

    @Override
    public int count(Long productId)
    {
        return bizProductFavoriteMapper.countByUserAndProduct(SecurityUtils.getUserId(), productId);
    }
}
