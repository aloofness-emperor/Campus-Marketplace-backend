package com.ruoyi.business.service.app;

import java.util.List;
import com.ruoyi.business.domain.BizUserAddress;
import com.ruoyi.business.domain.dto.app.AppAddressDTO;

/**
 * C端收货地址Service
 */
public interface IAppAddressService
{
    List<BizUserAddress> list();

    Long add(AppAddressDTO dto);

    int update(AppAddressDTO dto);

    int delete(Long id);

    int setDefault(Long id);
}
