import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import {
  LogoIcon,
  HomeIcon,
  SearchIcon,
  ExploreIcon,
  BookmarkIcon,
  PlusIcon,
} from '../Icons';

interface NavItemProps {
  to: string;
  icon: React.ReactNode;
  label: string;
  isActive: boolean;
}

const NavItem: React.FC<NavItemProps> = ({ to, icon, label, isActive }) => (
  <Link
    to={to}
    className={`flex items-center gap-4 px-4 py-3 rounded-full transition-colors duration-200 hover:bg-x-dark-hover ${
      isActive ? 'font-bold' : ''
    }`}
  >
    <span className="w-7 h-7 flex items-center justify-center">{icon}</span>
    <span className="text-xl hidden xl:block">{label}</span>
  </Link>
);

const Sidebar: React.FC = () => {
  const location = useLocation();

  const navItems = [
    { to: '/', icon: <HomeIcon size={26} />, label: '首页' },
    { to: '/explore', icon: <ExploreIcon size={26} />, label: '探索' },
    { to: '/search', icon: <SearchIcon size={26} />, label: '搜索' },
    { to: '/bookmarks', icon: <BookmarkIcon size={26} />, label: '收藏夹' },
  ];

  return (
    <header className="sticky top-0 h-screen flex flex-col items-end xl:items-start px-2 xl:px-4">
      <div className="flex flex-col h-full py-1">
        {/* Logo */}
        <Link
          to="/"
          className="p-3 rounded-full hover:bg-x-dark-hover transition-colors duration-200 mb-2"
        >
          <LogoIcon size={30} className="text-white" />
        </Link>

        {/* Navigation */}
        <nav className="flex-1">
          {navItems.map((item) => (
            <NavItem
              key={item.to}
              to={item.to}
              icon={item.icon}
              label={item.label}
              isActive={location.pathname === item.to}
            />
          ))}
        </nav>

        {/* Post Button */}
        <Link
          to="/compose"
          className="w-12 h-12 xl:w-full xl:h-auto xl:py-3 bg-x-blue hover:bg-x-blue-hover rounded-full flex items-center justify-center transition-colors duration-200 mt-4 mb-4"
        >
          <PlusIcon size={24} className="xl:hidden" />
          <span className="hidden xl:block text-lg font-bold">发布文章</span>
        </Link>

        {/* User Profile (Mock) */}
        <div className="flex items-center gap-3 p-3 rounded-full hover:bg-x-dark-hover cursor-pointer transition-colors duration-200 mb-3">
          <img
            src="https://api.dicebear.com/7.x/avataaars/svg?seed=CurrentUser"
            alt="Profile"
            className="w-10 h-10 rounded-full"
          />
          <div className="hidden xl:block">
            <div className="font-bold text-white text-sm">当前用户</div>
            <div className="text-x-gray text-sm">@current_user</div>
          </div>
        </div>
      </div>
    </header>
  );
};

export default Sidebar;
