package com.interviewplus.module.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 用户信息更新DTO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "用户信息更新请求")
public class UserUpdateDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 昵称
     */
    @Size(max = 50, message = "昵称长度不能超过50个字符")
    @Schema(description = "昵称")
    private String nickname;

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
    @Size(max = 500, message = "个人简介长度不能超过500个字符")
    @Schema(description = "个人简介")
    private String bio;

    /**
     * 公司
     */
    @Size(max = 100, message = "公司名称长度不能超过100个字符")
    @Schema(description = "公司")
    private String company;

    /**
     * 职位
     */
    @Size(max = 100, message = "职位长度不能超过100个字符")
    @Schema(description = "职位")
    private String position;

    /**
     * 所在地
     */
    @Size(max = 100, message = "所在地长度不能超过100个字符")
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
}
