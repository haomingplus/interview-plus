<template>
  <div class="notifications-page">
    <!-- 页面头部 -->
    <header class="page-header">
      <h1 class="page-title">通知</h1>
    </header>

    <!-- Tab切换 -->
    <div class="notification-tabs">
      <button
        class="tab-btn"
        :class="{ active: activeTab === 'all' }"
        @click="activeTab = 'all'"
      >
        全部
      </button>
      <button
        class="tab-btn"
        :class="{ active: activeTab === 'mentions' }"
        @click="activeTab = 'mentions'"
      >
        提及
      </button>
    </div>

    <!-- 通知列表 -->
    <div class="notification-list">
      <div v-if="notifications.length > 0">
        <div
          v-for="notification in notifications"
          :key="notification.id"
          class="notification-item"
          :class="{ unread: !notification.isRead }"
        >
          <div class="notification-icon" :class="notification.type">
            <el-icon v-if="notification.type === 'like'"><Star /></el-icon>
            <el-icon v-else-if="notification.type === 'comment'"><ChatDotSquare /></el-icon>
            <el-icon v-else-if="notification.type === 'follow'"><UserFilled /></el-icon>
            <el-icon v-else><Bell /></el-icon>
          </div>
          <div class="notification-content">
            <el-avatar :src="notification.user?.avatar" :size="32" />
            <div class="notification-text">
              <span class="user-name">{{ notification.user?.nickname }}</span>
              <span class="action-text">{{ notification.content }}</span>
            </div>
          </div>
          <div class="notification-time">{{ formatTime(notification.createdTime) }}</div>
        </div>
      </div>
      <div v-else class="empty-state">
        <el-icon :size="48"><Bell /></el-icon>
        <h3>暂无通知</h3>
        <p>当有人与你互动时，你会收到通知</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 通知页面
 */
import { ref } from 'vue'
import { Star, ChatDotSquare, UserFilled, Bell } from '@element-plus/icons-vue'

// 当前Tab
const activeTab = ref('all')

// 模拟通知数据
const notifications = ref([
  {
    id: 1,
    type: 'like',
    user: { id: 1, nickname: '技术大师', avatar: '' },
    content: '赞了你的文章《Spring Boot 3.0 新特性》',
    createdTime: new Date(Date.now() - 3600000).toISOString(),
    isRead: false,
  },
  {
    id: 2,
    type: 'comment',
    user: { id: 2, nickname: 'Vue 爱好者', avatar: '' },
    content: '评论了你的文章：写得很详细，收藏了！',
    createdTime: new Date(Date.now() - 7200000).toISOString(),
    isRead: false,
  },
  {
    id: 3,
    type: 'follow',
    user: { id: 3, nickname: '数据库专家', avatar: '' },
    content: '关注了你',
    createdTime: new Date(Date.now() - 86400000).toISOString(),
    isRead: true,
  },
])

// 格式化时间
const formatTime = (time: string) => {
  const date = new Date(time)
  const now = new Date()
  const diff = now.getTime() - date.getTime()
  const hours = Math.floor(diff / 3600000)

  if (hours < 1) return '刚刚'
  if (hours < 24) return `${hours}小时前`
  return `${Math.floor(hours / 24)}天前`
}
</script>

<style lang="scss" scoped>
.notifications-page {
  min-height: 100vh;
}

.notification-tabs {
  display: flex;
  border-bottom: 1px solid var(--ip-border-color);
}

.tab-btn {
  flex: 1;
  padding: 16px;
  font-size: 15px;
  font-weight: 500;
  color: var(--ip-text-secondary);
  background: transparent;
  border: none;
  cursor: pointer;
  transition: all 0.2s;
  position: relative;

  &:hover {
    background-color: var(--ip-bg-hover);
  }

  &.active {
    font-weight: 700;
    color: var(--ip-text-primary);

    &::after {
      content: '';
      position: absolute;
      bottom: 0;
      left: 50%;
      transform: translateX(-50%);
      width: 56px;
      height: 4px;
      background-color: #1d9bf0;
      border-radius: 2px;
    }
  }
}

.notification-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  padding: 16px;
  border-bottom: 1px solid var(--ip-border-color);
  cursor: pointer;
  transition: background-color 0.2s;

  &:hover {
    background-color: var(--ip-bg-hover);
  }

  &.unread {
    background-color: rgba(29, 155, 240, 0.05);
  }
}

.notification-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 32px;
  height: 32px;
  border-radius: 50%;

  &.like {
    color: #f91880;
    background-color: rgba(249, 24, 128, 0.1);
  }

  &.comment {
    color: #1d9bf0;
    background-color: rgba(29, 155, 240, 0.1);
  }

  &.follow {
    color: #1d9bf0;
    background-color: rgba(29, 155, 240, 0.1);
  }
}

.notification-content {
  flex: 1;
  display: flex;
  gap: 12px;
  min-width: 0;
}

.notification-text {
  flex: 1;
  font-size: 15px;
  line-height: 1.5;
  color: var(--ip-text-primary);

  .user-name {
    font-weight: 700;
  }

  .action-text {
    color: var(--ip-text-secondary);
  }
}

.notification-time {
  font-size: 13px;
  color: var(--ip-text-secondary);
  flex-shrink: 0;
}

.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
  text-align: center;
  color: var(--ip-text-secondary);

  h3 {
    margin: 16px 0 8px;
    font-size: 17px;
    font-weight: 700;
    color: var(--ip-text-primary);
  }

  p {
    font-size: 15px;
  }
}
</style>
