<script setup lang="ts">
/**
 * 文章详情页面
 */
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { MdPreview } from 'md-editor-v3'
import 'md-editor-v3/lib/preview.css'
import { getArticleDetail } from '@/api/article'
import { likeArticle, unlikeArticle, collectArticle, uncollectArticle, shareArticle, checkArticleLiked, checkArticleCollected } from '@/api/interaction'
import type { Article } from '@/types/article'
import { useUserStore } from '@/stores/user'
import { useSettingsStore } from '@/stores/settings'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const settingsStore = useSettingsStore()

// 文章ID
const articleId = computed(() => Number(route.params.id))

// 文章数据
const article = ref<Article | null>(null)

// 加载状态
const loading = ref(false)

// 互动状态
const isLiked = ref(false)
const isCollected = ref(false)
const likeLoading = ref(false)
const collectLoading = ref(false)

// 编辑器主题
const editorTheme = computed(() => settingsStore.theme === 'dark' ? 'dark' : 'light')

// 获取文章详情
const fetchArticle = async () => {
  loading.value = true
  try {
    article.value = await getArticleDetail(articleId.value)

    // 检查互动状态
    if (userStore.isLoggedIn) {
      const [liked, collected] = await Promise.all([
        checkArticleLiked(articleId.value),
        checkArticleCollected(articleId.value),
      ])
      isLiked.value = liked
      isCollected.value = collected
    }
  } catch (error) {
    console.error('获取文章失败:', error)
    ElMessage.error('文章不存在或已被删除')
    router.push('/')
  } finally {
    loading.value = false
  }
}

// 点赞
const handleLike = async () => {
  if (!userStore.isLoggedIn) {
    router.push({ name: 'Login', query: { redirect: route.fullPath } })
    return
  }

  likeLoading.value = true
  try {
    if (isLiked.value) {
      await unlikeArticle(articleId.value)
      isLiked.value = false
      if (article.value) article.value.likeCount--
      ElMessage.success('已取消点赞')
    } else {
      await likeArticle(articleId.value)
      isLiked.value = true
      if (article.value) article.value.likeCount++
      ElMessage.success('点赞成功')
    }
  } finally {
    likeLoading.value = false
  }
}

// 收藏
const handleCollect = async () => {
  if (!userStore.isLoggedIn) {
    router.push({ name: 'Login', query: { redirect: route.fullPath } })
    return
  }

  collectLoading.value = true
  try {
    if (isCollected.value) {
      await uncollectArticle(articleId.value)
      isCollected.value = false
      if (article.value) article.value.collectCount--
      ElMessage.success('已取消收藏')
    } else {
      await collectArticle(articleId.value)
      isCollected.value = true
      if (article.value) article.value.collectCount++
      ElMessage.success('收藏成功')
    }
  } finally {
    collectLoading.value = false
  }
}

// 分享
const handleShare = async () => {
  try {
    await navigator.clipboard.writeText(window.location.href)
    await shareArticle(articleId.value, 'link')
    ElMessage.success('链接已复制到剪贴板')
  } catch {
    ElMessage.error('复制失败')
  }
}

// 跳转到作者主页
const goToAuthor = () => {
  if (article.value?.author) {
    router.push({ name: 'UserProfile', params: { id: article.value.author.id } })
  }
}

// 格式化时间
const formatTime = (time: string) => {
  if (!time) return ''
  return new Date(time).toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
  })
}

onMounted(() => {
  fetchArticle()
})
</script>

