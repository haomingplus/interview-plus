/**
 * 认证相关API
 */
import { post, get } from '@/utils/request'
import type { LoginParams, RegisterParams, LoginResult, UserInfo } from '@/types/user'

/**
 * 用户登录
 * @param params 登录参数
 */
export function login(params: LoginParams): Promise<LoginResult> {
  return post('/auth/login', params)
}

/**
 * 用户注册
 * @param params 注册参数
 */
export function register(params: RegisterParams): Promise<UserInfo> {
  return post('/auth/register', params)
}

/**
 * 刷新Token
 * @param refreshToken 刷新Token
 */
export function refreshToken(refreshToken: string): Promise<LoginResult> {
  return post('/auth/refresh-token', null, {
    params: { refreshToken },
  })
}

/**
 * 发送验证码
 * @param target 目标（手机号或邮箱）
 * @param type 类型：1-注册，2-登录，3-找回密码
 */
export function sendVerificationCode(target: string, type: number): Promise<void> {
  return post('/auth/send-code', null, {
    params: { target, type },
  })
}

/**
 * 重置密码
 * @param target 目标
 * @param code 验证码
 * @param password 新密码
 */
export function resetPassword(target: string, code: string, password: string): Promise<void> {
  return post('/auth/reset-password', null, {
    params: { target, code, password },
  })
}

/**
 * 检查用户名是否可用
 * @param username 用户名
 */
export function checkUsername(username: string): Promise<boolean> {
  return get('/auth/check-username', { username })
}

/**
 * 检查邮箱是否可用
 * @param email 邮箱
 */
export function checkEmail(email: string): Promise<boolean> {
  return get('/auth/check-email', { email })
}

/**
 * 获取当前用户信息
 */
export function getCurrentUser(): Promise<UserInfo> {
  return get('/users/me')
}

/**
 * 用户登出
 */
export function logout(): Promise<void> {
  return post('/auth/logout')
}
