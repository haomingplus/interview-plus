<script setup lang="ts">
/**
 * 偏好设置
 */
import { useSettingsStore, type ThemeType } from '@/stores/settings'
import { ElMessage } from 'element-plus'

const settingsStore = useSettingsStore()

const themeOptions = [
  { value: 'dark', label: '深色模式', icon: 'Moon' },
  { value: 'light', label: '浅色模式', icon: 'Sunny' },
  { value: 'system', label: '跟随系统', icon: 'Monitor' },
]

const handleThemeChange = (value: ThemeType) => {
  settingsStore.setTheme(value)
  ElMessage.success('主题已切换')
}
</script>

<template>
  <div class="preference-settings">
    <h2 class="settings-title">偏好设置</h2>

    <div class="settings-section">
      <h3 class="section-title">主题设置</h3>
      <p class="section-desc">选择你喜欢的界面主题</p>
      <div class="theme-options">
        <div
          v-for="option in themeOptions"
          :key="option.value"
          class="theme-option"
          :class="{ active: settingsStore.theme === option.value }"
          @click="handleThemeChange(option.value as ThemeType)"
        >
          <el-icon :size="32"><component :is="option.icon" /></el-icon>
          <span>{{ option.label }}</span>
        </div>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.settings-title { font-size: 20px; font-weight: 600; margin-bottom: 24px; padding-bottom: 16px; border-bottom: 1px solid var(--el-border-color-light); }
.settings-section { margin-bottom: 32px; }
.section-title { font-size: 16px; font-weight: 600; margin-bottom: 8px; }
.section-desc { font-size: 14px; color: var(--el-text-color-secondary); margin-bottom: 16px; }
.theme-options { display: flex; gap: 16px; }
.theme-option {
  display: flex; flex-direction: column; align-items: center; gap: 8px;
  padding: 20px 32px; border: 2px solid var(--el-border-color); border-radius: 8px;
  cursor: pointer; transition: all 0.3s;
  &:hover { border-color: var(--el-color-primary-light-3); }
  &.active { border-color: var(--el-color-primary); background-color: var(--el-color-primary-light-9); }
}
</style>
