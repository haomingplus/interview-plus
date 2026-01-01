import React, { useState, useEffect } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { MainLayout, PageHeader } from '../components/Layout';
import { Select, MultiSelect } from '../components/Common';
import { CloseIcon } from '../components/Icons';
import { ArticleFormData, ArticleType, VisibilityType } from '../types';
import { useArticleStore } from '../store';

const EditPage: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  const { categories, tags, topics, getArticleById, updateArticle } = useArticleStore();

  const article = getArticleById(id || '');

  const [formData, setFormData] = useState<ArticleFormData>({
    title: '',
    content: '',
    summary: '',
    coverImage: '',
    categoryId: '',
    tagIds: [],
    topicIds: [],
    type: 'original',
    visibility: 'public',
    creativeStatement: '',
  });

  const [isSubmitting, setIsSubmitting] = useState(false);

  useEffect(() => {
    if (article) {
      setFormData({
        title: article.title,
        content: article.content,
        summary: article.summary,
        coverImage: article.coverImage || '',
        categoryId: article.category.id,
        tagIds: article.tags.map((t) => t.id),
        topicIds: article.topics.map((t) => t.id),
        type: article.type,
        visibility: article.visibility,
        creativeStatement: article.creativeStatement || '',
      });
    }
  }, [article]);

  if (!article) {
    return (
      <MainLayout>
        <PageHeader title="编辑文章" showBackButton />
        <div className="flex flex-col items-center justify-center py-16">
          <div className="text-x-gray text-lg">文章不存在</div>
        </div>
      </MainLayout>
    );
  }

  const articleTypeOptions = [
    { value: 'original', label: '原创' },
    { value: 'repost', label: '转载' },
    { value: 'translation', label: '翻译' },
  ];

  const visibilityOptions = [
    { value: 'public', label: '公开' },
    { value: 'followers', label: '仅关注者可见' },
    { value: 'private', label: '仅自己可见' },
  ];

  const categoryOptions = categories.map((c) => ({
    value: c.id,
    label: `${c.icon} ${c.name}`,
  }));

  const tagOptions = tags.map((t) => ({
    value: t.id,
    label: t.name,
    color: t.color,
  }));

  const topicOptions = topics.map((t) => ({
    value: t.id,
    label: t.name,
  }));

  const handleChange = (field: keyof ArticleFormData, value: string | string[]) => {
    setFormData((prev) => ({ ...prev, [field]: value }));
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!formData.title.trim()) {
      alert('请输入文章标题');
      return;
    }
    if (!formData.content.trim()) {
      alert('请输入文章内容');
      return;
    }
    if (!formData.categoryId) {
      alert('请选择文章分类');
      return;
    }

    setIsSubmitting(true);

    try {
      updateArticle(id!, formData);
      navigate(`/article/${id}`);
    } catch (error) {
      alert('保存失败，请重试');
    } finally {
      setIsSubmitting(false);
    }
  };

  const isValid = formData.title.trim() && formData.content.trim() && formData.categoryId;

  return (
    <MainLayout hideRightSidebar>
      <PageHeader
        title="编辑文章"
        showBackButton
        rightContent={
          <button
            onClick={handleSubmit}
            disabled={!isValid || isSubmitting}
            className="btn-primary px-5 py-2 text-sm font-bold disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {isSubmitting ? '保存中...' : '保存'}
          </button>
        }
      />

      <form onSubmit={handleSubmit} className="p-4">
        {/* Title */}
        <div className="mb-4">
          <input
            type="text"
            placeholder="输入文章标题..."
            value={formData.title}
            onChange={(e) => handleChange('title', e.target.value)}
            className="w-full bg-transparent text-2xl font-bold text-white placeholder-x-gray focus:outline-none border-b border-x-border pb-3"
            maxLength={100}
          />
        </div>

        {/* Content */}
        <div className="mb-4">
          <textarea
            placeholder="输入文章内容（支持Markdown格式）..."
            value={formData.content}
            onChange={(e) => handleChange('content', e.target.value)}
            className="textarea min-h-[300px] text-lg"
            rows={15}
          />
        </div>

        {/* Summary */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">文章摘要</label>
          <textarea
            placeholder="简短描述文章内容..."
            value={formData.summary}
            onChange={(e) => handleChange('summary', e.target.value)}
            className="textarea"
            rows={3}
            maxLength={200}
          />
        </div>

        {/* Cover Image */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">封面图片</label>
          <div className="flex items-center gap-3">
            <input
              type="text"
              placeholder="输入图片URL..."
              value={formData.coverImage || ''}
              onChange={(e) => handleChange('coverImage', e.target.value)}
              className="input flex-1"
            />
            {formData.coverImage && (
              <button
                type="button"
                onClick={() => handleChange('coverImage', '')}
                className="icon-btn text-x-gray hover:text-red-500"
              >
                <CloseIcon size={20} />
              </button>
            )}
          </div>
          {formData.coverImage && (
            <div className="mt-2 rounded-xl overflow-hidden">
              <img
                src={formData.coverImage}
                alt="Cover preview"
                className="w-full h-48 object-cover"
                onError={(e) => {
                  (e.target as HTMLImageElement).style.display = 'none';
                }}
              />
            </div>
          )}
        </div>

        {/* Category */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">
            文章分类 <span className="text-red-500">*</span>
          </label>
          <Select
            options={categoryOptions}
            value={formData.categoryId}
            onChange={(v) => handleChange('categoryId', v)}
            placeholder="选择分类"
          />
        </div>

        {/* Tags */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">标签（最多5个）</label>
          <MultiSelect
            options={tagOptions}
            selectedValues={formData.tagIds}
            onChange={(v) => handleChange('tagIds', v)}
            placeholder="选择标签"
            maxSelected={5}
          />
        </div>

        {/* Topics */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">话题</label>
          <MultiSelect
            options={topicOptions}
            selectedValues={formData.topicIds}
            onChange={(v) => handleChange('topicIds', v)}
            placeholder="选择话题"
            maxSelected={3}
          />
        </div>

        {/* Article Type */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">文章类型</label>
          <div className="flex gap-4">
            {articleTypeOptions.map((opt) => (
              <label key={opt.value} className="flex items-center gap-2 cursor-pointer">
                <input
                  type="radio"
                  name="articleType"
                  value={opt.value}
                  checked={formData.type === opt.value}
                  onChange={(e) => handleChange('type', e.target.value as ArticleType)}
                  className="w-4 h-4 accent-x-blue"
                />
                <span className="text-white">{opt.label}</span>
              </label>
            ))}
          </div>
        </div>

        {/* Creative Statement */}
        <div className="mb-4">
          <label className="block text-x-gray text-sm mb-2">创作声明</label>
          <textarea
            placeholder="例如：本文为原创内容，转载请注明出处..."
            value={formData.creativeStatement || ''}
            onChange={(e) => handleChange('creativeStatement', e.target.value)}
            className="textarea"
            rows={2}
          />
        </div>

        {/* Visibility */}
        <div className="mb-6">
          <label className="block text-x-gray text-sm mb-2">可见范围</label>
          <Select
            options={visibilityOptions}
            value={formData.visibility}
            onChange={(v) => handleChange('visibility', v as VisibilityType)}
          />
        </div>

        {/* Submit Button (Mobile) */}
        <button
          type="submit"
          disabled={!isValid || isSubmitting}
          className="w-full btn-primary py-3 text-lg font-bold disabled:opacity-50 disabled:cursor-not-allowed lg:hidden"
        >
          {isSubmitting ? '保存中...' : '保存修改'}
        </button>
      </form>
    </MainLayout>
  );
};

export default EditPage;
