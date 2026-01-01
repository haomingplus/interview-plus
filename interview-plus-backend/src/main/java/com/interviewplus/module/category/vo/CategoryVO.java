package com.interviewplus.module.category.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分类VO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "分类信息")
public class CategoryVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 分类ID
     */
    @Schema(description = "分类ID")
    private Long id;

    /**
     * 分类名称
     */
    @Schema(description = "分类名称")
    private String name;

    /**
     * 分类别名
     */
    @Schema(description = "分类别名")
    private String slug;

    /**
     * 分类描述
     */
    @Schema(description = "分类描述")
    private String description;

    /**
     * 分类图标
     */
    @Schema(description = "分类图标")
    private String icon;

    /**
     * 父分类ID
     */
    @Schema(description = "父分类ID")
    private Long parentId;

    /**
     * 文章数量
     */
    @Schema(description = "文章数量")
    private Integer articleCount;
}
