package com.interviewplus.module.user.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.interviewplus.common.constant.CommonConstant;
import com.interviewplus.common.constant.RedisConstant;
import com.interviewplus.common.exception.BusinessException;
import com.interviewplus.common.result.ResultCode;
import com.interviewplus.config.JwtConfig;
import com.interviewplus.module.user.dto.LoginDTO;
import com.interviewplus.module.user.dto.RegisterDTO;
import com.interviewplus.module.user.dto.UserUpdateDTO;
import com.interviewplus.module.user.entity.User;
import com.interviewplus.module.user.mapper.UserMapper;
import com.interviewplus.module.user.service.UserService;
import com.interviewplus.module.user.vo.LoginVO;
import com.interviewplus.module.user.vo.UserVO;
import com.interviewplus.security.util.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;

/**
 * 用户服务实现类
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final JwtConfig jwtConfig;
    private final StringRedisTemplate redisTemplate;

    /**
     * 用户登录
     */
    @Override
    @Transactional
    public LoginVO login(LoginDTO loginDTO, String ip) {
        // 检查登录锁定
        String lockKey = RedisConstant.LOGIN_LOCKED + loginDTO.getAccount();
        if (Boolean.TRUE.equals(redisTemplate.hasKey(lockKey))) {
            throw new BusinessException("账号已被锁定，请30分钟后再试");
        }

        // 查询用户
        User user = baseMapper.findByUsernameOrEmailOrPhone(loginDTO.getAccount());
        if (user == null) {
            handleLoginFail(loginDTO.getAccount());
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 验证密码
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            handleLoginFail(loginDTO.getAccount());
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }

        // 检查用户状态
        if (user.getStatus() == 0) {
            throw new BusinessException(ResultCode.USER_DISABLED);
        }

        // 更新登录信息
        baseMapper.updateLoginInfo(user.getId(), ip);

        // 清除登录失败记录
        redisTemplate.delete(RedisConstant.LOGIN_FAIL_COUNT + loginDTO.getAccount());

        // 生成Token
        return generateLoginVO(user);
    }

    /**
     * 处理登录失败
     */
    private void handleLoginFail(String account) {
        String failKey = RedisConstant.LOGIN_FAIL_COUNT + account;
        Long failCount = redisTemplate.opsForValue().increment(failKey);
        redisTemplate.expire(failKey, RedisConstant.LOGIN_FAIL_EXPIRE, TimeUnit.SECONDS);

        if (failCount != null && failCount >= RedisConstant.MAX_LOGIN_FAIL_COUNT) {
            // 锁定账号
            String lockKey = RedisConstant.LOGIN_LOCKED + account;
            redisTemplate.opsForValue().set(lockKey, "1", RedisConstant.LOGIN_LOCKED_EXPIRE, TimeUnit.SECONDS);
            redisTemplate.delete(failKey);
            throw new BusinessException("登录失败次数过多，账号已被锁定30分钟");
        }
    }

    /**
     * 生成登录响应
     */
    private LoginVO generateLoginVO(User user) {
        String accessToken = jwtUtils.generateAccessToken(user.getId(), user.getUsername());
        String refreshToken = jwtUtils.generateRefreshToken(user.getId(), user.getUsername());

        LoginVO loginVO = new LoginVO();
        loginVO.setAccessToken(accessToken);
        loginVO.setRefreshToken(refreshToken);
        loginVO.setTokenType("Bearer");
        loginVO.setExpiresIn(jwtConfig.getExpiration() / 1000);
        loginVO.setUser(convertToVO(user));

        // 将Token存入Redis
        String tokenKey = RedisConstant.USER_TOKEN + user.getId();
        redisTemplate.opsForValue().set(tokenKey, accessToken, RedisConstant.TOKEN_EXPIRE, TimeUnit.SECONDS);

        return loginVO;
    }

    /**
     * 用户注册
     */
    @Override
    @Transactional
    public UserVO register(RegisterDTO registerDTO) {
        // 验证两次密码是否一致
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_NOT_MATCH);
        }

        // 验证验证码
        String target = StrUtil.isNotBlank(registerDTO.getEmail()) ? registerDTO.getEmail() : registerDTO.getPhone();
        verifyCode(target, registerDTO.getCode(), CommonConstant.CODE_TYPE_REGISTER);

        // 检查用户名是否已存在
        if (baseMapper.countByUsername(registerDTO.getUsername()) > 0) {
            throw new BusinessException(ResultCode.USERNAME_EXISTS);
        }

        // 检查邮箱是否已存在
        if (StrUtil.isNotBlank(registerDTO.getEmail()) && baseMapper.countByEmail(registerDTO.getEmail()) > 0) {
            throw new BusinessException(ResultCode.EMAIL_EXISTS);
        }

        // 检查手机号是否已存在
        if (StrUtil.isNotBlank(registerDTO.getPhone()) && baseMapper.countByPhone(registerDTO.getPhone()) > 0) {
            throw new BusinessException(ResultCode.PHONE_EXISTS);
        }

        // 创建用户
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setNickname(registerDTO.getUsername()); // 默认昵称为用户名
        user.setEmail(registerDTO.getEmail());
        user.setPhone(registerDTO.getPhone());
        user.setStatus(CommonConstant.STATUS_ENABLED);
        user.setRole(CommonConstant.ROLE_USER);
        user.setGender(CommonConstant.GENDER_UNKNOWN);
        user.setArticleCount(0);
        user.setFollowerCount(0);
        user.setFollowingCount(0);
        user.setLikeCount(0);

        save(user);

        log.info("用户注册成功: {}", user.getUsername());
        return convertToVO(user);
    }

    /**
     * 验证验证码
     */
    private void verifyCode(String target, String code, Integer type) {
        String codeKey = RedisConstant.VERIFICATION_CODE + type + ":" + target;
        String cachedCode = redisTemplate.opsForValue().get(codeKey);

        if (StrUtil.isBlank(cachedCode)) {
            throw new BusinessException(ResultCode.VERIFICATION_CODE_EXPIRED);
        }

        if (!cachedCode.equals(code)) {
            throw new BusinessException(ResultCode.VERIFICATION_CODE_ERROR);
        }

        // 验证成功后删除验证码
        redisTemplate.delete(codeKey);
    }

    /**
     * 刷新Token
     */
    @Override
    public LoginVO refreshToken(String refreshToken) {
        // 验证刷新Token
        if (!jwtUtils.validateToken(refreshToken) || !jwtUtils.isRefreshToken(refreshToken)) {
            throw new BusinessException(ResultCode.TOKEN_INVALID);
        }

        // 获取用户信息
        Long userId = jwtUtils.extractUserId(refreshToken);
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 生成新Token
        return generateLoginVO(user);
    }

    /**
     * 获取当前登录用户信息
     */
    @Override
    public UserVO getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        String username = authentication.getName();
        User user = baseMapper.findByUsernameOrEmailOrPhone(username);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        return convertToVO(user);
    }

    /**
     * 获取当前登录用户ID
     */
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }
        String username = authentication.getName();
        User user = baseMapper.findByUsernameOrEmailOrPhone(username);
        return user != null ? user.getId() : null;
    }

    /**
     * 根据用户ID获取用户信息
     */
    @Override
    public UserVO getUserById(Long userId) {
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }
        return convertToVO(user);
    }

    /**
     * 更新用户信息
     */
    @Override
    @Transactional
    public UserVO updateUserInfo(UserUpdateDTO updateDTO) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 更新用户信息
        BeanUtil.copyProperties(updateDTO, user, "id");
        updateById(user);

        log.info("用户信息更新成功: {}", user.getUsername());
        return convertToVO(user);
    }

    /**
     * 修改密码
     */
    @Override
    @Transactional
    public void changePassword(String oldPassword, String newPassword) {
        Long userId = getCurrentUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 验证旧密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BusinessException(ResultCode.OLD_PASSWORD_ERROR);
        }

        // 更新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        updateById(user);

        // 清除Token，强制重新登录
        redisTemplate.delete(RedisConstant.USER_TOKEN + userId);

        log.info("用户密码修改成功: {}", user.getUsername());
    }

    /**
     * 发送验证码
     */
    @Override
    public void sendVerificationCode(String target, Integer type) {
        // 检查发送频率
        String codeKey = RedisConstant.VERIFICATION_CODE + type + ":" + target;
        if (Boolean.TRUE.equals(redisTemplate.hasKey(codeKey))) {
            Long ttl = redisTemplate.getExpire(codeKey, TimeUnit.SECONDS);
            if (ttl != null && ttl > RedisConstant.CODE_EXPIRE - 60) {
                throw new BusinessException(ResultCode.VERIFICATION_CODE_FREQUENT);
            }
        }

        // 生成验证码
        String code = RandomUtil.randomNumbers(6);

        // 存储验证码到Redis
        redisTemplate.opsForValue().set(codeKey, code, RedisConstant.CODE_EXPIRE, TimeUnit.SECONDS);

        // TODO: 发送验证码（邮件或短信）
        // 开发环境直接打印验证码
        log.info("验证码已发送 - 目标: {}, 验证码: {}", target, code);
    }

    /**
     * 重置密码
     */
    @Override
    @Transactional
    public void resetPassword(String target, String code, String password) {
        // 验证验证码
        verifyCode(target, code, CommonConstant.CODE_TYPE_RESET_PASSWORD);

        // 查询用户
        User user = baseMapper.findByUsernameOrEmailOrPhone(target);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 更新密码
        user.setPassword(passwordEncoder.encode(password));
        updateById(user);

        // 清除Token
        redisTemplate.delete(RedisConstant.USER_TOKEN + user.getId());

        log.info("用户密码重置成功: {}", user.getUsername());
    }

    /**
     * 检查用户名是否可用
     */
    @Override
    public boolean checkUsernameAvailable(String username) {
        return baseMapper.countByUsername(username) == 0;
    }

    /**
     * 检查邮箱是否可用
     */
    @Override
    public boolean checkEmailAvailable(String email) {
        return baseMapper.countByEmail(email) == 0;
    }

    /**
     * 将User实体转换为UserVO
     */
    @Override
    public UserVO convertToVO(User user) {
        if (user == null) {
            return null;
        }

        UserVO vo = new UserVO();
        BeanUtil.copyProperties(user, vo);

        // 邮箱脱敏
        if (StrUtil.isNotBlank(user.getEmail())) {
            vo.setEmail(desensitizeEmail(user.getEmail()));
        }

        // 手机号脱敏
        if (StrUtil.isNotBlank(user.getPhone())) {
            vo.setPhone(desensitizePhone(user.getPhone()));
        }

        return vo;
    }

    /**
     * 邮箱脱敏
     */
    private String desensitizeEmail(String email) {
        if (StrUtil.isBlank(email)) {
            return email;
        }
        int atIndex = email.indexOf('@');
        if (atIndex <= 1) {
            return email;
        }
        return email.charAt(0) + "***" + email.substring(atIndex);
    }

    /**
     * 手机号脱敏
     */
    private String desensitizePhone(String phone) {
        if (StrUtil.isBlank(phone) || phone.length() < 7) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }
}
