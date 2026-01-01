package com.interviewplus.module.article.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interviewplus.common.constant.CommonConstant;
import com.interviewplus.common.exception.BusinessException;
import com.interviewplus.common.result.PageResult;
import com.interviewplus.common.result.ResultCode;
import com.interviewplus.module.article.dto.ArticleCreateDTO;
import com.interviewplus.module.article.dto.ArticleQueryDTO;
import com.interviewplus.module.article.entity.Article;
import com.interviewplus.module.article.mapper.ArticleMapper;
import com.interviewplus.module.article.service.ArticleService;
import com.interviewplus.module.article.vo.ArticleVO;
import com.interviewplus.module.category.entity.Category;
import com.interviewplus.module.category.mapper.CategoryMapper;
import com.interviewplus.module.category.vo.CategoryVO;
import com.interviewplus.module.user.entity.User;
import com.interviewplus.module.user.mapper.UserMapper;
import com.interviewplus.module.user.service.UserService;
import com.interviewplus.module.user.vo.UserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 文章服务实现类
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final UserMapper userMapper;
    private final UserService userService;
    private final CategoryMapper categoryMapper;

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
     * 创建文章
     */
    @Override
    @Transactional
    public ArticleVO createArticle(ArticleCreateDTO createDTO) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        // 创建文章实体
        Article article = new Article();
        BeanUtil.copyProperties(createDTO, article);
        article.setUserId(userId);

        // 计算字数和阅读时间
        int wordCount = calculateWordCount(createDTO.getContent());
        article.setWordCount(wordCount);
        article.setReadTime(Math.max(1, wordCount / 300)); // 假设每分钟阅读300字

        // 设置默认值
        article.setViewCount(0);
        article.setLikeCount(0);
        article.setCommentCount(0);
        article.setCollectCount(0);
        article.setShareCount(0);
        article.setIsTop(0);
        article.setIsFeatured(0);
        article.setAllowComment(createDTO.getAllowComment() ? 1 : 0);

        // 设置发布时间
        if (createDTO.getStatus() == CommonConstant.ARTICLE_STATUS_PUBLISHED) {
            article.setPublishedTime(LocalDateTime.now());
        }

        save(article);

        // 更新用户文章数
        userMapper.updateArticleCount(userId, 1);

        // 更新分类文章数
        if (article.getCategoryId() != null) {
            categoryMapper.updateArticleCount(article.getCategoryId(), 1);
        }

        log.info("文章创建成功: id={}, title={}", article.getId(), article.getTitle());
        return convertToVO(article);
    }

    /**
     * 计算字数
     */
    private int calculateWordCount(String content) {
        if (StrUtil.isBlank(content)) {
            return 0;
        }
        // 移除Markdown语法和空白字符后计算字数
        String plainText = content.replaceAll("[#*`\\[\\]()>\\-+|]", "")
                .replaceAll("\\s+", "");
        return plainText.length();
    }

    /**
     * 更新文章
     */
    @Override
    @Transactional
    public ArticleVO updateArticle(Long id, ArticleCreateDTO createDTO) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        Article article = getById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }

        // 检查权限
        if (!article.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.ARTICLE_NO_PERMISSION);
        }

        // 保存旧的分类ID
        Long oldCategoryId = article.getCategoryId();

        // 更新文章
        BeanUtil.copyProperties(createDTO, article, "id", "userId");

        // 重新计算字数和阅读时间
        int wordCount = calculateWordCount(createDTO.getContent());
        article.setWordCount(wordCount);
        article.setReadTime(Math.max(1, wordCount / 300));
        article.setAllowComment(createDTO.getAllowComment() ? 1 : 0);

        // 如果从草稿变为发布，设置发布时间
        if (createDTO.getStatus() == CommonConstant.ARTICLE_STATUS_PUBLISHED
                && article.getPublishedTime() == null) {
            article.setPublishedTime(LocalDateTime.now());
        }

        updateById(article);

        // 更新分类文章数
        if (oldCategoryId != null && !oldCategoryId.equals(article.getCategoryId())) {
            categoryMapper.updateArticleCount(oldCategoryId, -1);
        }
        if (article.getCategoryId() != null && !article.getCategoryId().equals(oldCategoryId)) {
            categoryMapper.updateArticleCount(article.getCategoryId(), 1);
        }

        log.info("文章更新成功: id={}", id);
        return convertToVO(article);
    }

    /**
     * 删除文章
     */
    @Override
    @Transactional
    public void deleteArticle(Long id) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        Article article = getById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }

        // 检查权限
        if (!article.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.ARTICLE_NO_PERMISSION);
        }

        removeById(id);

        // 更新用户文章数
        userMapper.updateArticleCount(userId, -1);

        // 更新分类文章数
        if (article.getCategoryId() != null) {
            categoryMapper.updateArticleCount(article.getCategoryId(), -1);
        }

        log.info("文章删除成功: id={}", id);
    }

    /**
     * 获取文章详情
     */
    @Override
    public ArticleVO getArticleById(Long id) {
        Article article = getById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }
        return convertToVO(article);
    }

    /**
     * 查看文章（增加浏览量）
     */
    @Override
    @Transactional
    public ArticleVO viewArticle(Long id, String password) {
        Article article = getById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }

        // 检查可见性
        Long currentUserId = getCurrentUserId();
        if (article.getVisibility() == CommonConstant.VISIBILITY_PRIVATE) {
            if (!article.getUserId().equals(currentUserId)) {
                throw new BusinessException(ResultCode.ARTICLE_NO_PERMISSION);
            }
        } else if (article.getVisibility() == CommonConstant.VISIBILITY_PASSWORD) {
            if (!article.getUserId().equals(currentUserId)) {
                if (StrUtil.isBlank(password)) {
                    throw new BusinessException(ResultCode.ARTICLE_PASSWORD_REQUIRED);
                }
                if (!password.equals(article.getAccessPassword())) {
                    throw new BusinessException(ResultCode.ARTICLE_PASSWORD_ERROR);
                }
            }
        }

        // 增加浏览量
        baseMapper.incrementViewCount(id);

        return convertToVO(article);
    }

    /**
     * 分页查询文章列表
     */
    @Override
    public PageResult<ArticleVO> getArticleList(ArticleQueryDTO queryDTO) {
        Page<Article> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());

        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Article::getDeleted, 0)
                .eq(Article::getStatus, CommonConstant.ARTICLE_STATUS_PUBLISHED)
                .eq(Article::getVisibility, CommonConstant.VISIBILITY_PUBLIC);

        // 关键词搜索
        if (StrUtil.isNotBlank(queryDTO.getKeyword())) {
            wrapper.and(w -> w.like(Article::getTitle, queryDTO.getKeyword())
                    .or().like(Article::getSummary, queryDTO.getKeyword()));
        }

        // 分类筛选
        if (queryDTO.getCategoryId() != null) {
            wrapper.eq(Article::getCategoryId, queryDTO.getCategoryId());
        }

        // 作者筛选
        if (queryDTO.getUserId() != null) {
            wrapper.eq(Article::getUserId, queryDTO.getUserId());
        }

        // 文章类型筛选
        if (queryDTO.getArticleType() != null) {
            wrapper.eq(Article::getArticleType, queryDTO.getArticleType());
        }

        // 排序
        if ("viewCount".equals(queryDTO.getSortBy())) {
            wrapper.orderByDesc(Article::getViewCount);
        } else if ("likeCount".equals(queryDTO.getSortBy())) {
            wrapper.orderByDesc(Article::getLikeCount);
        } else {
            wrapper.orderByDesc(Article::getIsTop)
                    .orderByDesc(Article::getPublishedTime);
        }

        IPage<Article> result = page(page, wrapper);
        List<ArticleVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, result.getTotal(),
                result.getCurrent(), result.getSize());
    }

    /**
     * 搜索文章
     */
    @Override
    public PageResult<ArticleVO> searchArticles(String keyword, Integer pageNum, Integer pageSize) {
        if (StrUtil.isBlank(keyword)) {
            return PageResult.empty(pageNum.longValue(), pageSize.longValue());
        }

        Page<Article> page = new Page<>(pageNum, pageSize);
        IPage<Article> result = baseMapper.searchArticles(page, keyword);

        List<ArticleVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, result.getTotal(),
                result.getCurrent(), result.getSize());
    }

    /**
     * 获取用户文章列表
     */
    @Override
    public PageResult<ArticleVO> getUserArticles(Long userId, Integer status,
                                                  Integer pageNum, Integer pageSize) {
        Page<Article> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Article::getUserId, userId)
                .eq(Article::getDeleted, 0);

        Long currentUserId = getCurrentUserId();
        if (!userId.equals(currentUserId)) {
            // 非本人只能看到公开的已发布文章
            wrapper.eq(Article::getStatus, CommonConstant.ARTICLE_STATUS_PUBLISHED)
                    .eq(Article::getVisibility, CommonConstant.VISIBILITY_PUBLIC);
        } else if (status != null) {
            wrapper.eq(Article::getStatus, status);
        }

        wrapper.orderByDesc(Article::getCreatedTime);

        IPage<Article> result = page(page, wrapper);
        List<ArticleVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, result.getTotal(),
                result.getCurrent(), result.getSize());
    }

    /**
     * 获取分类下的文章
     */
    @Override
    public PageResult<ArticleVO> getArticlesByCategory(Long categoryId, Integer pageNum, Integer pageSize) {
        Page<Article> page = new Page<>(pageNum, pageSize);
        IPage<Article> result = baseMapper.selectByCategoryId(page, categoryId);

        List<ArticleVO> voList = result.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return PageResult.of(voList, result.getTotal(),
                result.getCurrent(), result.getSize());
    }

    /**
     * 获取标签下的文章
     */
    @Override
    public PageResult<ArticleVO> getArticlesByTag(Long tagId, Integer pageNum, Integer pageSize) {
        // TODO: 实现标签关联查询
        return PageResult.empty(pageNum.longValue(), pageSize.longValue());
    }

    /**
     * 获取热门文章
     */
    @Override
    public List<ArticleVO> getHotArticles(int limit) {
        List<Article> articles = baseMapper.selectHotArticles(limit);
        return articles.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 获取推荐文章
     */
    @Override
    public List<ArticleVO> getFeaturedArticles(int limit) {
        List<Article> articles = baseMapper.selectFeaturedArticles(limit);
        return articles.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 置顶/取消置顶
     */
    @Override
    @Transactional
    public void toggleTop(Long id, boolean isTop) {
        Long userId = getCurrentUserId();
        Article article = getById(id);

        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }

        if (!article.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.ARTICLE_NO_PERMISSION);
        }

        article.setIsTop(isTop ? 1 : 0);
        updateById(article);
    }

    /**
     * 设置/取消精选
     */
    @Override
    @Transactional
    public void toggleFeatured(Long id, boolean isFeatured) {
        Article article = getById(id);

        if (article == null) {
            throw new BusinessException(ResultCode.ARTICLE_NOT_FOUND);
        }

        article.setIsFeatured(isFeatured ? 1 : 0);
        updateById(article);
    }

    /**
     * 转换为VO
     */
    private ArticleVO convertToVO(Article article) {
        ArticleVO vo = new ArticleVO();
        BeanUtil.copyProperties(article, vo);

        // 设置布尔值
        vo.setIsTop(article.getIsTop() != null && article.getIsTop() == 1);
        vo.setIsFeatured(article.getIsFeatured() != null && article.getIsFeatured() == 1);
        vo.setAllowComment(article.getAllowComment() != null && article.getAllowComment() == 1);

        // 设置文章类型名称
        vo.setArticleTypeName(getArticleTypeName(article.getArticleType()));

        // 设置作者信息
        User author = userMapper.selectById(article.getUserId());
        if (author != null) {
            vo.setAuthor(userService.convertToVO(author));
        }

        // 设置分类信息
        if (article.getCategoryId() != null) {
            Category category = categoryMapper.selectById(article.getCategoryId());
            if (category != null) {
                CategoryVO categoryVO = new CategoryVO();
                BeanUtil.copyProperties(category, categoryVO);
                vo.setCategory(categoryVO);
            }
        }

        return vo;
    }

    /**
     * 获取文章类型名称
     */
    private String getArticleTypeName(Integer articleType) {
        if (articleType == null) return "原创";
        return switch (articleType) {
            case 1 -> "原创";
            case 2 -> "转载";
            case 3 -> "翻译";
            default -> "原创";
        };
    }
}
