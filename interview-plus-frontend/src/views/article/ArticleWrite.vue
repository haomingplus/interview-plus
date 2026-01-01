<script setup lang="ts">
/**
 * 文章编写页面
 *
 * 支持Markdown编辑器，可发布和保存草稿
 */
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { MdEditor } from 'md-editor-v3'
import 'md-editor-v3/lib/style.css'
import { createArticle, updateArticle, getArticleDetail, getCategoryList, getTagList } from '@/api/article'
import type { Category, Tag } from '@/types/article'
import { useSettingsStore } from '@/stores/settings'
import { ElMessage, ElMessageBox } from 'element-plus'

const router = useRouter()
const route = useRoute()
const settingsStore = useSettingsStore()

// 是否编辑模式
const isEdit = computed(() => !!route.params.id)
const articleId = computed(() => Number(route.params.id))

// 编辑器主题
const editorTheme = computed(() => settingsStore.theme === 'dark' ? 'dark' : 'light')

// 表单数据
const formData = reactive({
  title: '',
  content: '',
  contentHtml: '',
  summary: '',
  cover: '',
  categoryId: undefined as number | undefined,
  tagIds: [] as number[],
  articleType: 1,
  visibility: 1,
  allowComment: true,
  sourceUrl: '',
  sourceAuthor: '',
  copyrightStatement: '',
})

// 分类和标签列表
const categories = ref<Category[]>([])
const tags = ref<Tag[]>([])

// 加载状态
const loading = ref(false)
const saving = ref(false)

// 发布设置弹窗
const showSettings = ref(false)

// 文章类型选项
const articleTypeOptions = [
  { value: 1, label: '原创' },
  { value: 2, label: '转载' },
  { value: 3, label: '翻译' },
]

// 可见范围选项
const visibilityOptions = [
  { value: 1, label: '公开' },
  { value: 2, label: '仅自己可见' },
  { value: 3, label: '粉丝可见' },
]

// 获取分类和标签
const fetchOptions = async () => {
  try {
    const [categoryList, tagList] = await Promise.all([
      getCategoryList(),
      getTagList(),
    ])
    categories.value = categoryList
    tags.value = tagList
  } catch (error) {
    console.error('获取分类标签失败:', error)
  }
}

// 获取文章详情（编辑模式）
const fetchArticle = async () => {
  if (!isEdit.value) return

  loading.value = true
  try {
    const article = await getArticleDetail(articleId.value)
    formData.title = article.title
    formData.content = article.content
    formData.summary = article.summary || ''
    formData.cover = article.cover || ''
    formData.categoryId = article.category?.id
    formData.tagIds = article.tags?.map(t => t.id) || []
    formData.articleType = article.articleType
    formData.visibility = article.visibility
    formData.allowComment = article.allowComment
    formData.sourceUrl = article.sourceUrl || ''
    formData.sourceAuthor = article.sourceAuthor || ''
    formData.copyrightStatement = article.copyrightStatement || ''
  } catch (error) {
    console.error('获取文章失败:', error)
    ElMessage.error('获取文章失败')
    router.push('/')
  } finally {
    loading.value = false
  }
}

// 处理内容变化
const handleContentChange = (html: string) => {
  formData.contentHtml = html
}

