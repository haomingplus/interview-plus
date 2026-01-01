package com.interviewplus.module.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.interviewplus.module.user.dto.LoginDTO;
import com.interviewplus.module.user.dto.RegisterDTO;
import com.interviewplus.module.user.dto.UserUpdateDTO;
import com.interviewplus.module.user.entity.User;
import com.interviewplus.module.user.vo.LoginVO;
import com.interviewplus.module.user.vo.UserVO;

/**
 * 用户服务接口
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
public interface UserService extends IService<User> {

    /**
     * 用户登录
     *
     * @param loginDTO 登录请求
     * @param ip       登录IP
     * @return 登录响应（包含Token和用户信息）
     */
    LoginVO login(LoginDTO loginDTO, String ip);

    /**
     * 用户注册
     *
     * @param registerDTO 注册请求
     * @return 注册成功的用户信息
     */
    UserVO register(RegisterDTO registerDTO);

    /**
     * 刷新Token
     *
     * @param refreshToken 刷新Token
     * @return 新的登录响应
     */
    LoginVO refreshToken(String refreshToken);

    /**
     * 获取当前登录用户信息
     *
     * @return 用户信息
     */
    UserVO getCurrentUser();

    /**
     * 根据用户ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    UserVO getUserById(Long userId);

    /**
     * 更新用户信息
     *
     * @param updateDTO 更新请求
     * @return 更新后的用户信息
     */
    UserVO updateUserInfo(UserUpdateDTO updateDTO);

    /**
     * 修改密码
     *
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     */
    void changePassword(String oldPassword, String newPassword);

    /**
     * 发送验证码
     *
     * @param target 目标（手机号或邮箱）
     * @param type   类型：1-注册，2-登录，3-找回密码
     */
    void sendVerificationCode(String target, Integer type);

    /**
     * 重置密码
     *
     * @param target   目标（手机号或邮箱）
     * @param code     验证码
     * @param password 新密码
     */
    void resetPassword(String target, String code, String password);

    /**
     * 检查用户名是否可用
     *
     * @param username 用户名
     * @return true-可用，false-不可用
     */
    boolean checkUsernameAvailable(String username);

    /**
     * 检查邮箱是否可用
     *
     * @param email 邮箱
     * @return true-可用，false-不可用
     */
    boolean checkEmailAvailable(String email);

    /**
     * 将User实体转换为UserVO
     *
     * @param user 用户实体
     * @return 用户VO
     */
    UserVO convertToVO(User user);
}
