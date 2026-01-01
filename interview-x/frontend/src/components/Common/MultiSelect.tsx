import React from 'react';
import { CloseIcon, CheckIcon } from '../Icons';

interface Option {
  value: string;
  label: string;
  color?: string;
}

interface MultiSelectProps {
  options: Option[];
  selectedValues: string[];
  onChange: (values: string[]) => void;
  placeholder?: string;
  maxSelected?: number;
}

const MultiSelect: React.FC<MultiSelectProps> = ({
  options,
  selectedValues,
  onChange,
  placeholder = '请选择',
  maxSelected,
}) => {
  const [isOpen, setIsOpen] = React.useState(false);

  const handleToggle = (value: string) => {
    if (selectedValues.includes(value)) {
      onChange(selectedValues.filter((v) => v !== value));
    } else {
      if (maxSelected && selectedValues.length >= maxSelected) {
        return;
      }
      onChange([...selectedValues, value]);
    }
  };

  const handleRemove = (value: string, e: React.MouseEvent) => {
    e.stopPropagation();
    onChange(selectedValues.filter((v) => v !== value));
  };

  const selectedOptions = options.filter((opt) => selectedValues.includes(opt.value));

  return (
    <div className="relative">
      {/* Selected Items Display */}
      <div
        onClick={() => setIsOpen(!isOpen)}
        className="input cursor-pointer min-h-[48px] flex flex-wrap gap-2 items-center"
      >
        {selectedOptions.length > 0 ? (
          selectedOptions.map((option) => (
            <span
              key={option.value}
              className="inline-flex items-center gap-1 px-2 py-1 bg-x-dark-secondary rounded-full text-sm"
              style={{ borderColor: option.color, borderWidth: option.color ? 1 : 0 }}
            >
              {option.label}
              <button
                onClick={(e) => handleRemove(option.value, e)}
                className="hover:text-x-blue"
              >
                <CloseIcon size={14} />
              </button>
            </span>
          ))
        ) : (
          <span className="text-x-gray">{placeholder}</span>
        )}
      </div>

      {/* Dropdown */}
      {isOpen && (
        <>
          <div className="fixed inset-0 z-10" onClick={() => setIsOpen(false)} />
          <div className="absolute top-full left-0 right-0 mt-2 bg-x-dark-secondary border border-x-border rounded-xl overflow-hidden z-20 max-h-60 overflow-y-auto animate-fadeIn">
            {options.map((option) => {
              const isSelected = selectedValues.includes(option.value);
              const isDisabled = !isSelected && !!maxSelected && selectedValues.length >= maxSelected;

              return (
                <button
                  key={option.value}
                  onClick={() => handleToggle(option.value)}
                  disabled={isDisabled}
                  className={`w-full px-4 py-3 flex items-center justify-between text-left hover:bg-x-dark-hover transition-colors ${
                    isDisabled ? 'opacity-50 cursor-not-allowed' : ''
                  }`}
                >
                  <span className="flex items-center gap-2">
                    {option.color && (
                      <span
                        className="w-3 h-3 rounded-full"
                        style={{ backgroundColor: option.color }}
                      />
                    )}
                    {option.label}
                  </span>
                  {isSelected && <CheckIcon size={18} className="text-x-blue" />}
                </button>
              );
            })}
          </div>
        </>
      )}
    </div>
  );
};

export default MultiSelect;
