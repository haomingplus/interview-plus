import React, { useEffect } from 'react';
import { useParams } from 'react-router-dom';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { useArticleStore } from '../store';

const TopicPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const { topics, getArticles, setSearchParams } = useArticleStore();

  const topic = topics.find((t) => t.id === id);

  useEffect(() => {
    if (id) {
      setSearchParams({ topicId: id });
    }
    return () => {
      setSearchParams({});
    };
  }, [id, setSearchParams]);

  const articles = getArticles();

  if (!topic) {
    return (
      <MainLayout>
        <PageHeader title="话题" showBackButton />
        <div className="flex flex-col items-center justify-center py-16">
          <div className="text-x-gray text-lg">话题不存在</div>
        </div>
      </MainLayout>
    );
  }

  return (
    <MainLayout>
      <PageHeader
        title={`#${topic.name}`}
        subtitle={topic.description}
        showBackButton
      />
      <div className="px-4 py-3 border-b border-x-border">
        <div className="text-x-gray text-sm">{topic.articleCount} 篇文章</div>
      </div>
      <ArticleList
        articles={articles}
        emptyMessage={`"${topic.name}" 话题下暂无文章`}
      />
    </MainLayout>
  );
};

export default TopicPage;
