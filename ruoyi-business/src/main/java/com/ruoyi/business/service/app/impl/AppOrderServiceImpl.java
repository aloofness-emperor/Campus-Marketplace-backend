package com.ruoyi.business.service.app.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.domain.BizUserAddress;
import com.ruoyi.business.domain.dto.app.AppOrderCreateDTO;
import com.ruoyi.business.mapper.BizOrdersMapper;
import com.ruoyi.business.mapper.BizUserAddressMapper;
import com.ruoyi.business.service.IBizOrdersService;
import com.ruoyi.business.service.app.IAppOrderService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * C端订单Service实现
 */
@Service
public class AppOrderServiceImpl implements IAppOrderService
{
    @Autowired
    private IBizOrdersService bizOrdersService;

    @Autowired
    private BizOrdersMapper bizOrdersMapper;

    @Autowired
    private BizUserAddressMapper bizUserAddressMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BizOrders createOrder(AppOrderCreateDTO dto)
    {
        Long userId = SecurityUtils.getUserId();
        if (dto.getTradeType() != null && dto.getTradeType() == 2 && dto.getAddressId() == null)
        {
            throw new ServiceException("邮寄订单需要选择收货地址");
        }
        if (dto.getAddressId() != null)
        {
            BizUserAddress address = bizUserAddressMapper.selectById(dto.getAddressId());
            if (address == null || !userId.equals(address.getUserId()))
            {
                throw new ServiceException("收货地址不存在或不属于当前用户");
            }
        }

        BizOrders order = new BizOrders();
        order.setBuyerId(userId);
        order.setProductId(dto.getProductId());
        order.setTradeType(dto.getTradeType());
        order.setAddressId(dto.getAddressId());
        order.setRemark(dto.getRemark());
        bizOrdersService.insertBizOrders(order);
        return order;
    }

    @Override
    public List<BizOrders> selectMyOrders(BizOrders query)
    {
        if (query == null)
        {
            query = new BizOrders();
        }
        query.setBuyerId(SecurityUtils.getUserId());
        query.setSellerId(null);
        return bizOrdersService.selectBizOrdersList(query);
    }

    @Override
    public List<BizOrders> selectMySoldOrders(BizOrders query)
    {
        if (query == null)
        {
            query = new BizOrders();
        }
        query.setSellerId(SecurityUtils.getUserId());
        query.setBuyerId(null);
        return bizOrdersService.selectBizOrdersList(query);
    }

    @Override
    public BizOrders selectMyOrderById(Long id)
    {
        BizOrders order = bizOrdersMapper.selectBizOrdersById(id);
        if (order == null)
        {
            throw new ServiceException("订单不存在或已删除");
        }
        Long userId = SecurityUtils.getUserId();
        if (!userId.equals(order.getBuyerId()) && !userId.equals(order.getSellerId()))
        {
            throw new ServiceException("无权查看该订单");
        }
        return order;
    }

    @Override
    public int pay(Long id)
    {
        BizOrders order = getBuyerOrder(id);
        if (order.getStatus() == null || order.getStatus() != 1)
        {
            throw new ServiceException("只有待付款订单可以支付");
        }
        return changeStatus(id, 2);
    }

    @Override
    public int cancel(Long id)
    {
        BizOrders order = selectMyOrderById(id);
        Integer status = order.getStatus();
        if (status == null || (status != 1 && status != 2 && status != 5))
        {
            throw new ServiceException("当前订单状态不能取消");
        }
        return changeStatus(id, 4);
    }

    @Override
    public int confirm(Long id)
    {
        BizOrders order = getBuyerOrder(id);
        if (order.getStatus() == null || order.getStatus() != 2)
        {
            throw new ServiceException("只有待收货/待面交订单可以确认完成");
        }
        return changeStatus(id, 3);
    }

    private BizOrders getBuyerOrder(Long id)
    {
        BizOrders order = selectMyOrderById(id);
        if (!SecurityUtils.getUserId().equals(order.getBuyerId()))
        {
            throw new ServiceException("只有买家可以执行该操作");
        }
        return order;
    }

    private int changeStatus(Long id, int status)
    {
        BizOrders update = new BizOrders();
        update.setId(id);
        update.setStatus(status);
        return bizOrdersService.updateBizOrders(update);
    }
}
