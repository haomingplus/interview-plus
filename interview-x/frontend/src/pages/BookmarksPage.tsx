import React from 'react';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { BookmarkIcon } from '../components/Icons';
import { useArticleStore } from '../store';

const BookmarksPage: React.FC = () => {
  const { articles } = useArticleStore();

  const bookmarkedArticles = articles.filter((a) => a.isBookmarked);

  return (
    <MainLayout>
      <PageHeader title="收藏夹" />

      {bookmarkedArticles.length > 0 ? (
        <ArticleList articles={bookmarkedArticles} />
      ) : (
        <div className="flex flex-col items-center justify-center py-16 px-4">
          <BookmarkIcon size={48} className="text-x-gray mb-4" />
          <div className="text-xl font-bold text-white mb-2">还没有收藏任何文章</div>
          <div className="text-x-gray text-center">
            点击文章卡片上的收藏按钮，将喜欢的文章保存到这里
          </div>
        </div>
      )}
    </MainLayout>
  );
};

export default BookmarksPage;
