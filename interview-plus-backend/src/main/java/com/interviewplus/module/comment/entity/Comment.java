package com.interviewplus.module.comment.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 评论实体类
 * <p>
 * 对应数据库表 t_comment
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@TableName("t_comment")
@Schema(description = "评论实体")
public class Comment implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "评论ID")
    private Long id;

    /**
     * 文章ID
     */
    @Schema(description = "文章ID")
    private Long articleId;

    /**
     * 评论者ID
     */
    @Schema(description = "评论者ID")
    private Long userId;

    /**
     * 父评论ID，0表示顶级评论
     */
    @Schema(description = "父评论ID")
    private Long parentId;

    /**
     * 回复的用户ID
     */
    @Schema(description = "回复的用户ID")
    private Long replyUserId;

    /**
     * 评论内容
     */
    @Schema(description = "评论内容")
    private String content;

    /**
     * 点赞数
     */
    @Schema(description = "点赞数")
    private Integer likeCount;

    /**
     * 回复数
     */
    @Schema(description = "回复数")
    private Integer replyCount;

    /**
     * 是否置顶
     */
    @Schema(description = "是否置顶")
    private Integer isTop;

    /**
     * 是否作者评论
     */
    @Schema(description = "是否作者评论")
    private Integer isAuthor;

    /**
     * 状态：0-待审核，1-正常，2-已删除
     */
    @Schema(description = "状态")
    private Integer status;

    /**
     * IP地址
     */
    @Schema(description = "IP地址")
    private String ipAddress;

    /**
     * IP归属地
     */
    @Schema(description = "IP归属地")
    private String ipLocation;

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
     * 是否删除
     */
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    @Schema(description = "是否删除")
    private Integer deleted;
}
