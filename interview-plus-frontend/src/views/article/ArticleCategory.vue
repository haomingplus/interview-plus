<script setup lang="ts">
/**
 * 分类文章页面
 */
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getCategoryArticles } from '@/api/article'
import type { ArticleListItem } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'

const route = useRoute()
const router = useRouter()

const categoryId = computed(() => Number(route.params.id))
const articles = ref<ArticleListItem[]>([])
const loading = ref(false)
const pagination = ref({ pageNum: 1, pageSize: 10, total: 0 })

const fetchArticles = async () => {
  loading.value = true
  try {
    const result = await getCategoryArticles(categoryId.value, pagination.value.pageNum, pagination.value.pageSize)
    articles.value = result.list
    pagination.value.total = result.total
  } catch (error) {
    console.error('获取分类文章失败:', error)
  } finally {
    loading.value = false
  }
}

const handlePageChange = (page: number) => {
  pagination.value.pageNum = page
  fetchArticles()
}

const goToArticle = (id: number) => {
  router.push({ name: 'ArticleDetail', params: { id } })
}

watch(categoryId, () => {
  pagination.value.pageNum = 1
  fetchArticles()
})

onMounted(() => fetchArticles())
</script>

<template>
  <div class="category-page">
    <div class="article-list" v-loading="loading">
      <template v-if="articles.length > 0">
        <ArticleCard v-for="article in articles" :key="article.id" :article="article" @click="goToArticle(article.id)" />
      </template>
      <el-empty v-else-if="!loading" description="该分类下暂无文章" />
    </div>

    <div class="pagination-wrapper" v-if="pagination.total > 0">
      <el-pagination v-model:current-page="pagination.pageNum" :page-size="pagination.pageSize" :total="pagination.total" layout="prev, pager, next" @current-change="handlePageChange" />
    </div>
  </div>
</template>

<style lang="scss" scoped>
.category-page { padding: 0; }
.article-list { min-height: 400px; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 24px; padding: 16px 0; }
</style>
