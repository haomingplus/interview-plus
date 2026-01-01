package com.interviewplus.module.interaction.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interviewplus.module.interaction.entity.Collect;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 收藏Mapper接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Mapper
public interface CollectMapper extends BaseMapper<Collect> {

    /**
     * 检查是否已收藏
     *
     * @param userId    用户ID
     * @param articleId 文章ID
     * @return 是否已收藏
     */
    @Select("SELECT COUNT(1) FROM t_collect WHERE user_id = #{userId} AND article_id = #{articleId}")
    int checkCollected(@Param("userId") Long userId, @Param("articleId") Long articleId);
}
