package com.interviewplus.module.tag.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interviewplus.module.tag.entity.Tag;
import com.interviewplus.module.tag.mapper.TagMapper;
import com.interviewplus.module.tag.service.TagService;
import com.interviewplus.module.tag.vo.TagVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 标签服务实现类
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements TagService {

    /**
     * 获取所有标签
     */
    @Override
    public List<TagVO> getAllTags() {
        LambdaQueryWrapper<Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Tag::getDeleted, 0)
                .eq(Tag::getStatus, 1)
                .orderByDesc(Tag::getArticleCount);

        List<Tag> tags = list(wrapper);
        return tags.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 获取热门标签
     */
    @Override
    public List<TagVO> getHotTags(int limit) {
        List<Tag> tags = baseMapper.selectHotTags(limit);
        return tags.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 根据文章ID获取标签
     */
    @Override
    public List<TagVO> getTagsByArticleId(Long articleId) {
        List<Tag> tags = baseMapper.selectByArticleId(articleId);
        return tags.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换为VO
     */
    private TagVO convertToVO(Tag tag) {
        TagVO vo = new TagVO();
        BeanUtil.copyProperties(tag, vo);
        return vo;
    }
}
