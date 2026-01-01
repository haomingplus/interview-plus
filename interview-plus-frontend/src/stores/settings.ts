/**
 * 设置状态管理
 *
 * 管理用户偏好设置，如主题、语言等
 */
import { defineStore } from 'pinia'
import { ref } from 'vue'

// 主题类型
export type ThemeType = 'dark' | 'light' | 'system'

export const useSettingsStore = defineStore(
  'settings',
  () => {
    // 主题设置，默认深色
    const theme = ref<ThemeType>('dark')

    // 语言设置
    const language = ref<string>('zh-CN')

    // 侧边栏是否折叠
    const sidebarCollapsed = ref<boolean>(false)

    /**
     * 设置主题
     * @param value 主题值
     */
    function setTheme(value: ThemeType): void {
      theme.value = value
    }

    /**
     * 切换主题
     */
    function toggleTheme(): void {
      if (theme.value === 'dark') {
        theme.value = 'light'
      } else if (theme.value === 'light') {
        theme.value = 'system'
      } else {
        theme.value = 'dark'
      }
    }

    /**
     * 设置语言
     * @param value 语言代码
     */
    function setLanguage(value: string): void {
      language.value = value
    }

    /**
     * 切换侧边栏
     */
    function toggleSidebar(): void {
      sidebarCollapsed.value = !sidebarCollapsed.value
    }

    return {
      theme,
      language,
      sidebarCollapsed,
      setTheme,
      toggleTheme,
      setLanguage,
      toggleSidebar,
    }
  },
  {
    // 持久化配置
    persist: {
      key: 'interview-plus-settings',
      storage: localStorage,
    },
  }
)
