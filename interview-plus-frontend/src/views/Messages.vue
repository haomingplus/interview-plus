<template>
  <div class="messages-page">
    <!-- 页面头部 -->
    <header class="page-header">
      <h1 class="page-title">消息</h1>
    </header>

    <!-- 消息列表 -->
    <div class="message-list">
      <div class="empty-state">
        <el-icon :size="48"><Message /></el-icon>
        <h3>暂无消息</h3>
        <p>当有人给你发送私信时，你会在这里看到</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 消息页面
 */
import { Message } from '@element-plus/icons-vue'
</script>

<style lang="scss" scoped>
.messages-page {
  min-height: 100vh;
}

.message-list {
  min-height: 400px;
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
