package com.ruoyi.business.domain.dto.app;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * C端收货地址入参
 */
public class AppAddressDTO
{
    /** 编辑时必传 */
    private Long id;

    @NotBlank(message = "收货人不能为空")
    @Size(max = 20, message = "收货人不能超过20个字符")
    private String receiver;

    @NotBlank(message = "联系电话不能为空")
    @Size(max = 11, message = "联系电话不能超过11个字符")
    private String phone;

    @NotBlank(message = "详细地址不能为空")
    @Size(max = 255, message = "详细地址不能超过255个字符")
    private String address;

    @Min(value = 0, message = "默认标记不合法")
    @Max(value = 1, message = "默认标记不合法")
    private Integer isDefault;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getReceiver()
    {
        return receiver;
    }

    public void setReceiver(String receiver)
    {
        this.receiver = receiver;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getAddress()
    {
        return address;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    public Integer getIsDefault()
    {
        return isDefault;
    }

    public void setIsDefault(Integer isDefault)
    {
        this.isDefault = isDefault;
    }
}
