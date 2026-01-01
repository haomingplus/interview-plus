package com.interviewplus.module.category.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.interviewplus.module.category.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 分类Mapper接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    /**
     * 更新分类文章数
     *
     * @param categoryId 分类ID
     * @param delta      增量
     * @return 影响行数
     */
    @Update("UPDATE t_category SET article_count = article_count + #{delta} WHERE id = #{categoryId}")
    int updateArticleCount(@Param("categoryId") Long categoryId, @Param("delta") int delta);
}
