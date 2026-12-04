import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/index'
  },
   {
    path: '/index',
    component: () => import( '../views/Index.vue') ,
    children: [
        {
          path: 'indexcmp',
          component: () => import( '../views/IndexCmp.vue')
        },
        {
          path: 'ps',
          component: () => import( '../views/Products.vue')
        },
        {
          // 专家指导（首页那排菜单第 5 项跳的就是这里）
          path: 'expert',
          component: () => import( '../views/ExpertGuide.vue')
        },
        {
          // 专家一览（专家指导页右上角"更多专家>>"）
          path: 'expert/list',
          component: () => import( '../views/ExpertList.vue')
        },
        {
          // 去提问（带 expertId / expertName 查询参数）
          path: 'expert/question',
          component: () => import( '../views/ExpertQuestion.vue')
        },
        {
          // 去预约（带 expertId / expertName 查询参数）
          path: 'expert/appointment',
          component: () => import( '../views/ExpertAppointment.vue')
        },
    ]
  },
  {
    path: '/login',
    component: () => import( '../views/Login.vue')
  },
  {
    path: '/reg',
    component: () => import( '../views/Register.vue')
  },
  
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

export default router
