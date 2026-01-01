<template>
  <div class="sidebar-right">
    <!-- 搜索框 -->
    <div class="search-container">
      <div class="twitter-search">
        <el-input
          v-model="searchKeyword"
          placeholder="搜索"
          :prefix-icon="Search"
          clearable
          @keyup.enter="handleSearch"
        />
      </div>
    </div>

    <!-- 热门话题 -->
    <div class="sidebar-card">
      <h2 class="sidebar-card-header">热门话题</h2>
      <div class="trend-list">
        <div
          v-for="(trend, index) in hotTopics"
          :key="index"
          class="trend-item"
          @click="searchTopic(trend.name)"
        >
          <div class="trend-category">{{ trend.category }} · 热门</div>
          <div class="trend-name">{{ trend.name }}</div>
          <div class="trend-count">{{ trend.count }} 篇文章</div>
        </div>
      </div>
      <div class="show-more" @click="goToExplore">查看更多</div>
    </div>

    <!-- 热门分类 -->
    <div class="sidebar-card">
      <h2 class="sidebar-card-header">分类</h2>
      <div class="category-list">
        <div
          v-for="category in categories"
          :key="category.id"
          class="category-item"
          @click="goToCategory(category.id)"
        >
          <span class="category-icon" v-if="category.icon">{{ category.icon }}</span>
          <span class="category-name">{{ category.name }}</span>
          <span class="category-count">{{ category.articleCount || 0 }}</span>
        </div>
      </div>
    </div>

    <!-- 页脚链接 -->
    <div class="sidebar-footer">
      <a href="#">关于</a>
      <a href="#">帮助中心</a>
      <a href="#">隐私政策</a>
      <a href="#">使用条款</a>
      <span class="copyright">© 2024 Interview Plus</span>
    </div>
  </div>
</template>

<script setup lang="ts">
/**
 * 右侧边栏组件 - Twitter/X 风格
 *
 * 包含搜索框、热门话题、分类列表
 */
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search } from '@element-plus/icons-vue'
import { getCategoryList } from '@/api/article'
import type { Category } from '@/types/article'

const router = useRouter()

// 搜索关键词
const searchKeyword = ref('')

// 分类列表
const categories = ref<Category[]>([])

// 热门话题（模拟数据）
const hotTopics = ref([
  { category: '后端开发', name: 'Spring Boot 面试题', count: 128 },
  { category: '前端开发', name: 'Vue3 组合式API', count: 96 },
  { category: '数据库', name: 'MySQL 索引优化', count: 85 },
  { category: '算法', name: 'LeetCode 热题 HOT 100', count: 234 },
  { category: '系统设计', name: '分布式系统设计', count: 67 },
])

// 获取分类列表
const fetchCategories = async () => {
  try {
    categories.value = await getCategoryList()
  } catch (error) {
    console.error('获取分类失败:', error)
    // 使用模拟数据
    categories.value = [
      { id: 1, name: 'Java', slug: 'java', articleCount: 128 },
      { id: 2, name: 'Python', slug: 'python', articleCount: 96 },
      { id: 3, name: 'JavaScript', slug: 'javascript', articleCount: 85 },
      { id: 4, name: '算法', slug: 'algorithm', articleCount: 234 },
      { id: 5, name: '数据库', slug: 'database', articleCount: 156 },
    ] as Category[]
  }
}

// 执行搜索
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({
      name: 'Search',
      query: { keyword: searchKeyword.value.trim() }
    })
  }
}

// 搜索话题
const searchTopic = (topic: string) => {
  router.push({
    name: 'Search',
    query: { keyword: topic }
  })
}

// 跳转到分类页面
const goToCategory = (id: number) => {
  router.push({ name: 'Category', params: { id } })
}

// 跳转到探索页面
const goToExplore = () => {
  router.push({ name: 'Explore' })
}

onMounted(() => {
  fetchCategories()
})
</script>

<style lang="scss" scoped>
.sidebar-right {
  padding-top: 8px;
}

.search-container {
  position: sticky;
  top: 0;
  padding: 12px 0;
  background-color: var(--ip-bg-primary);
  z-index: 10;
}

.trend-list {
  margin: 0 -16px;
}

.category-list {
  display: flex;
  flex-direction: column;
  margin: 0 -16px;
}

.category-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  cursor: pointer;
  transition: background-color 0.2s;

  &:hover {
    background-color: var(--ip-bg-hover);
  }

  .category-icon {
    font-size: 18px;
  }

  .category-name {
    flex: 1;
    font-size: 15px;
    font-weight: 500;
    color: var(--ip-text-primary);
  }

  .category-count {
    font-size: 13px;
    color: var(--ip-text-secondary);
  }
}

.show-more {
  padding: 16px;
  margin: 0 -16px -16px;
  font-size: 15px;
  color: #1d9bf0;
  cursor: pointer;
  transition: background-color 0.2s;
  border-radius: 0 0 16px 16px;

  &:hover {
    background-color: var(--ip-bg-hover);
  }
}

.sidebar-footer {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  padding: 16px;
  font-size: 13px;

  a {
    color: var(--ip-text-secondary);

    &:hover {
      text-decoration: underline;
    }
  }

  .copyright {
    width: 100%;
    color: var(--ip-text-secondary);
    margin-top: 4px;
  }
}
</style>