// 自动生成摘要
const generateSummary = () => {
  if (!formData.summary && formData.content) {
    // 去除Markdown语法，截取前200个字符
    const plainText = formData.content
      .replace(/[#*`\[\]()>\\-+|]/g, '')
      .replace(/\s+/g, ' ')
      .trim()
    formData.summary = plainText.slice(0, 200)
  }
}

// 保存草稿
const handleSaveDraft = async () => {
  if (!formData.title.trim()) {
    ElMessage.warning('请输入文章标题')
    return
  }

  saving.value = true
  try {
    const data = {
      ...formData,
      status: 0, // 草稿
    }

    if (isEdit.value) {
      await updateArticle(articleId.value, data)
    } else {
      await createArticle(data)
    }
    ElMessage.success('草稿已保存')
  } catch (error) {
    console.error('保存草稿失败:', error)
  } finally {
    saving.value = false
  }
}

// 发布文章
const handlePublish = async () => {
  if (!formData.title.trim()) {
    ElMessage.warning('请输入文章标题')
    return
  }

  if (!formData.content.trim()) {
    ElMessage.warning('请输入文章内容')
    return
  }

  generateSummary()
  showSettings.value = true
}

// 确认发布
const confirmPublish = async () => {
  saving.value = true
  try {
    const data = {
      ...formData,
      status: 1, // 已发布
    }

    let result
    if (isEdit.value) {
      result = await updateArticle(articleId.value, data)
    } else {
      result = await createArticle(data)
    }

    ElMessage.success('发布成功')
    showSettings.value = false
    router.push({ name: 'ArticleDetail', params: { id: result.id } })
  } catch (error) {
    console.error('发布失败:', error)
  } finally {
    saving.value = false
  }
}

// 返回
const handleBack = () => {
  ElMessageBox.confirm('确定要离开吗？未保存的内容将丢失', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    router.back()
  })
}

onMounted(() => {
  fetchOptions()
  fetchArticle()
})
</script>

<template>
  <div class="article-write" v-loading="loading">
    <!-- 顶部工具栏 -->
    <div class="write-header">
      <el-input
        v-model="formData.title"
        class="title-input"
        placeholder="请输入文章标题..."
        maxlength="100"
        show-word-limit
      />
      <div class="header-actions">
        <el-button @click="handleBack">返回</el-button>
        <el-button :loading="saving" @click="handleSaveDraft">保存草稿</el-button>
        <el-button type="primary" :loading="saving" @click="handlePublish">发布</el-button>
      </div>
    </div>

    <!-- Markdown 编辑器 -->
    <div class="editor-container">
      <MdEditor
        v-model="formData.content"
        :theme="editorTheme"
        :preview="true"
        :toolbars="[
          'bold', 'underline', 'italic', '-',
          'strikeThrough', 'title', 'sub', 'sup', 'quote', '-',
          'unorderedList', 'orderedList', 'task', '-',
          'codeRow', 'code', 'link', 'image', 'table', '-',
          'revoke', 'next', 'save', '=',
          'pageFullscreen', 'fullscreen', 'preview', 'htmlPreview', 'catalog'
        ]"
        @onHtmlChanged="handleContentChange"
        style="height: calc(100vh - 130px)"
      />
    </div>

    <!-- 发布设置弹窗 -->
    <el-dialog
      v-model="showSettings"
      title="发布设置"
      width="600px"
      :close-on-click-modal="false"
    >
      <el-form :model="formData" label-width="80px">
        <el-form-item label="文章摘要">
          <el-input
            v-model="formData.summary"
            type="textarea"
            :rows="3"
            placeholder="请输入文章摘要（不超过200字）"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="文章分类">
          <el-select v-model="formData.categoryId" placeholder="请选择分类" clearable>
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="文章标签">
          <el-select
            v-model="formData.tagIds"
            multiple
            placeholder="请选择标签（最多3个）"
            :multiple-limit="3"
          >
            <el-option
              v-for="tag in tags"
              :key="tag.id"
              :label="tag.name"
              :value="tag.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="文章类型">
          <el-radio-group v-model="formData.articleType">
            <el-radio
              v-for="option in articleTypeOptions"
              :key="option.value"
              :value="option.value"
            >
              {{ option.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="可见范围">
          <el-radio-group v-model="formData.visibility">
            <el-radio
              v-for="option in visibilityOptions"
              :key="option.value"
              :value="option.value"
            >
              {{ option.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="允许评论">
          <el-switch v-model="formData.allowComment" />
        </el-form-item>

        <template v-if="formData.articleType !== 1">
          <el-form-item label="原文链接">
            <el-input v-model="formData.sourceUrl" placeholder="请输入原文链接" />
          </el-form-item>
          <el-form-item label="原作者">
            <el-input v-model="formData.sourceAuthor" placeholder="请输入原作者" />
          </el-form-item>
        </template>
      </el-form>

      <template #footer>
        <el-button @click="showSettings = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="confirmPublish">确认发布</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style lang="scss" scoped>
.article-write {
  min-height: 100vh;
  background-color: var(--el-bg-color);
}

.write-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 24px;
  background-color: var(--el-bg-color);
  border-bottom: 1px solid var(--el-border-color-light);
}

.title-input {
  flex: 1;
  max-width: 600px;

  :deep(.el-input__wrapper) {
    box-shadow: none;
    background: transparent;

    .el-input__inner {
      font-size: 24px;
      font-weight: 600;
    }
  }
}

.header-actions {
  display: flex;
  gap: 12px;
}

.editor-container {
  :deep(.md-editor) {
    border: none;
    border-radius: 0;
  }
}
</style>
