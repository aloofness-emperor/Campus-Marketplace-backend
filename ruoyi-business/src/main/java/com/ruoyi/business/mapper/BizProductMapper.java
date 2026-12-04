package com.ruoyi.business.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.domain.BizProduct;

/**
 * 商品Mapper接口
 *
 * @author ruoyi
 * @date 2026-11-24
 */
@Mapper
public interface BizProductMapper
{
    /**
     * 查询商品
     *
     * @param id 商品主键
     * @return 商品
     */
    public BizProduct selectBizProductById(Long id);

    /**
     * 查询商品列表
     *
     * @param bizProduct 商品
     * @return 商品集合
     */
    public List<BizProduct> selectBizProductList(BizProduct bizProduct);

    /**
     * 新增商品
     *
     * @param bizProduct 商品
     * @return 结果
     */
    public int insertBizProduct(BizProduct bizProduct);

    /**
     * 修改商品
     *
     * @param bizProduct 商品
     * @return 结果
     */
    public int updateBizProduct(BizProduct bizProduct);

    /**
     * 软删除商品
     *
     * @param id 商品主键
     * @param updateBy 操作人
     * @return 结果
     */
    public int deleteBizProductById(@Param("id") Long id, @Param("updateBy") String updateBy);

    /**
     * 批量软删除商品
     *
     * @param ids 需要删除的商品主键集合
     * @param updateBy 操作人
     * @return 结果
     */
    public int deleteBizProductByIds(@Param("ids") Long[] ids, @Param("updateBy") String updateBy);

    /**
     * 下单时锁定商品（仅在售 -> 已售出）
     *
     * @param id 商品主键
     * @return 影响行数，0 表示已被其他订单锁定
     */
    public int reserveProduct(@Param("id") Long id);

    /**
     * 取消订单时释放商品（已售出 -> 在售）
     *
     * @param id 商品主键
     * @return 影响行数
     */
    public int releaseProduct(@Param("id") Long id);

    /**
     * 查询用户收藏的商品
     *
     * @param userId 用户ID
     * @return 商品集合
     */
    public List<BizProduct> selectFavoriteProductsByUserId(@Param("userId") Long userId);

    /**
     * 浏览量 +1
     *
     * @param id 商品ID
     * @return 结果
     */
    public int incrementViewCount(@Param("id") Long id);
}
