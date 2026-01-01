/**
 * 文章相关类型定义
 */
import type { UserInfo } from './user'

/**
 * 分类信息
 */
export interface Category {
  id: number
  name: string
  slug: string
  description?: string
  icon?: string
  parentId?: number
  articleCount: number
}

/**
 * 标签信息
 */
export interface Tag {
  id: number
  name: string
  slug: string
  description?: string
  icon?: string
  color?: string
  articleCount: number
  followerCount: number
}

/**
 * 文章信息
 */
export interface Article {
  id: number
  author: UserInfo
  category?: Category
  tags?: Tag[]
  title: string
  summary?: string
  content: string
  contentHtml?: string
  cover?: string
  wordCount: number
  readTime: number
  articleType: number
  articleTypeName: string
  sourceUrl?: string
  sourceAuthor?: string
  copyrightStatement?: string
  visibility: number
  isTop: boolean
  isFeatured: boolean
  allowComment: boolean
  viewCount: number
  likeCount: number
  commentCount: number
  collectCount: number
  shareCount: number
  status: number
  publishedTime?: string
  createdTime: string
  updatedTime: string
  isLiked?: boolean
  isCollected?: boolean
}

/**
 * 文章列表项（简化版）
 */
export interface ArticleListItem {
  id: number
  author: {
    id: number
    username: string
    nickname?: string
    avatar?: string
  }
  category?: {
    id: number
    name: string
  }
  tags?: {
    id: number
    name: string
    color?: string
  }[]
  title: string
  summary?: string
  cover?: string
  wordCount: number
  readTime: number
  articleType: number
  articleTypeName: string
  viewCount: number
  likeCount: number
  commentCount: number
  publishedTime?: string
  isTop: boolean
}

/**
 * 文章创建/更新参数
 */
export interface ArticleCreateParams {
  title: string
  summary?: string
  content: string
  contentHtml?: string
  cover?: string
  categoryId?: number
  tagIds?: number[]
  topicIds?: number[]
  articleType?: number
  sourceUrl?: string
  sourceAuthor?: string
  copyrightStatement?: string
  visibility?: number
  accessPassword?: string
  allowComment?: boolean
  status?: number
}

/**
 * 文章查询参数
 */
export interface ArticleQueryParams {
  keyword?: string
  categoryId?: number
  tagId?: number
  userId?: number
  articleType?: number
  status?: number
  sortBy?: string
  sortOrder?: string
  pageNum?: number
  pageSize?: number
}

/**
 * 分页结果
 */
export interface PageResult<T> {
  list: T[]
  total: number
  pageNum: number
  pageSize: number
  pages: number
  hasPrevious: boolean
  hasNext: boolean
}
