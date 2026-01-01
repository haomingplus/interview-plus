import React from 'react';
import { Routes, Route } from 'react-router-dom';
import {
  HomePage,
  ArticleDetailPage,
  ComposePage,
  EditPage,
  SearchPage,
  ExplorePage,
  BookmarksPage,
  CategoryPage,
  TagPage,
  TopicPage,
} from './pages';

const App: React.FC = () => {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/article/:id" element={<ArticleDetailPage />} />
      <Route path="/compose" element={<ComposePage />} />
      <Route path="/edit/:id" element={<EditPage />} />
      <Route path="/search" element={<SearchPage />} />
      <Route path="/explore" element={<ExplorePage />} />
      <Route path="/bookmarks" element={<BookmarksPage />} />
      <Route path="/category/:id" element={<CategoryPage />} />
      <Route path="/tag/:id" element={<TagPage />} />
      <Route path="/topic/:id" element={<TopicPage />} />
    </Routes>
  );
};

export default App;
