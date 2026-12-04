package com.ruoyi.business.service.app;

import com.ruoyi.business.domain.dto.app.AppPasswordDTO;
import com.ruoyi.business.domain.dto.app.AppProfileDTO;
import com.ruoyi.business.domain.dto.app.AppRegisterDTO;
import com.ruoyi.business.domain.vo.app.AppUserProfileVO;

/**
 * C端用户Service
 */
public interface IAppUserService
{
    AppUserProfileVO getProfile();

    int updateProfile(AppProfileDTO dto);

    int updatePassword(AppPasswordDTO dto);

    Long register(AppRegisterDTO dto);
}
