<script setup lang="ts">
/**
 * 用户主页
 */
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { get } from '@/utils/request'
import { getUserArticles } from '@/api/article'
import type { UserInfo } from '@/types/user'
import type { ArticleListItem } from '@/types/article'
import ArticleCard from '@/components/article/ArticleCard.vue'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const userId = computed(() => Number(route.params.id))
const isOwnProfile = computed(() => userStore.userId === userId.value)

const user = ref<UserInfo | null>(null)
const articles = ref<ArticleListItem[]>([])
const loading = ref(false)
const articleLoading = ref(false)
const activeTab = ref('articles')
const pagination = ref({ pageNum: 1, pageSize: 10, total: 0 })

const fetchUser = async () => {
  loading.value = true
  try {
    user.value = await get(`/users/${userId.value}`)
  } catch (error) {
    console.error('获取用户信息失败:', error)
  } finally {
    loading.value = false
  }
}

const fetchArticles = async () => {
  articleLoading.value = true
  try {
    const result = await getUserArticles(userId.value, undefined, pagination.value.pageNum, pagination.value.pageSize)
    articles.value = result.list
    pagination.value.total = result.total
  } catch (error) {
    console.error('获取用户文章失败:', error)
  } finally {
    articleLoading.value = false
  }
}

const goToArticle = (id: number) => {
  router.push({ name: 'ArticleDetail', params: { id } })
}

const handlePageChange = (page: number) => {
  pagination.value.pageNum = page
  fetchArticles()
}

watch(userId, () => {
  fetchUser()
  fetchArticles()
})

onMounted(() => {
  fetchUser()
  fetchArticles()
})
</script>

<template>
  <div class="user-profile" v-loading="loading">
    <template v-if="user">
      <!-- 用户信息卡片 -->
      <div class="profile-header">
        <div class="user-info">
          <el-avatar :src="user.avatar" :size="100" />
          <div class="user-detail">
            <h1 class="username">{{ user.nickname || user.username }}</h1>
            <p class="bio">{{ user.bio || '这个人很懒，什么都没写' }}</p>
            <div class="user-meta">
              <span v-if="user.company"><el-icon><OfficeBuilding /></el-icon> {{ user.company }}</span>
              <span v-if="user.position"><el-icon><Briefcase /></el-icon> {{ user.position }}</span>
              <span v-if="user.location"><el-icon><Location /></el-icon> {{ user.location }}</span>
            </div>
          </div>
        </div>

        <div class="user-stats">
          <div class="stat-item">
            <span class="stat-value">{{ user.articleCount }}</span>
            <span class="stat-label">文章</span>
          </div>
          <div class="stat-item">
            <span class="stat-value">{{ user.followerCount }}</span>
            <span class="stat-label">粉丝</span>
          </div>
          <div class="stat-item">
            <span class="stat-value">{{ user.followingCount }}</span>
            <span class="stat-label">关注</span>
          </div>
          <div class="stat-item">
            <span class="stat-value">{{ user.likeCount }}</span>
            <span class="stat-label">获赞</span>
          </div>
        </div>

        <div class="profile-actions" v-if="isOwnProfile">
          <el-button @click="router.push({ name: 'SettingsProfile' })">编辑资料</el-button>
        </div>
      </div>

      <!-- 内容区 -->
      <div class="profile-content">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="文章" name="articles">
            <div class="article-list" v-loading="articleLoading">
              <template v-if="articles.length > 0">
                <ArticleCard v-for="article in articles" :key="article.id" :article="article" @click="goToArticle(article.id)" />
              </template>
              <el-empty v-else description="暂无文章" />
            </div>

            <div class="pagination-wrapper" v-if="pagination.total > 0">
              <el-pagination v-model:current-page="pagination.pageNum" :page-size="pagination.pageSize" :total="pagination.total" layout="prev, pager, next" @current-change="handlePageChange" />
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </template>
  </div>
</template>

<style lang="scss" scoped>
.user-profile { padding: 0; }

.profile-header {
  padding: 32px;
  margin-bottom: 24px;
  background-color: var(--el-bg-color);
  border-radius: 8px;
}

.user-info {
  display: flex;
  gap: 24px;
  margin-bottom: 24px;
}

.user-detail {
  .username { font-size: 28px; font-weight: 700; margin-bottom: 8px; }
  .bio { font-size: 14px; color: var(--el-text-color-secondary); margin-bottom: 12px; }
  .user-meta { display: flex; gap: 16px; font-size: 14px; color: var(--el-text-color-secondary);
    span { display: flex; align-items: center; gap: 4px; }
  }
}

.user-stats {
  display: flex;
  gap: 48px;
  padding: 20px 0;
  border-top: 1px solid var(--el-border-color-light);
  border-bottom: 1px solid var(--el-border-color-light);
}

.stat-item {
  text-align: center;
  .stat-value { display: block; font-size: 24px; font-weight: 600; }
  .stat-label { font-size: 14px; color: var(--el-text-color-secondary); }
}

.profile-actions { margin-top: 20px; }
.profile-content { background-color: var(--el-bg-color); border-radius: 8px; padding: 20px; }
.article-list { min-height: 300px; }
.pagination-wrapper { display: flex; justify-content: center; margin-top: 24px; }
</style>
