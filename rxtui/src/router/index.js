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
          path: 'needs',
          component: () => import('../views/Needs.vue')
        },
        {
            path: 'detail/:orderId',
            component: () => import('../views/Detail.vue')
        },
        {
            path: 'cart',
            component: () => import('../views/Cart.vue')
        },
        {
          path: 'expert',
          component: () => import( '../views/ExpertGuide.vue')
        },
        {
          path: 'expert/list',
          component: () => import( '../views/ExpertList.vue')
        },
        {
          path: 'expert/question',
          component: () => import( '../views/ExpertQuestion.vue')
        },
        {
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