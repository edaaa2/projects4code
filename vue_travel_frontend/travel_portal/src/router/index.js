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
    // {
    //     path: '/:pathMatch(.*)',
    //     redirect: '/404'
    // },
    {
        path: '/',
        name: '首页',
        component: () => import('@/views/center/center'),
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