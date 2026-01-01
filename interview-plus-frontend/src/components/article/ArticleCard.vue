<template>
  <article class="article-card" @click="handleClick">
    <!-- 置顶标识 -->
    <div class="pin-indicator" v-if="article.isTop">
      <el-icon><Top /></el-icon>
      <span>置顶</span>
    </div>

    <div class="article-content">
      <!-- 头像 -->
      <div class="avatar-column">
        <el-avatar
          :src="article.author?.avatar"
          :size="40"
          @click.stop="goToUser"
        />
      </div>

      <!-- 主内容区 -->
      <div class="content-column">
        <!-- 作者信息行 -->
        <div class="author-row">
          <span class="author-name" @click.stop="goToUser">
            {{ article.author?.nickname || article.author?.username }}
          </span>
          <span class="author-username">@{{ article.author?.username }}</span>
          <span class="dot">·</span>
          <span class="publish-time">{{ formatTime(article.publishedTime) }}</span>
        </div>

        <!-- 文章标题 -->
        <h2 class="article-title">{{ article.title }}</h2>

        <!-- 文章摘要 -->
        <p class="article-summary" v-if="article.summary">{{ article.summary }}</p>

        <!-- 封面图片 -->
        <div class="article-cover" v-if="article.cover">
          <img :src="article.cover" :alt="article.title" />
        </div>

        <!-- 分类和标签 -->
        <div class="article-tags" v-if="article.category || (article.tags && article.tags.length)">
          <span class="category-tag" v-if="article.category" @click.stop="goToCategory">
            {{ article.category.name }}
          </span>
          <span
            v-for="tag in displayTags"
            :key="tag.id"
            class="tag-item"
            @click.stop="goToTag(tag.id)"
          >
            #{{ tag.name }}
          </span>
        </div>

        <!-- 互动按钮 -->
        <div class="action-row">
          <button class="action-btn action-reply" @click.stop="handleComment">
            <el-icon><ChatDotSquare /></el-icon>
            <span v-if="article.commentCount">{{ formatCount(article.commentCount) }}</span>
          </button>

          <button class="action-btn action-retweet" @click.stop="handleShare">
            <el-icon><Share /></el-icon>
          </button>

          <button
            class="action-btn action-like"
            :class="{ active: isLiked }"
            @click.stop="handleLike"
          >
            <el-icon>
              <component :is="isLiked ? StarFilled : Star" />
            </el-icon>
            <span v-if="article.likeCount">{{ formatCount(article.likeCount) }}</span>
          </button>

          <button class="action-btn action-view">
            <el-icon><View /></el-icon>
            <span v-if="article.viewCount">{{ formatCount(article.viewCount) }}</span>
          </button>
        </div>
      </div>
    </div>
  </article>
</template>

<script setup lang="ts">
/**
 * 文章卡片组件 - Twitter/X 风格
 *
 * 采用类似推文的布局：左侧头像，右侧内容
 * 底部展示互动按钮
 */
import { computed, ref } from 'vue'
import { useRouter } from 'vue-router'
import type { ArticleListItem } from '@/types/article'
import {
  ChatDotSquare,
  Share,
  Star,
  StarFilled,
  View,
  Top
} from '@element-plus/icons-vue'

// Props
const props = defineProps<{
  article: ArticleListItem
}>()

// Emits
const emit = defineEmits<{
  click: []
  like: []
  share: []
  comment: []
}>()

const router = useRouter()

// 本地点赞状态
const isLiked = ref(false)

// 限制显示的标签数量
const displayTags = computed(() => {
  return props.article.tags?.slice(0, 3) || []
})

/**
 * 格式化时间
 */
const formatTime = (time?: string) => {
  if (!time) return ''
  const date = new Date(time)
  const now = new Date()
  const diff = now.getTime() - date.getTime()
  const seconds = Math.floor(diff / 1000)
  const minutes = Math.floor(seconds / 60)
  const hours = Math.floor(minutes / 60)
  const days = Math.floor(hours / 24)

  if (seconds < 60) return '刚刚'
  if (minutes < 60) return `${minutes}分钟`
  if (hours < 24) return `${hours}小时`
  if (days < 7) return `${days}天`

  // 超过7天显示具体日期
  const month = date.getMonth() + 1
  const day = date.getDate()
  if (date.getFullYear() === now.getFullYear()) {
    return `${month}月${day}日`
  }
  return `${date.getFullYear()}年${month}月${day}日`
}

