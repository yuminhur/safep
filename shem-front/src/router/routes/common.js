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
        path: '/index.html',
        name: 'index',
        redirect: '/home',
        meta: {
            requiresAuth: false
        }
    },
    {
        path: '/home/:userId?/:userPw?',
        name: 'home',
        component: () => import("@/views/cmon/home.vue"),
        props: true,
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