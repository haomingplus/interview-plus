import { create } from 'zustand';
import { v4 as uuidv4 } from 'uuid';
import { Article, Comment, Category, Tag, Topic, ArticleFormData, SearchParams } from '../types';

// Mock 分类数据
const mockCategories: Category[] = [
  { id: '1', name: '前端开发', icon: '💻' },
  { id: '2', name: '后端开发', icon: '⚙️' },
  { id: '3', name: '算法与数据结构', icon: '🧮' },
  { id: '4', name: '系统设计', icon: '🏗️' },
  { id: '5', name: '数据库', icon: '🗄️' },
  { id: '6', name: '网络与安全', icon: '🔒' },
  { id: '7', name: 'DevOps', icon: '🚀' },
  { id: '8', name: '人工智能', icon: '🤖' },
];

// Mock 标签数据
const mockTags: Tag[] = [
  { id: '1', name: 'JavaScript', color: '#f7df1e' },
  { id: '2', name: 'TypeScript', color: '#3178c6' },
  { id: '3', name: 'React', color: '#61dafb' },
  { id: '4', name: 'Vue', color: '#42b883' },
  { id: '5', name: 'Node.js', color: '#339933' },
  { id: '6', name: 'Python', color: '#3776ab' },
  { id: '7', name: 'Go', color: '#00add8' },
  { id: '8', name: 'Java', color: '#007396' },
  { id: '9', name: 'SQL', color: '#e48e00' },
  { id: '10', name: 'Redis', color: '#dc382d' },
  { id: '11', name: 'Docker', color: '#2496ed' },
  { id: '12', name: 'Kubernetes', color: '#326ce5' },
];

// Mock 话题数据
const mockTopics: Topic[] = [
  { id: '1', name: '面试经验', description: '分享面试经历和心得', articleCount: 128 },
  { id: '2', name: '八股文精选', description: '常见面试题目汇总', articleCount: 256 },
  { id: '3', name: '算法刷题', description: 'LeetCode等算法题解析', articleCount: 512 },
  { id: '4', name: '项目实战', description: '实际项目经验分享', articleCount: 89 },
  { id: '5', name: '职业规划', description: '技术人员职业发展', articleCount: 67 },
];

