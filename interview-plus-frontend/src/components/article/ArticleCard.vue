<script setup lang="ts">
/**
 * 文章卡片组件
 *
 * 用于在列表中展示文章摘要信息
 */
import type { ArticleListItem } from '@/types/article'

// Props
defineProps<{
  article: ArticleListItem
}>()

// 格式化时间
const formatTime = (time: string) => {
  if (!time) return ''
  const date = new Date(time)
  const now = new Date()
  const diff = now.getTime() - date.getTime()
  const days = Math.floor(diff / (1000 * 60 * 60 * 24))

  if (days === 0) {
    const hours = Math.floor(diff / (1000 * 60 * 60))
    if (hours === 0) {
      const minutes = Math.floor(diff / (1000 * 60))
      return minutes <= 0 ? '刚刚' : `${minutes}分钟前`
    }
    return `${hours}小时前`
  } else if (days < 30) {
    return `${days}天前`
  } else {
    return date.toLocaleDateString('zh-CN')
  }
}
</script>

<template>
  <div class="article-card" @click="$emit('click')">
    <div class="article-main">
      <!-- 作者信息 -->
      <div class="article-meta">
        <el-avatar :src="article.author?.avatar" :size="24" />
        <span class="author-name">{{ article.author?.nickname || article.author?.username }}</span>
        <span class="meta-divider">·</span>
        <span class="publish-time">{{ formatTime(article.publishedTime!) }}</span>
        <span v-if="article.category" class="meta-divider">·</span>
        <span v-if="article.category" class="category-name">{{ article.category.name }}</span>
      </div>

      <!-- 文章标题 -->
      <h2 class="article-title">
        <el-tag v-if="article.isTop" type="danger" size="small" class="top-tag">置顶</el-tag>
        {{ article.title }}
      </h2>

      <!-- 文章摘要 -->
      <p class="article-summary" v-if="article.summary">{{ article.summary }}</p>

      <!-- 标签 -->
      <div class="article-tags" v-if="article.tags && article.tags.length > 0">
        <el-tag
          v-for="tag in article.tags.slice(0, 3)"
          :key="tag.id"
          size="small"
          :style="{ '--el-tag-bg-color': tag.color + '20', '--el-tag-border-color': tag.color + '40', '--el-tag-text-color': tag.color }"
        >
          {{ tag.name }}
        </el-tag>
      </div>

      <!-- 统计信息 -->
      <div class="article-stats">
        <span class="stat-item">
          <el-icon><View /></el-icon>
          {{ article.viewCount }}
        </span>
        <span class="stat-item">
          <el-icon><ChatDotRound /></el-icon>
          {{ article.commentCount }}
        </span>
        <span class="stat-item">
          <el-icon><Star /></el-icon>
          {{ article.likeCount }}
        </span>
      </div>
    </div>

    <!-- 封面图片 -->
    <div class="article-cover" v-if="article.cover">
      <img :src="article.cover" :alt="article.title" />
    </div>
  </div>
</template>

<style lang="scss" scoped>
.article-card {
  display: flex;
  gap: 20px;
  padding: 20px;
  margin-bottom: 12px;
  cursor: pointer;
  background-color: var(--el-bg-color);
  border-radius: 8px;
  transition: all 0.3s;

  &:hover {
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);

    .article-title {
      color: var(--el-color-primary);
    }
  }
}

.article-main {
  flex: 1;
  min-width: 0;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
  font-size: 13px;
  color: var(--el-text-color-secondary);

  .author-name {
    color: var(--el-text-color-primary);
    font-weight: 500;
  }

  .meta-divider {
    color: var(--el-text-color-placeholder);
  }
}

.article-title {
  margin-bottom: 8px;
  font-size: 18px;
  font-weight: 600;
  line-height: 1.5;
  color: var(--el-text-color-primary);
  transition: color 0.3s;

  .top-tag {
    margin-right: 8px;
    vertical-align: middle;
  }
}

.article-summary {
  margin-bottom: 12px;
  font-size: 14px;
  line-height: 1.6;
  color: var(--el-text-color-regular);
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-tags {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}

.article-stats {
  display: flex;
  gap: 16px;
  font-size: 13px;
  color: var(--el-text-color-secondary);

  .stat-item {
    display: flex;
    align-items: center;
    gap: 4px;
  }
}

.article-cover {
  flex-shrink: 0;
  width: 180px;
  height: 120px;
  overflow: hidden;
  border-radius: 6px;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform 0.3s;
  }

  &:hover img {
    transform: scale(1.05);
  }
}
</style>
