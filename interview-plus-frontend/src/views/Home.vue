<template>
  <div class="home-page">
    <!-- 页面头部 -->
    <header class="page-header">
      <h1 class="page-title">首页</h1>
    </header>

    <!-- Tab切换 -->
    <div class="feed-tabs">
      <button
        class="tab-btn"
        :class="{ active: activeTab === 'for-you' }"
        @click="activeTab = 'for-you'"
      >
        推荐
      </button>
      <button
        class="tab-btn"
        :class="{ active: activeTab === 'following' }"
        @click="activeTab = 'following'"
      >
        最新
      </button>
    </div>

    <!-- 文章列表 -->
    <div class="article-feed" v-loading="loading">
      <template v-if="articles.length > 0">
        <ArticleCard
          v-for="article in articles"
          :key="article.id"
          :article="article"
        />
      </template>

      <div v-else-if="!loading" class="empty-state">
        <div class="empty-icon">
          <el-icon :size="48"><Document /></el-icon>
        </div>
        <h3>暂无文章</h3>
        <p>快来发布第一篇文章吧！</p>
      </div>
    </div>

    <!-- 加载更多 -->
    <div class="load-more" v-if="hasMore && !loading && articles.length > 0">
      <button class="load-more-btn" @click="loadMore">
        加载更多
      </button>
    </div>

    <!-- 加载状态 -->
    <div class="loading-indicator" v-if="loadingMore">
      <el-icon class="is-loading"><Loading /></el-icon>
      <span>加载中...</span>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 首页组件 - Twitter/X 风格
 *
 * 展示文章流，类似于 Twitter 的 Timeline
 */
import { ref, onMounted, watch } from 'vue'
import { getArticleList } from '@/api/article'
import type { ArticleListItem } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'
import { Document, Loading } from '@element-plus/icons-vue'

// 当前激活的Tab
const activeTab = ref('for-you')

// 文章列表
const articles = ref<ArticleListItem[]>([])

// 加载状态
const loading = ref(false)
const loadingMore = ref(false)

// 分页
const pagination = ref({
  pageNum: 1,
  pageSize: 20,
  total: 0,
})

// 是否还有更多
const hasMore = ref(true)

/**
 * 获取文章列表
 */
const fetchArticles = async (append = false) => {
  if (append) {
    loadingMore.value = true
  } else {
    loading.value = true
    pagination.value.pageNum = 1
  }

  try {
    const result = await getArticleList({
      pageNum: pagination.value.pageNum,
      pageSize: pagination.value.pageSize,
      sortBy: activeTab.value === 'following' ? 'createdTime' : 'viewCount',
    })

    if (append) {
      articles.value.push(...result.list)
    } else {
      articles.value = result.list
    }

    pagination.value.total = result.total
    hasMore.value = articles.value.length < result.total
  } catch (error) {
    console.error('获取文章失败:', error)
    // 使用模拟数据进行展示
    if (!append) {
      articles.value = generateMockArticles()
      hasMore.value = false
    }
  } finally {
    loading.value = false
    loadingMore.value = false
  }
}

/**
 * 生成模拟数据
 */
