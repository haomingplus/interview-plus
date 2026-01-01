package com.interviewplus.module.user.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * <p>
 * 对应数据库表 t_user
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@TableName("t_user")
@Schema(description = "用户实体")
public class User implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "用户ID")
    private Long id;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String username;

    /**
     * 密码（BCrypt加密）
     */
    @Schema(description = "密码")
    private String password;

    /**
     * 昵称
     */
    @Schema(description = "昵称")
    private String nickname;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱")
    private String email;

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;

    /**
     * 头像URL
     */
    @Schema(description = "头像URL")
    private String avatar;

    /**
     * 性别：0-未知，1-男，2-女
     */
    @Schema(description = "性别：0-未知，1-男，2-女")
    private Integer gender;

    /**
     * 生日
     */
    @Schema(description = "生日")
    private LocalDate birthday;

    /**
     * 个人简介
     */
    @Schema(description = "个人简介")
    private String bio;

    /**
     * 公司
     */
    @Schema(description = "公司")
    private String company;

    /**
     * 职位
     */
    @Schema(description = "职位")
    private String position;

    /**
     * 所在地
     */
    @Schema(description = "所在地")
    private String location;

    /**
     * 个人网站
     */
    @Schema(description = "个人网站")
    private String website;

    /**
     * GitHub链接
     */
    @Schema(description = "GitHub链接")
    private String github;

    /**
     * 状态：0-禁用，1-正常
     */
    @Schema(description = "状态：0-禁用，1-正常")
    private Integer status;

    /**
     * 角色：user-普通用户，admin-管理员
     */
    @Schema(description = "角色：user-普通用户，admin-管理员")
    private String role;

    /**
     * 文章数量
     */
    @Schema(description = "文章数量")
    private Integer articleCount;

    /**
     * 粉丝数量
     */
    @Schema(description = "粉丝数量")
    private Integer followerCount;

    /**
     * 关注数量
     */
    @Schema(description = "关注数量")
    private Integer followingCount;

    /**
     * 获赞数量
     */
    @Schema(description = "获赞数量")
    private Integer likeCount;

    /**
     * 最后登录时间
     */
    @Schema(description = "最后登录时间")
    private LocalDateTime lastLoginTime;

    /**
     * 最后登录IP
     */
    @Schema(description = "最后登录IP")
    private String lastLoginIp;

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
    @Schema(description = "是否删除：0-否，1-是")
    private Integer deleted;
}
