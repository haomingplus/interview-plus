import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import { SearchIcon, TrendingIcon } from '../Icons';
import { useArticleStore } from '../../store';

const RightSidebar: React.FC = () => {
  const [searchQuery, setSearchQuery] = useState('');
  const { topics, tags, setSearchParams } = useArticleStore();

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    if (searchQuery.trim()) {
      setSearchParams({ keyword: searchQuery.trim() });
      window.location.href = `/search?q=${encodeURIComponent(searchQuery.trim())}`;
    }
  };

  const trendingTopics = topics.slice(0, 5);
  const popularTags = tags.slice(0, 8);

  return (
    <aside className="sticky top-0 h-screen overflow-y-auto py-3 px-4">
      {/* Search Bar */}
      <form onSubmit={handleSearch} className="mb-4">
        <div className="relative">
          <div className="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
            <SearchIcon size={18} className="text-x-gray" />
          </div>
          <input
            type="text"
            placeholder="搜索面试题"
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
            className="w-full bg-x-dark-secondary border border-transparent rounded-full py-3 pl-12 pr-4 text-white placeholder-x-gray focus:border-x-blue focus:bg-x-dark transition-all duration-200"
          />
        </div>
      </form>

      {/* Trending Topics */}
      <div className="bg-x-dark-secondary rounded-2xl mb-4">
        <h2 className="px-4 py-3 text-xl font-bold flex items-center gap-2">
          <TrendingIcon size={20} className="text-x-blue" />
          热门话题
        </h2>
        <div className="divide-y divide-x-border">
          {trendingTopics.map((topic) => (
            <Link
              key={topic.id}
              to={`/topic/${topic.id}`}
              className="block px-4 py-3 hover:bg-x-dark-hover transition-colors duration-200"
            >
              <div className="text-x-gray text-xs">话题</div>
              <div className="font-bold text-white">#{topic.name}</div>
              <div className="text-x-gray text-sm">{topic.articleCount} 篇文章</div>
            </Link>
          ))}
        </div>
        <Link
          to="/explore"
          className="block px-4 py-3 text-x-blue hover:bg-x-dark-hover rounded-b-2xl transition-colors duration-200"
        >
          查看更多
        </Link>
      </div>

      {/* Popular Tags */}
      <div className="bg-x-dark-secondary rounded-2xl mb-4">
        <h2 className="px-4 py-3 text-xl font-bold">热门标签</h2>
        <div className="px-4 pb-4 flex flex-wrap gap-2">
          {popularTags.map((tag) => (
            <Link
              key={tag.id}
              to={`/tag/${tag.id}`}
              className="tag"
              style={{ borderColor: tag.color, borderWidth: 1 }}
            >
              {tag.name}
            </Link>
          ))}
        </div>
      </div>

      {/* Footer Links */}
      <div className="px-4 text-x-gray text-xs">
        <div className="flex flex-wrap gap-2">
          <a href="#" className="hover:underline">服务条款</a>
          <a href="#" className="hover:underline">隐私政策</a>
          <a href="#" className="hover:underline">Cookie政策</a>
          <a href="#" className="hover:underline">关于我们</a>
        </div>
        <div className="mt-2">© 2024 Interview X</div>
      </div>
    </aside>
  );
};

export default RightSidebar;
