/**
 * Vue Router 配置
 *
 * 定义应用的所有路由和导航守卫
 */
import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'
import { useUserStore } from '@/stores/user'

// 路由配置
const routes: RouteRecordRaw[] = [
  {
    path: '/',
    component: () => import('@/components/layout/AppLayout.vue'),
    children: [
      {
        path: '',
        name: 'Home',
        component: () => import('@/views/Home.vue'),
        meta: { title: '首页' },
      },
      {
        path: 'explore',
        name: 'Explore',
        component: () => import('@/views/Explore.vue'),
        meta: { title: '探索' },
      },
      {
        path: 'article/:id',
        name: 'ArticleDetail',
        component: () => import('@/views/article/ArticleDetail.vue'),
        meta: { title: '文章详情' },
      },
      {
        path: 'search',
        name: 'Search',
        component: () => import('@/views/article/ArticleSearch.vue'),
        meta: { title: '搜索' },
      },
      {
        path: 'category/:id',
        name: 'Category',
        component: () => import('@/views/article/ArticleCategory.vue'),
        meta: { title: '分类' },
      },
      {
        path: 'user/:id',
        name: 'UserProfile',
        component: () => import('@/views/user/UserProfile.vue'),
        meta: { title: '用户主页' },
      },
      {
        path: 'notifications',
        name: 'Notifications',
        component: () => import('@/views/Notifications.vue'),
        meta: { title: '通知', requiresAuth: true },
      },
      {
        path: 'messages',
        name: 'Messages',
        component: () => import('@/views/Messages.vue'),
        meta: { title: '消息', requiresAuth: true },
      },
      {
        path: 'bookmarks',
        name: 'Bookmarks',
        component: () => import('@/views/Bookmarks.vue'),
        meta: { title: '收藏', requiresAuth: true },
      },
    ],
  },
  {
    path: '/write',
    name: 'Write',
    component: () => import('@/views/article/ArticleWrite.vue'),
    meta: { title: '写文章', requiresAuth: true },
  },
  {
    path: '/edit/:id',
    name: 'Edit',
    component: () => import('@/views/article/ArticleWrite.vue'),
    meta: { title: '编辑文章', requiresAuth: true },
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/auth/Login.vue'),
    meta: { title: '登录' },
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/auth/Register.vue'),
    meta: { title: '注册' },
  },
  {
    path: '/settings',
    component: () => import('@/views/settings/SettingsLayout.vue'),
    meta: { requiresAuth: true },
    children: [
      {
        path: '',
        name: 'SettingsProfile',
        component: () => import('@/views/settings/ProfileSettings.vue'),
        meta: { title: '个人资料' },
      },
      {
        path: 'account',
        name: 'SettingsAccount',
        component: () => import('@/views/settings/AccountSettings.vue'),
        meta: { title: '账号设置' },
      },
      {
        path: 'preference',
        name: 'SettingsPreference',
        component: () => import('@/views/settings/PreferenceSettings.vue'),
        meta: { title: '偏好设置' },
      },
    ],
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/NotFound.vue'),
    meta: { title: '页面未找到' },
  },
]

// 创建路由实例
const router = createRouter({
  history: createWebHistory(),
  routes,
  // 滚动行为
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else if (to.hash) {
      return { el: to.hash, behavior: 'smooth' }
    } else {
      return { top: 0 }
    }
  },
})

// 全局前置守卫
router.beforeEach((to, from, next) => {
  // 更新页面标题
  document.title = `${to.meta.title || 'Interview Plus'} - 技术面试题网站`

  // 检查登录状态
  const userStore = useUserStore()
  if (to.meta.requiresAuth && !userStore.isLoggedIn) {
    // 需要登录但未登录，跳转到登录页
    next({
      name: 'Login',
      query: { redirect: to.fullPath },
    })
  } else {
    next()
  }
})

export default router
