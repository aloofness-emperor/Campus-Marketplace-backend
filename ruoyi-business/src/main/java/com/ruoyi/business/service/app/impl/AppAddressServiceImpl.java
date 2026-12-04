package com.ruoyi.business.service.app.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.BizUserAddress;
import com.ruoyi.business.domain.dto.app.AppAddressDTO;
import com.ruoyi.business.mapper.BizUserAddressMapper;
import com.ruoyi.business.service.app.IAppAddressService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * C端收货地址Service实现
 */
@Service
public class AppAddressServiceImpl implements IAppAddressService
{
    @Autowired
    private BizUserAddressMapper bizUserAddressMapper;

    @Override
    public List<BizUserAddress> list()
    {
        return bizUserAddressMapper.selectByUserId(SecurityUtils.getUserId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(AppAddressDTO dto)
    {
        Long userId = SecurityUtils.getUserId();
        List<BizUserAddress> exists = bizUserAddressMapper.selectByUserId(userId);
        int isDefault = dto.getIsDefault() == null ? 0 : dto.getIsDefault();
        if (exists.isEmpty())
        {
            isDefault = 1;
        }
        if (isDefault == 1)
        {
            bizUserAddressMapper.clearDefault(userId);
        }

        BizUserAddress address = new BizUserAddress();
        address.setUserId(userId);
        address.setReceiver(dto.getReceiver());
        address.setPhone(dto.getPhone());
        address.setAddress(dto.getAddress());
        address.setIsDefault(isDefault);
        bizUserAddressMapper.insertAddress(address);
        return address.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int update(AppAddressDTO dto)
    {
        if (dto.getId() == null)
        {
            throw new ServiceException("地址ID不能为空");
        }
        Long userId = SecurityUtils.getUserId();
        BizUserAddress old = bizUserAddressMapper.selectById(dto.getId());
        if (old == null || !userId.equals(old.getUserId()))
        {
            throw new ServiceException("地址不存在或不属于当前用户");
        }
        int isDefault = dto.getIsDefault() == null ? 0 : dto.getIsDefault();
        if (isDefault == 1)
        {
            bizUserAddressMapper.clearDefault(userId);
        }

        BizUserAddress address = new BizUserAddress();
        address.setId(dto.getId());
        address.setUserId(userId);
        address.setReceiver(dto.getReceiver());
        address.setPhone(dto.getPhone());
        address.setAddress(dto.getAddress());
        address.setIsDefault(isDefault);
        return bizUserAddressMapper.updateAddress(address);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int delete(Long id)
    {
        Long userId = SecurityUtils.getUserId();
        BizUserAddress old = bizUserAddressMapper.selectById(id);
        if (old == null || !userId.equals(old.getUserId()))
        {
            throw new ServiceException("地址不存在或不属于当前用户");
        }
        int rows = bizUserAddressMapper.deleteById(id, userId);
        if (old.getIsDefault() != null && old.getIsDefault() == 1)
        {
            List<BizUserAddress> left = bizUserAddressMapper.selectByUserId(userId);
            if (!left.isEmpty())
            {
                bizUserAddressMapper.setDefault(left.get(0).getId(), userId);
            }
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int setDefault(Long id)
    {
        Long userId = SecurityUtils.getUserId();
        BizUserAddress old = bizUserAddressMapper.selectById(id);
        if (old == null || !userId.equals(old.getUserId()))
        {
            throw new ServiceException("地址不存在或不属于当前用户");
        }
        bizUserAddressMapper.clearDefault(userId);
        return bizUserAddressMapper.setDefault(id, userId);
    }
}
