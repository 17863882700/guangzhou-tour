import { createRouter, createWebHistory } from 'vue-router'
import auth from '@/store/auth'

const routes = [
  {
    path: '/',
    component: () => import('@/layout/SiteLayout.vue'),
    children: [
      { path: '', name: 'Home', component: () => import('@/views/site/Home.vue') },
      { path: 'scenic', name: 'ScenicList', component: () => import('@/views/site/ScenicList.vue') },
      { path: 'scenic/:id', name: 'ScenicDetail', component: () => import('@/views/site/ScenicDetail.vue') },
      { path: 'food', name: 'FoodList', component: () => import('@/views/site/FoodList.vue') },
      { path: 'food/:id', name: 'FoodDetail', component: () => import('@/views/site/FoodDetail.vue') },
      { path: 'heritage', name: 'HeritageList', component: () => import('@/views/site/HeritageList.vue') },
      { path: 'strategy', name: 'StrategyList', component: () => import('@/views/site/StrategyList.vue') },
      { path: 'strategy/:id', name: 'StrategyDetail', component: () => import('@/views/site/StrategyDetail.vue') },
      { path: 'notice', name: 'NoticeList', component: () => import('@/views/site/NoticeList.vue') },
      { path: 'profile', name: 'Profile', component: () => import('@/views/Profile.vue'), meta: { requiresLogin: true } }
    ]
  },
  { path: '/login', name: 'Login', component: () => import('@/views/Login.vue') },
  { path: '/register', name: 'Register', component: () => import('@/views/Register.vue') },
  {
    path: '/admin',
    component: () => import('@/layout/AdminLayout.vue'),
    meta: { requiresAdmin: true },
    children: [
      { path: '', name: 'AdminDashboard', component: () => import('@/views/admin/Dashboard.vue') },
      { path: 'scenic', name: 'AdminScenic', component: () => import('@/views/admin/ScenicManage.vue') },
      { path: 'food', name: 'AdminFood', component: () => import('@/views/admin/FoodManage.vue') },
      { path: 'heritage', name: 'AdminHeritage', component: () => import('@/views/admin/HeritageManage.vue') },
      { path: 'strategy', name: 'AdminStrategy', component: () => import('@/views/admin/StrategyManage.vue') },
      { path: 'banner', name: 'AdminBanner', component: () => import('@/views/admin/BannerManage.vue') },
      { path: 'notice', name: 'AdminNotice', component: () => import('@/views/admin/NoticeManage.vue') },
      { path: 'comment', name: 'AdminComment', component: () => import('@/views/admin/CommentManage.vue') }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/' }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫：需登录/管理员
router.beforeEach((to) => {
  if (to.meta.requiresLogin && !auth.token) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }
  if (to.meta.requiresAdmin) {
    if (!auth.token) {
      return { path: '/login', query: { redirect: to.fullPath } }
    }
    if (auth.role !== 'ADMIN') {
      return { path: '/login', query: { redirect: to.fullPath } }
    }
  }
  return true
})

export default router
