package com.interviewplus.module.interaction.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 点赞实体类
 * <p>
 * 对应数据库表 t_like
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@TableName("t_like")
@Schema(description = "点赞实体")
public class Like implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 点赞ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "点赞ID")
    private Long id;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 目标ID（文章ID或评论ID）
     */
    @Schema(description = "目标ID")
    private Long targetId;

    /**
     * 目标类型：1-文章，2-评论
     */
    @Schema(description = "目标类型：1-文章，2-评论")
    private Integer targetType;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "创建时间")
    private LocalDateTime createdTime;
}
