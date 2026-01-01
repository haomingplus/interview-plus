package com.interviewplus.module.user.controller;

import com.interviewplus.common.result.Result;
import com.interviewplus.module.user.dto.UserUpdateDTO;
import com.interviewplus.module.user.service.UserService;
import com.interviewplus.module.user.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 * <p>
 * 处理用户信息查询和修改相关请求
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "用户管理", description = "用户信息查询和修改")
public class UserController {

    private final UserService userService;

    /**
     * 获取当前登录用户信息
     *
     * @return 用户信息
     */
    @GetMapping("/me")
    @Operation(summary = "获取当前用户信息", description = "获取当前登录用户的详细信息")
    public Result<UserVO> getCurrentUser() {
        UserVO userVO = userService.getCurrentUser();
        return Result.success(userVO);
    }

    /**
     * 根据用户ID获取用户信息
     *
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    @Operation(summary = "获取用户信息", description = "根据用户ID获取用户公开信息")
    public Result<UserVO> getUserById(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        UserVO userVO = userService.getUserById(id);
        return Result.success(userVO);
    }

    /**
     * 获取用户主页信息
     *
     * @param id 用户ID
     * @return 用户主页信息
     */
    @GetMapping("/{id}/profile")
    @Operation(summary = "获取用户主页", description = "获取用户主页的公开信息")
    public Result<UserVO> getUserProfile(
            @Parameter(description = "用户ID") @PathVariable Long id) {
        UserVO userVO = userService.getUserById(id);
        return Result.success(userVO);
    }

    /**
     * 更新用户信息
     *
     * @param updateDTO 更新请求
     * @return 更新后的用户信息
     */
    @PutMapping("/me")
    @Operation(summary = "更新用户信息", description = "更新当前登录用户的个人信息")
    public Result<UserVO> updateUserInfo(@Valid @RequestBody UserUpdateDTO updateDTO) {
        UserVO userVO = userService.updateUserInfo(updateDTO);
        return Result.success("更新成功", userVO);
    }

    /**
     * 修改密码
     *
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 修改结果
     */
    @PutMapping("/me/password")
    @Operation(summary = "修改密码", description = "修改当前登录用户的密码")
    public Result<Void> changePassword(
            @Parameter(description = "旧密码") @RequestParam String oldPassword,
            @Parameter(description = "新密码") @RequestParam String newPassword) {
        userService.changePassword(oldPassword, newPassword);
        return Result.success("密码修改成功", null);
    }
}
