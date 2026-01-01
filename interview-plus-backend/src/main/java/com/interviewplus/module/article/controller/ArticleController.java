package com.interviewplus.module.article.controller;

import com.interviewplus.common.result.PageResult;
import com.interviewplus.common.result.Result;
import com.interviewplus.module.article.dto.ArticleCreateDTO;
import com.interviewplus.module.article.dto.ArticleQueryDTO;
import com.interviewplus.module.article.service.ArticleService;
import com.interviewplus.module.article.vo.ArticleVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文章控制器
 * <p>
 * 处理文章的CRUD和查询相关请求
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
@Tag(name = "文章管理", description = "文章发布、编辑、查询等")
public class ArticleController {

    private final ArticleService articleService;

    /**
     * 创建文章
     *
     * @param createDTO 文章创建请求
     * @return 创建的文章信息
     */
    @PostMapping
    @Operation(summary = "创建文章", description = "发布新文章或保存草稿")
    public Result<ArticleVO> createArticle(@Valid @RequestBody ArticleCreateDTO createDTO) {
        ArticleVO articleVO = articleService.createArticle(createDTO);
        return Result.success("文章创建成功", articleVO);
    }

    /**
     * 更新文章
     *
     * @param id        文章ID
     * @param createDTO 文章更新请求
     * @return 更新后的文章信息
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新文章", description = "更新已有文章")
    public Result<ArticleVO> updateArticle(
            @Parameter(description = "文章ID") @PathVariable Long id,
            @Valid @RequestBody ArticleCreateDTO createDTO) {
        ArticleVO articleVO = articleService.updateArticle(id, createDTO);
        return Result.success("文章更新成功", articleVO);
    }

    /**
     * 删除文章
     *
     * @param id 文章ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除文章", description = "删除指定文章")
    public Result<Void> deleteArticle(
            @Parameter(description = "文章ID") @PathVariable Long id) {
        articleService.deleteArticle(id);
        return Result.success("文章删除成功", null);
    }

    /**
     * 获取文章详情
     *
     * @param id       文章ID
     * @param password 访问密码（如需要）
     * @return 文章详情
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取文章详情", description = "获取文章详细内容，自动增加浏览量")
    public Result<ArticleVO> getArticle(
            @Parameter(description = "文章ID") @PathVariable Long id,
            @Parameter(description = "访问密码") @RequestParam(required = false) String password) {
        ArticleVO articleVO = articleService.viewArticle(id, password);
        return Result.success(articleVO);
    }

    /**
     * 获取文章列表
     *
     * @param queryDTO 查询条件
     * @return 文章分页列表
     */
    @GetMapping
    @Operation(summary = "获取文章列表", description = "分页查询文章列表")
    public Result<PageResult<ArticleVO>> getArticleList(ArticleQueryDTO queryDTO) {
        PageResult<ArticleVO> pageResult = articleService.getArticleList(queryDTO);
        return Result.success(pageResult);
    }

    /**
     * 搜索文章
     *
     * @param keyword  关键词
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 文章分页列表
     */
    @GetMapping("/search")
    @Operation(summary = "搜索文章", description = "根据关键词搜索文章")
    public Result<PageResult<ArticleVO>> searchArticles(
            @Parameter(description = "关键词") @RequestParam String keyword,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<ArticleVO> pageResult = articleService.searchArticles(keyword, pageNum, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 获取用户文章列表
     *
     * @param userId   用户ID
     * @param status   状态
     * @param pageNum  页码
     * @param pageSize 每页条数
     * @return 文章分页列表
     */
    @GetMapping("/user/{userId}")
    @Operation(summary = "获取用户文章", description = "获取指定用户的文章列表")
    public Result<PageResult<ArticleVO>> getUserArticles(
            @Parameter(description = "用户ID") @PathVariable Long userId,
            @Parameter(description = "状态") @RequestParam(required = false) Integer status,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<ArticleVO> pageResult = articleService.getUserArticles(userId, status, pageNum, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 获取分类下的文章
     *
     * @param categoryId 分类ID
     * @param pageNum    页码
     * @param pageSize   每页条数
     * @return 文章分页列表
     */
    @GetMapping("/category/{categoryId}")
    @Operation(summary = "获取分类文章", description = "获取指定分类下的文章列表")
    public Result<PageResult<ArticleVO>> getArticlesByCategory(
            @Parameter(description = "分类ID") @PathVariable Long categoryId,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResult<ArticleVO> pageResult = articleService.getArticlesByCategory(categoryId, pageNum, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 获取热门文章
     *
     * @param limit 数量限制
     * @return 热门文章列表
     */
    @GetMapping("/hot")
    @Operation(summary = "获取热门文章", description = "获取热门文章列表")
    public Result<List<ArticleVO>> getHotArticles(
            @Parameter(description = "数量限制") @RequestParam(defaultValue = "10") Integer limit) {
        List<ArticleVO> articles = articleService.getHotArticles(limit);
        return Result.success(articles);
    }

    /**
     * 获取推荐文章
     *
     * @param limit 数量限制
     * @return 推荐文章列表
     */
    @GetMapping("/featured")
    @Operation(summary = "获取推荐文章", description = "获取精选推荐文章列表")
    public Result<List<ArticleVO>> getFeaturedArticles(
            @Parameter(description = "数量限制") @RequestParam(defaultValue = "10") Integer limit) {
        List<ArticleVO> articles = articleService.getFeaturedArticles(limit);
        return Result.success(articles);
    }

    /**
     * 置顶/取消置顶文章
     *
     * @param id    文章ID
     * @param isTop 是否置顶
     * @return 操作结果
     */
    @PutMapping("/{id}/top")
    @Operation(summary = "置顶文章", description = "设置或取消文章置顶")
    public Result<Void> toggleTop(
            @Parameter(description = "文章ID") @PathVariable Long id,
            @Parameter(description = "是否置顶") @RequestParam Boolean isTop) {
        articleService.toggleTop(id, isTop);
        return Result.success(isTop ? "置顶成功" : "取消置顶成功", null);
    }
}
