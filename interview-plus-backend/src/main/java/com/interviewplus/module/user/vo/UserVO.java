package com.interviewplus.module.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户信息VO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "用户信息")
public class UserVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    private Long id;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String username;

    /**
     * 昵称
     */
    @Schema(description = "昵称")
    private String nickname;

    /**
     * 邮箱（脱敏）
     */
    @Schema(description = "邮箱")
    private String email;

    /**
     * 手机号（脱敏）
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
     * 角色
     */
    @Schema(description = "角色")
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
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createdTime;

    /**
     * 是否已关注（查看他人主页时）
     */
    @Schema(description = "是否已关注")
    private Boolean isFollowed;
}
