package com.ruoyi.business.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.domain.BizUserAddress;

/**
 * 收货地址Mapper接口
 *
 * @author ruoyi
 * @date 2026-12-04
 */
public interface BizUserAddressMapper
{
    public List<BizUserAddress> selectByUserId(Long userId);

    public BizUserAddress selectById(Long id);

    public int insertAddress(BizUserAddress address);

    public int updateAddress(BizUserAddress address);

    public int deleteById(@Param("id") Long id, @Param("userId") Long userId);

    public int clearDefault(Long userId);

    public int setDefault(@Param("id") Long id, @Param("userId") Long userId);
}
