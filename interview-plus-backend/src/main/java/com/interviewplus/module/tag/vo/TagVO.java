package com.interviewplus.module.tag.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 标签VO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "标签信息")
public class TagVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 标签ID
     */
    @Schema(description = "标签ID")
    private Long id;

    /**
     * 标签名称
     */
    @Schema(description = "标签名称")
    private String name;

    /**
     * 标签别名
     */
    @Schema(description = "标签别名")
    private String slug;

    /**
     * 标签描述
     */
    @Schema(description = "标签描述")
    private String description;

    /**
     * 标签图标
     */
    @Schema(description = "标签图标")
    private String icon;

    /**
     * 标签颜色
     */
    @Schema(description = "标签颜色")
    private String color;

    /**
     * 文章数量
     */
    @Schema(description = "文章数量")
    private Integer articleCount;

    /**
     * 关注人数
     */
    @Schema(description = "关注人数")
    private Integer followerCount;
}
