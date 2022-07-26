export default [
    {
        path: '/',
        name: 'root',
        redirect: '/home'
    },
    {
        path: '/home',
        name: 'home',
        component: () => import("@/views/cmon/home.vue")
    },
    {
        path: '/login',
        name: 'login',
        component: () => import('@/views/cmon/login.vue')
    }

]