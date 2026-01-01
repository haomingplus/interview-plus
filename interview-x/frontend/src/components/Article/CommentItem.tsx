import React from 'react';
import { formatDistanceToNow } from 'date-fns';
import { zhCN } from 'date-fns/locale';
import { Comment } from '../../types';
import { HeartIcon, CommentIcon, MoreIcon } from '../Icons';
import { useArticleStore } from '../../store';

interface CommentItemProps {
  comment: Comment;
}

const CommentItem: React.FC<CommentItemProps> = ({ comment }) => {
  const { toggleCommentLike } = useArticleStore();

  const handleLike = () => {
    toggleCommentLike(comment.id);
  };

  return (
    <div className="px-4 py-3 border-b border-x-border hover:bg-x-dark-hover/30 transition-colors">
      <div className="flex items-start gap-3">
        <img
          src={comment.authorAvatar}
          alt={comment.authorName}
          className="w-10 h-10 rounded-full flex-shrink-0"
        />
        <div className="flex-1 min-w-0">
          {/* Header */}
          <div className="flex items-center gap-2 text-sm">
            <span className="font-bold text-white">{comment.authorName}</span>
            <span className="text-x-gray">·</span>
            <span className="text-x-gray">
              {formatDistanceToNow(new Date(comment.createdAt), {
                addSuffix: true,
                locale: zhCN,
              })}
            </span>
            <button className="ml-auto icon-btn p-1 text-x-gray hover:text-x-blue hover:bg-x-blue/10">
              <MoreIcon size={16} />
            </button>
          </div>

          {/* Content */}
          <p className="text-white mt-1">{comment.content}</p>

          {/* Actions */}
          <div className="flex items-center gap-6 mt-2">
            <button className="flex items-center gap-2 text-x-gray hover:text-x-blue group transition-colors">
              <span className="p-1 rounded-full group-hover:bg-x-blue/10 transition-colors">
                <CommentIcon size={16} />
              </span>
              <span className="text-xs">回复</span>
            </button>

            <button
              onClick={handleLike}
              className={`flex items-center gap-2 transition-colors ${
                comment.isLiked ? 'text-x-pink' : 'text-x-gray hover:text-x-pink'
              } group`}
            >
              <span className="p-1 rounded-full group-hover:bg-x-pink/10 transition-colors">
                <HeartIcon size={16} filled={comment.isLiked} />
              </span>
              <span className="text-xs">{comment.likes}</span>
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CommentItem;
