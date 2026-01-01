package com.interviewplus.module.tag.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interviewplus.module.tag.entity.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 标签Mapper接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Mapper
public interface TagMapper extends BaseMapper<Tag> {

    /**
     * 获取热门标签
     *
     * @param limit 限制数量
     * @return 热门标签列表
     */
    @Select("SELECT * FROM t_tag WHERE deleted = 0 AND status = 1 " +
            "ORDER BY article_count DESC, follower_count DESC LIMIT #{limit}")
    List<Tag> selectHotTags(@Param("limit") int limit);

    /**
     * 根据文章ID获取标签列表
     *
     * @param articleId 文章ID
     * @return 标签列表
     */
    @Select("SELECT t.* FROM t_tag t " +
            "INNER JOIN t_article_tag at ON t.id = at.tag_id " +
            "WHERE at.article_id = #{articleId} AND t.deleted = 0")
    List<Tag> selectByArticleId(@Param("articleId") Long articleId);
}
