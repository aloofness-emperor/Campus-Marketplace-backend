package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.BizOrders;

/**
 * 订单管理Service接口
 * 
 * @author ruoyi
 * @date 2026-11-30
 */
public interface IBizOrdersService 
{
    /**
     * 查询订单管理
     * 
     * @param id 订单管理主键
     * @return 订单管理
     */
    public BizOrders selectBizOrdersById(Long id);

    /**
     * 查询订单管理列表
     * 
     * @param bizOrders 订单管理
     * @return 订单管理集合
     */
    public List<BizOrders> selectBizOrdersList(BizOrders bizOrders);

    /**
     * 新增订单管理
     * 
     * @param bizOrders 订单管理
     * @return 结果
     */
    public int insertBizOrders(BizOrders bizOrders);

    /**
     * 修改订单管理
     * 
     * @param bizOrders 订单管理
     * @return 结果
     */
    public int updateBizOrders(BizOrders bizOrders);

    /**
     * 批量删除订单管理
     * 
     * @param ids 需要删除的订单管理主键集合
     * @return 结果
     */
    public int deleteBizOrdersByIds(Long[] ids);

    /**
     * 删除订单管理信息
     * 
     * @param id 订单管理主键
     * @return 结果
     */
    public int deleteBizOrdersById(Long id);
}
