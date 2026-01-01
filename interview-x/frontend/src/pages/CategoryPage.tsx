import React, { useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { useArticleStore } from '../store';

const CategoryPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const { categories, getArticles, setSearchParams } = useArticleStore();

  const category = categories.find((c) => c.id === id);

  useEffect(() => {
    if (id) {
      setSearchParams({ categoryId: id });
    }
    return () => {
      setSearchParams({});
    };
  }, [id, setSearchParams]);

  const articles = getArticles();

  if (!category) {
    return (
      <MainLayout>
        <PageHeader title="分类" showBackButton />
        <div className="flex flex-col items-center justify-center py-16">
          <div className="text-x-gray text-lg">分类不存在</div>
        </div>
      </MainLayout>
    );
  }

  return (
    <MainLayout>
      <PageHeader
        title={`${category.icon} ${category.name}`}
        subtitle={`${articles.length} 篇文章`}
        showBackButton
      />
      <ArticleList
        articles={articles}
        emptyMessage={`"${category.name}" 分类下暂无文章`}
      />
    </MainLayout>
  );
};

export default CategoryPage;
