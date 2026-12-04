package com.ruoyi.business.service.app.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.BizProduct;
import com.ruoyi.business.domain.BizProductComment;
import com.ruoyi.business.domain.dto.app.AppCommentDTO;
import com.ruoyi.business.mapper.BizOrdersMapper;
import com.ruoyi.business.mapper.BizProductCommentMapper;
import com.ruoyi.business.mapper.BizProductMapper;
import com.ruoyi.business.service.app.IAppCommentService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * C端评论Service实现
 */
@Service
public class AppCommentServiceImpl implements IAppCommentService
{
    @Autowired
    private BizProductCommentMapper bizProductCommentMapper;

    @Autowired
    private BizProductMapper bizProductMapper;

    @Autowired
    private BizOrdersMapper bizOrdersMapper;

    @Override
    public List<BizProductComment> list(Long productId)
    {
        if (productId == null)
        {
            throw new ServiceException("商品ID不能为空");
        }
        return bizProductCommentMapper.selectByProductId(productId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(AppCommentDTO dto)
    {
        Long userId = SecurityUtils.getUserId();
        BizProduct product = bizProductMapper.selectBizProductById(dto.getProductId());
        if (product == null)
        {
            throw new ServiceException("商品不存在或已删除");
        }
        String content = dto.getContent() == null ? null : dto.getContent().trim();
        if (StringUtils.isEmpty(content))
        {
            throw new ServiceException("评论内容不能为空");
        }

        Long parentId = dto.getParentId() == null ? 0L : dto.getParentId();
        Long replyUserId = null;
        if (parentId != 0L)
        {
            BizProductComment parent = bizProductCommentMapper.selectById(parentId);
            if (parent == null || !dto.getProductId().equals(parent.getProductId()))
            {
                throw new ServiceException("回复的评论不存在");
            }
            replyUserId = parent.getUserId();
            if (!userId.equals(parent.getUserId()) && !userId.equals(product.getSellerId()))
            {
                throw new ServiceException("只能回复自己的评论或自己商品的评论");
            }
        }
        else
        {
            if (bizOrdersMapper.countCompletedOrderByBuyerAndProduct(userId, dto.getProductId()) == 0)
            {
                throw new ServiceException("购买并完成交易后才能评价");
            }
            if (bizProductCommentMapper.countTopLevelByUserAndProduct(userId, dto.getProductId()) > 0)
            {
                throw new ServiceException("已经评价过该商品");
            }
        }

        BizProductComment comment = new BizProductComment();
        comment.setProductId(dto.getProductId());
        comment.setUserId(userId);
        comment.setContent(content);
        comment.setParentId(parentId);
        comment.setReplyUserId(replyUserId);
        comment.setCreateBy(SecurityUtils.getUsername());
        comment.setDelFlag(0);
        bizProductCommentMapper.insertComment(comment);
        return comment.getId();
    }

    @Override
    public int delete(Long id)
    {
        if (id == null)
        {
            throw new ServiceException("评论ID不能为空");
        }
        int rows = bizProductCommentMapper.deleteById(id, SecurityUtils.getUserId());
        if (rows == 0)
        {
            throw new ServiceException("评论不存在或无权删除");
        }
        return rows;
    }
}
