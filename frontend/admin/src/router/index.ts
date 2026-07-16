import { createRouter, createWebHashHistory } from 'vue-router'

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    {
      path: '/',
      component: () => import('@/layouts/AdminLayout.vue'),
      children: [
        {
          path: '',
          redirect: '/dashboard'
        },
        {
          path: '/dashboard',
          name: 'Dashboard',
          component: () => import('@/views/dashboard/DashboardView.vue'),
          meta: { title: '仪表盘', icon: 'Odometer' }
        },
        {
          path: '/demo',
          name: 'Demo',
          component: () => import('@/views/demo/DemoView.vue'),
          meta: { title: '数据管理', icon: 'Document' }
        }
      ]
    }
  ]
})

/** 全局前置守卫：设置页面标题 */
router.beforeEach((to, _from, next) => {
  document.title = `${to.meta.title || '邻鲜优选'} - 管理后台`
  next()
})

export default router
