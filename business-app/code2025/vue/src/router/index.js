import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    { path: '/', redirect: '/login' },
    { path: '/manager', component: () => import('../views/Manager.vue'),
      children: [
        { path: 'home', meta: { name: '主页' }, component: () => import('../views/Home.vue'),},
        { path: 'admin', meta: { name: '管理员信息' }, component: () => import('../views/Admin.vue'),},
      ]
    },
    { path: '/login', component: () => import('../views/Login.vue'),},
    { path: '/register', component: () => import('../views/Register.vue'),},
    { path: '/notFound', component: () => import('../views/404.vue'),},
  ],
})

export default router
