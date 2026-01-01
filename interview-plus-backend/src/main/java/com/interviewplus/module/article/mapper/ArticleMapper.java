package com.interviewplus.module.article.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.interviewplus.module.article.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 文章Mapper接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    /**
     * 增加文章浏览量
     *
     * @param articleId 文章ID
     * @return 影响行数
     */
    @Update("UPDATE t_article SET view_count = view_count + 1 WHERE id = #{articleId}")
    int incrementViewCount(@Param("articleId") Long articleId);

    /**
     * 增加文章点赞数
     *
     * @param articleId 文章ID
     * @param delta     增量
     * @return 影响行数
     */
    @Update("UPDATE t_article SET like_count = like_count + #{delta} WHERE id = #{articleId}")
    int updateLikeCount(@Param("articleId") Long articleId, @Param("delta") int delta);

    /**
     * 增加文章评论数
     *
     * @param articleId 文章ID
     * @param delta     增量
     * @return 影响行数
     */
    @Update("UPDATE t_article SET comment_count = comment_count + #{delta} WHERE id = #{articleId}")
    int updateCommentCount(@Param("articleId") Long articleId, @Param("delta") int delta);

    /**
     * 增加文章收藏数
     *
     * @param articleId 文章ID
     * @param delta     增量
     * @return 影响行数
     */
    @Update("UPDATE t_article SET collect_count = collect_count + #{delta} WHERE id = #{articleId}")
    int updateCollectCount(@Param("articleId") Long articleId, @Param("delta") int delta);

    /**
     * 增加文章分享数
     *
     * @param articleId 文章ID
     * @return 影响行数
     */
    @Update("UPDATE t_article SET share_count = share_count + 1 WHERE id = #{articleId}")
    int incrementShareCount(@Param("articleId") Long articleId);

    /**
     * 搜索文章（全文搜索）
     *
     * @param page    分页对象
     * @param keyword 关键词
     * @return 文章分页列表
     */
    @Select("SELECT * FROM t_article WHERE deleted = 0 AND status = 1 " +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') " +
            "OR summary LIKE CONCAT('%', #{keyword}, '%')) " +
            "ORDER BY published_time DESC")
    IPage<Article> searchArticles(Page<Article> page, @Param("keyword") String keyword);

    /**
     * 获取用户文章列表
     *
     * @param page   分页对象
     * @param userId 用户ID
     * @param status 状态（可选）
     * @return 文章分页列表
     */
    IPage<Article> selectUserArticles(Page<Article> page,
                                       @Param("userId") Long userId,
                                       @Param("status") Integer status);

    /**
     * 获取分类下的文章
     *
     * @param page       分页对象
     * @param categoryId 分类ID
     * @return 文章分页列表
     */
    @Select("SELECT * FROM t_article WHERE deleted = 0 AND status = 1 " +
            "AND category_id = #{categoryId} ORDER BY published_time DESC")
    IPage<Article> selectByCategoryId(Page<Article> page, @Param("categoryId") Long categoryId);

    /**
     * 获取热门文章
     *
     * @param limit 数量限制
     * @return 热门文章列表
     */
    @Select("SELECT * FROM t_article WHERE deleted = 0 AND status = 1 " +
            "ORDER BY view_count DESC, like_count DESC LIMIT #{limit}")
    List<Article> selectHotArticles(@Param("limit") int limit);

    /**
     * 获取推荐文章
     *
     * @param limit 数量限制
     * @return 推荐文章列表
     */
    @Select("SELECT * FROM t_article WHERE deleted = 0 AND status = 1 AND is_featured = 1 " +
            "ORDER BY published_time DESC LIMIT #{limit}")
    List<Article> selectFeaturedArticles(@Param("limit") int limit);
}