const generateMockArticles = (): ArticleListItem[] => {
  return [
    {
      id: 1,
      title: 'Spring Boot 3.0 新特性详解：GraalVM 原生镜像支持',
      summary: '深入探讨 Spring Boot 3.0 带来的重大更新，包括对 GraalVM 原生镜像的支持、Jakarta EE 9+ 的迁移、以及新的 Observability 功能。',
      author: { id: 1, username: 'techmaster', nickname: '技术大师', avatar: '' },
      category: { id: 1, name: 'Spring Boot' },
      tags: [{ id: 1, name: 'Java', color: '#f89820' }, { id: 2, name: 'Spring', color: '#6db33f' }],
      viewCount: 12580,
      likeCount: 856,
      commentCount: 128,
      publishedTime: new Date(Date.now() - 3600000).toISOString(),
      isTop: true,
      wordCount: 3500,
      readTime: 12,
      articleType: 1,
      articleTypeName: '原创',
    },
    {
      id: 2,
      title: 'Vue 3 组合式 API 最佳实践指南',
      summary: '本文将详细介绍 Vue 3 Composition API 的使用技巧，包括 setup 语法糖、响应式原理、以及如何组织大型项目的代码结构。',
      author: { id: 2, username: 'vuefan', nickname: 'Vue 爱好者', avatar: '' },
      category: { id: 2, name: 'Vue.js' },
      tags: [{ id: 3, name: 'Vue3', color: '#42b883' }, { id: 4, name: 'TypeScript', color: '#3178c6' }],
      viewCount: 8920,
      likeCount: 623,
      commentCount: 89,
      publishedTime: new Date(Date.now() - 7200000).toISOString(),
      isTop: false,
      wordCount: 2800,
      readTime: 10,
      articleType: 1,
      articleTypeName: '原创',
    },
    {
      id: 3,
      title: 'MySQL 索引优化：从原理到实践',
      summary: '深入理解 MySQL 索引的底层原理（B+ 树），掌握索引优化的核心技巧，通过真实案例讲解如何设计高效的索引策略。',
      author: { id: 3, username: 'dbexpert', nickname: '数据库专家', avatar: '' },
      category: { id: 3, name: 'MySQL' },
      tags: [{ id: 5, name: 'MySQL', color: '#4479a1' }, { id: 6, name: '性能优化', color: '#e535ab' }],
      viewCount: 15680,
      likeCount: 1024,
      commentCount: 156,
      publishedTime: new Date(Date.now() - 86400000).toISOString(),
      isTop: false,
      wordCount: 4200,
      readTime: 15,
      articleType: 1,
      articleTypeName: '原创',
    },
    {
      id: 4,
      title: 'Redis 分布式锁的正确打开方式',
      summary: '分析常见的 Redis 分布式锁实现方案的优缺点，包括 SETNX、Redisson 和 RedLock，以及如何处理锁续期和释放问题。',
      author: { id: 4, username: 'cacheking', nickname: '缓存之王', avatar: '' },
      category: { id: 4, name: 'Redis' },
      tags: [{ id: 7, name: 'Redis', color: '#dc382d' }, { id: 8, name: '分布式', color: '#764abc' }],
      viewCount: 11230,
      likeCount: 789,
      commentCount: 112,
      publishedTime: new Date(Date.now() - 172800000).toISOString(),
      isTop: false,
      wordCount: 3100,
      readTime: 11,
      articleType: 1,
      articleTypeName: '原创',
    },
    {
      id: 5,
      title: 'LeetCode 高频算法题 TOP 50 解析',
      summary: '精选 LeetCode 面试高频算法题，涵盖数组、链表、树、动态规划等核心考点，每道题都有详细的思路分析和代码实现。',
      author: { id: 5, username: 'algolover', nickname: '算法达人', avatar: '' },
      category: { id: 5, name: '算法' },
      tags: [{ id: 9, name: 'LeetCode', color: '#ffa116' }, { id: 10, name: '面试', color: '#2d8cf0' }],
      viewCount: 25680,
      likeCount: 2048,
      commentCount: 324,
      publishedTime: new Date(Date.now() - 259200000).toISOString(),
      isTop: false,
      wordCount: 8500,
      readTime: 30,
      articleType: 1,
      articleTypeName: '原创',
    },
  ]
}

/**
 * 加载更多
 */
const loadMore = () => {
  pagination.value.pageNum++
  fetchArticles(true)
}

// 监听 Tab 切换
watch(activeTab, () => {
  fetchArticles()
})

// 组件挂载时获取数据
onMounted(() => {
  fetchArticles()
})
</script>

<style lang="scss" scoped>
.home-page {
  min-height: 100vh;
}

.feed-tabs {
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

.article-feed {
  min-height: 400px;
}

.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
  text-align: center;

  .empty-icon {
    margin-bottom: 16px;
    color: var(--ip-text-secondary);
  }

  h3 {
    margin-bottom: 8px;
    font-size: 17px;
    font-weight: 700;
    color: var(--ip-text-primary);
  }

  p {
    font-size: 15px;
    color: var(--ip-text-secondary);
  }
}

.load-more {
  display: flex;
  justify-content: center;
  padding: 16px;
  border-top: 1px solid var(--ip-border-color);
}

.load-more-btn {
  padding: 8px 24px;
  font-size: 15px;
  font-weight: 500;
  color: #1d9bf0;
  background: transparent;
  border: none;
  cursor: pointer;
  transition: all 0.2s;

  &:hover {
    text-decoration: underline;
  }
}

.loading-indicator {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 20px;
  color: var(--ip-text-secondary);

  .is-loading {
    animation: rotating 1s linear infinite;
  }
}

@keyframes rotating {
  from {
    transform: rotate(0deg);
  }
  to {
    transform: rotate(360deg);
  }
}
</style>
