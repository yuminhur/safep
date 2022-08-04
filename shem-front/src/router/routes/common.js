export default [
    {
        path: '/',
        name: 'root',
        redirect: '/home',
        meta: {
            requiresAuth: false
        }
    },
    {
        path: '/home',
        name: 'home',
        component: () => import("@/views/cmon/home.vue"),
        meta: {
            requiresAuth: false
        }
    },
    {
        path: '/login',
        name: 'login',
        component: () => import('@/views/cmon/login.vue'),
        meta: {
            requiresAuth: false
        }
    }
]