// Mock 文章数据
const mockArticles: Article[] = [
  {
    id: '1',
    title: 'React Hooks 面试题精选：从基础到进阶',
    content: `## 什么是 React Hooks？

React Hooks 是 React 16.8 引入的新特性，它可以让你在不编写 class 组件的情况下使用 state 和其他 React 特性。

## 常见的 Hooks

### useState
\`\`\`javascript
const [state, setState] = useState(initialState);
\`\`\`

### useEffect
\`\`\`javascript
useEffect(() => {
  // 副作用逻辑
  return () => {
    // 清理函数
  };
}, [dependencies]);
\`\`\`

### useCallback 与 useMemo 的区别
- useCallback 返回一个记忆化的回调函数
- useMemo 返回一个记忆化的值

## 面试常问问题

1. **Hooks 的规则是什么？**
   - 只在最顶层使用 Hook
   - 只在 React 函数中调用 Hook

2. **useEffect 的依赖数组有什么作用？**
   - 控制 effect 何时重新执行
   - 空数组表示只在挂载时执行一次

3. **如何优化 React 组件性能？**
   - 使用 React.memo
   - 使用 useCallback 和 useMemo
   - 避免不必要的重渲染`,
    summary: '全面解析 React Hooks 的核心概念和常见面试题，包括 useState、useEffect、useCallback、useMemo 等 Hooks 的使用方法和最佳实践。',
    coverImage: 'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=800',
    category: mockCategories[0],
    tags: [mockTags[0], mockTags[1], mockTags[2]],
    topics: [mockTopics[1]],
    type: 'original',
    visibility: 'public',
    creativeStatement: '本文为原创内容，转载请注明出处',
    authorName: '前端小王',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Felix',
    authorHandle: 'frontend_wang',
    createdAt: '2024-01-15T10:30:00Z',
    updatedAt: '2024-01-15T10:30:00Z',
    views: 2341,
    likes: 156,
    comments: 23,
    bookmarks: 89,
    shares: 12,
    isLiked: false,
    isBookmarked: false,
  },
  {
    id: '2',
    title: '深入理解 JavaScript 事件循环机制',
    content: `## 事件循环概述

JavaScript 是单线程语言，但通过事件循环（Event Loop）机制实现了异步非阻塞的运行方式。

## 核心概念

### 调用栈（Call Stack）
执行上下文的栈结构，遵循后进先出原则。

### 任务队列（Task Queue）
- 宏任务：setTimeout, setInterval, I/O, UI rendering
- 微任务：Promise.then, MutationObserver, queueMicrotask

## 执行顺序

\`\`\`javascript
console.log('1');
setTimeout(() => console.log('2'), 0);
Promise.resolve().then(() => console.log('3'));
console.log('4');
// 输出: 1, 4, 3, 2
\`\`\`

## 面试高频题

请说出以下代码的输出顺序：

\`\`\`javascript
async function async1() {
  console.log('async1 start');
  await async2();
  console.log('async1 end');
}

async function async2() {
  console.log('async2');
}

console.log('script start');
setTimeout(() => console.log('setTimeout'), 0);
async1();
new Promise((resolve) => {
  console.log('promise1');
  resolve();
}).then(() => console.log('promise2'));
console.log('script end');
\`\`\``,
    summary: '深入剖析 JavaScript 事件循环机制，理解宏任务与微任务的执行顺序，掌握异步编程的核心原理。',
    coverImage: 'https://images.unsplash.com/photo-1627398242454-45a1465c2479?w=800',
    category: mockCategories[0],
    tags: [mockTags[0]],
    topics: [mockTopics[1], mockTopics[2]],
    type: 'original',
    visibility: 'public',
    authorName: 'JS忍者',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ninja',
    authorHandle: 'js_ninja',
    createdAt: '2024-01-14T15:20:00Z',
    updatedAt: '2024-01-14T15:20:00Z',
    views: 3567,
    likes: 234,
    comments: 45,
    bookmarks: 178,
    shares: 34,
    isLiked: true,
    isBookmarked: true,
  },
  {
    id: '3',
    title: 'LeetCode 高频算法题解析：二叉树遍历',
    content: `## 二叉树遍历方式

### 前序遍历（根-左-右）
\`\`\`python
def preorderTraversal(root):
    if not root:
        return []
    return [root.val] + preorderTraversal(root.left) + preorderTraversal(root.right)
\`\`\`

### 中序遍历（左-根-右）
\`\`\`python
def inorderTraversal(root):
    if not root:
        return []
    return inorderTraversal(root.left) + [root.val] + inorderTraversal(root.right)
\`\`\`

### 后序遍历（左-右-根）
\`\`\`python
def postorderTraversal(root):
    if not root:
        return []
    return postorderTraversal(root.left) + postorderTraversal(root.right) + [root.val]
\`\`\`

### 层序遍历（BFS）
\`\`\`python
from collections import deque

def levelOrder(root):
    if not root:
        return []
    result = []
    queue = deque([root])
    while queue:
        level = []
        for _ in range(len(queue)):
            node = queue.popleft()
            level.append(node.val)
            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)
        result.append(level)
    return result
\`\`\`

## 时间复杂度分析
所有遍历方式的时间复杂度都是 O(n)，其中 n 是节点数量。`,
    summary: 'LeetCode 高频面试题：二叉树的四种遍历方式（前序、中序、后序、层序）的递归与迭代实现。',
    coverImage: 'https://images.unsplash.com/photo-1509228468518-180dd4864904?w=800',
    category: mockCategories[2],
    tags: [mockTags[5]],
    topics: [mockTopics[2]],
    type: 'original',
    visibility: 'public',
    authorName: '算法大师',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Master',
    authorHandle: 'algo_master',
    createdAt: '2024-01-13T09:00:00Z',
    updatedAt: '2024-01-13T09:00:00Z',
    views: 5678,
    likes: 456,
    comments: 78,
    bookmarks: 345,
    shares: 56,
    isLiked: false,
    isBookmarked: true,
  },
  {
    id: '4',
    title: '系统设计面试：如何设计一个短链接服务？',
    content: `## 需求分析

### 功能需求
1. 给定一个长 URL，生成短链接
2. 用户访问短链接时，重定向到原始 URL
3. 短链接可以设置过期时间
4. 支持自定义短链接

### 非功能需求
- 高可用性
- 低延迟
- 高并发

## 系统设计

### 短链接生成算法
1. **哈希函数**: MD5/SHA256 取前 7 位
2. **自增 ID + Base62**: 将数据库自增 ID 转换为 62 进制

### 数据库设计
\`\`\`sql
CREATE TABLE urls (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    short_code VARCHAR(10) UNIQUE NOT NULL,
    original_url TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP,
    click_count BIGINT DEFAULT 0
);
\`\`\`

### 架构图
\`\`\`
[用户] -> [负载均衡] -> [应用服务器集群] -> [缓存层(Redis)] -> [数据库(MySQL)]
\`\`\`

## 容量估算
- 假设每天新增 1000 万条短链接
- 每条记录约 500 字节
- 每天存储量：500B × 10M = 5GB
- 每年存储量：5GB × 365 = 1.8TB`,
    summary: '系统设计面试经典题目：从需求分析到架构设计，完整讲解如何设计一个高可用的短链接服务。',
    coverImage: 'https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800',
    category: mockCategories[3],
    tags: [mockTags[8], mockTags[9]],
    topics: [mockTopics[1], mockTopics[3]],
    type: 'original',
    visibility: 'public',
    authorName: '架构师老李',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Architect',
    authorHandle: 'arch_li',
    createdAt: '2024-01-12T14:00:00Z',
    updatedAt: '2024-01-12T14:00:00Z',
    views: 4321,
    likes: 321,
    comments: 56,
    bookmarks: 234,
    shares: 45,
    isLiked: true,
    isBookmarked: false,
  },
  {
    id: '5',
    title: '我的字节跳动前端面试经历分享',
    content: `## 背景

三年前端开发经验，主要技术栈是 React + TypeScript，投递的是抖音电商前端岗位。

## 一面（技术面 60min）

### 项目相关
1. 介绍一个最有挑战的项目
2. 项目中遇到的性能问题如何解决
3. 微前端架构的选型考虑

### 技术题目
1. 手写防抖节流
2. Promise.all 的实现
3. React Fiber 架构原理
4. HTTP 缓存机制

## 二面（技术面 60min）

### 算法题
1. 两数之和（LeetCode 1）
2. 有效括号（LeetCode 20）
3. 合并两个有序链表（LeetCode 21）

### 系统设计
设计一个实时协作编辑器

## 三面（主管面 45min）

1. 职业规划
2. 团队协作经历
3. 如何学习新技术
4. 对前端发展的看法

## 总结

整体面试难度中等偏上，重点考察：
- 项目深度
- 基础知识扎实程度
- 算法能力
- 系统设计思维`,
    summary: '分享我在字节跳动的前端面试经历，包括三轮面试的具体题目和个人总结。',
    category: mockCategories[0],
    tags: [mockTags[0], mockTags[1], mockTags[2]],
    topics: [mockTopics[0]],
    type: 'original',
    visibility: 'public',
    authorName: '面试达人',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Daren',
    authorHandle: 'interview_daren',
    createdAt: '2024-01-11T11:30:00Z',
    updatedAt: '2024-01-11T11:30:00Z',
    views: 8765,
    likes: 567,
    comments: 89,
    bookmarks: 432,
    shares: 123,
    isLiked: false,
    isBookmarked: false,
  },
];

