<script setup lang="ts">
/**
 * 顶部导航栏组件
 */
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { useSettingsStore } from '@/stores/settings'
import { ElMessage } from 'element-plus'

// Props
const props = defineProps<{
  searchKeyword: string
}>()

// Emits
const emit = defineEmits<{
  'update:searchKeyword': [value: string]
  search: []
  logout: []
}>()

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const settingsStore = useSettingsStore()

// 本地搜索值
const localSearchKeyword = computed({
  get: () => props.searchKeyword,
  set: (value) => emit('update:searchKeyword', value),
})

// 主题图标
const themeIcon = computed(() => {
  switch (settingsStore.theme) {
    case 'dark':
      return 'Moon'
    case 'light':
      return 'Sunny'
    default:
      return 'Monitor'
  }
})

// 处理主题切换
const handleToggleTheme = () => {
  settingsStore.toggleTheme()
  const themeNames = { dark: '深色模式', light: '浅色模式', system: '跟随系统' }
  ElMessage.success(`已切换到${themeNames[settingsStore.theme]}`)
}

// 跳转到写文章页面
const handleWriteArticle = () => {
  if (!userStore.isLoggedIn) {
    router.push({
      name: 'Login',
      query: { redirect: '/write' },
    })
    return
  }
  router.push({ name: 'Write' })
}

// 处理登出
const handleLogout = () => {
  emit('logout')
}
</script>

<template>
  <div class="header-nav">
    <div class="nav-wrapper">
      <!-- Logo -->
      <router-link to="/" class="logo">
        <span class="logo-text">Interview Plus</span>
      </router-link>

      <!-- 搜索框 -->
      <div class="search-box">
        <el-input
          v-model="localSearchKeyword"
          placeholder="搜索文章..."
          :prefix-icon="Search"
          clearable
          @keyup.enter="emit('search')"
        />
      </div>

      <!-- 右侧操作区 -->
      <div class="nav-actions">
        <!-- 主题切换 -->
        <el-tooltip :content="{ dark: '深色模式', light: '浅色模式', system: '跟随系统' }[settingsStore.theme]">
          <el-button circle @click="handleToggleTheme">
            <el-icon><component :is="themeIcon" /></el-icon>
          </el-button>
        </el-tooltip>

        <!-- 写文章 -->
        <el-button type="primary" @click="handleWriteArticle">
          <el-icon class="mr-sm"><Edit /></el-icon>
          写文章
        </el-button>

        <!-- 已登录显示用户菜单 -->
        <template v-if="userStore.isLoggedIn">
          <el-dropdown trigger="click">
            <div class="user-avatar">
              <el-avatar
                :src="userStore.avatar"
                :size="36"
              />
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="router.push({ name: 'UserProfile', params: { id: userStore.userId } })">
                  <el-icon><User /></el-icon>
                  我的主页
                </el-dropdown-item>
                <el-dropdown-item @click="router.push({ name: 'SettingsProfile' })">
                  <el-icon><Setting /></el-icon>
                  设置
                </el-dropdown-item>
                <el-dropdown-item divided @click="handleLogout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>

        <!-- 未登录显示登录注册 -->
        <template v-else>
          <el-button @click="router.push({ name: 'Login' })">登录</el-button>
          <el-button type="primary" plain @click="router.push({ name: 'Register' })">
            注册
          </el-button>
        </template>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.header-nav {
  height: 100%;
  padding: 0 24px;
  background-color: var(--el-bg-color);
}

.nav-wrapper {
  display: flex;
  align-items: center;
  justify-content: space-between;
  max-width: 1200px;
  height: 100%;
  margin: 0 auto;
}

.logo {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: 600;
  color: var(--el-color-primary);
  text-decoration: none;

  .logo-text {
    background: linear-gradient(90deg, #409eff, #67c23a);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
  }
}

.search-box {
  flex: 1;
  max-width: 400px;
  margin: 0 48px;
}

.nav-actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-avatar {
  cursor: pointer;

  &:hover {
    opacity: 0.8;
  }
}

.mr-sm {
  margin-right: 4px;
}
</style>
