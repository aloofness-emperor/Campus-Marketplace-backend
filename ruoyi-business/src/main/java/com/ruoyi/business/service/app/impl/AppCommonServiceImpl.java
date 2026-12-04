package com.ruoyi.business.service.app.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.domain.BizCampus;
import com.ruoyi.business.domain.BizNotice;
import com.ruoyi.business.domain.BizProductCategory;
import com.ruoyi.business.mapper.BizNoticeMapper;
import com.ruoyi.business.service.IBizCampusService;
import com.ruoyi.business.service.IBizProductCategoryService;
import com.ruoyi.business.service.app.IAppCommonService;

/**
 * C端公共数据Service实现
 */
@Service
public class AppCommonServiceImpl implements IAppCommonService
{
    @Autowired
    private IBizCampusService bizCampusService;

    @Autowired
    private IBizProductCategoryService bizProductCategoryService;

    @Autowired
    private BizNoticeMapper bizNoticeMapper;

    @Override
    public List<BizCampus> selectCampusList()
    {
        BizCampus query = new BizCampus();
        query.setStatus(1);
        return bizCampusService.selectBizCampusList(query);
    }

    @Override
    public List<BizProductCategory> selectCategoryTree()
    {
        return bizProductCategoryService.selectCategoryTree();
    }

    @Override
    public List<BizNotice> selectNoticeList(BizNotice query)
    {
        return bizNoticeMapper.selectAppNoticeList(query == null ? new BizNotice() : query);
    }
}
