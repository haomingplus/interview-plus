<template>
  <nav class="sidebar-nav">
    <!-- Logo -->
    <div class="nav-logo">
      <router-link to="/" class="logo-link">
        <div class="logo-icon">
          <svg viewBox="0 0 24 24" width="28" height="28">
            <path fill="currentColor" d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-1 17.93c-3.95-.49-7-3.85-7-7.93 0-.62.08-1.21.21-1.79L9 15v1c0 1.1.9 2 2 2v1.93zm6.9-2.54c-.26-.81-1-1.39-1.9-1.39h-1v-3c0-.55-.45-1-1-1H8v-2h2c.55 0 1-.45 1-1V7h2c1.1 0 2-.9 2-2v-.41c2.93 1.19 5 4.06 5 7.41 0 2.08-.8 3.97-2.1 5.39z"/>
          </svg>
        </div>
      </router-link>
    </div>

    <!-- 导航菜单 -->
    <ul class="nav-menu">
      <li v-for="item in menuItems" :key="item.path">
        <router-link
          :to="item.path"
          class="nav-item"
          :class="{ active: isActive(item.path) }"
        >
          <span class="nav-icon">
            <component :is="item.icon" />
          </span>
          <span class="nav-text">{{ item.label }}</span>
        </router-link>
      </li>
    </ul>

    <!-- 发布按钮 -->
    <button class="post-btn" @click="handlePost">
      <span class="post-btn-text">发布</span>
      <el-icon class="post-btn-icon"><Edit /></el-icon>
    </button>

    <!-- 用户信息 -->
    <div class="nav-user" v-if="userStore.isLoggedIn" @click="showUserMenu = !showUserMenu">
      <el-avatar :src="userStore.avatar" :size="40" />
      <div class="user-info">
        <div class="user-name">{{ userStore.nickname || userStore.username }}</div>
        <div class="user-username">@{{ userStore.username }}</div>
      </div>
      <el-icon class="more-icon"><MoreFilled /></el-icon>

      <!-- 用户菜单 -->
      <div v-if="showUserMenu" class="user-menu">
        <div class="menu-item" @click="goToProfile">
          <el-icon><User /></el-icon>
          <span>个人主页</span>
        </div>
        <div class="menu-item" @click="goToSettings">
          <el-icon><Setting /></el-icon>
          <span>设置</span>
        </div>
        <div class="menu-divider"></div>
        <div class="menu-item" @click="handleLogout">
          <el-icon><SwitchButton /></el-icon>
          <span>退出登录</span>
        </div>
      </div>
    </div>

    <!-- 未登录状态 -->
    <div class="nav-auth" v-else>
      <button class="auth-btn login-btn" @click="goToLogin">登录</button>
      <button class="auth-btn register-btn" @click="goToRegister">注册</button>
    </div>
  </nav>
</template>

<script setup lang="ts">
/**
 * 左侧导航栏组件 - Twitter/X 风格
 */
