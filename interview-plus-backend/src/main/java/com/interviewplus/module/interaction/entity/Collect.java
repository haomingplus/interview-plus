package com.interviewplus.module.interaction.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 收藏实体类
 * <p>
 * 对应数据库表 t_collect
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@TableName("t_collect")
@Schema(description = "收藏实体")
public class Collect implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 收藏ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "收藏ID")
    private Long id;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 文章ID
     */
    @Schema(description = "文章ID")
    private Long articleId;

    /**
     * 收藏夹ID
     */
    @Schema(description = "收藏夹ID")
    private Long collectionId;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "创建时间")
    private LocalDateTime createdTime;
}
