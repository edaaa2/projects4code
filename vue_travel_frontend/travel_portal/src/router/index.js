import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
    {
        path: '/login',
        name: 'login',
        component: () => import('@/views/login/login'),
    },
    {
        path: '/404',
        name: '404',
        component: () => import('@/views/error/404'),
    },
    
    {
        path: '/',
        name: '首页',
        component: () => import('@/views/index/index'),
    },
    {
        path:'/attractions',
        name:'景点信息',
        component: () => import('@/views/attractions/attractions'),
    },
    {
        path:"/line",
        name:"旅游线路",
        component: () => import('@/views/line/line'),
    },
    {
        path:"/hotel",
        name:"景区酒店",
        component: () => import('@/views/hotel/hotel'),
    },
    {
        path:"/forum",
        name:"旅游咨询",
        component: () => import('@/views/forum/forum'),
    },
    {
        path:"/favor",
        name:"我的收藏",
        component: () => import('@/views/favor/favor'),
    },
    {
        path:"/order",
        name:"我的预定",
        component: () => import('@/views/order/order'),
    },
    {
        path:"/manage",
        name:"后台管理",
        component: () => import("@/views/center/center"),


    }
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
    routes
})

export default router