import { ref, computed, h } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'
import {
  HomeFilled,
  Search,
  Message,
  Bell,
  Star,
  User,
  Setting,
  Edit,
  MoreFilled,
  SwitchButton
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

// 用户菜单显示状态
const showUserMenu = ref(false)

// 导航菜单配置
const menuItems = computed(() => {
  const baseItems = [
    { path: '/', label: '首页', icon: HomeFilled },
    { path: '/explore', label: '探索', icon: Search },
  ]

  if (userStore.isLoggedIn) {
    return [
      ...baseItems,
      { path: '/notifications', label: '通知', icon: Bell },
      { path: '/messages', label: '消息', icon: Message },
      { path: '/bookmarks', label: '收藏', icon: Star },
      { path: `/user/${userStore.userId}`, label: '个人主页', icon: User },
    ]
  }

  return baseItems
})

// 判断路由是否激活
const isActive = (path: string) => {
  if (path === '/') {
    return route.path === '/'
  }
  return route.path.startsWith(path)
}

// 跳转到发布页面
const handlePost = () => {
  if (!userStore.isLoggedIn) {
    router.push({ name: 'Login', query: { redirect: '/write' } })
    return
  }
  router.push({ name: 'Write' })
}

// 跳转到个人主页
const goToProfile = () => {
  showUserMenu.value = false
  router.push({ name: 'UserProfile', params: { id: userStore.userId } })
}

// 跳转到设置页面
const goToSettings = () => {
  showUserMenu.value = false
  router.push({ name: 'SettingsProfile' })
}

// 退出登录
const handleLogout = () => {
  showUserMenu.value = false
  userStore.doLogout()
  router.push({ name: 'Home' })
}

// 跳转到登录页面
const goToLogin = () => {
  router.push({ name: 'Login' })
}

// 跳转到注册页面
const goToRegister = () => {
  router.push({ name: 'Register' })
}
</script>

<style lang="scss" scoped>
.sidebar-nav {
  display: flex;
  flex-direction: column;
  height: 100%;
  padding: 0 12px;
}

.nav-logo {
  padding: 12px;

  .logo-link {
    display: inline-flex;
    padding: 12px;
    border-radius: 50%;
    transition: background-color 0.2s;

    &:hover {
      background-color: var(--ip-bg-hover);
      text-decoration: none;
    }
  }

  .logo-icon {
    color: var(--ip-text-primary);
  }
}

.nav-menu {
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 12px;
  margin: 4px 0;
  font-size: 20px;
  font-weight: 400;
  color: var(--ip-text-primary);
  border-radius: 9999px;
  transition: background-color 0.2s;
  text-decoration: none;

  &:hover {
    background-color: var(--ip-bg-hover);
    text-decoration: none;
  }

  &.active {
    font-weight: 700;
  }

  .nav-icon {
    display: flex;
    font-size: 26px;
  }

  .nav-text {
    margin-right: 16px;
  }
}

.post-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 90%;
  height: 52px;
  margin: 16px auto;
  font-size: 17px;
  font-weight: 700;
  color: #fff;
  background-color: #1d9bf0;
  border: none;
  border-radius: 9999px;
  cursor: pointer;
  transition: background-color 0.2s;

  &:hover {
    background-color: #1a8cd8;
  }

  .post-btn-text {
    display: block;
  }

  .post-btn-icon {
    display: none;
    font-size: 24px;
  }
}

.nav-user {
  position: relative;
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  margin-top: auto;
  margin-bottom: 12px;
  border-radius: 9999px;
  cursor: pointer;
  transition: background-color 0.2s;

  &:hover {
    background-color: var(--ip-bg-hover);
  }

  .user-info {
    flex: 1;
    min-width: 0;
  }

  .user-name {
    font-size: 15px;
    font-weight: 700;
    color: var(--ip-text-primary);
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }

  .user-username {
    font-size: 15px;
    color: var(--ip-text-secondary);
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }

  .more-icon {
    color: var(--ip-text-primary);
  }
}

.user-menu {
  position: absolute;
  bottom: 100%;
  left: 0;
  right: 0;
  margin-bottom: 8px;
  padding: 12px 0;
  background-color: var(--ip-bg-primary);
  border-radius: 16px;
  box-shadow: 0 0 15px rgba(255, 255, 255, 0.2), 0 0 3px rgba(255, 255, 255, 0.15);
  z-index: 100;

  .menu-item {
    display: flex;
    align-items: center;
    gap: 12px;
    padding: 16px;
    font-size: 15px;
    font-weight: 700;
    color: var(--ip-text-primary);
    cursor: pointer;
    transition: background-color 0.2s;

    &:hover {
      background-color: var(--ip-bg-hover);
    }
  }

  .menu-divider {
    height: 1px;
    margin: 4px 0;
    background-color: var(--ip-border-color);
  }
}

.nav-auth {
  display: flex;
  flex-direction: column;
  gap: 12px;
  margin-top: auto;
  margin-bottom: 12px;
  padding: 12px;
}

.auth-btn {
  width: 100%;
  height: 40px;
  font-size: 15px;
  font-weight: 700;
  border-radius: 9999px;
  cursor: pointer;
  transition: all 0.2s;
}

.login-btn {
  color: #1d9bf0;
  background-color: transparent;
  border: 1px solid var(--ip-border-color);

  &:hover {
    background-color: rgba(29, 155, 240, 0.1);
  }
}

.register-btn {
  color: #fff;
  background-color: #1d9bf0;
  border: none;

  &:hover {
    background-color: #1a8cd8;
  }
}

// 响应式处理
@media (max-width: 1280px) {
  .nav-item {
    .nav-text {
      display: none;
    }
  }

  .post-btn {
    width: 50px;
    height: 50px;
    padding: 0;

    .post-btn-text {
      display: none;
    }

    .post-btn-icon {
      display: block;
    }
  }

  .nav-user {
    .user-info,
    .more-icon {
      display: none;
    }
  }
}
</style>
