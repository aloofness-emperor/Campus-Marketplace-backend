package com.ruoyi.business.domain.vo.admin;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.domain.BizProduct;

/**
 * 管理后台首页统计
 */
public class AdminDashboardVO
{
    private long userCount;
    private long productCount;
    private long onSaleCount;
    private long orderCount;
    private long pendingOrderCount;
    private long todayOrderCount;
    private BigDecimal totalAmount = BigDecimal.ZERO;
    private long categoryCount;
    private long campusCount;
    private long noticeCount;

    private List<String> days = new ArrayList<>();
    private List<Long> orderCounts = new ArrayList<>();
    private List<BigDecimal> orderAmounts = new ArrayList<>();
    private List<Long> productCounts = new ArrayList<>();

    private List<Map<String, Object>> statusDistribution;
    private List<Map<String, Object>> categoryDistribution;
    private List<BizOrders> recentOrders;
    private List<BizProduct> recentProducts;

    public long getUserCount()
    {
        return userCount;
    }

    public void setUserCount(long userCount)
    {
        this.userCount = userCount;
    }

    public long getProductCount()
    {
        return productCount;
    }

    public void setProductCount(long productCount)
    {
        this.productCount = productCount;
    }

    public long getOnSaleCount()
    {
        return onSaleCount;
    }

    public void setOnSaleCount(long onSaleCount)
    {
        this.onSaleCount = onSaleCount;
    }

    public long getOrderCount()
    {
        return orderCount;
    }

    public void setOrderCount(long orderCount)
    {
        this.orderCount = orderCount;
    }

    public long getPendingOrderCount()
    {
        return pendingOrderCount;
    }

    public void setPendingOrderCount(long pendingOrderCount)
    {
        this.pendingOrderCount = pendingOrderCount;
    }

    public long getTodayOrderCount()
    {
        return todayOrderCount;
    }

    public void setTodayOrderCount(long todayOrderCount)
    {
        this.todayOrderCount = todayOrderCount;
    }

    public BigDecimal getTotalAmount()
    {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount)
    {
        this.totalAmount = totalAmount;
    }

    public long getCategoryCount()
    {
        return categoryCount;
    }

    public void setCategoryCount(long categoryCount)
    {
        this.categoryCount = categoryCount;
    }

    public long getCampusCount()
    {
        return campusCount;
    }

    public void setCampusCount(long campusCount)
    {
        this.campusCount = campusCount;
    }

    public long getNoticeCount()
    {
        return noticeCount;
    }

    public void setNoticeCount(long noticeCount)
    {
        this.noticeCount = noticeCount;
    }

    public List<String> getDays()
    {
        return days;
    }

    public void setDays(List<String> days)
    {
        this.days = days;
    }

    public List<Long> getOrderCounts()
    {
        return orderCounts;
    }

    public void setOrderCounts(List<Long> orderCounts)
    {
        this.orderCounts = orderCounts;
    }

    public List<BigDecimal> getOrderAmounts()
    {
        return orderAmounts;
    }

    public void setOrderAmounts(List<BigDecimal> orderAmounts)
    {
        this.orderAmounts = orderAmounts;
    }

    public List<Long> getProductCounts()
    {
        return productCounts;
    }

    public void setProductCounts(List<Long> productCounts)
    {
        this.productCounts = productCounts;
    }

    public List<Map<String, Object>> getStatusDistribution()
    {
        return statusDistribution;
    }

    public void setStatusDistribution(List<Map<String, Object>> statusDistribution)
    {
        this.statusDistribution = statusDistribution;
    }

    public List<Map<String, Object>> getCategoryDistribution()
    {
        return categoryDistribution;
    }

    public void setCategoryDistribution(List<Map<String, Object>> categoryDistribution)
    {
        this.categoryDistribution = categoryDistribution;
    }

    public List<BizOrders> getRecentOrders()
    {
        return recentOrders;
    }

    public void setRecentOrders(List<BizOrders> recentOrders)
    {
        this.recentOrders = recentOrders;
    }

    public List<BizProduct> getRecentProducts()
    {
        return recentProducts;
    }

    public void setRecentProducts(List<BizProduct> recentProducts)
    {
        this.recentProducts = recentProducts;
    }
}
