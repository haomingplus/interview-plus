package com.interviewplus.module.article.vo;

import com.interviewplus.module.category.vo.CategoryVO;
import com.interviewplus.module.tag.vo.TagVO;
import com.interviewplus.module.user.vo.UserVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 文章VO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "文章信息")
public class ArticleVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文章ID
     */
    @Schema(description = "文章ID")
    private Long id;

    /**
     * 作者信息
     */
    @Schema(description = "作者信息")
    private UserVO author;

    /**
     * 分类信息
     */
    @Schema(description = "分类信息")
    private CategoryVO category;

    /**
     * 标签列表
     */
    @Schema(description = "标签列表")
    private List<TagVO> tags;

    /**
     * 文章标题
     */
    @Schema(description = "文章标题")
    private String title;

    /**
     * 文章摘要
     */
    @Schema(description = "文章摘要")
    private String summary;

    /**
     * 文章内容（Markdown）
     */
    @Schema(description = "文章内容（Markdown）")
    private String content;

    /**
     * 文章内容（HTML）
     */
    @Schema(description = "文章内容（HTML）")
    private String contentHtml;

    /**
     * 封面图片URL
     */
    @Schema(description = "封面图片URL")
    private String cover;

    /**
     * 字数统计
     */
    @Schema(description = "字数统计")
    private Integer wordCount;

    /**
     * 预计阅读时间（分钟）
     */
    @Schema(description = "预计阅读时间（分钟）")
    private Integer readTime;

    /**
     * 文章类型：1-原创，2-转载，3-翻译
     */
    @Schema(description = "文章类型")
    private Integer articleType;

    /**
     * 文章类型名称
     */
    @Schema(description = "文章类型名称")
    private String articleTypeName;

    /**
     * 原文链接
     */
    @Schema(description = "原文链接")
    private String sourceUrl;

    /**
     * 原作者
     */
    @Schema(description = "原作者")
    private String sourceAuthor;

    /**
     * 创作声明
     */
    @Schema(description = "创作声明")
    private String copyrightStatement;

    /**
     * 可见范围
     */
    @Schema(description = "可见范围")
    private Integer visibility;

    /**
     * 是否置顶
     */
    @Schema(description = "是否置顶")
    private Boolean isTop;

    /**
     * 是否精选
     */
    @Schema(description = "是否精选")
    private Boolean isFeatured;

    /**
     * 是否允许评论
     */
    @Schema(description = "是否允许评论")
    private Boolean allowComment;

    /**
     * 浏览量
     */
    @Schema(description = "浏览量")
    private Integer viewCount;

    /**
     * 点赞数
     */
    @Schema(description = "点赞数")
    private Integer likeCount;

    /**
     * 评论数
     */
    @Schema(description = "评论数")
    private Integer commentCount;

    /**
     * 收藏数
     */
    @Schema(description = "收藏数")
    private Integer collectCount;

    /**
     * 分享数
     */
    @Schema(description = "分享数")
    private Integer shareCount;

    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * 发布时间
     */
    @Schema(description = "发布时间")
    private LocalDateTime publishedTime;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    private LocalDateTime updatedTime;

    /**
     * 当前用户是否已点赞
     */
    @Schema(description = "是否已点赞")
    private Boolean isLiked;

    /**
     * 当前用户是否已收藏
     */
    @Schema(description = "是否已收藏")
    private Boolean isCollected;
}
