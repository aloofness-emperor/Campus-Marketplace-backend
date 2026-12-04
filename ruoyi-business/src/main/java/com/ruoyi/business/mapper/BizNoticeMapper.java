package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.BizNotice;

/**
 * 平台公告Mapper接口
 *
 * @author ruoyi
 * @date 2026-12-04
 */
public interface BizNoticeMapper
{
    public List<BizNotice> selectAppNoticeList(BizNotice notice);
}
