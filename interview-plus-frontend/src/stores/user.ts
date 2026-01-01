/**
 * 用户状态管理
 *
 * 管理用户登录状态、Token和用户信息
 */
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { UserInfo, LoginParams, RegisterParams, LoginResult } from '@/types/user'
import { login, register, getCurrentUser, logout } from '@/api/auth'
import { ElMessage } from 'element-plus'

export const useUserStore = defineStore(
  'user',
  () => {
    // 访问Token
    const accessToken = ref<string>('')
    // 刷新Token
    const refreshToken = ref<string>('')
    // 用户信息
    const userInfo = ref<UserInfo | null>(null)

    // 计算属性：是否已登录
    const isLoggedIn = computed(() => !!accessToken.value && !!userInfo.value)

    // 计算属性：用户ID
    const userId = computed(() => userInfo.value?.id)

    // 计算属性：用户名
    const username = computed(() => userInfo.value?.username)

    // 计算属性：头像
    const avatar = computed(() => userInfo.value?.avatar || '/default-avatar.png')

    /**
     * 用户登录
     * @param params 登录参数
     */
    async function doLogin(params: LoginParams): Promise<boolean> {
      try {
        const result = await login(params)
        setToken(result.accessToken, result.refreshToken)
        setUserInfo(result.user)
        ElMessage.success('登录成功')
        return true
      } catch (error: any) {
        ElMessage.error(error.message || '登录失败')
        return false
      }
    }

    /**
     * 用户注册
     * @param params 注册参数
     */
    async function doRegister(params: RegisterParams): Promise<boolean> {
      try {
        await register(params)
        ElMessage.success('注册成功，请登录')
        return true
      } catch (error: any) {
        ElMessage.error(error.message || '注册失败')
        return false
      }
    }

    /**
     * 获取当前用户信息
     */
    async function fetchUserInfo(): Promise<void> {
      if (!accessToken.value) return

      try {
        const user = await getCurrentUser()
        setUserInfo(user)
      } catch (error) {
        // Token无效，清除登录状态
        doLogout()
      }
    }

    /**
     * 用户登出
     */
    function doLogout(): void {
      accessToken.value = ''
      refreshToken.value = ''
      userInfo.value = null
      ElMessage.success('已退出登录')
    }

    /**
     * 设置Token
     */
    function setToken(access: string, refresh: string): void {
      accessToken.value = access
      refreshToken.value = refresh
    }

    /**
     * 设置用户信息
     */
    function setUserInfo(info: UserInfo): void {
      userInfo.value = info
    }

    /**
     * 更新用户信息
     */
    function updateUserInfo(info: Partial<UserInfo>): void {
      if (userInfo.value) {
        userInfo.value = { ...userInfo.value, ...info }
      }
    }

    return {
      accessToken,
      refreshToken,
      userInfo,
      isLoggedIn,
      userId,
      username,
      avatar,
      doLogin,
      doRegister,
      fetchUserInfo,
      doLogout,
      setToken,
      setUserInfo,
      updateUserInfo,
    }
  },
  {
    // 持久化配置
    persist: {
      key: 'interview-plus-user',
      storage: localStorage,
      paths: ['accessToken', 'refreshToken', 'userInfo'],
    },
  }
)
