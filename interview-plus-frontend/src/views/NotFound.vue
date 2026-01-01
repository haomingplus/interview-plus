<template>
  <div class="not-found-container">
    <div class="not-found-content">
      <!-- 404 动画图形 -->
      <div class="error-graphic">
        <div class="number">4</div>
        <div class="gear-container">
          <el-icon class="gear gear-large" :size="80">
            <Setting />
          </el-icon>
          <el-icon class="gear gear-small" :size="40">
            <Setting />
          </el-icon>
        </div>
        <div class="number">4</div>
      </div>

      <!-- 错误信息 -->
      <h1 class="error-title">页面未找到</h1>
      <p class="error-description">
        抱歉，您访问的页面不存在或已被移除。
      </p>

      <!-- 操作按钮 -->
      <div class="action-buttons">
        <el-button type="primary" size="large" @click="goHome">
          <el-icon><HomeFilled /></el-icon>
          返回首页
        </el-button>
        <el-button size="large" @click="goBack">
          <el-icon><Back /></el-icon>
          返回上页
        </el-button>
      </div>

      <!-- 搜索建议 -->
      <div class="search-suggestion">
        <p>或者尝试搜索您想要的内容：</p>
        <div class="search-box">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索面试题..."
            size="large"
            @keyup.enter="handleSearch"
          >
            <template #append>
              <el-button @click="handleSearch">
                <el-icon><Search /></el-icon>
              </el-button>
            </template>
          </el-input>
        </div>
      </div>

      <!-- 热门推荐 -->
      <div class="hot-topics">
        <p>热门话题：</p>
        <div class="topic-tags">
          <el-tag
            v-for="topic in hotTopics"
            :key="topic"
            class="topic-tag"
            @click="searchTopic(topic)"
          >
            {{ topic }}
          </el-tag>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 404 页面未找到组件
 * 当用户访问不存在的路由时显示
 */
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { HomeFilled, Back, Search, Setting } from '@element-plus/icons-vue'

const router = useRouter()

// 搜索关键词
const searchKeyword = ref('')

// 热门话题列表
const hotTopics = [
  'Java基础',
  'Spring Boot',
  'MySQL',
  'Redis',
  'Vue3',
  '算法',
  '系统设计',
  '微服务'
]

/**
 * 返回首页
 */
const goHome = () => {
  router.push('/')
}

/**
 * 返回上一页
 */
const goBack = () => {
  router.back()
}

/**
 * 执行搜索
 */
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({
      path: '/search',
      query: { keyword: searchKeyword.value.trim() }
    })
  }
}

/**
 * 搜索指定话题
 */
const searchTopic = (topic: string) => {
  router.push({
    path: '/search',
    query: { keyword: topic }
  })
}
</script>

<style lang="scss" scoped>
.not-found-container {
  min-height: calc(100vh - 120px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px 20px;
}

.not-found-content {
  text-align: center;
  max-width: 600px;
}

/* 404 动画图形 */
.error-graphic {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 40px;

  .number {
    font-size: 120px;
    font-weight: 700;
    color: var(--el-color-primary);
    line-height: 1;
    text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1);
  }

  .gear-container {
    position: relative;
    width: 100px;
    height: 120px;
    margin: 0 10px;
  }

  .gear {
    position: absolute;
    color: var(--el-color-primary-light-3);
  }

  .gear-large {
    top: 10px;
    left: 10px;
    animation: rotate-clockwise 4s linear infinite;
  }

  .gear-small {
    bottom: 20px;
    right: 5px;
    animation: rotate-counter-clockwise 3s linear infinite;
  }
}

@keyframes rotate-clockwise {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}

@keyframes rotate-counter-clockwise {
  from {
    transform: rotate(360deg);
  }
  to {
    transform: rotate(0deg);
  }
}

/* 错误信息 */
.error-title {
  font-size: 28px;
  font-weight: 600;
  color: var(--el-text-color-primary);
  margin-bottom: 16px;
}

.error-description {
  font-size: 16px;
  color: var(--el-text-color-secondary);
  margin-bottom: 32px;
}

/* 操作按钮 */
.action-buttons {
  display: flex;
  justify-content: center;
  gap: 16px;
  margin-bottom: 48px;

  .el-button {
    min-width: 140px;
  }
}

/* 搜索建议 */
.search-suggestion {
  margin-bottom: 32px;

  p {
    font-size: 14px;
    color: var(--el-text-color-secondary);
    margin-bottom: 16px;
  }

  .search-box {
    max-width: 400px;
    margin: 0 auto;
  }
}

/* 热门话题 */
.hot-topics {
  p {
    font-size: 14px;
    color: var(--el-text-color-secondary);
    margin-bottom: 16px;
  }

  .topic-tags {
    display: flex;
    flex-wrap: wrap;
    justify-content: center;
    gap: 12px;
  }

  .topic-tag {
    cursor: pointer;
    transition: all 0.3s;

    &:hover {
      transform: scale(1.05);
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    }
  }
}

/* 响应式适配 */
@media (max-width: 768px) {
  .error-graphic {
    .number {
      font-size: 80px;
    }

    .gear-container {
      width: 60px;
      height: 80px;
    }

    .gear-large {
      :deep(svg) {
        width: 50px !important;
        height: 50px !important;
      }
    }

    .gear-small {
      :deep(svg) {
        width: 25px !important;
        height: 25px !important;
      }
    }
  }

  .error-title {
    font-size: 24px;
  }

  .action-buttons {
    flex-direction: column;
    align-items: center;

    .el-button {
      width: 100%;
      max-width: 200px;
    }
  }
}
</style>
