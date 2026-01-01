/**
 * 用户相关类型定义
 */

/**
 * 用户信息
 */
export interface UserInfo {
  id: number
  username: string
  nickname?: string
  email?: string
  phone?: string
  avatar?: string
  gender?: number
  birthday?: string
  bio?: string
  company?: string
  position?: string
  location?: string
  website?: string
  github?: string
  role: string
  articleCount: number
  followerCount: number
  followingCount: number
  likeCount: number
  createdTime: string
  isFollowed?: boolean
}

/**
 * 登录参数
 */
export interface LoginParams {
  account: string
  password: string
  rememberMe?: boolean
}

/**
 * 注册参数
 */
export interface RegisterParams {
  username: string
  password: string
  confirmPassword: string
  email?: string
  phone?: string
  code: string
}

/**
 * 登录结果
 */
export interface LoginResult {
  accessToken: string
  refreshToken: string
  tokenType: string
  expiresIn: number
  user: UserInfo
}

/**
 * 用户更新参数
 */
export interface UserUpdateParams {
  nickname?: string
  avatar?: string
  gender?: number
  birthday?: string
  bio?: string
  company?: string
  position?: string
  location?: string
  website?: string
  github?: string
}
