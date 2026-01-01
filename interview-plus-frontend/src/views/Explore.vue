<template>
  <div class="explore-page">
    <!-- 页面头部 -->
    <header class="page-header">
      <h1 class="page-title">探索</h1>
    </header>

    <!-- 搜索框 -->
    <div class="search-section">
      <div class="twitter-search">
        <el-input
          v-model="searchKeyword"
          placeholder="搜索话题、文章或用户"
          :prefix-icon="Search"
          size="large"
          clearable
          @keyup.enter="handleSearch"
        />
      </div>
    </div>

    <!-- 分类标签 -->
    <div class="category-tabs">
      <button
        v-for="category in categories"
        :key="category.id"
        class="category-tab"
        :class="{ active: activeCategory === category.id }"
        @click="selectCategory(category.id)"
      >
        {{ category.name }}
      </button>
    </div>

    <!-- 热门话题 -->
    <div class="trending-section">
      <h2 class="section-title">热门话题</h2>
      <div class="trending-list">
        <div
          v-for="(topic, index) in trendingTopics"
          :key="index"
          class="trending-item"
          @click="searchTopic(topic.name)"
        >
          <div class="trending-rank">{{ index + 1 }}</div>
          <div class="trending-content">
            <div class="trending-category">{{ topic.category }}</div>
            <div class="trending-name">{{ topic.name }}</div>
            <div class="trending-count">{{ topic.count }} 篇文章</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 热门文章 -->
    <div class="articles-section">
      <h2 class="section-title">热门文章</h2>
      <div class="article-list" v-loading="loading">
        <ArticleCard
          v-for="article in articles"
          :key="article.id"
          :article="article"
        />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 探索页面 - Twitter/X 风格
 */
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search } from '@element-plus/icons-vue'
import { getHotArticles, getCategoryList } from '@/api/article'
import type { ArticleListItem, Category } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'

const router = useRouter()

// 搜索关键词
const searchKeyword = ref('')
// 当前选中的分类
const activeCategory = ref<number | null>(null)
// 分类列表
const categories = ref<Category[]>([])
// 热门文章
const articles = ref<ArticleListItem[]>([])
// 加载状态
const loading = ref(false)

// 热门话题
const trendingTopics = ref([
  { category: '后端开发', name: 'Spring Boot 面试题', count: 128 },
  { category: '前端开发', name: 'Vue3 组合式 API', count: 96 },
  { category: '数据库', name: 'MySQL 索引优化', count: 85 },
  { category: '算法', name: 'LeetCode 热题 HOT 100', count: 234 },
  { category: '系统设计', name: '分布式系统设计', count: 67 },
  { category: '微服务', name: '微服务架构实践', count: 58 },
  { category: '云原生', name: 'Kubernetes 入门', count: 89 },
  { category: '面试', name: '2024年Java面试指南', count: 312 },
])

// 获取分类
const fetchCategories = async () => {
  try {
    categories.value = await getCategoryList()
  } catch (error) {
    categories.value = [
      { id: 1, name: 'Java', slug: 'java', articleCount: 128 },
      { id: 2, name: 'Python', slug: 'python', articleCount: 96 },
      { id: 3, name: 'JavaScript', slug: 'js', articleCount: 85 },
      { id: 4, name: '算法', slug: 'algorithm', articleCount: 234 },
      { id: 5, name: '数据库', slug: 'database', articleCount: 156 },
    ] as Category[]
  }
}

// 获取热门文章
const fetchHotArticles = async () => {
  loading.value = true
  try {
    articles.value = await getHotArticles(10)
  } catch (error) {
    console.error('获取热门文章失败:', error)
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({ name: 'Search', query: { keyword: searchKeyword.value.trim() } })
  }
}

// 搜索话题
const searchTopic = (topic: string) => {
  router.push({ name: 'Search', query: { keyword: topic } })
}

// 选择分类
const selectCategory = (id: number) => {
  activeCategory.value = id
  router.push({ name: 'Category', params: { id } })
}

onMounted(() => {
  fetchCategories()
  fetchHotArticles()
})
</script>

<style lang="scss" scoped>
.explore-page {
  min-height: 100vh;
}

.search-section {
  padding: 12px 16px;
  border-bottom: 1px solid var(--ip-border-color);
}

.category-tabs {
  display: flex;
  gap: 4px;
  padding: 12px 16px;
  overflow-x: auto;
  border-bottom: 1px solid var(--ip-border-color);

  &::-webkit-scrollbar {
    display: none;
  }
}

.category-tab {
  flex-shrink: 0;
  padding: 8px 16px;
  font-size: 14px;
  font-weight: 500;
  color: var(--ip-text-primary);
  background-color: transparent;
  border: 1px solid var(--ip-border-color);
  border-radius: 9999px;
  cursor: pointer;
  transition: all 0.2s;

  &:hover {
    background-color: var(--ip-bg-hover);
  }

  &.active {
    color: #fff;
    background-color: #1d9bf0;
    border-color: #1d9bf0;
  }
}

.section-title {
  padding: 12px 16px;
  font-size: 20px;
  font-weight: 800;
  color: var(--ip-text-primary);
  border-bottom: 1px solid var(--ip-border-color);
}

.trending-section {
  border-bottom: 1px solid var(--ip-border-color);
}

.trending-list {
  display: flex;
  flex-direction: column;
}

.trending-item {
  display: flex;
  gap: 12px;
  padding: 12px 16px;
  cursor: pointer;
  transition: background-color 0.2s;

  &:hover {
    background-color: var(--ip-bg-hover);
  }

  .trending-rank {
    display: flex;
    align-items: center;
    justify-content: center;
    width: 24px;
    height: 24px;
    font-size: 15px;
    font-weight: 700;
    color: var(--ip-text-secondary);
  }

  .trending-content {
    flex: 1;
  }

  .trending-category {
    font-size: 13px;
    color: var(--ip-text-secondary);
  }

  .trending-name {
    font-size: 15px;
    font-weight: 700;
    color: var(--ip-text-primary);
    margin: 2px 0;
  }

  .trending-count {
    font-size: 13px;
    color: var(--ip-text-secondary);
  }
}

.articles-section {
  border-bottom: 1px solid var(--ip-border-color);
}

.article-list {
  min-height: 200px;
}
</style>
