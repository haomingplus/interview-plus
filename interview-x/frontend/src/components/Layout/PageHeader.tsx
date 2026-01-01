import React from 'react';
import { useNavigate } from 'react-router-dom';
import { ArrowLeftIcon } from '../Icons';

interface PageHeaderProps {
  title: string;
  subtitle?: string;
  showBackButton?: boolean;
  rightContent?: React.ReactNode;
}

const PageHeader: React.FC<PageHeaderProps> = ({
  title,
  subtitle,
  showBackButton = false,
  rightContent,
}) => {
  const navigate = useNavigate();

  return (
    <div className="sticky top-0 z-10 bg-x-dark/80 backdrop-blur-md border-b border-x-border">
      <div className="flex items-center gap-4 px-4 py-3">
        {showBackButton && (
          <button
            onClick={() => navigate(-1)}
            className="icon-btn hover:bg-x-dark-hover"
          >
            <ArrowLeftIcon size={20} />
          </button>
        )}
        <div className="flex-1">
          <h1 className="text-xl font-bold text-white">{title}</h1>
          {subtitle && <p className="text-x-gray text-sm">{subtitle}</p>}
        </div>
        {rightContent && <div>{rightContent}</div>}
      </div>
    </div>
  );
};

export default PageHeader;
