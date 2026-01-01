import React, { useEffect } from 'react';
import { CloseIcon } from '../Icons';

interface ModalProps {
  isOpen: boolean;
  onClose: () => void;
  title?: string;
  children: React.ReactNode;
  size?: 'sm' | 'md' | 'lg' | 'xl';
}

const Modal: React.FC<ModalProps> = ({
  isOpen,
  onClose,
  title,
  children,
  size = 'md',
}) => {
  useEffect(() => {
    if (isOpen) {
      document.body.style.overflow = 'hidden';
    } else {
      document.body.style.overflow = 'unset';
    }
    return () => {
      document.body.style.overflow = 'unset';
    };
  }, [isOpen]);

  if (!isOpen) return null;

  const sizeClasses = {
    sm: 'max-w-sm',
    md: 'max-w-md',
    lg: 'max-w-lg',
    xl: 'max-w-xl',
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center">
      {/* Overlay */}
      <div
        className="absolute inset-0 bg-gray-800/70"
        onClick={onClose}
      />

      {/* Modal Content */}
      <div
        className={`relative bg-x-dark rounded-2xl w-full ${sizeClasses[size]} mx-4 animate-fadeIn`}
      >
        {/* Header */}
        <div className="flex items-center gap-4 px-4 py-3 border-b border-x-border">
          <button
            onClick={onClose}
            className="icon-btn hover:bg-x-dark-hover"
          >
            <CloseIcon size={20} />
          </button>
          {title && <h2 className="text-xl font-bold">{title}</h2>}
        </div>

        {/* Body */}
        <div className="max-h-[80vh] overflow-y-auto">{children}</div>
      </div>
    </div>
  );
};

export default Modal;