// Mock 评论数据
const mockComments: Comment[] = [
  {
    id: '1',
    articleId: '1',
    content: '写得很好，对 Hooks 的理解更深入了！',
    authorName: '小明',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ming',
    createdAt: '2024-01-15T11:00:00Z',
    likes: 12,
    isLiked: false,
  },
  {
    id: '2',
    articleId: '1',
    content: '请问 useCallback 和 useMemo 在实际项目中应该怎么选择使用？',
    authorName: '前端新手',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Newbie',
    createdAt: '2024-01-15T12:30:00Z',
    likes: 5,
    isLiked: true,
  },
  {
    id: '3',
    articleId: '2',
    content: '事件循环那道题的答案是什么？',
    authorName: '好奇宝宝',
    authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Curious',
    createdAt: '2024-01-14T16:00:00Z',
    likes: 8,
    isLiked: false,
  },
];

interface ArticleStore {
  articles: Article[];
  categories: Category[];
  tags: Tag[];
  topics: Topic[];
  comments: Comment[];
  searchParams: SearchParams;

  // Actions
  getArticles: () => Article[];
  getArticleById: (id: string) => Article | undefined;
  createArticle: (data: ArticleFormData) => Article;
  updateArticle: (id: string, data: Partial<ArticleFormData>) => Article | undefined;
  deleteArticle: (id: string) => void;
  searchArticles: (params: SearchParams) => Article[];
  setSearchParams: (params: SearchParams) => void;

