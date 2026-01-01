/**
 * 文章相关API
 */
import { get, post, put, del } from '@/utils/request'
import type {
  Article,
  ArticleListItem,
  ArticleCreateParams,
  ArticleQueryParams,
  PageResult,
  Category,
  Tag,
} from '@/types/article'

/**
 * 获取文章列表
 * @param params 查询参数
 */
export function getArticleList(params?: ArticleQueryParams): Promise<PageResult<ArticleListItem>> {
  return get('/articles', params)
}

/**
 * 获取文章详情
 * @param id 文章ID
 * @param password 访问密码
 */
export function getArticleDetail(id: number, password?: string): Promise<Article> {
  return get(`/articles/${id}`, { password })
}

/**
 * 创建文章
 * @param params 文章参数
 */
export function createArticle(params: ArticleCreateParams): Promise<Article> {
  return post('/articles', params)
}

/**
 * 更新文章
 * @param id 文章ID
 * @param params 文章参数
 */
export function updateArticle(id: number, params: ArticleCreateParams): Promise<Article> {
  return put(`/articles/${id}`, params)
}

/**
 * 删除文章
 * @param id 文章ID
 */
export function deleteArticle(id: number): Promise<void> {
  return del(`/articles/${id}`)
}

/**
 * 搜索文章
 * @param keyword 关键词
 * @param pageNum 页码
 * @param pageSize 每页条数
 */
export function searchArticles(
  keyword: string,
  pageNum: number = 1,
  pageSize: number = 10
): Promise<PageResult<ArticleListItem>> {
  return get('/articles/search', { keyword, pageNum, pageSize })
}

/**
 * 获取用户文章列表
 * @param userId 用户ID
 * @param status 状态
 * @param pageNum 页码
 * @param pageSize 每页条数
 */
export function getUserArticles(
  userId: number,
  status?: number,
  pageNum: number = 1,
  pageSize: number = 10
): Promise<PageResult<ArticleListItem>> {
  return get(`/articles/user/${userId}`, { status, pageNum, pageSize })
}

/**
 * 获取分类文章列表
 * @param categoryId 分类ID
 * @param pageNum 页码
 * @param pageSize 每页条数
 */
export function getCategoryArticles(
  categoryId: number,
  pageNum: number = 1,
  pageSize: number = 10
): Promise<PageResult<ArticleListItem>> {
  return get(`/articles/category/${categoryId}`, { pageNum, pageSize })
}

/**
 * 获取热门文章
 * @param limit 数量限制
 */
export function getHotArticles(limit: number = 10): Promise<ArticleListItem[]> {
  return get('/articles/hot', { limit })
}

/**
 * 获取推荐文章
 * @param limit 数量限制
 */
export function getFeaturedArticles(limit: number = 10): Promise<ArticleListItem[]> {
  return get('/articles/featured', { limit })
}

/**
 * 置顶文章
 * @param id 文章ID
 * @param isTop 是否置顶
 */
export function toggleArticleTop(id: number, isTop: boolean): Promise<void> {
  return put(`/articles/${id}/top`, null, { params: { isTop } })
}

/**
 * 获取分类列表
 */
export function getCategoryList(): Promise<Category[]> {
  return get('/categories')
}

/**
 * 获取标签列表
 */
export function getTagList(): Promise<Tag[]> {
  return get('/tags')
}

/**
 * 获取热门标签
 * @param limit 数量限制
 */
export function getHotTags(limit: number = 20): Promise<Tag[]> {
  return get('/tags/hot', { limit })
}
