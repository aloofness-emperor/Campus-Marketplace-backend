package com.ruoyi.business.domain.dto.app;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * C端下单入参
 */
public class AppOrderCreateDTO
{
    @NotNull(message = "商品不能为空")
    private Long productId;

    @NotNull(message = "交易方式不能为空")
    @Min(value = 1, message = "交易方式不合法")
    @Max(value = 2, message = "交易方式不合法")
    private Integer tradeType;

    /** 邮寄时需要 */
    private Long addressId;

    @Size(max = 200, message = "订单备注不能超过200个字符")
    private String remark;

    public Long getProductId()
    {
        return productId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public Integer getTradeType()
    {
        return tradeType;
    }

    public void setTradeType(Integer tradeType)
    {
        this.tradeType = tradeType;
    }

    public Long getAddressId()
    {
        return addressId;
    }

    public void setAddressId(Long addressId)
    {
        this.addressId = addressId;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }
}
