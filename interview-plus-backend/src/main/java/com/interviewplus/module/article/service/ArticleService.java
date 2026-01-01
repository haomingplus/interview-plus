package com.interviewplus.module.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.interviewplus.common.result.PageResult;
import com.interviewplus.module.article.dto.ArticleCreateDTO;
import com.interviewplus.module.article.dto.ArticleQueryDTO;
import com.interviewplus.module.article.entity.Article;
import com.interviewplus.module.article.vo.ArticleVO;

import java.util.List;

/**
 * 文章服务接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
public interface ArticleService extends IService<Article> {

    /**
     * 创建文章
     *
     * @param createDTO 文章创建请求
     * @return 创建的文章信息
     */
    ArticleVO createArticle(ArticleCreateDTO createDTO);

    /**
     * 更新文章
     *
     * @param id        文章ID
     * @param createDTO 文章更新请求
     * @return 更新后的文章信息
     */
    ArticleVO updateArticle(Long id, ArticleCreateDTO createDTO);

    /**
     * 删除文章
     *
     * @param id 文章ID
     */
    void deleteArticle(Long id);

    /**
     * 获取文章详情
     *
     * @param id 文章ID
     * @return 文章详情
     */
    ArticleVO getArticleById(Long id);

    /**
     * 获取文章详情（增加浏览量）
     *
     * @param id       文章ID
     * @param password 访问密码（如需要）
     * @return 文章详情
     */
    ArticleVO viewArticle(Long id, String password);

    /**
     * 分页查询文章列表
     *
     * @param queryDTO 查询条件
     * @return 文章分页列表
     */
    PageResult<ArticleVO> getArticleList(ArticleQueryDTO queryDTO);

    /**
     * 搜索文章
     *
     * @param keyword  关键词
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 文章分页列表
     */
    PageResult<ArticleVO> searchArticles(String keyword, Integer pageNum, Integer pageSize);

    /**
     * 获取用户文章列表
     *
     * @param userId   用户ID
     * @param status   状态（可选）
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 文章分页列表
     */
    PageResult<ArticleVO> getUserArticles(Long userId, Integer status, Integer pageNum, Integer pageSize);

    /**
     * 获取分类下的文章
     *
     * @param categoryId 分类ID
     * @param pageNum    页码
     * @param pageSize   每页条数
     * @return 文章分页列表
     */
    PageResult<ArticleVO> getArticlesByCategory(Long categoryId, Integer pageNum, Integer pageSize);

    /**
     * 获取标签下的文章
     *
     * @param tagId    标签ID
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 文章分页列表
     */
    PageResult<ArticleVO> getArticlesByTag(Long tagId, Integer pageNum, Integer pageSize);

    /**
     * 获取热门文章
     *
     * @param limit 数量限制
     * @return 热门文章列表
     */
    List<ArticleVO> getHotArticles(int limit);

    /**
     * 获取推荐文章
     *
     * @param limit 数量限制
     * @return 推荐文章列表
     */
    List<ArticleVO> getFeaturedArticles(int limit);

    /**
     * 置顶/取消置顶文章
     *
     * @param id    文章ID
     * @param isTop 是否置顶
     */
    void toggleTop(Long id, boolean isTop);

    /**
     * 设置/取消精选
     *
     * @param id         文章ID
     * @param isFeatured 是否精选
     */
    void toggleFeatured(Long id, boolean isFeatured);
}
