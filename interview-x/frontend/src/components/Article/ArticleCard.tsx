import React from 'react';
import { Link } from 'react-router-dom';
import { formatDistanceToNow } from 'date-fns';
import { zhCN } from 'date-fns/locale';
import { Article } from '../../types';
import {
  HeartIcon,
  CommentIcon,
  BookmarkIcon,
  ShareIcon,
  MoreIcon,
  ViewIcon,
} from '../Icons';
import { useArticleStore } from '../../store';

interface ArticleCardProps {
  article: Article;
}

const ArticleCard: React.FC<ArticleCardProps> = ({ article }) => {
  const { toggleLike, toggleBookmark, incrementShare } = useArticleStore();

  const handleLike = (e: React.MouseEvent) => {
    e.preventDefault();
    e.stopPropagation();
    toggleLike(article.id);
  };

  const handleBookmark = (e: React.MouseEvent) => {
    e.preventDefault();
    e.stopPropagation();
    toggleBookmark(article.id);
  };

  const handleShare = (e: React.MouseEvent) => {
    e.preventDefault();
    e.stopPropagation();
    incrementShare(article.id);
    // Copy link to clipboard
    navigator.clipboard.writeText(`${window.location.origin}/article/${article.id}`);
    alert('链接已复制到剪贴板');
  };

  const formatNumber = (num: number): string => {
    if (num >= 10000) {
      return (num / 10000).toFixed(1) + '万';
    }
    if (num >= 1000) {
      return (num / 1000).toFixed(1) + 'k';
    }
    return num.toString();
  };

  const getArticleTypeLabel = (type: string): string => {
    switch (type) {
      case 'original':
        return '原创';
      case 'repost':
        return '转载';
      case 'translation':
        return '翻译';
      default:
        return '';
    }
  };

  return (
    <article className="px-4 py-3 border-b border-x-border hover:bg-x-dark-hover/50 transition-colors duration-200">
      <Link to={`/article/${article.id}`} className="block">
        {/* Author Info */}
        <div className="flex items-start gap-3">
          <img
            src={article.authorAvatar}
            alt={article.authorName}
            className="w-10 h-10 rounded-full flex-shrink-0"
          />
          <div className="flex-1 min-w-0">
            {/* Header */}
            <div className="flex items-center gap-2 text-sm">
              <span className="font-bold text-white hover:underline truncate">
                {article.authorName}
              </span>
              <span className="text-x-gray">@{article.authorHandle}</span>
              <span className="text-x-gray">·</span>
              <span className="text-x-gray">
                {formatDistanceToNow(new Date(article.createdAt), {
                  addSuffix: true,
                  locale: zhCN,
                })}
              </span>
              <button
                onClick={(e) => {
                  e.preventDefault();
                  e.stopPropagation();
                }}
                className="ml-auto icon-btn p-1 text-x-gray hover:text-x-blue hover:bg-x-blue/10"
              >
                <MoreIcon size={18} />
              </button>
            </div>

            {/* Article Type Badge */}
            {article.type && (
              <span className="inline-block text-xs px-2 py-0.5 rounded bg-x-blue/10 text-x-blue mt-1">
                {getArticleTypeLabel(article.type)}
              </span>
            )}

            {/* Title */}
            <h2 className="text-lg font-bold text-white mt-2 line-clamp-2">
              {article.title}
            </h2>

            {/* Summary */}
            <p className="text-x-gray mt-1 line-clamp-2">{article.summary}</p>

            {/* Cover Image */}
            {article.coverImage && (
              <div className="mt-3 rounded-2xl overflow-hidden">
                <img
                  src={article.coverImage}
                  alt={article.title}
                  className="w-full h-48 object-cover"
                />
              </div>
            )}

            {/* Tags */}
            <div className="flex flex-wrap gap-2 mt-3">
              <span className="text-x-blue text-sm hover:underline">
                {article.category.icon} {article.category.name}
              </span>
              {article.tags.slice(0, 3).map((tag) => (
                <span key={tag.id} className="text-x-blue text-sm hover:underline">
                  #{tag.name}
                </span>
              ))}
            </div>

            {/* Action Buttons */}
            <div className="flex items-center justify-between mt-3 max-w-md">
              {/* Comments */}
              <button className="flex items-center gap-2 text-x-gray hover:text-x-blue group transition-colors">
                <span className="p-2 rounded-full group-hover:bg-x-blue/10 transition-colors">
                  <CommentIcon size={18} />
                </span>
                <span className="text-sm">{formatNumber(article.comments)}</span>
              </button>

              {/* Likes */}
              <button
                onClick={handleLike}
                className={`flex items-center gap-2 transition-colors ${
                  article.isLiked
                    ? 'text-x-pink'
                    : 'text-x-gray hover:text-x-pink'
                } group`}
              >
                <span className="p-2 rounded-full group-hover:bg-x-pink/10 transition-colors">
                  <HeartIcon size={18} filled={article.isLiked} />
                </span>
                <span className="text-sm">{formatNumber(article.likes)}</span>
              </button>

              {/* Views */}
              <div className="flex items-center gap-2 text-x-gray">
                <span className="p-2 rounded-full">
                  <ViewIcon size={18} />
                </span>
                <span className="text-sm">{formatNumber(article.views)}</span>
              </div>

              {/* Bookmark */}
              <button
                onClick={handleBookmark}
                className={`flex items-center gap-2 transition-colors ${
                  article.isBookmarked
                    ? 'text-x-blue'
                    : 'text-x-gray hover:text-x-blue'
                } group`}
              >
                <span className="p-2 rounded-full group-hover:bg-x-blue/10 transition-colors">
                  <BookmarkIcon size={18} filled={article.isBookmarked} />
                </span>
                <span className="text-sm">{formatNumber(article.bookmarks)}</span>
              </button>

              {/* Share */}
              <button
                onClick={handleShare}
                className="flex items-center gap-2 text-x-gray hover:text-x-green group transition-colors"
              >
                <span className="p-2 rounded-full group-hover:bg-x-green/10 transition-colors">
                  <ShareIcon size={18} />
                </span>
                <span className="text-sm">{formatNumber(article.shares)}</span>
              </button>
            </div>
          </div>
        </div>
      </Link>
    </article>
  );
};

export default ArticleCard;
