import React, { useState, useEffect } from 'react';
import { useSearchParams } from 'react-router-dom';
import { MainLayout, PageHeader } from '../components/Layout';
import { ArticleList } from '../components/Article';
import { TabNav, Select } from '../components/Common';
import { SearchIcon, FilterIcon } from '../components/Icons';
import { useArticleStore } from '../store';

const SearchPage: React.FC = () => {
  const [urlParams, setUrlParams] = useSearchParams();
  const [searchQuery, setSearchQuery] = useState(urlParams.get('q') || '');
  const [activeTab, setActiveTab] = useState('all');
  const [showFilters, setShowFilters] = useState(false);
  const [selectedCategory, setSelectedCategory] = useState('');
  const [sortBy, setSortBy] = useState<'latest' | 'popular' | 'mostViewed'>('latest');

  const { categories, searchArticles, setSearchParams } = useArticleStore();

  const tabs = [
    { id: 'all', label: '全部' },
    { id: 'original', label: '原创' },
    { id: 'repost', label: '转载' },
    { id: 'translation', label: '翻译' },
  ];

  const sortOptions = [
    { value: 'latest', label: '最新' },
    { value: 'popular', label: '最热' },
    { value: 'mostViewed', label: '最多浏览' },
  ];

  const categoryOptions = [
    { value: '', label: '全部分类' },
    ...categories.map((c) => ({ value: c.id, label: `${c.icon} ${c.name}` })),
  ];

  useEffect(() => {
    const params: Parameters<typeof setSearchParams>[0] = {
      keyword: searchQuery,
      sortBy,
    };

    if (activeTab !== 'all') {
      params.type = activeTab as 'original' | 'repost' | 'translation';
    }

    if (selectedCategory) {
      params.categoryId = selectedCategory;
    }

    setSearchParams(params);
  }, [searchQuery, activeTab, selectedCategory, sortBy, setSearchParams]);

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    setUrlParams({ q: searchQuery });
  };

  const articles = searchArticles({
    keyword: searchQuery,
    type: activeTab !== 'all' ? (activeTab as 'original' | 'repost' | 'translation') : undefined,
    categoryId: selectedCategory || undefined,
    sortBy,
  });

  return (
    <MainLayout>
      <PageHeader title="搜索" showBackButton />

      {/* Search Input */}
      <form onSubmit={handleSearch} className="px-4 py-3 border-b border-x-border">
        <div className="relative">
          <div className="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
            <SearchIcon size={18} className="text-x-gray" />
          </div>
          <input
            type="text"
            placeholder="搜索面试题、文章、话题..."
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
            className="w-full bg-x-dark-secondary border border-transparent rounded-full py-3 pl-12 pr-12 text-white placeholder-x-gray focus:border-x-blue focus:bg-x-dark transition-all duration-200"
          />
          <button
            type="button"
            onClick={() => setShowFilters(!showFilters)}
            className={`absolute inset-y-0 right-0 pr-4 flex items-center ${
              showFilters ? 'text-x-blue' : 'text-x-gray'
            }`}
          >
            <FilterIcon size={18} />
          </button>
        </div>
      </form>

      {/* Filters */}
      {showFilters && (
        <div className="px-4 py-3 border-b border-x-border bg-x-dark-secondary/50 animate-fadeIn">
          <div className="flex flex-wrap gap-4">
            <div className="flex-1 min-w-[200px]">
              <label className="block text-x-gray text-xs mb-1">分类</label>
              <Select
                options={categoryOptions}
                value={selectedCategory}
                onChange={setSelectedCategory}
                placeholder="选择分类"
              />
            </div>
            <div className="flex-1 min-w-[200px]">
              <label className="block text-x-gray text-xs mb-1">排序</label>
              <Select
                options={sortOptions}
                value={sortBy}
                onChange={(v) => setSortBy(v as typeof sortBy)}
              />
            </div>
          </div>
        </div>
      )}

      {/* Tabs */}
      <TabNav tabs={tabs} activeTab={activeTab} onTabChange={setActiveTab} />

      {/* Results */}
      {searchQuery ? (
        <div>
          <div className="px-4 py-3 text-x-gray text-sm">
            找到 <span className="text-white font-bold">{articles.length}</span> 个结果
          </div>
          <ArticleList
            articles={articles}
            emptyMessage={`没有找到与"${searchQuery}"相关的文章`}
          />
        </div>
      ) : (
        <div className="flex flex-col items-center justify-center py-16 px-4">
          <SearchIcon size={48} className="text-x-gray mb-4" />
          <div className="text-x-gray text-lg">输入关键词搜索面试题</div>
        </div>
      )}
    </MainLayout>
  );
};

export default SearchPage;
