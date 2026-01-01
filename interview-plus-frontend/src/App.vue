<script setup lang="ts">
/**
 * 根组件
 *
 * 负责应用的整体布局和主题切换
 */
import { computed, onMounted, watch } from 'vue'
import { useSettingsStore } from '@/stores/settings'

// 获取设置状态
const settingsStore = useSettingsStore()

// 计算当前是否为深色主题
const isDark = computed(() => {
  if (settingsStore.theme === 'system') {
    return window.matchMedia('(prefers-color-scheme: dark)').matches
  }
  return settingsStore.theme === 'dark'
})

// 应用主题
const applyTheme = () => {
  if (isDark.value) {
    document.documentElement.classList.add('dark')
  } else {
    document.documentElement.classList.remove('dark')
  }
}

// 监听主题变化
watch(isDark, applyTheme)

// 组件挂载时应用主题
onMounted(() => {
  applyTheme()

  // 监听系统主题变化
  window.matchMedia('(prefers-color-scheme: dark)').addEventListener('change', () => {
    if (settingsStore.theme === 'system') {
      applyTheme()
    }
  })
})
</script>

<template>
  <el-config-provider>
    <router-view />
  </el-config-provider>
</template>

<style lang="scss">
/* 根元素样式 */
#app {
  width: 100%;
  min-height: 100vh;
}
</style>
