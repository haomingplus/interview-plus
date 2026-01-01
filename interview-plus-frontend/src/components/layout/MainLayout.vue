<script setup lang="ts">
/**
 * 主布局组件
 *
 * 包含顶部导航栏、侧边栏（可选）和主内容区域
 */
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { useSettingsStore } from '@/stores/settings'
import HeaderNav from './HeaderNav.vue'

const router = useRouter()
const userStore = useUserStore()
const settingsStore = useSettingsStore()

// 搜索关键词
const searchKeyword = ref('')

// 处理搜索
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({
      name: 'Search',
      query: { q: searchKeyword.value.trim() },
    })
  }
}

// 处理登出
const handleLogout = () => {
  userStore.doLogout()
  router.push({ name: 'Home' })
}
</script>

<template>
  <el-container class="main-layout">
    <!-- 顶部导航 -->
    <el-header class="main-header">
      <HeaderNav
        v-model:searchKeyword="searchKeyword"
        @search="handleSearch"
        @logout="handleLogout"
      />
    </el-header>

    <!-- 主内容区 -->
    <el-main class="main-content">
      <div class="content-wrapper">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </div>
    </el-main>

    <!-- 底部 -->
    <el-footer class="main-footer">
      <div class="footer-content">
        <p>&copy; 2024 Interview Plus. All rights reserved.</p>
        <div class="footer-links">
          <a href="#">关于我们</a>
          <a href="#">隐私政策</a>
          <a href="#">使用条款</a>
        </div>
      </div>
    </el-footer>
  </el-container>
</template>

<style lang="scss" scoped>
.main-layout {
  min-height: 100vh;
  background-color: var(--el-bg-color-page);
}

.main-header {
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  width: 100%;
  height: 60px;
  padding: 0;
  background-color: var(--el-bg-color);
  border-bottom: 1px solid var(--el-border-color-light);
}

.main-content {
  min-height: calc(100vh - 60px - 80px);
  padding-top: 60px;
  background-color: var(--el-bg-color-page);
}

.content-wrapper {
  max-width: 1200px;
  margin: 0 auto;
  padding: 24px 16px;
}

.main-footer {
  height: 80px;
  padding: 0;
  background-color: var(--el-bg-color);
  border-top: 1px solid var(--el-border-color-light);
}

.footer-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  max-width: 1200px;
  height: 100%;
  margin: 0 auto;
  padding: 0 16px;
  color: var(--el-text-color-secondary);
  font-size: 14px;
}

.footer-links {
  display: flex;
  gap: 24px;

  a {
    color: var(--el-text-color-secondary);
    transition: color 0.3s;

    &:hover {
      color: var(--el-color-primary);
    }
  }
}
</style>
