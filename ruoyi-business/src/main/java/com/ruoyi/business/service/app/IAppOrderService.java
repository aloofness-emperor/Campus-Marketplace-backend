package com.ruoyi.business.service.app;

import java.util.List;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.domain.dto.app.AppOrderCreateDTO;

/**
 * C端订单Service
 */
public interface IAppOrderService
{
    BizOrders createOrder(AppOrderCreateDTO dto);

    List<BizOrders> selectMyOrders(BizOrders query);

    List<BizOrders> selectMySoldOrders(BizOrders query);

    BizOrders selectMyOrderById(Long id);

    int pay(Long id);

    int cancel(Long id);

    int confirm(Long id);
}
