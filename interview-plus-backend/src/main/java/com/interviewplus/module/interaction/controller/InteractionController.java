package com.interviewplus.module.interaction.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.interviewplus.common.constant.CommonConstant;
import com.interviewplus.common.exception.BusinessException;
import com.interviewplus.common.result.Result;
import com.interviewplus.common.result.ResultCode;
import com.interviewplus.module.article.mapper.ArticleMapper;
import com.interviewplus.module.interaction.entity.Collect;
import com.interviewplus.module.interaction.entity.Like;
import com.interviewplus.module.interaction.mapper.CollectMapper;
import com.interviewplus.module.interaction.mapper.LikeMapper;
import com.interviewplus.module.user.entity.User;
import com.interviewplus.module.user.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

/**
 * 互动控制器
 * <p>
 * 处理点赞、收藏、分享等互动操作
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/interactions")
@RequiredArgsConstructor
@Tag(name = "互动管理", description = "点赞、收藏、分享等")
public class InteractionController {

    private final LikeMapper likeMapper;
    private final CollectMapper collectMapper;
    private final ArticleMapper articleMapper;
    private final UserMapper userMapper;

    /**
     * 获取当前登录用户ID
     */
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() ||
                "anonymousUser".equals(authentication.getPrincipal())) {
            return null;
        }
        String username = authentication.getName();
        User user = userMapper.findByUsernameOrEmailOrPhone(username);
        return user != null ? user.getId() : null;
    }

    /**
     * 点赞文章
     *
     * @param articleId 文章ID
     * @return 操作结果
     */
    @PostMapping("/like/article/{articleId}")
    @Operation(summary = "点赞文章", description = "对文章进行点赞")
    @Transactional
    public Result<Void> likeArticle(
            @Parameter(description = "文章ID") @PathVariable Long articleId) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        // 检查是否已点赞
        if (likeMapper.checkLiked(userId, articleId, CommonConstant.LIKE_TARGET_ARTICLE) > 0) {
            throw new BusinessException(ResultCode.ALREADY_LIKED);
        }

        // 创建点赞记录
        Like like = new Like();
        like.setUserId(userId);
        like.setTargetId(articleId);
        like.setTargetType(CommonConstant.LIKE_TARGET_ARTICLE);
        likeMapper.insert(like);

        // 更新文章点赞数
        articleMapper.updateLikeCount(articleId, 1);

        return Result.success("点赞成功", null);
    }

    /**
     * 取消点赞文章
     *
     * @param articleId 文章ID
     * @return 操作结果
     */
    @DeleteMapping("/like/article/{articleId}")
    @Operation(summary = "取消点赞", description = "取消对文章的点赞")
    @Transactional
    public Result<Void> unlikeArticle(
            @Parameter(description = "文章ID") @PathVariable Long articleId) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        // 删除点赞记录
        LambdaQueryWrapper<Like> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Like::getUserId, userId)
                .eq(Like::getTargetId, articleId)
                .eq(Like::getTargetType, CommonConstant.LIKE_TARGET_ARTICLE);
        int deleted = likeMapper.delete(wrapper);

        if (deleted == 0) {
            throw new BusinessException(ResultCode.NOT_LIKED);
        }

        // 更新文章点赞数
        articleMapper.updateLikeCount(articleId, -1);

        return Result.success("取消点赞成功", null);
    }

    /**
     * 检查是否已点赞文章
     *
     * @param articleId 文章ID
     * @return 是否已点赞
     */
    @GetMapping("/like/article/{articleId}/check")
    @Operation(summary = "检查点赞状态", description = "检查当前用户是否已点赞该文章")
    public Result<Boolean> checkArticleLiked(
            @Parameter(description = "文章ID") @PathVariable Long articleId) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            return Result.success(false);
        }
        boolean liked = likeMapper.checkLiked(userId, articleId, CommonConstant.LIKE_TARGET_ARTICLE) > 0;
        return Result.success(liked);
    }

    /**
     * 收藏文章
     *
     * @param articleId 文章ID
     * @return 操作结果
     */
    @PostMapping("/collect/article/{articleId}")
    @Operation(summary = "收藏文章", description = "收藏文章到默认收藏夹")
    @Transactional
    public Result<Void> collectArticle(
            @Parameter(description = "文章ID") @PathVariable Long articleId) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        // 检查是否已收藏
        if (collectMapper.checkCollected(userId, articleId) > 0) {
            throw new BusinessException(ResultCode.ALREADY_COLLECTED);
        }

        // 创建收藏记录
        Collect collect = new Collect();
        collect.setUserId(userId);
        collect.setArticleId(articleId);
        collectMapper.insert(collect);

        // 更新文章收藏数
        articleMapper.updateCollectCount(articleId, 1);

        return Result.success("收藏成功", null);
    }

    /**
     * 取消收藏文章
     *
     * @param articleId 文章ID
     * @return 操作结果
     */
    @DeleteMapping("/collect/article/{articleId}")
    @Operation(summary = "取消收藏", description = "取消收藏文章")
    @Transactional
    public Result<Void> uncollectArticle(
            @Parameter(description = "文章ID") @PathVariable Long articleId) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        // 删除收藏记录
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, userId)
                .eq(Collect::getArticleId, articleId);
        int deleted = collectMapper.delete(wrapper);

        if (deleted == 0) {
            throw new BusinessException(ResultCode.NOT_COLLECTED);
        }

        // 更新文章收藏数
        articleMapper.updateCollectCount(articleId, -1);

        return Result.success("取消收藏成功", null);
    }

    /**
     * 检查是否已收藏文章
     *
     * @param articleId 文章ID
     * @return 是否已收藏
     */
    @GetMapping("/collect/article/{articleId}/check")
    @Operation(summary = "检查收藏状态", description = "检查当前用户是否已收藏该文章")
    public Result<Boolean> checkArticleCollected(
            @Parameter(description = "文章ID") @PathVariable Long articleId) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            return Result.success(false);
        }
        boolean collected = collectMapper.checkCollected(userId, articleId) > 0;
        return Result.success(collected);
    }

    /**
     * 分享文章
     *
     * @param articleId 文章ID
     * @param platform  分享平台
     * @return 操作结果
     */
    @PostMapping("/share/article/{articleId}")
    @Operation(summary = "分享文章", description = "记录文章分享行为")
    public Result<Void> shareArticle(
            @Parameter(description = "文章ID") @PathVariable Long articleId,
            @Parameter(description = "分享平台") @RequestParam(required = false) String platform) {
        // 更新文章分享数
        articleMapper.incrementShareCount(articleId);
        return Result.success("分享成功", null);
    }
}
