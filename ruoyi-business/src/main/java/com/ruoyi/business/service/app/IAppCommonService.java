package com.ruoyi.business.service.app;

import java.util.List;
import com.ruoyi.business.domain.BizCampus;
import com.ruoyi.business.domain.BizNotice;
import com.ruoyi.business.domain.BizProductCategory;

/**
 * C端公共数据Service
 */
public interface IAppCommonService
{
    List<BizCampus> selectCampusList();

    List<BizProductCategory> selectCategoryTree();

    List<BizNotice> selectNoticeList(BizNotice query);
}
