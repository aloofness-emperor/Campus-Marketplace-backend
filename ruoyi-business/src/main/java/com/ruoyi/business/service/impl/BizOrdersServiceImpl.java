package com.ruoyi.business.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.mapper.BizOrdersMapper;
import com.ruoyi.business.mapper.BizProductMapper;
import com.ruoyi.business.service.IBizOrdersService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * 订单Service业务层处理
 *
 * @author ruoyi
 * @date 2026-11-30
 */
@Service
public class BizOrdersServiceImpl implements IBizOrdersService
{
    /** 允许的订单状态流转：待付款 -> 待发货/取消；待发货 -> 完成/取消/退款中；退款中 -> 取消（退款完成） */
    private static final Map<Integer, Set<Integer>> ALLOWED_TRANSITIONS = Map.of(
            1, Set.of(2, 4),
            2, Set.of(3, 4, 5),
            5, Set.of(4)
    );

    @Autowired
    private BizOrdersMapper bizOrdersMapper;

    @Autowired
    private BizProductMapper bizProductMapper;

    @Override
    public BizOrders selectBizOrdersById(Long id)
    {
        return bizOrdersMapper.selectBizOrdersById(id);
    }

    @Override
    public List<BizOrders> selectBizOrdersList(BizOrders bizOrders)
    {
        return bizOrdersMapper.selectBizOrdersList(bizOrders);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizOrders(BizOrders bizOrders)
    {
        if (bizOrders.getBuyerId() == null || bizOrders.getProductId() == null)
        {
            throw new ServiceException("买家和商品不能为空");
        }

        BizProduct product = bizProductMapper.selectBizProductById(bizOrders.getProductId());
        if (product == null)
        {
            throw new ServiceException("商品不存在或已下架");
        }
        if (bizOrders.getBuyerId().equals(product.getSellerId()))
        {
            throw new ServiceException("不能购买自己发布的商品");
        }
        if (product.getStatus() == null || product.getStatus() != 1)
        {
            throw new ServiceException("商品当前不可下单");
        }
        // 条件更新：只有仍在售的商品才能被当前订单锁定，避免并发重复下单
        if (bizProductMapper.reserveProduct(product.getId()) == 0)
        {
            throw new ServiceException("商品已被其他订单锁定");
        }

        bizOrders.setId(null);
        bizOrders.setOrderNo(generateOrderNo());
        bizOrders.setSellerId(product.getSellerId());
        bizOrders.setProductTitle(product.getTitle());
        bizOrders.setProductImage(firstImage(product.getImages()));
        bizOrders.setTotalAmount(product.getPrice());
        if (bizOrders.getTradeType() == null)
        {
            bizOrders.setTradeType(mapTradeType(product.getTradeType()));
        }
        bizOrders.setStatus(1);
        bizOrders.setDelFlag(0);
        bizOrders.setPayTime(null);
        bizOrders.setFinishTime(null);
        bizOrders.setCancelTime(null);
        bizOrders.setCreateTime(DateUtils.getNowDate());
        bizOrders.setUpdateTime(DateUtils.getNowDate());
        return bizOrdersMapper.insertBizOrders(bizOrders);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizOrders(BizOrders bizOrders)
    {
        if (bizOrders.getId() == null)
        {
            throw new ServiceException("订单ID不能为空");
        }
        BizOrders old = bizOrdersMapper.selectBizOrdersById(bizOrders.getId());
        if (old == null)
        {
            throw new ServiceException("订单不存在或已删除");
        }
        if (bizOrders.getRemark() != null && bizOrders.getRemark().length() > 200)
        {
            throw new ServiceException("订单备注不能超过200个字符");
        }

        int oldStatus = old.getStatus() == null ? 1 : old.getStatus();
        int newStatus = bizOrders.getStatus() == null ? oldStatus : bizOrders.getStatus();
        if (!isAllowedTransition(oldStatus, newStatus))
        {
            throw new ServiceException("订单状态不允许从 " + oldStatus + " 变更为 " + newStatus);
        }

        // 订单号、买卖家、商品、金额、快照都不允许在后台修改
        bizOrders.setOrderNo(null);
        bizOrders.setBuyerId(null);
        bizOrders.setSellerId(null);
        bizOrders.setProductId(null);
        bizOrders.setProductTitle(null);
        bizOrders.setProductImage(null);
        bizOrders.setTotalAmount(null);
        bizOrders.setTradeType(null);
        bizOrders.setAddressId(null);
        bizOrders.setDelFlag(null);
        bizOrders.setCreateTime(null);
        bizOrders.setPayTime(null);
        bizOrders.setFinishTime(null);
        bizOrders.setCancelTime(null);

        bizOrders.setStatus(newStatus);
        bizOrders.setUpdateTime(DateUtils.getNowDate());
        if (oldStatus != newStatus)
        {
            if (newStatus == 2)
            {
                bizOrders.setPayTime(DateUtils.getNowDate());
            }
            else if (newStatus == 3)
            {
                bizOrders.setFinishTime(DateUtils.getNowDate());
            }
            else if (newStatus == 4)
            {
                bizOrders.setCancelTime(DateUtils.getNowDate());
                // 只有该商品没有其他未结束订单时才重新上架
                if (bizOrdersMapper.countActiveOrdersByProductId(old.getProductId(), old.getId()) == 0)
                {
                    bizProductMapper.releaseProduct(old.getProductId());
                }
            }
        }
        return bizOrdersMapper.updateBizOrders(bizOrders);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizOrdersByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0)
        {
            return 0;
        }
        for (Long id : ids)
        {
            if (id == null)
            {
                continue;
            }
            BizOrders order = bizOrdersMapper.selectBizOrdersById(id);
            if (order == null)
            {
                continue;
            }
            if (order.getStatus() == null || order.getStatus() != 4)
            {
                throw new ServiceException("订单【" + order.getOrderNo() + "】不是已取消状态，不能删除");
            }
        }
        return bizOrdersMapper.deleteBizOrdersByIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizOrdersById(Long id)
    {
        if (id == null)
        {
            throw new ServiceException("订单ID不能为空");
        }
        return deleteBizOrdersByIds(new Long[] { id });
    }

    private boolean isAllowedTransition(int oldStatus, int newStatus)
    {
        if (oldStatus == newStatus)
        {
            return true;
        }
        return ALLOWED_TRANSITIONS.getOrDefault(oldStatus, Set.of()).contains(newStatus);
    }

    private String generateOrderNo()
    {
        return DateUtils.dateTimeNow("yyyyMMddHHmmss")
                + String.format("%06d", ThreadLocalRandom.current().nextInt(1000000));
    }

    private Integer mapTradeType(Integer productTradeType)
    {
        if (productTradeType == null)
        {
            return 1;
        }
        // 商品交易方式：1自提 2邮寄 3面交；订单交易方式：1自提 2邮寄
        return productTradeType == 2 ? 2 : 1;
    }

    private String firstImage(String images)
    {
        if (StringUtils.isEmpty(images))
        {
            return null;
        }
        String first = images.split(",")[0].trim();
        if (StringUtils.isEmpty(first))
        {
            return null;
        }
        return first.length() > 255 ? first.substring(0, 255) : first;
    }
}
