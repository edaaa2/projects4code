import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: '登陆',
    component: () => import('@/views/system/login/login'),
  },
  {
    path: '/404',
    name: '404',
    component: () => import('@/views/error/404'),
  },
  {
    path: '/',
    redirect: '/index',
    name: '首页',
    component: () => import('@/views/layout/index'),
    children: [
      {
        path: 'index',
        name: '首页',
        component: () => import('@/views/system/index/index'),
      },
      {
        path: '/attractions',
        name: '景点管理',
        component: () => import('@/views/system/attractions/attractions'),
      },
      {
        path: '/line',
        name: '线路管理',
        component: () => import('@/views/system/line/line'),
      },
      {
        path: '/hotel',
        name: '酒店管理',
        component: () => import('@/views/system/hotel/hotel'),
      },
      {
        path: '/forum',
        name: '资讯管理',
        component: () => import('@/views/system/forum/forum'),
      },
      {
        path: '/order',
        name: '景点预约',
        component: () => import('@/views/system/hotel/order'),
      },
      {
        path: '/orderHotel',
        name: '酒店预约',
        component: () => import('@/views/system/hotel/hotel'),
      },
      {
        path: '/rotations',
        name: '轮播图管理',
        component: () => import('@/views/system/rotations/rotations'),
      },
      {
        path: '/center',
        name: '个人中心',
        component: () => import('@/views/system/center/center'),
      },
      {
        path: '/admin',
        name: '管理员管理',
        component: () => import('@/views/system/user/admin'),
      },
      {
        path: '/user',
        name: '普通用户管理',
        component: () => import('@/views/system/user/user'),
      },
    ]
  },
  

]

// 防止连续点击多次路由报错
let routerPush = VueRouter.prototype.push;
let routerReplace = VueRouter.prototype.replace;
// push
VueRouter.prototype.push = function push(location) {
  return routerPush.call(this, location).catch(err => err)
}
// replace
VueRouter.prototype.replace = function push(location) {
  return routerReplace.call(this, location).catch(err => err)
}

const router = new VueRouter({
  mode: 'history',
  routes,
})

export default router