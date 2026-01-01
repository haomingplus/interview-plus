<template>
  <div class="twitter-layout">
    <!-- 左侧导航栏 -->
    <aside class="twitter-sidebar-left">
      <SidebarNav />
    </aside>

    <!-- 中间主内容区 -->
    <main class="twitter-main">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>

    <!-- 右侧边栏 -->
    <aside class="twitter-sidebar-right">
      <SidebarRight />
    </aside>
  </div>
</template>

<script setup lang="ts">
/**
 * 应用主布局组件 - Twitter/X 三栏布局
 *
 * 左侧：导航菜单
 * 中间：主内容区
 * 右侧：搜索、趋势、推荐
 */
import SidebarNav from './SidebarNav.vue'
import SidebarRight from './SidebarRight.vue'
</script>

<style lang="scss" scoped>
// 样式已在全局 index.scss 中定义
</style>
