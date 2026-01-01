<script setup lang="ts">
/**
 * 设置页面布局
 */
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()

const menuItems = [
  { path: '/settings', name: 'SettingsProfile', label: '个人资料', icon: 'User' },
  { path: '/settings/account', name: 'SettingsAccount', label: '账号设置', icon: 'Lock' },
  { path: '/settings/preference', name: 'SettingsPreference', label: '偏好设置', icon: 'Setting' },
]
</script>

<template>
  <div class="settings-layout">
    <el-row :gutter="24">
      <el-col :span="5">
        <div class="settings-menu">
          <h2 class="menu-title">设置</h2>
          <el-menu :default-active="route.name as string" router>
            <el-menu-item v-for="item in menuItems" :key="item.name" :index="item.name" :route="{ name: item.name }">
              <el-icon><component :is="item.icon" /></el-icon>
              <span>{{ item.label }}</span>
            </el-menu-item>
          </el-menu>
        </div>
      </el-col>
      <el-col :span="19">
        <div class="settings-content">
          <router-view />
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<style lang="scss" scoped>
.settings-layout { padding: 0; }
.settings-menu { background-color: var(--el-bg-color); border-radius: 8px; padding: 20px; }
.menu-title { font-size: 20px; font-weight: 600; margin-bottom: 20px; padding-left: 12px; }
.settings-content { background-color: var(--el-bg-color); border-radius: 8px; padding: 32px; min-height: 500px; }
</style>
