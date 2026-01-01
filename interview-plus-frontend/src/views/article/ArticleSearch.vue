<script setup lang="ts">
/**
 * 文章搜索页面
 */
import { ref, watch, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { searchArticles } from '@/api/article'
import type { ArticleListItem, PageResult } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'

const route = useRoute()
const router = useRouter()

const keyword = ref('')
const articles = ref<ArticleListItem[]>([])
const loading = ref(false)
const pagination = ref({ pageNum: 1, pageSize: 10, total: 0 })

const fetchSearchResults = async () => {
  if (!keyword.value.trim()) return

  loading.value = true
  try {
    const result = await searchArticles(keyword.value, pagination.value.pageNum, pagination.value.pageSize)
    articles.value = result.list
    pagination.value.total = result.total
  } catch (error) {
    console.error('搜索失败:', error)
  } finally {
    loading.value = false
  }
}

const handlePageChange = (page: number) => {
  pagination.value.pageNum = page
  fetchSearchResults()
}

const goToArticle = (id: number) => {
  router.push({ name: 'ArticleDetail', params: { id } })
}

watch(() => route.query.q, (newVal) => {
  if (newVal) {
    keyword.value = newVal as string
    pagination.value.pageNum = 1
    fetchSearchResults()
  }
}, { immediate: true })

onMounted(() => {
  if (route.query.q) {
    keyword.value = route.query.q as string
    fetchSearchResults()
  }
})
</script>

<template>
  <div class="search-page">
    <div class="search-header">
      <h1>搜索结果</h1>
      <p v-if="keyword">关键词: "{{ keyword }}" - 共 {{ pagination.total }} 条结果</p>
    </div>

    <div class="search-results" v-loading="loading">
      <template v-if="articles.length > 0">
        <ArticleCard v-for="article in articles" :key="article.id" :article="article" @click="goToArticle(article.id)" />
      </template>
      <el-empty v-else-if="!loading" description="没有找到相关文章" />
    </div>

    <div class="pagination-wrapper" v-if="pagination.total > 0">
      <el-pagination v-model:current-page="pagination.pageNum" :page-size="pagination.pageSize" :total="pagination.total" layout="prev, pager, next" @current-change="handlePageChange" />
    </div>
  </div>
</template>

<style lang="scss" scoped>
.search-page { padding: 0; }
.search-header { margin-bottom: 24px; h1 { font-size: 24px; margin-bottom: 8px; } p { color: var(--el-text-color-secondary); } }
.search-results { min-height: 400px; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 24px; padding: 16px 0; }
</style>
