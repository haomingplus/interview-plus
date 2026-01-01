/**
 * 互动相关API（点赞、收藏、分享）
 */
import { get, post, del } from '@/utils/request'

/**
 * 点赞文章
 * @param articleId 文章ID
 */
export function likeArticle(articleId: number): Promise<void> {
  return post(`/interactions/like/article/${articleId}`)
}

/**
 * 取消点赞文章
 * @param articleId 文章ID
 */
export function unlikeArticle(articleId: number): Promise<void> {
  return del(`/interactions/like/article/${articleId}`)
}

/**
 * 检查是否已点赞文章
 * @param articleId 文章ID
 */
export function checkArticleLiked(articleId: number): Promise<boolean> {
  return get(`/interactions/like/article/${articleId}/check`)
}

/**
 * 收藏文章
 * @param articleId 文章ID
 */
export function collectArticle(articleId: number): Promise<void> {
  return post(`/interactions/collect/article/${articleId}`)
}

/**
 * 取消收藏文章
 * @param articleId 文章ID
 */
export function uncollectArticle(articleId: number): Promise<void> {
  return del(`/interactions/collect/article/${articleId}`)
}

/**
 * 检查是否已收藏文章
 * @param articleId 文章ID
 */
export function checkArticleCollected(articleId: number): Promise<boolean> {
  return get(`/interactions/collect/article/${articleId}/check`)
}

/**
 * 分享文章
 * @param articleId 文章ID
 * @param platform 分享平台
 */
export function shareArticle(articleId: number, platform?: string): Promise<void> {
  return post(`/interactions/share/article/${articleId}`, null, {
    params: { platform },
  })
}

/**
 * 点赞评论
 * @param commentId 评论ID
 */
export function likeComment(commentId: number): Promise<void> {
  return post(`/interactions/like/comment/${commentId}`)
}

/**
 * 取消点赞评论
 * @param commentId 评论ID
 */
export function unlikeComment(commentId: number): Promise<void> {
  return del(`/interactions/like/comment/${commentId}`)
}
