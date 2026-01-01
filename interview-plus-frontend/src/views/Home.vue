<script setup lang="ts">
/**
 * 首页组件
 *
 * 展示文章列表、热门标签、推荐作者等
 */
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getArticleList, getHotArticles, getCategoryList } from '@/api/article'
import type { ArticleListItem, Category, PageResult } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'

const router = useRouter()

// 文章列表
const articles = ref<ArticleListItem[]>([])
// 热门文章
const hotArticles = ref<ArticleListItem[]>([])
// 分类列表
const categories = ref<Category[]>([])
// 加载状态
const loading = ref(false)
// 分页信息
const pagination = ref({
  pageNum: 1,
  pageSize: 10,
  total: 0,
})

// 获取文章列表
const fetchArticles = async () => {
  loading.value = true
  try {
    const result = await getArticleList({
      pageNum: pagination.value.pageNum,
      pageSize: pagination.value.pageSize,
    })
    articles.value = result.list
    pagination.value.total = result.total
  } catch (error) {
    console.error('获取文章列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 获取热门文章
const fetchHotArticles = async () => {
  try {
    hotArticles.value = await getHotArticles(5)
  } catch (error) {
    console.error('获取热门文章失败:', error)
  }
}

// 获取分类列表
const fetchCategories = async () => {
  try {
    categories.value = await getCategoryList()
  } catch (error) {
    console.error('获取分类列表失败:', error)
  }
}

// 处理分页变化
const handlePageChange = (page: number) => {
  pagination.value.pageNum = page
  fetchArticles()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

// 跳转到文章详情
const goToArticle = (id: number) => {
  router.push({ name: 'ArticleDetail', params: { id } })
}

// 跳转到分类页面
const goToCategory = (id: number) => {
  router.push({ name: 'Category', params: { id } })
}

// 组件挂载时获取数据
onMounted(() => {
  fetchArticles()
  fetchHotArticles()
  fetchCategories()
})
</script>

<template>
  <div class="home-page">
    <el-row :gutter="24">
      <!-- 左侧主内容区 -->
      <el-col :span="17">
        <!-- 文章列表 -->
        <div class="article-list" v-loading="loading">
          <template v-if="articles.length > 0">
            <ArticleCard
              v-for="article in articles"
              :key="article.id"
              :article="article"
              @click="goToArticle(article.id)"
            />
          </template>
          <el-empty v-else description="暂无文章" />
        </div>

        <!-- 分页 -->
        <div class="pagination-wrapper" v-if="pagination.total > 0">
          <el-pagination
            v-model:current-page="pagination.pageNum"
            :page-size="pagination.pageSize"
            :total="pagination.total"
            layout="prev, pager, next"
            @current-change="handlePageChange"
          />
        </div>
      </el-col>

      <!-- 右侧边栏 -->
      <el-col :span="7">
        <!-- 分类 -->
        <div class="sidebar-card">
          <h3 class="sidebar-title">分类</h3>
          <div class="category-list">
            <div
              v-for="category in categories"
              :key="category.id"
              class="category-item"
              @click="goToCategory(category.id)"
            >
              <span class="category-name">{{ category.name }}</span>
              <span class="category-count">{{ category.articleCount }}</span>
            </div>
          </div>
        </div>

        <!-- 热门文章 -->
        <div class="sidebar-card">
          <h3 class="sidebar-title">热门文章</h3>
          <div class="hot-list">
            <div
              v-for="(article, index) in hotArticles"
              :key="article.id"
              class="hot-item"
              @click="goToArticle(article.id)"
            >
              <span class="hot-index" :class="{ 'top-3': index < 3 }">{{ index + 1 }}</span>
              <span class="hot-title">{{ article.title }}</span>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<style lang="scss" scoped>
.home-page {
  padding: 0;
}

.article-list {
  min-height: 400px;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 24px;
  padding: 16px 0;
}

.sidebar-card {
  padding: 20px;
  margin-bottom: 16px;
  background-color: var(--el-bg-color);
  border-radius: 8px;
}

.sidebar-title {
  margin-bottom: 16px;
  font-size: 16px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.category-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.category-item {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 6px 12px;
  font-size: 14px;
  cursor: pointer;
  background-color: var(--el-fill-color-light);
  border-radius: 4px;
  transition: all 0.3s;

  &:hover {
    color: var(--el-color-primary);
    background-color: var(--el-color-primary-light-9);
  }

  .category-count {
    color: var(--el-text-color-secondary);
    font-size: 12px;
  }
}

.hot-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.hot-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  cursor: pointer;

  &:hover .hot-title {
    color: var(--el-color-primary);
  }

  .hot-index {
    flex-shrink: 0;
    display: flex;
    align-items: center;
    justify-content: center;
    width: 20px;
    height: 20px;
    font-size: 12px;
    font-weight: 600;
    color: var(--el-text-color-secondary);
    background-color: var(--el-fill-color-light);
    border-radius: 4px;

    &.top-3 {
      color: #fff;
      background-color: var(--el-color-primary);
    }
  }

  .hot-title {
    flex: 1;
    font-size: 14px;
    line-height: 1.5;
    color: var(--el-text-color-primary);
    transition: color 0.3s;
    display: -webkit-box;
    -webkit-line-clamp: 2;
    -webkit-box-orient: vertical;
    overflow: hidden;
  }
}
</style>
