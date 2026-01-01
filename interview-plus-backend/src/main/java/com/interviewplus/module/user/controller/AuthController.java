package com.interviewplus.module.user.controller;

import com.interviewplus.common.result.Result;
import com.interviewplus.module.user.dto.LoginDTO;
import com.interviewplus.module.user.dto.RegisterDTO;
import com.interviewplus.module.user.service.UserService;
import com.interviewplus.module.user.vo.LoginVO;
import com.interviewplus.module.user.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 * <p>
 * 处理用户登录、注册、Token刷新等认证相关请求
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "认证管理", description = "用户登录、注册、Token管理")
public class AuthController {

    private final UserService userService;

    /**
     * 用户登录
     *
     * @param loginDTO 登录请求
     * @param request  HTTP请求
     * @return 登录响应（包含Token和用户信息）
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "支持用户名、邮箱、手机号登录")
    public Result<LoginVO> login(
            @Valid @RequestBody LoginDTO loginDTO,
            HttpServletRequest request) {
        // 获取客户端IP
        String ip = getClientIp(request);
        LoginVO loginVO = userService.login(loginDTO, ip);
        return Result.success("登录成功", loginVO);
    }

    /**
     * 用户注册
     *
     * @param registerDTO 注册请求
     * @return 注册成功的用户信息
     */
    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "用户名+密码+验证码注册")
    public Result<UserVO> register(@Valid @RequestBody RegisterDTO registerDTO) {
        UserVO userVO = userService.register(registerDTO);
        return Result.success("注册成功", userVO);
    }

    /**
     * 刷新Token
     *
     * @param refreshToken 刷新Token
     * @return 新的登录响应
     */
    @PostMapping("/refresh-token")
    @Operation(summary = "刷新Token", description = "使用RefreshToken获取新的AccessToken")
    public Result<LoginVO> refreshToken(
            @Parameter(description = "刷新Token") @RequestParam String refreshToken) {
        LoginVO loginVO = userService.refreshToken(refreshToken);
        return Result.success("Token刷新成功", loginVO);
    }

    /**
     * 发送验证码
     *
     * @param target 目标（手机号或邮箱）
     * @param type   类型：1-注册，2-登录，3-找回密码
     * @return 发送结果
     */
    @PostMapping("/send-code")
    @Operation(summary = "发送验证码", description = "发送短信或邮箱验证码")
    public Result<Void> sendVerificationCode(
            @Parameter(description = "目标（手机号或邮箱）") @RequestParam String target,
            @Parameter(description = "类型：1-注册，2-登录，3-找回密码") @RequestParam Integer type) {
        userService.sendVerificationCode(target, type);
        return Result.success("验证码发送成功", null);
    }

    /**
     * 重置密码
     *
     * @param target   目标（手机号或邮箱）
     * @param code     验证码
     * @param password 新密码
     * @return 重置结果
     */
    @PostMapping("/reset-password")
    @Operation(summary = "重置密码", description = "通过验证码重置密码")
    public Result<Void> resetPassword(
            @Parameter(description = "目标（手机号或邮箱）") @RequestParam String target,
            @Parameter(description = "验证码") @RequestParam String code,
            @Parameter(description = "新密码") @RequestParam String password) {
        userService.resetPassword(target, code, password);
        return Result.success("密码重置成功", null);
    }

    /**
     * 检查用户名是否可用
     *
     * @param username 用户名
     * @return 是否可用
     */
    @GetMapping("/check-username")
    @Operation(summary = "检查用户名是否可用")
    public Result<Boolean> checkUsername(
            @Parameter(description = "用户名") @RequestParam String username) {
        boolean available = userService.checkUsernameAvailable(username);
        return Result.success(available);
    }

    /**
     * 检查邮箱是否可用
     *
     * @param email 邮箱
     * @return 是否可用
     */
    @GetMapping("/check-email")
    @Operation(summary = "检查邮箱是否可用")
    public Result<Boolean> checkEmail(
            @Parameter(description = "邮箱") @RequestParam String email) {
        boolean available = userService.checkEmailAvailable(email);
        return Result.success(available);
    }

    /**
     * 获取客户端IP地址
     *
     * @param request HTTP请求
     * @return 客户端IP
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 多个代理时，取第一个IP
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}
