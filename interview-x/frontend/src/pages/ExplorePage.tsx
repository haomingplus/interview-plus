import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { TabNav } from '../components/Common';
import { TrendingIcon, TopicIcon } from '../components/Icons';
import { useArticleStore } from '../store';

const ExplorePage: React.FC = () => {
  const [activeTab, setActiveTab] = useState('trending');
  const { categories, tags, topics, getArticles, setSearchParams } = useArticleStore();

  const tabs = [
    { id: 'trending', label: '热门' },
    { id: 'categories', label: '分类' },
    { id: 'tags', label: '标签' },
    { id: 'topics', label: '话题' },
  ];

  React.useEffect(() => {
    if (activeTab === 'trending') {
      setSearchParams({ sortBy: 'popular' });
    }
  }, [activeTab, setSearchParams]);

  const articles = getArticles();

  const renderContent = () => {
    switch (activeTab) {
      case 'categories':
        return (
          <div className="p-4">
            <div className="grid grid-cols-2 gap-3">
              {categories.map((category) => (
                <Link
                  key={category.id}
                  to={`/category/${category.id}`}
                  className="bg-x-dark-secondary rounded-xl p-4 hover:bg-x-dark-hover transition-colors"
                >
                  <div className="text-2xl mb-2">{category.icon}</div>
                  <div className="font-bold text-white">{category.name}</div>
                </Link>
              ))}
            </div>
          </div>
        );

      case 'tags':
        return (
          <div className="p-4">
            <div className="flex flex-wrap gap-2">
              {tags.map((tag) => (
                <Link
                  key={tag.id}
                  to={`/tag/${tag.id}`}
                  className="tag text-base px-4 py-2"
                  style={{ borderColor: tag.color, borderWidth: 1 }}
                >
                  <span
                    className="w-2 h-2 rounded-full mr-2"
                    style={{ backgroundColor: tag.color }}
                  />
                  {tag.name}
                </Link>
              ))}
            </div>
          </div>
        );

      case 'topics':
        return (
          <div className="divide-y divide-x-border">
            {topics.map((topic) => (
              <Link
                key={topic.id}
                to={`/topic/${topic.id}`}
                className="block px-4 py-4 hover:bg-x-dark-hover transition-colors"
              >
                <div className="flex items-center gap-2 mb-1">
                  <TopicIcon size={18} className="text-x-blue" />
                  <span className="font-bold text-white">#{topic.name}</span>
                </div>
                <div className="text-x-gray text-sm mb-1">{topic.description}</div>
                <div className="text-x-gray text-sm">{topic.articleCount} 篇文章</div>
              </Link>
            ))}
          </div>
        );

      default:
        return (
          <div>
            <div className="px-4 py-3 flex items-center gap-2 text-x-gray">
              <TrendingIcon size={18} />
              <span>热门文章</span>
            </div>
            <ArticleList articles={articles.slice(0, 10)} />
          </div>
        );
    }
  };

  return (
    <MainLayout>
      <PageHeader title="探索" />
      <TabNav tabs={tabs} activeTab={activeTab} onTabChange={setActiveTab} />
      {renderContent()}
    </MainLayout>
  );
};

export default ExplorePage;
