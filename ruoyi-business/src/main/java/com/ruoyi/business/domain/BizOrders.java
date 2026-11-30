package com.ruoyi.business.domain;

import java.math.BigDecimal;
import java.util.Date;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单对象 biz_orders
 *
 * @author ruoyi
 * @date 2026-11-30
 */
public class BizOrders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单ID */
    private Long id;

    /** 订单号 */
    @Excel(name = "订单号")
    @Size(max = 32, message = "订单号不能超过32个字符")
    private String orderNo;

    /** 买家ID */
    @Excel(name = "买家ID")
    @NotNull(message = "买家不能为空")
    private Long buyerId;

    /** 卖家ID */
    @Excel(name = "卖家ID")
    private Long sellerId;

    /** 商品ID */
    @Excel(name = "商品ID")
    @NotNull(message = "商品不能为空")
    private Long productId;

    /** 商品标题快照 */
    @Excel(name = "商品标题")
    @Size(max = 100, message = "商品标题不能超过100个字符")
    private String productTitle;

    /** 商品主图快照 */
    @Size(max = 255, message = "商品主图地址不能超过255个字符")
    private String productImage;

    /** 订单金额 */
    @Excel(name = "订单金额")
    @DecimalMin(value = "0.01", message = "订单金额必须大于0")
    private BigDecimal totalAmount;

    /** 订单状态（1待付款 2待发货/待面交 3已完成 4已取消 5退款中） */
    @Excel(name = "订单状态", readConverterExp = "1=待付款,2=待发货/待面交,3=已完成,4=已取消,5=退款中")
    @Min(value = 1, message = "订单状态不合法")
    @Max(value = 5, message = "订单状态不合法")
    private Integer status;

    /** 交易方式（1自提 2邮寄） */
    @Excel(name = "交易方式", readConverterExp = "1=自提,2=邮寄")
    @NotNull(message = "交易方式不能为空")
    @Min(value = 1, message = "交易方式不合法")
    @Max(value = 2, message = "交易方式不合法")
    private Integer tradeType;

    /** 收货地址ID */
    private Long addressId;

    /** 付款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "付款时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date payTime;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date finishTime;

    /** 取消时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "取消时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cancelTime;

    /** 删除标志（0未删除 1已删除） */
    private Integer delFlag;

    /** 买家昵称（关联查询字段） */
    @Excel(name = "买家")
    private String buyerName;

    /** 卖家昵称（关联查询字段） */
    @Excel(name = "卖家")
    private String sellerName;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setOrderNo(String orderNo)
    {
        this.orderNo = orderNo;
    }

    public String getOrderNo()
    {
        return orderNo;
    }

    public void setBuyerId(Long buyerId)
    {
        this.buyerId = buyerId;
    }

    public Long getBuyerId()
    {
        return buyerId;
    }

    public void setSellerId(Long sellerId)
    {
        this.sellerId = sellerId;
    }

    public Long getSellerId()
    {
        return sellerId;
    }

    public void setProductId(Long productId)
    {
        this.productId = productId;
    }

    public Long getProductId()
    {
        return productId;
    }

    public void setProductTitle(String productTitle)
    {
        this.productTitle = productTitle;
    }

    public String getProductTitle()
    {
        return productTitle;
    }

    public void setProductImage(String productImage)
    {
        this.productImage = productImage;
    }

    public String getProductImage()
    {
        return productImage;
    }

    public void setTotalAmount(BigDecimal totalAmount)
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount()
    {
        return totalAmount;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }

    public void setTradeType(Integer tradeType)
    {
        this.tradeType = tradeType;
    }

    public Integer getTradeType()
    {
        return tradeType;
    }

    public void setAddressId(Long addressId)
    {
        this.addressId = addressId;
    }

    public Long getAddressId()
    {
        return addressId;
    }

    public void setPayTime(Date payTime)
    {
        this.payTime = payTime;
    }

    public Date getPayTime()
    {
        return payTime;
    }

    public void setFinishTime(Date finishTime)
    {
        this.finishTime = finishTime;
    }

    public Date getFinishTime()
    {
        return finishTime;
    }

    public void setCancelTime(Date cancelTime)
    {
        this.cancelTime = cancelTime;
    }

    public Date getCancelTime()
    {
        return cancelTime;
    }

    public void setDelFlag(Integer delFlag)
    {
        this.delFlag = delFlag;
    }

    public Integer getDelFlag()
    {
        return delFlag;
    }

    public String getBuyerName()
    {
        return buyerName;
    }

    public void setBuyerName(String buyerName)
    {
        this.buyerName = buyerName;
    }

    public String getSellerName()
    {
        return sellerName;
    }

    public void setSellerName(String sellerName)
    {
        this.sellerName = sellerName;
    }

    @Override
    @Size(max = 200, message = "订单备注不能超过200个字符")
    public String getRemark()
    {
        return super.getRemark();
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderNo", getOrderNo())
            .append("buyerId", getBuyerId())
            .append("buyerName", getBuyerName())
            .append("sellerId", getSellerId())
            .append("sellerName", getSellerName())
            .append("productId", getProductId())
            .append("productTitle", getProductTitle())
            .append("productImage", getProductImage())
            .append("totalAmount", getTotalAmount())
            .append("status", getStatus())
            .append("tradeType", getTradeType())
            .append("addressId", getAddressId())
            .append("payTime", getPayTime())
            .append("finishTime", getFinishTime())
            .append("cancelTime", getCancelTime())
            .append("remark", getRemark())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
