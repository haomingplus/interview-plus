package com.interviewplus.module.article.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 文章实体类
 * <p>
 * 对应数据库表 t_article
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@TableName("t_article")
@Schema(description = "文章实体")
public class Article implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文章ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "文章ID")
    private Long id;

    /**
     * 作者ID
     */
    @Schema(description = "作者ID")
    private Long userId;

    /**
     * 分类ID
     */
    @Schema(description = "分类ID")
    private Long categoryId;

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
     * 文章内容（HTML渲染后）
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
    @Schema(description = "文章类型：1-原创，2-转载，3-翻译")
    private Integer articleType;

    /**
     * 原文链接（转载/翻译时）
     */
    @Schema(description = "原文链接")
    private String sourceUrl;

    /**
     * 原作者（转载/翻译时）
     */
    @Schema(description = "原作者")
    private String sourceAuthor;

    /**
     * 创作声明/版权声明
     */
    @Schema(description = "创作声明/版权声明")
    private String copyrightStatement;

    /**
     * 可见范围：1-公开，2-仅自己可见，3-粉丝可见，4-需要密码
     */
    @Schema(description = "可见范围：1-公开，2-仅自己，3-粉丝，4-密码")
    private Integer visibility;

    /**
     * 访问密码（visibility=4时）
     */
    @Schema(description = "访问密码")
    private String accessPassword;

    /**
     * 是否置顶：0-否，1-是
     */
    @Schema(description = "是否置顶")
    private Integer isTop;

    /**
     * 是否精选：0-否，1-是
     */
    @Schema(description = "是否精选")
    private Integer isFeatured;

    /**
     * 是否允许评论：0-否，1-是
     */
    @Schema(description = "是否允许评论")
    private Integer allowComment;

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
     * 状态：0-草稿，1-已发布，2-待审核，3-已下架
     */
    @Schema(description = "状态：0-草稿，1-已发布，2-待审核，3-已下架")
    private Integer status;

    /**
     * 发布时间
     */
    @Schema(description = "发布时间")
    private LocalDateTime publishedTime;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description = "更新时间")
    private LocalDateTime updatedTime;

    /**
     * 是否删除：0-否，1-是
     */
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "是否删除")
    private Integer deleted;
}
