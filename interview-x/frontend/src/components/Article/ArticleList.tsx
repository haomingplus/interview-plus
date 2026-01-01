import React from 'react';
import { Article } from '../../types';
import ArticleCard from './ArticleCard';

interface ArticleListProps {
  articles: Article[];
  emptyMessage?: string;
}

const ArticleList: React.FC<ArticleListProps> = ({
  articles,
  emptyMessage = '暂无文章',
}) => {
  if (articles.length === 0) {
    return (
      <div className="flex flex-col items-center justify-center py-16 px-4">
        <div className="text-x-gray text-lg">{emptyMessage}</div>
      </div>
    );
  }

  return (
    <div>
      {articles.map((article) => (
        <ArticleCard key={article.id} article={article} />
      ))}
    </div>
  );
};

export default ArticleList;
