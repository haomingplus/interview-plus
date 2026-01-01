import React, { useState } from 'react';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { TabNav } from '../components/Common';
import { useArticleStore } from '../store';

const HomePage: React.FC = () => {
  const [activeTab, setActiveTab] = useState('forYou');
  const { getArticles, setSearchParams } = useArticleStore();

  const tabs = [
    { id: 'forYou', label: '推荐' },
    { id: 'following', label: '关注' },
    { id: 'latest', label: '最新' },
    { id: 'popular', label: '热门' },
  ];

  React.useEffect(() => {
    switch (activeTab) {
      case 'latest':
        setSearchParams({ sortBy: 'latest' });
        break;
      case 'popular':
        setSearchParams({ sortBy: 'popular' });
        break;
      default:
        setSearchParams({});
    }
  }, [activeTab, setSearchParams]);

  const articles = getArticles();

  return (
    <MainLayout>
      <PageHeader title="首页" />
      <TabNav tabs={tabs} activeTab={activeTab} onTabChange={setActiveTab} />
      <ArticleList
        articles={articles}
        emptyMessage="暂无文章，去发布第一篇吧！"
      />
    </MainLayout>
  );
};

export default HomePage;
