package com.ruoyi.business.service.app;

import java.util.List;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.domain.dto.app.AppProductDTO;

/**
 * C端商品Service
 */
public interface IAppProductService
{
    List<BizProduct> selectAppProductList(BizProduct query);

    BizProduct selectAppProductById(Long id);

    List<BizProduct> selectMyProductList(BizProduct query);

    Long publishProduct(AppProductDTO dto);

    int updateProduct(AppProductDTO dto);

    int deleteProduct(Long id);

    int updateProductStatus(Long id, Integer status);
}
