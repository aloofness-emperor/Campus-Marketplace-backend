package com.ruoyi.business.service.app.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.domain.dto.app.AppProductDTO;
import com.ruoyi.business.mapper.BizOrdersMapper;
import com.ruoyi.business.mapper.BizProductMapper;
import com.ruoyi.business.service.app.IAppProductService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * C端商品Service实现
 */
@Service
public class AppProductServiceImpl implements IAppProductService
{
    @Autowired
    private BizProductMapper bizProductMapper;

    @Autowired
    private BizOrdersMapper bizOrdersMapper;

    @Override
    public List<BizProduct> selectAppProductList(BizProduct query)
    {
        if (query == null)
        {
            query = new BizProduct();
        }
        query.setStatus(1);
        query.setSellerId(null);
        return bizProductMapper.selectBizProductList(query);
    }

    @Override
    public BizProduct selectAppProductById(Long id)
    {
        BizProduct product = bizProductMapper.selectBizProductById(id);
        // 在售和已售出的商品都允许查看详情；已下架/违规下架不可见
        if (product == null || product.getStatus() == null
                || (product.getStatus() != 1 && product.getStatus() != 2))
        {
            throw new ServiceException("商品不存在或已下架");
        }
        bizProductMapper.incrementViewCount(id);
        product.setViewCount(product.getViewCount() == null ? 1 : product.getViewCount() + 1);
        return product;
    }

    @Override
    public List<BizProduct> selectMyProductList(BizProduct query)
    {
        if (query == null)
        {
            query = new BizProduct();
        }
        query.setSellerId(SecurityUtils.getUserId());
        return bizProductMapper.selectBizProductList(query);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long publishProduct(AppProductDTO dto)
    {
        BizProduct product = new BizProduct();
        fillProduct(product, dto);
        product.setSellerId(SecurityUtils.getUserId());
        product.setStatus(dto.getStatus() == null ? 1 : dto.getStatus());
        product.setViewCount(0);
        product.setDelFlag(0);
        product.setCreateBy(SecurityUtils.getUsername());
        product.setCreateTime(DateUtils.getNowDate());
        product.setUpdateBy(SecurityUtils.getUsername());
        product.setUpdateTime(DateUtils.getNowDate());
        bizProductMapper.insertBizProduct(product);
        return product.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateProduct(AppProductDTO dto)
    {
        if (dto.getId() == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        BizProduct old = bizProductMapper.selectBizProductById(dto.getId());
        if (old == null)
        {
            throw new ServiceException("商品不存在或已删除");
        }
        if (!SecurityUtils.getUserId().equals(old.getSellerId()))
        {
            throw new ServiceException("只能修改自己发布的商品");
        }
        if (old.getStatus() != null && (old.getStatus() == 2 || old.getStatus() == 3))
        {
            throw new ServiceException("已售出或违规下架的商品不能修改");
        }

        BizProduct product = new BizProduct();
        product.setId(dto.getId());
        fillProduct(product, dto);
        product.setStatus(dto.getStatus() == null ? old.getStatus() : dto.getStatus());
        product.setUpdateBy(SecurityUtils.getUsername());
        product.setUpdateTime(DateUtils.getNowDate());
        return bizProductMapper.updateBizProduct(product);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteProduct(Long id)
    {
        if (id == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        BizProduct old = bizProductMapper.selectBizProductById(id);
        if (old == null)
        {
            throw new ServiceException("商品不存在或已删除");
        }
        if (!SecurityUtils.getUserId().equals(old.getSellerId()))
        {
            throw new ServiceException("只能删除自己发布的商品");
        }
        if (bizOrdersMapper.countActiveOrdersByProductId(id, null) > 0)
        {
            throw new ServiceException("商品存在未完成订单，不能删除");
        }
        return bizProductMapper.deleteBizProductById(id, SecurityUtils.getUsername());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateProductStatus(Long id, Integer status)
    {
        if (id == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        if (status == null || (status != 0 && status != 1))
        {
            throw new ServiceException("商品状态只能是下架或上架");
        }
        BizProduct old = bizProductMapper.selectBizProductById(id);
        if (old == null)
        {
            throw new ServiceException("商品不存在或已删除");
        }
        if (!SecurityUtils.getUserId().equals(old.getSellerId()))
        {
            throw new ServiceException("只能操作自己发布的商品");
        }
        if (old.getStatus() != null && (old.getStatus() == 2 || old.getStatus() == 3))
        {
            throw new ServiceException("已售出或违规下架的商品不能上下架");
        }
        if (status == 0 && bizOrdersMapper.countActiveOrdersByProductId(id, null) > 0)
        {
            throw new ServiceException("商品存在未完成订单，不能下架");
        }

        BizProduct product = new BizProduct();
        product.setId(id);
        product.setStatus(status);
        product.setUpdateBy(SecurityUtils.getUsername());
        product.setUpdateTime(DateUtils.getNowDate());
        return bizProductMapper.updateBizProduct(product);
    }

    private void fillProduct(BizProduct product, AppProductDTO dto)
    {
        product.setTitle(dto.getTitle());
        product.setDescription(dto.getDescription());
        product.setCategoryId(dto.getCategoryId());
        product.setCampusId(dto.getCampusId());
        product.setPrice(dto.getPrice());
        product.setOriginalPrice(dto.getOriginalPrice());
        product.setImages(StringUtils.isEmpty(dto.getImages()) ? null : dto.getImages());
        product.setQuality(dto.getQuality() == null ? 3 : dto.getQuality());
        product.setTradeType(dto.getTradeType() == null ? 1 : dto.getTradeType());
    }
}
