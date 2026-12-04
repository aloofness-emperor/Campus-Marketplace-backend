package com.ruoyi.business.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.domain.BizOrders;

/**
 * 订单Mapper接口
 *
 * @author ruoyi
 * @date 2026-11-30
 */
public interface BizOrdersMapper
{
    /**
     * 查询订单
     *
     * @param id 订单主键
     * @return 订单
     */
    public BizOrders selectBizOrdersById(Long id);

    /**
     * 查询订单列表
     *
     * @param bizOrders 订单查询条件
     * @return 订单集合
     */
    public List<BizOrders> selectBizOrdersList(BizOrders bizOrders);

    /**
     * 新增订单
     *
     * @param bizOrders 订单
     * @return 结果
     */
    public int insertBizOrders(BizOrders bizOrders);

    /**
     * 修改订单
     *
     * @param bizOrders 订单
     * @return 结果
     */
    public int updateBizOrders(BizOrders bizOrders);

    /**
     * 软删除订单
     *
     * @param id 订单主键
     * @return 结果
     */
    public int deleteBizOrdersById(Long id);

    /**
     * 批量软删除订单
     *
     * @param ids 需要删除的订单主键集合
     * @return 结果
     */
    public int deleteBizOrdersByIds(Long[] ids);

    /**
     * 统计商品下未结束的订单数量
     *
     * @param productId 商品ID
     * @param excludeId 排除的订单ID
     * @return 数量
     */
    public int countActiveOrdersByProductId(@Param("productId") Long productId, @Param("excludeId") Long excludeId);

    /**
     * 统计买家对某商品的已完成订单数量（用于评论资格校验）
     *
     * @param buyerId 买家ID
     * @param productId 商品ID
     * @return 数量
     */
    public int countCompletedOrderByBuyerAndProduct(@Param("buyerId") Long buyerId, @Param("productId") Long productId);
}
