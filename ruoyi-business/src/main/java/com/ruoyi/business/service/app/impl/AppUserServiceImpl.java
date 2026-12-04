package com.ruoyi.business.service.app.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.dto.app.AppPasswordDTO;
import com.ruoyi.business.domain.dto.app.AppProfileDTO;
import com.ruoyi.business.domain.dto.app.AppRegisterDTO;
import com.ruoyi.business.domain.vo.app.AppUserProfileVO;
import com.ruoyi.business.service.app.IAppUserService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ISysUserService;

/**
 * C端用户Service实现
 */
@Service
public class AppUserServiceImpl implements IAppUserService
{
    @Autowired
    private ISysUserService sysUserService;

    @Override
    public AppUserProfileVO getProfile()
    {
        SysUser user = sysUserService.selectUserById(SecurityUtils.getUserId());
        if (user == null)
        {
            throw new ServiceException("用户不存在");
        }
        AppUserProfileVO vo = new AppUserProfileVO();
        vo.setUserId(user.getUserId());
        vo.setUserName(user.getUserName());
        vo.setNickName(user.getNickName());
        vo.setEmail(user.getEmail());
        vo.setPhonenumber(user.getPhonenumber());
        vo.setSex(user.getSex());
        vo.setAvatar(user.getAvatar());
        return vo;
    }

    @Override
    public int updateProfile(AppProfileDTO dto)
    {
        SysUser user = sysUserService.selectUserById(SecurityUtils.getUserId());
        if (user == null)
        {
            throw new ServiceException("用户不存在");
        }
        if (StringUtils.isNotEmpty(dto.getNickName()))
        {
            user.setNickName(dto.getNickName());
        }
        if (dto.getEmail() != null)
        {
            user.setEmail(dto.getEmail());
        }
        if (dto.getPhonenumber() != null)
        {
            user.setPhonenumber(dto.getPhonenumber());
        }
        if (StringUtils.isNotEmpty(dto.getSex()))
        {
            user.setSex(dto.getSex());
        }
        if (StringUtils.isNotEmpty(dto.getAvatar()))
        {
            user.setAvatar(dto.getAvatar());
        }
        user.setUpdateBy(SecurityUtils.getUsername());
        return sysUserService.updateUserProfile(user);
    }

    @Override
    public int updatePassword(AppPasswordDTO dto)
    {
        SysUser user = sysUserService.selectUserById(SecurityUtils.getUserId());
        if (user == null)
        {
            throw new ServiceException("用户不存在");
        }
        if (!SecurityUtils.matchesPassword(dto.getOldPassword(), user.getPassword()))
        {
            throw new ServiceException("旧密码不正确");
        }
        return sysUserService.resetUserPwd(user.getUserId(), SecurityUtils.encryptPassword(dto.getNewPassword()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long register(AppRegisterDTO dto)
    {
        SysUser user = new SysUser();
        user.setUserName(dto.getUsername());
        if (!sysUserService.checkUserNameUnique(user))
        {
            throw new ServiceException("用户名已存在");
        }
        user.setNickName(StringUtils.isEmpty(dto.getNickName()) ? dto.getUsername() : dto.getNickName());
        user.setPassword(SecurityUtils.encryptPassword(dto.getPassword()));
        user.setStatus("0");
        user.setPwdUpdateDate(DateUtils.getNowDate());
        user.setCreateBy("app");
        sysUserService.registerUser(user);
        return user.getUserId();
    }
}
