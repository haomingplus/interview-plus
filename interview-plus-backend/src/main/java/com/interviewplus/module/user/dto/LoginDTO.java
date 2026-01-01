package com.interviewplus.module.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 登录请求DTO
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Data
@Schema(description = "登录请求")
public class LoginDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 账号（用户名/邮箱/手机号）
     */
    @NotBlank(message = "账号不能为空")
    @Schema(description = "账号（用户名/邮箱/手机号）", requiredMode = Schema.RequiredMode.REQUIRED)
    private String account;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;

    /**
     * 记住我
     */
    @Schema(description = "记住我")
    private Boolean rememberMe = false;
}