  // Interactions
  toggleLike: (articleId: string) => void;
  toggleBookmark: (articleId: string) => void;
  incrementShare: (articleId: string) => void;
  incrementView: (articleId: string) => void;

  // Comments
  getCommentsByArticleId: (articleId: string) => Comment[];
  addComment: (articleId: string, content: string) => Comment;
  toggleCommentLike: (commentId: string) => void;
}

export const useArticleStore = create<ArticleStore>((set, get) => ({
  articles: mockArticles,
  categories: mockCategories,
  tags: mockTags,
  topics: mockTopics,
  comments: mockComments,
  searchParams: {},

  getArticles: () => {
    const { articles, searchParams } = get();
    let filtered = [...articles];

    if (searchParams.keyword) {
      const keyword = searchParams.keyword.toLowerCase();
      filtered = filtered.filter(
        (a) =>
          a.title.toLowerCase().includes(keyword) ||
          a.content.toLowerCase().includes(keyword) ||
          a.summary.toLowerCase().includes(keyword)
      );
    }

    if (searchParams.categoryId) {
      filtered = filtered.filter((a) => a.category.id === searchParams.categoryId);
    }

    if (searchParams.tagIds && searchParams.tagIds.length > 0) {
      filtered = filtered.filter((a) =>
        a.tags.some((t) => searchParams.tagIds!.includes(t.id))
      );
    }

    if (searchParams.topicId) {
      filtered = filtered.filter((a) =>
        a.topics.some((t) => t.id === searchParams.topicId)
      );
    }

    if (searchParams.type) {
      filtered = filtered.filter((a) => a.type === searchParams.type);
    }

    // Sort
    switch (searchParams.sortBy) {
      case 'popular':
        filtered.sort((a, b) => b.likes - a.likes);
        break;
      case 'mostViewed':
        filtered.sort((a, b) => b.views - a.views);
        break;
      default:
        filtered.sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime());
    }

    return filtered;
  },

  getArticleById: (id: string) => {
    return get().articles.find((a) => a.id === id);
  },

  createArticle: (data: ArticleFormData) => {
    const { articles, categories, tags, topics } = get();
    const newArticle: Article = {
      id: uuidv4(),
      title: data.title,
      content: data.content,
      summary: data.summary,
      coverImage: data.coverImage,
      category: categories.find((c) => c.id === data.categoryId) || categories[0],
      tags: tags.filter((t) => data.tagIds.includes(t.id)),
      topics: topics.filter((t) => data.topicIds.includes(t.id)),
      type: data.type,
      visibility: data.visibility,
      creativeStatement: data.creativeStatement,
      authorName: '当前用户',
      authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=CurrentUser',
      authorHandle: 'current_user',
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
      views: 0,
      likes: 0,
      comments: 0,
      bookmarks: 0,
      shares: 0,
      isLiked: false,
      isBookmarked: false,
    };

    set({ articles: [newArticle, ...articles] });
    return newArticle;
  },

  updateArticle: (id: string, data: Partial<ArticleFormData>) => {
    const { articles, categories, tags, topics } = get();
    const index = articles.findIndex((a) => a.id === id);
    if (index === -1) return undefined;

    const updated = { ...articles[index] };
    if (data.title) updated.title = data.title;
    if (data.content) updated.content = data.content;
    if (data.summary) updated.summary = data.summary;
    if (data.coverImage !== undefined) updated.coverImage = data.coverImage;
    if (data.categoryId) {
      updated.category = categories.find((c) => c.id === data.categoryId) || updated.category;
    }
    if (data.tagIds) {
      updated.tags = tags.filter((t) => data.tagIds!.includes(t.id));
    }
    if (data.topicIds) {
      updated.topics = topics.filter((t) => data.topicIds!.includes(t.id));
    }
    if (data.type) updated.type = data.type;
    if (data.visibility) updated.visibility = data.visibility;
    if (data.creativeStatement !== undefined) updated.creativeStatement = data.creativeStatement;
    updated.updatedAt = new Date().toISOString();

    const newArticles = [...articles];
    newArticles[index] = updated;
    set({ articles: newArticles });
    return updated;
  },

  deleteArticle: (id: string) => {
    set({ articles: get().articles.filter((a) => a.id !== id) });
  },

  searchArticles: (params: SearchParams) => {
    set({ searchParams: params });
    return get().getArticles();
  },

  setSearchParams: (params: SearchParams) => {
    set({ searchParams: params });
  },

  toggleLike: (articleId: string) => {
    const { articles } = get();
    const index = articles.findIndex((a) => a.id === articleId);
    if (index === -1) return;

    const article = articles[index];
    const newArticles = [...articles];
    newArticles[index] = {
      ...article,
      isLiked: !article.isLiked,
      likes: article.isLiked ? article.likes - 1 : article.likes + 1,
    };
    set({ articles: newArticles });
  },

  toggleBookmark: (articleId: string) => {
    const { articles } = get();
    const index = articles.findIndex((a) => a.id === articleId);
    if (index === -1) return;

    const article = articles[index];
    const newArticles = [...articles];
    newArticles[index] = {
      ...article,
      isBookmarked: !article.isBookmarked,
      bookmarks: article.isBookmarked ? article.bookmarks - 1 : article.bookmarks + 1,
    };
    set({ articles: newArticles });
  },

  incrementShare: (articleId: string) => {
    const { articles } = get();
    const index = articles.findIndex((a) => a.id === articleId);
    if (index === -1) return;

    const newArticles = [...articles];
    newArticles[index] = {
      ...articles[index],
      shares: articles[index].shares + 1,
    };
    set({ articles: newArticles });
  },

  incrementView: (articleId: string) => {
    const { articles } = get();
    const index = articles.findIndex((a) => a.id === articleId);
    if (index === -1) return;

    const newArticles = [...articles];
    newArticles[index] = {
      ...articles[index],
      views: articles[index].views + 1,
    };
    set({ articles: newArticles });
  },

  getCommentsByArticleId: (articleId: string) => {
    return get().comments.filter((c) => c.articleId === articleId);
  },

  addComment: (articleId: string, content: string) => {
    const { comments, articles } = get();
    const newComment: Comment = {
      id: uuidv4(),
      articleId,
      content,
      authorName: '当前用户',
      authorAvatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=CurrentUser',
      createdAt: new Date().toISOString(),
      likes: 0,
      isLiked: false,
    };

    // Update article comment count
    const articleIndex = articles.findIndex((a) => a.id === articleId);
    if (articleIndex !== -1) {
      const newArticles = [...articles];
      newArticles[articleIndex] = {
        ...articles[articleIndex],
        comments: articles[articleIndex].comments + 1,
      };
      set({ comments: [...comments, newComment], articles: newArticles });
    } else {
      set({ comments: [...comments, newComment] });
    }

    return newComment;
  },

  toggleCommentLike: (commentId: string) => {
    const { comments } = get();
    const index = comments.findIndex((c) => c.id === commentId);
    if (index === -1) return;

    const comment = comments[index];
    const newComments = [...comments];
    newComments[index] = {
      ...comment,
      isLiked: !comment.isLiked,
      likes: comment.isLiked ? comment.likes - 1 : comment.likes + 1,
    };
    set({ comments: newComments });
  },
}));
