import React, { useState } from 'react';
import { Comment } from '../../types';
import { useArticleStore } from '../../store';
import CommentItem from './CommentItem';

interface CommentSectionProps {
  articleId: string;
  comments: Comment[];
}

const CommentSection: React.FC<CommentSectionProps> = ({ articleId, comments }) => {
  const [content, setContent] = useState('');
  const { addComment } = useArticleStore();

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (content.trim()) {
      addComment(articleId, content.trim());
      setContent('');
    }
  };

  return (
    <div className="border-t border-x-border">
      {/* Comment Input */}
      <form onSubmit={handleSubmit} className="px-4 py-3 border-b border-x-border">
        <div className="flex items-start gap-3">
          <img
            src="https://api.dicebear.com/7.x/avataaars/svg?seed=CurrentUser"
            alt="Current User"
            className="w-10 h-10 rounded-full flex-shrink-0"
          />
          <div className="flex-1">
            <textarea
              value={content}
              onChange={(e) => setContent(e.target.value)}
              placeholder="发表你的评论..."
              className="w-full bg-transparent text-white placeholder-x-gray resize-none focus:outline-none text-lg py-2"
              rows={2}
            />
            <div className="flex justify-end mt-2">
              <button
                type="submit"
                disabled={!content.trim()}
                className="btn-primary px-4 py-1.5 text-sm font-bold disabled:opacity-50 disabled:cursor-not-allowed"
              >
                评论
              </button>
            </div>
          </div>
        </div>
      </form>

      {/* Comments List */}
      <div>
        {comments.length === 0 ? (
          <div className="py-8 text-center text-x-gray">暂无评论，来抢沙发吧！</div>
        ) : (
          comments.map((comment) => <CommentItem key={comment.id} comment={comment} />)
        )}
      </div>
    </div>
  );
};

export default CommentSection;