/**
 * 格式化数量
 */
const formatCount = (count: number) => {
  if (count >= 10000) {
    return (count / 10000).toFixed(1) + '万'
  }
  if (count >= 1000) {
    return (count / 1000).toFixed(1) + 'k'
  }
  return count.toString()
}

// 点击卡片
const handleClick = () => {
  emit('click')
  router.push({ name: 'ArticleDetail', params: { id: props.article.id } })
}

// 跳转到用户主页
const goToUser = () => {
  router.push({ name: 'UserProfile', params: { id: props.article.author.id } })
}

// 跳转到分类页面
const goToCategory = () => {
  if (props.article.category) {
    router.push({ name: 'Category', params: { id: props.article.category.id } })
  }
}

// 跳转到标签页面
const goToTag = (tagId: number) => {
  router.push({ name: 'Search', query: { tagId: tagId.toString() } })
}

// 点赞
const handleLike = () => {
  isLiked.value = !isLiked.value
  emit('like')
}

// 分享
const handleShare = () => {
  emit('share')
}

// 评论
const handleComment = () => {
  emit('comment')
  router.push({ name: 'ArticleDetail', params: { id: props.article.id }, hash: '#comments' })
}
</script>

<style lang="scss" scoped>
.article-card {
  padding: 12px 16px;
  border-bottom: 1px solid var(--ip-border-color);
  cursor: pointer;
  transition: background-color 0.2s;

  &:hover {
    background-color: var(--ip-bg-hover);
  }
}

.pin-indicator {
  display: flex;
  align-items: center;
  gap: 4px;
  margin-left: 52px;
  margin-bottom: 4px;
  font-size: 13px;
  font-weight: 700;
  color: var(--ip-text-secondary);

  .el-icon {
    font-size: 16px;
  }
}

.article-content {
  display: flex;
  gap: 12px;
}

.avatar-column {
  flex-shrink: 0;

  .el-avatar {
    cursor: pointer;

    &:hover {
      opacity: 0.9;
    }
  }
}

.content-column {
  flex: 1;
  min-width: 0;
}

.author-row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 4px;
  margin-bottom: 4px;
  font-size: 15px;

  .author-name {
    font-weight: 700;
    color: var(--ip-text-primary);
    cursor: pointer;

    &:hover {
      text-decoration: underline;
    }
  }

  .author-username,
  .dot,
  .publish-time {
    color: var(--ip-text-secondary);
  }
}

.article-title {
  margin: 0 0 8px;
  font-size: 16px;
  font-weight: 700;
  line-height: 1.4;
  color: var(--ip-text-primary);
}

.article-summary {
  margin: 0 0 12px;
  font-size: 15px;
  line-height: 1.5;
  color: var(--ip-text-primary);
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-cover {
  margin-bottom: 12px;
  border-radius: 16px;
  overflow: hidden;

  img {
    display: block;
    width: 100%;
    max-height: 300px;
    object-fit: cover;
  }
}

.article-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;

  .category-tag {
    padding: 4px 12px;
    font-size: 13px;
    font-weight: 500;
    color: #1d9bf0;
    background-color: rgba(29, 155, 240, 0.1);
    border-radius: 9999px;
    cursor: pointer;
    transition: background-color 0.2s;

    &:hover {
      background-color: rgba(29, 155, 240, 0.2);
    }
  }

  .tag-item {
    font-size: 15px;
    color: #1d9bf0;
    cursor: pointer;

    &:hover {
      text-decoration: underline;
    }
  }
}

.action-row {
  display: flex;
  justify-content: space-between;
  max-width: 425px;
  margin-top: 12px;
}

.action-btn {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 8px;
  margin: -8px;
  font-size: 13px;
  color: var(--ip-text-secondary);
  background: transparent;
  border: none;
  border-radius: 9999px;
  cursor: pointer;
  transition: all 0.2s;

  .el-icon {
    font-size: 18px;
  }

  &:hover {
    &.action-reply {
      color: #1d9bf0;
      background-color: rgba(29, 155, 240, 0.1);
    }
    &.action-retweet {
      color: #00ba7c;
      background-color: rgba(0, 186, 124, 0.1);
    }
    &.action-like {
      color: #f91880;
      background-color: rgba(249, 24, 128, 0.1);
    }
    &.action-view {
      color: #1d9bf0;
      background-color: rgba(29, 155, 240, 0.1);
    }
  }

  &.active {
    &.action-like {
      color: #f91880;
    }
  }
}
</style>
