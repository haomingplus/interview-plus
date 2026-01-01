import React, { useEffect } from 'react';
import { useParams, Link, useNavigate } from 'react-router-dom';
import { formatDistanceToNow } from 'date-fns';
import { zhCN } from 'date-fns/locale';
import { MainLayout, PageHeader } from '../components/Layout';
import { CommentSection } from '../components/Article';
import {
  HeartIcon,
  CommentIcon,
  BookmarkIcon,
  ShareIcon,
  EditIcon,
  DeleteIcon,
} from '../components/Icons';
import { useArticleStore } from '../store';

const ArticleDetailPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const {
    getArticleById,
    getCommentsByArticleId,
    toggleLike,
    toggleBookmark,
    incrementShare,
    incrementView,
    deleteArticle,
  } = useArticleStore();

  const article = getArticleById(id || '');
  const comments = getCommentsByArticleId(id || '');

  useEffect(() => {
    if (id) {
      incrementView(id);
    }
  }, [id, incrementView]);

  if (!article) {
    return (
      <MainLayout>
        <PageHeader title="文章详情" showBackButton />
        <div className="flex flex-col items-center justify-center py-16">
          <div className="text-x-gray text-lg">文章不存在或已被删除</div>
          <Link to="/" className="mt-4 text-x-blue hover:underline">
            返回首页
          </Link>
        </div>
      </MainLayout>
    );
  }

  const handleLike = () => toggleLike(article.id);
  const handleBookmark = () => toggleBookmark(article.id);
  const handleShare = () => {
    incrementShare(article.id);
    navigator.clipboard.writeText(window.location.href);
    alert('链接已复制到剪贴板');
  };
  const handleDelete = () => {
    if (confirm('确定要删除这篇文章吗？')) {
      deleteArticle(article.id);
      navigate('/');
    }
  };

  const formatNumber = (num: number): string => {
    if (num >= 10000) return (num / 10000).toFixed(1) + '万';
    if (num >= 1000) return (num / 1000).toFixed(1) + 'k';
    return num.toString();
  };

  const getArticleTypeLabel = (type: string): string => {
    switch (type) {
      case 'original': return '原创';
      case 'repost': return '转载';
      case 'translation': return '翻译';
      default: return '';
    }
  };

  return (
    <MainLayout>
      <PageHeader
        title="文章"
        showBackButton
        rightContent={
          <div className="flex items-center gap-2">
            <Link
              to={`/edit/${article.id}`}
              className="icon-btn hover:bg-x-dark-hover text-x-gray hover:text-x-blue"
            >
              <EditIcon size={20} />
            </Link>
            <button
              onClick={handleDelete}
              className="icon-btn hover:bg-x-dark-hover text-x-gray hover:text-red-500"
            >
              <DeleteIcon size={20} />
            </button>
          </div>
        }
      />

      <article className="px-4 py-4">
        {/* Author Info */}
        <div className="flex items-center gap-3 mb-4">
          <img
            src={article.authorAvatar}
            alt={article.authorName}
            className="w-12 h-12 rounded-full"
          />
          <div>
            <div className="font-bold text-white">{article.authorName}</div>
            <div className="text-x-gray text-sm">@{article.authorHandle}</div>
          </div>
        </div>

        {/* Article Type */}
        <span className="inline-block text-xs px-2 py-0.5 rounded bg-x-blue/10 text-x-blue mb-3">
          {getArticleTypeLabel(article.type)}
        </span>

        {/* Title */}
        <h1 className="text-2xl font-bold text-white mb-4">{article.title}</h1>

        {/* Cover Image */}
        {article.coverImage && (
          <div className="rounded-2xl overflow-hidden mb-4">
            <img
              src={article.coverImage}
              alt={article.title}
              className="w-full max-h-96 object-cover"
            />
          </div>
        )}

        {/* Content */}
        <div className="article-content text-white whitespace-pre-wrap mb-4">
          {article.content}
        </div>

        {/* Creative Statement */}
        {article.creativeStatement && (
          <div className="bg-x-dark-secondary rounded-xl p-4 mb-4 text-x-gray text-sm">
            <strong>创作声明：</strong> {article.creativeStatement}
          </div>
        )}

        {/* Tags */}
        <div className="flex flex-wrap gap-2 mb-4">
          <span className="tag">
            {article.category.icon} {article.category.name}
          </span>
          {article.tags.map((tag) => (
            <span key={tag.id} className="tag">
              #{tag.name}
            </span>
          ))}
        </div>

        {/* Topics */}
        {article.topics.length > 0 && (
          <div className="flex flex-wrap gap-2 mb-4">
            {article.topics.map((topic) => (
              <Link
                key={topic.id}
                to={`/topic/${topic.id}`}
                className="text-x-blue hover:underline text-sm"
              >
                #{topic.name}
              </Link>
            ))}
          </div>
        )}

        {/* Timestamp */}
        <div className="text-x-gray text-sm mb-4">
          {formatDistanceToNow(new Date(article.createdAt), {
            addSuffix: true,
            locale: zhCN,
          })}
          {article.updatedAt !== article.createdAt && (
            <span className="ml-2">
              · 已编辑
            </span>
          )}
        </div>

        {/* Stats */}
        <div className="flex items-center gap-4 py-3 border-y border-x-border text-sm text-x-gray">
          <span><strong className="text-white">{formatNumber(article.views)}</strong> 浏览</span>
          <span><strong className="text-white">{formatNumber(article.likes)}</strong> 点赞</span>
          <span><strong className="text-white">{formatNumber(article.bookmarks)}</strong> 收藏</span>
          <span><strong className="text-white">{formatNumber(article.shares)}</strong> 分享</span>
        </div>

        {/* Action Buttons */}
        <div className="flex items-center justify-around py-3 border-b border-x-border">
          <button className="icon-btn text-x-gray hover:text-x-blue hover:bg-x-blue/10">
            <CommentIcon size={22} />
          </button>
          <button
            onClick={handleLike}
            className={`icon-btn ${
              article.isLiked
                ? 'text-x-pink'
                : 'text-x-gray hover:text-x-pink hover:bg-x-pink/10'
            }`}
          >
            <HeartIcon size={22} filled={article.isLiked} />
          </button>
          <button
            onClick={handleBookmark}
            className={`icon-btn ${
              article.isBookmarked
                ? 'text-x-blue'
                : 'text-x-gray hover:text-x-blue hover:bg-x-blue/10'
            }`}
          >
            <BookmarkIcon size={22} filled={article.isBookmarked} />
          </button>
          <button
            onClick={handleShare}
            className="icon-btn text-x-gray hover:text-x-green hover:bg-x-green/10"
          >
            <ShareIcon size={22} />
          </button>
        </div>
      </article>

      {/* Comments Section */}
      <CommentSection articleId={article.id} comments={comments} />
    </MainLayout>
  );
};

export default ArticleDetailPage;