<template>
  <div class="article-detail" v-loading="loading">
    <template v-if="article">
      <el-row :gutter="24">
        <!-- 主内容区 -->
        <el-col :span="17">
          <div class="article-main">
            <!-- 文章头部 -->
            <div class="article-header">
              <h1 class="article-title">{{ article.title }}</h1>

              <div class="article-meta">
                <div class="author-info" @click="goToAuthor">
                  <el-avatar :src="article.author?.avatar" :size="40" />
                  <div class="author-detail">
                    <span class="author-name">{{ article.author?.nickname || article.author?.username }}</span>
                    <span class="publish-time">{{ formatTime(article.publishedTime!) }}</span>
                  </div>
                </div>

                <div class="article-stats">
                  <span><el-icon><View /></el-icon> {{ article.viewCount }}</span>
                  <span><el-icon><ChatDotRound /></el-icon> {{ article.commentCount }}</span>
                  <span>约 {{ article.readTime }} 分钟</span>
                </div>
              </div>

              <!-- 标签 -->
              <div class="article-tags" v-if="article.tags?.length">
                <el-tag
                  v-for="tag in article.tags"
                  :key="tag.id"
                  size="small"
                >
                  {{ tag.name }}
                </el-tag>
              </div>
            </div>

            <!-- 封面图片 -->
            <div class="article-cover" v-if="article.cover">
              <img :src="article.cover" :alt="article.title" />
            </div>

            <!-- 文章内容 -->
            <div class="article-content">
              <MdPreview
                :modelValue="article.content"
                :theme="editorTheme"
              />
            </div>

            <!-- 版权声明 -->
            <div class="copyright-notice" v-if="article.articleType === 1">
              <p><strong>版权声明：</strong>本文为原创文章，遵循 CC 4.0 BY-SA 版权协议，转载请附上原文出处链接和本声明。</p>
            </div>
            <div class="copyright-notice" v-else>
              <p><strong>{{ article.articleType === 2 ? '转载' : '翻译' }}声明：</strong>本文{{ article.articleType === 2 ? '转载自' : '翻译自' }}
                <a :href="article.sourceUrl" target="_blank">{{ article.sourceAuthor || '原文链接' }}</a>
              </p>
            </div>

            <!-- 互动按钮 -->
            <div class="article-actions">
              <el-button
                :type="isLiked ? 'primary' : 'default'"
                :loading="likeLoading"
                @click="handleLike"
              >
                <el-icon><Star /></el-icon>
                {{ isLiked ? '已点赞' : '点赞' }} {{ article.likeCount }}
              </el-button>

              <el-button
                :type="isCollected ? 'warning' : 'default'"
                :loading="collectLoading"
                @click="handleCollect"
              >
                <el-icon><Collection /></el-icon>
                {{ isCollected ? '已收藏' : '收藏' }} {{ article.collectCount }}
              </el-button>

              <el-button @click="handleShare">
                <el-icon><Share /></el-icon>
                分享
              </el-button>
            </div>
          </div>
        </el-col>

        <!-- 右侧边栏 -->
        <el-col :span="7">
          <!-- 作者卡片 -->
          <div class="sidebar-card author-card">
            <div class="author-header" @click="goToAuthor">
              <el-avatar :src="article.author?.avatar" :size="64" />
              <div class="author-info">
                <h4>{{ article.author?.nickname || article.author?.username }}</h4>
                <p>{{ article.author?.bio || '这个人很懒，什么都没写' }}</p>
              </div>
            </div>
            <div class="author-stats">
              <div class="stat-item">
                <span class="stat-value">{{ article.author?.articleCount }}</span>
                <span class="stat-label">文章</span>
              </div>
              <div class="stat-item">
                <span class="stat-value">{{ article.author?.followerCount }}</span>
                <span class="stat-label">粉丝</span>
              </div>
              <div class="stat-item">
                <span class="stat-value">{{ article.author?.likeCount }}</span>
                <span class="stat-label">获赞</span>
              </div>
            </div>
          </div>

          <!-- 目录 -->
          <div class="sidebar-card toc-card">
            <h3 class="sidebar-title">目录</h3>
            <MdPreview
              :modelValue="article.content"
              :theme="editorTheme"
              previewOnly
              :showCodeRowNumber="false"
            />
          </div>
        </el-col>
      </el-row>
    </template>
  </div>
</template>

<style lang="scss" scoped>
.article-detail {
  min-height: 60vh;
}

.article-main {
  padding: 32px;
  background-color: var(--el-bg-color);
  border-radius: 8px;
}

.article-header {
  margin-bottom: 24px;
}

.article-title {
  margin-bottom: 20px;
  font-size: 32px;
  font-weight: 700;
  line-height: 1.4;
  color: var(--el-text-color-primary);
}

.article-meta {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;

  .author-detail {
    display: flex;
    flex-direction: column;

    .author-name {
      font-size: 16px;
      font-weight: 500;
      color: var(--el-text-color-primary);
    }

    .publish-time {
      font-size: 13px;
      color: var(--el-text-color-secondary);
    }
  }
}

.article-stats {
  display: flex;
  gap: 16px;
  font-size: 14px;
  color: var(--el-text-color-secondary);

  span {
    display: flex;
    align-items: center;
    gap: 4px;
  }
}

.article-tags {
  display: flex;
  gap: 8px;
}

.article-cover {
  margin-bottom: 24px;
  border-radius: 8px;
  overflow: hidden;

  img {
    width: 100%;
    height: auto;
  }
}

.article-content {
  margin-bottom: 32px;

  :deep(.md-editor-preview) {
    font-size: 16px;
    line-height: 1.8;
  }
}

.copyright-notice {
  padding: 16px;
  margin-bottom: 24px;
  font-size: 14px;
  color: var(--el-text-color-secondary);
  background-color: var(--el-fill-color-light);
  border-radius: 8px;
  border-left: 4px solid var(--el-color-primary);

  a {
    color: var(--el-color-primary);
  }
}

.article-actions {
  display: flex;
  justify-content: center;
  gap: 16px;
  padding-top: 24px;
  border-top: 1px solid var(--el-border-color-light);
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
}

.author-card {
  .author-header {
    display: flex;
    gap: 16px;
    margin-bottom: 16px;
    cursor: pointer;

    h4 {
      margin-bottom: 4px;
      font-size: 16px;
      font-weight: 600;
    }

    p {
      font-size: 13px;
      color: var(--el-text-color-secondary);
    }
  }

  .author-stats {
    display: flex;
    justify-content: space-around;
    padding-top: 16px;
    border-top: 1px solid var(--el-border-color-light);
  }

  .stat-item {
    text-align: center;

    .stat-value {
      display: block;
      font-size: 18px;
      font-weight: 600;
      color: var(--el-text-color-primary);
    }

    .stat-label {
      font-size: 12px;
      color: var(--el-text-color-secondary);
    }
  }
}
</style>
