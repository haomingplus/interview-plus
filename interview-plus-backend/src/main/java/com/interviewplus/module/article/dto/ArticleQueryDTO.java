package com.interviewplus.module.article.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 文章查询DTO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "文章查询条件")
public class ArticleQueryDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 关键词
     */
    @Schema(description = "关键词")
    private String keyword;

    /**
     * 分类ID
     */
    @Schema(description = "分类ID")
    private Long categoryId;

    /**
     * 标签ID
     */
    @Schema(description = "标签ID")
    private Long tagId;

    /**
     * 作者ID
     */
    @Schema(description = "作者ID")
    private Long userId;

    /**
     * 文章类型
     */
    @Schema(description = "文章类型")
    private Integer articleType;

    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * 排序字段：publishedTime-发布时间，viewCount-浏览量，likeCount-点赞数
     */
    @Schema(description = "排序字段")
    private String sortBy = "publishedTime";

    /**
     * 排序方式：asc-升序，desc-降序
     */
    @Schema(description = "排序方式")
    private String sortOrder = "desc";

    /**
     * 页码
     */
    @Schema(description = "页码")
    private Integer pageNum = 1;

    /**
     * 每页条数
     */
    @Schema(description = "每页条数")
    private Integer pageSize = 10;
}
