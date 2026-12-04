package com.ruoyi.business.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;

/**
 * 后台首页统计Mapper
 */
public interface BizDashboardMapper
{
    public Map<String, Object> selectSummary();

    public List<Map<String, Object>> selectOrderTrend(@Param("days") int days);

    public List<Map<String, Object>> selectProductTrend(@Param("days") int days);

    public List<Map<String, Object>> selectOrderStatusCount();

    public List<Map<String, Object>> selectCategoryProductCount();
}
