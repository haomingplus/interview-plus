<template>
  <div class="bookmarks-page">
    <!-- 页面头部 -->
    <header class="page-header">
      <div class="header-content">
        <h1 class="page-title">收藏</h1>
        <p class="page-subtitle">@{{ userStore.username }}</p>
      </div>
    </header>

    <!-- 收藏列表 -->
    <div class="bookmark-list" v-loading="loading">
      <template v-if="bookmarks.length > 0">
        <ArticleCard
          v-for="article in bookmarks"
          :key="article.id"
          :article="article"
        />
      </template>
      <div v-else-if="!loading" class="empty-state">
        <el-icon :size="48"><Star /></el-icon>
        <h3>暂无收藏</h3>
        <p>收藏的文章将会显示在这里</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 收藏页面
 */
import { ref, onMounted } from 'vue'
import { Star } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import type { ArticleListItem } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'

const userStore = useUserStore()

// 收藏列表
const bookmarks = ref<ArticleListItem[]>([])
// 加载状态
const loading = ref(false)

// 获取收藏列表
const fetchBookmarks = async () => {
  loading.value = true
  try {
    // TODO: 调用获取收藏列表接口
    bookmarks.value = []
  } catch (error) {
    console.error('获取收藏列表失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchBookmarks()
})
</script>

<style lang="scss" scoped>
.bookmarks-page {
  min-height: 100vh;
}

.page-header {
  .header-content {
    display: flex;
    flex-direction: column;
  }

  .page-subtitle {
    font-size: 13px;
    color: var(--ip-text-secondary);
    margin-top: 2px;
  }
}

.bookmark-list {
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
