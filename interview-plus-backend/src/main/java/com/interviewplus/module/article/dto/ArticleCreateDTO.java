package com.interviewplus.module.article.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 文章创建DTO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "文章创建请求")
public class ArticleCreateDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文章标题
     */
    @NotBlank(message = "文章标题不能为空")
    @Size(max = 200, message = "文章标题不能超过200个字符")
    @Schema(description = "文章标题", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    /**
     * 文章摘要
     */
    @Size(max = 500, message = "文章摘要不能超过500个字符")
    @Schema(description = "文章摘要")
    private String summary;

    /**
     * 文章内容（Markdown）
     */
    @NotBlank(message = "文章内容不能为空")
    @Schema(description = "文章内容（Markdown）", requiredMode = Schema.RequiredMode.REQUIRED)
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
     * 分类ID
     */
    @Schema(description = "分类ID")
    private Long categoryId;

    /**
     * 标签ID列表
     */
    @Schema(description = "标签ID列表")
    private List<Long> tagIds;

    /**
     * 话题ID列表
     */
    @Schema(description = "话题ID列表")
    private List<Long> topicIds;

    /**
     * 文章类型：1-原创，2-转载，3-翻译
     */
    @Schema(description = "文章类型：1-原创，2-转载，3-翻译")
    private Integer articleType = 1;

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
     * 创作声明/版权声明
     */
    @Schema(description = "创作声明/版权声明")
    private String copyrightStatement;

    /**
     * 可见范围：1-公开，2-仅自己可见，3-粉丝可见，4-需要密码
     */
    @Schema(description = "可见范围：1-公开，2-仅自己，3-粉丝，4-密码")
    private Integer visibility = 1;

    /**
     * 访问密码
     */
    @Schema(description = "访问密码")
    private String accessPassword;

    /**
     * 是否允许评论
     */
    @Schema(description = "是否允许评论")
    private Boolean allowComment = true;

    /**
     * 状态：0-草稿，1-发布
     */
    @Schema(description = "状态：0-草稿，1-发布")
    private Integer status = 1;
}
