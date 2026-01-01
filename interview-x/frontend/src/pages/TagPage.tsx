import React, { useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { useArticleStore } from '../store';

const TagPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const { tags, getArticles, setSearchParams } = useArticleStore();

  const tag = tags.find((t) => t.id === id);

  useEffect(() => {
    if (id) {
      setSearchParams({ tagIds: [id] });
    }
    return () => {
      setSearchParams({});
    };
  }, [id, setSearchParams]);

  const articles = getArticles();

  if (!tag) {
    return (
      <MainLayout>
        <PageHeader title="标签" showBackButton />
        <div className="flex flex-col items-center justify-center py-16">
          <div className="text-x-gray text-lg">标签不存在</div>
        </div>
      </MainLayout>
    );
  }

  return (
    <MainLayout>
      <PageHeader
        title={`#${tag.name}`}
        subtitle={`${articles.length} 篇文章`}
        showBackButton
      />
      <ArticleList
        articles={articles}
        emptyMessage={`"${tag.name}" 标签下暂无文章`}
      />
    </MainLayout>
  );
};

export default TagPage;
