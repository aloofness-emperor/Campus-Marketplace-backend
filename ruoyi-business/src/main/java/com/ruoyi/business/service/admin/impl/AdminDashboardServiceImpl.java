package com.ruoyi.business.service.admin.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.github.pagehelper.PageHelper;
import com.ruoyi.business.domain.BizOrders;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.domain.vo.admin.AdminDashboardVO;
import com.ruoyi.business.mapper.BizDashboardMapper;
import com.ruoyi.business.mapper.BizOrdersMapper;
import com.ruoyi.business.mapper.BizProductMapper;
import com.ruoyi.business.service.admin.IAdminDashboardService;

/**
 * 后台首页统计Service实现
 */
@Service
public class AdminDashboardServiceImpl implements IAdminDashboardService
{
    private static final DateTimeFormatter DAY_KEY = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DAY_LABEL = DateTimeFormatter.ofPattern("MM-dd");

    @Autowired
    private BizDashboardMapper bizDashboardMapper;

    @Autowired
    private BizOrdersMapper bizOrdersMapper;

    @Autowired
    private BizProductMapper bizProductMapper;

    @Override
    public AdminDashboardVO getDashboard()
    {
        AdminDashboardVO vo = new AdminDashboardVO();
        Map<String, Object> summary = bizDashboardMapper.selectSummary();
        vo.setUserCount(toLong(value(summary, "userCount")));
        vo.setProductCount(toLong(value(summary, "productCount")));
        vo.setOnSaleCount(toLong(value(summary, "onSaleCount")));
        vo.setOrderCount(toLong(value(summary, "orderCount")));
        vo.setPendingOrderCount(toLong(value(summary, "pendingOrderCount")));
        vo.setTodayOrderCount(toLong(value(summary, "todayOrderCount")));
        vo.setTotalAmount(toDecimal(value(summary, "totalAmount")));
        vo.setCategoryCount(toLong(value(summary, "categoryCount")));
        vo.setCampusCount(toLong(value(summary, "campusCount")));
        vo.setNoticeCount(toLong(value(summary, "noticeCount")));

        Map<String, Map<String, Object>> orderTrend = indexByDay(bizDashboardMapper.selectOrderTrend(6));
        Map<String, Map<String, Object>> productTrend = indexByDay(bizDashboardMapper.selectProductTrend(6));
        LocalDate today = LocalDate.now();
        for (int i = 6; i >= 0; i--)
        {
            LocalDate day = today.minusDays(i);
            String key = day.format(DAY_KEY);
            vo.getDays().add(day.format(DAY_LABEL));

            Map<String, Object> orderRow = orderTrend.get(key);
            vo.getOrderCounts().add(orderRow == null ? 0L : toLong(value(orderRow, "count")));
            vo.getOrderAmounts().add(orderRow == null ? BigDecimal.ZERO : toDecimal(value(orderRow, "amount")));

            Map<String, Object> productRow = productTrend.get(key);
            vo.getProductCounts().add(productRow == null ? 0L : toLong(value(productRow, "count")));
        }

        vo.setStatusDistribution(bizDashboardMapper.selectOrderStatusCount());
        vo.setCategoryDistribution(bizDashboardMapper.selectCategoryProductCount());

        PageHelper.startPage(1, 5);
        vo.setRecentOrders(new ArrayList<>(bizOrdersMapper.selectBizOrdersList(new BizOrders())));
        PageHelper.startPage(1, 5);
        vo.setRecentProducts(new ArrayList<>(bizProductMapper.selectBizProductList(new BizProduct())));
        return vo;
    }

    private Map<String, Map<String, Object>> indexByDay(List<Map<String, Object>> rows)
    {
        Map<String, Map<String, Object>> result = new LinkedHashMap<>();
        if (rows != null)
        {
            for (Map<String, Object> row : rows)
            {
                Object day = value(row, "day");
                if (day != null)
                {
                    result.put(String.valueOf(day), row);
                }
            }
        }
        return result;
    }

    private Object value(Map<String, Object> map, String key)
    {
        if (map == null)
        {
            return null;
        }
        Object value = map.get(key);
        if (value != null)
        {
            return value;
        }
        for (Map.Entry<String, Object> entry : map.entrySet())
        {
            if (entry.getKey().equalsIgnoreCase(key))
            {
                return entry.getValue();
            }
        }
        return null;
    }

    private long toLong(Object value)
    {
        if (value instanceof Number)
        {
            return ((Number) value).longValue();
        }
        if (value == null)
        {
            return 0L;
        }
        return Long.parseLong(String.valueOf(value));
    }

    private BigDecimal toDecimal(Object value)
    {
        if (value instanceof BigDecimal)
        {
            return (BigDecimal) value;
        }
        if (value instanceof Number)
        {
            return new BigDecimal(value.toString());
        }
        if (value == null || "".equals(value))
        {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(String.valueOf(value));
    }
}
