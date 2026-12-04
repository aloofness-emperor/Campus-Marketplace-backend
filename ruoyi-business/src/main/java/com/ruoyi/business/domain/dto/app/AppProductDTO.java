package com.ruoyi.business.domain.dto.app;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * C端商品发布/编辑入参
 */
public class AppProductDTO
{
    /** 编辑时必传 */
    private Long id;

    @NotBlank(message = "商品标题不能为空")
    @Size(max = 100, message = "商品标题不能超过100个字符")
    private String title;

    @Size(max = 5000, message = "商品描述不能超过5000个字符")
    private String description;

    @NotNull(message = "商品分类不能为空")
    private Long categoryId;

    @NotNull(message = "校区不能为空")
    private Long campusId;

    @NotNull(message = "售价不能为空")
    @DecimalMin(value = "0.01", message = "售价必须大于0")
    private BigDecimal price;

    @DecimalMin(value = "0.00", message = "原价不能为负数")
    private BigDecimal originalPrice;

    @Size(max = 1000, message = "商品图片地址不能超过1000个字符")
    private String images;

    @Min(value = 1, message = "成色不合法")
    @Max(value = 4, message = "成色不合法")
    private Integer quality;

    @Min(value = 1, message = "交易方式不合法")
    @Max(value = 3, message = "交易方式不合法")
    private Integer tradeType;

    /** 0下架 1上架，C端只允许这两个值 */
    @Min(value = 0, message = "状态不合法")
    @Max(value = 1, message = "状态不合法")
    private Integer status;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public Long getCampusId()
    {
        return campusId;
    }

    public void setCampusId(Long campusId)
    {
        this.campusId = campusId;
    }

    public BigDecimal getPrice()
    {
        return price;
    }

    public void setPrice(BigDecimal price)
    {
        this.price = price;
    }

    public BigDecimal getOriginalPrice()
    {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice)
    {
        this.originalPrice = originalPrice;
    }

    public String getImages()
    {
        return images;
    }

    public void setImages(String images)
    {
        this.images = images;
    }

    public Integer getQuality()
    {
        return quality;
    }

    public void setQuality(Integer quality)
    {
        this.quality = quality;
    }

    public Integer getTradeType()
    {
        return tradeType;
    }

    public void setTradeType(Integer tradeType)
    {
        this.tradeType = tradeType;
    }

    public Integer getStatus()
    {
        return status;
    }

    public void setStatus(Integer status)
    {
        this.status = status;
    }
}
