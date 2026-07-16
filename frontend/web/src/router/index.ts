import { createRouter, createWebHashHistory } from 'vue-router'

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    {
      path: '/',
      component: () => import('@/layouts/DefaultLayout.vue'),
      children: [
        {
          path: '',
          name: 'Home',
          component: () => import('@/views/home/HomeView.vue'),
          meta: { title: '首页', tab: 'home' }
        },
        {
          path: '/demo',
          name: 'Demo',
          component: () => import('@/views/demo/DemoView.vue'),
          meta: { title: '数据演示', tab: 'demo' }
        }
      ]
    }
  ]
})

/** 全局前置守卫：设置页面标题 */
router.beforeEach((to) => {
  document.title = (to.meta.title as string) || '邻鲜优选'
})

export default router
