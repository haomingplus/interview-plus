// 文章类型
export type ArticleType = 'original' | 'repost' | 'translation';

// 可见范围
export type VisibilityType = 'public' | 'followers' | 'private';

// 文章分类
export interface Category {
  id: string;
  name: string;
  icon?: string;
}

// 标签
export interface Tag {
  id: string;
  name: string;
  color?: string;
}

// 话题
export interface Topic {
  id: string;
  name: string;
  description?: string;
  articleCount: number;
}

// 评论
export interface Comment {
  id: string;
  articleId: string;
  content: string;
  authorName: string;
  authorAvatar: string;
  createdAt: string;
  likes: number;
  isLiked: boolean;
  replies?: Comment[];
  parentId?: string;
}

// 文章
export interface Article {
  id: string;
  title: string;
  content: string;
  summary: string;
  coverImage?: string;
  category: Category;
  tags: Tag[];
  topics: Topic[];
  type: ArticleType;
  visibility: VisibilityType;
  creativeStatement?: string;
  authorName: string;
  authorAvatar: string;
  authorHandle: string;
  createdAt: string;
  updatedAt: string;
  views: number;
  likes: number;
  comments: number;
  bookmarks: number;
  shares: number;
  isLiked: boolean;
  isBookmarked: boolean;
}

// 创建/编辑文章表单
export interface ArticleFormData {
  title: string;
  content: string;
  summary: string;
  coverImage?: string;
  categoryId: string;
  tagIds: string[];
  topicIds: string[];
  type: ArticleType;
  visibility: VisibilityType;
  creativeStatement?: string;
}

// 搜索参数
export interface SearchParams {
  keyword?: string;
  categoryId?: string;
  tagIds?: string[];
  topicId?: string;
  type?: ArticleType;
  sortBy?: 'latest' | 'popular' | 'mostViewed';
}

// 分页
export interface Pagination {
  page: number;
  pageSize: number;
  total: number;
  totalPages: number;
}

// 通用API响应
export interface ApiResponse<T> {
  success: boolean;
  data: T;
  message?: string;
}

// 导航项
export interface NavItem {
  id: string;
  label: string;
  icon: React.ReactNode;
  path: string;
  badge?: number;
}
