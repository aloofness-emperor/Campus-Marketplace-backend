package com.ruoyi.business.service.app;

import java.util.List;
import com.ruoyi.business.domain.BizProduct;

/**
 * C端收藏Service
 */
public interface IAppFavoriteService
{
    List<BizProduct> list();

    int add(Long productId);

    int remove(Long productId);

    int count(Long productId);
}
