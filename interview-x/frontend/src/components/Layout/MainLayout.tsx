import React from 'react';
import Sidebar from './Sidebar';
import RightSidebar from './RightSidebar';

interface MainLayoutProps {
  children: React.ReactNode;
  hideRightSidebar?: boolean;
}

const MainLayout: React.FC<MainLayoutProps> = ({ children, hideRightSidebar = false }) => {
  return (
    <div className="min-h-screen bg-x-dark">
      <div className="container mx-auto flex justify-center">
        {/* Left Sidebar */}
        <div className="w-20 xl:w-72 flex-shrink-0">
          <Sidebar />
        </div>

        {/* Main Content */}
        <main className="w-full max-w-[600px] min-h-screen border-x border-x-border">
          {children}
        </main>

        {/* Right Sidebar */}
        {!hideRightSidebar && (
          <div className="hidden lg:block w-80 xl:w-96 flex-shrink-0">
            <RightSidebar />
          </div>
        )}
      </div>
    </div>
  );
};

export default MainLayout;
