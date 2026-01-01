package com.interviewplus.module.tag.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.interviewplus.module.tag.entity.Tag;
import com.interviewplus.module.tag.vo.TagVO;

import java.util.List;

/**
 * 标签服务接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
public interface TagService extends IService<Tag> {

    /**
     * 获取所有标签
     *
     * @return 标签列表
     */
    List<TagVO> getAllTags();

    /**
     * 获取热门标签
     *
     * @param limit 限制数量
     * @return 热门标签列表
     */
    List<TagVO> getHotTags(int limit);

    /**
     * 根据文章ID获取标签
     *
     * @param articleId 文章ID
     * @return 标签列表
     */
    List<TagVO> getTagsByArticleId(Long articleId);
}
