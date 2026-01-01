package com.interviewplus.module.interaction.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interviewplus.module.interaction.entity.Like;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 点赞Mapper接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Mapper
public interface LikeMapper extends BaseMapper<Like> {

    /**
     * 检查是否已点赞
     *
     * @param userId     用户ID
     * @param targetId   目标ID
     * @param targetType 目标类型
     * @return 是否已点赞
     */
    @Select("SELECT COUNT(1) FROM t_like WHERE user_id = #{userId} AND target_id = #{targetId} AND target_type = #{targetType}")
    int checkLiked(@Param("userId") Long userId, @Param("targetId") Long targetId, @Param("targetType") Integer targetType);
}
