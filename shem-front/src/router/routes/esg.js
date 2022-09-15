export default [
    {
        path : '/esg',
        name : 'esg/home',
        redirect: '/esg/home',
        meta: {
            requiresAuth: false
        }
    },
    {
        path: '/esg/home/:userId?',
        name: 'esg/home',
        component: () => import("@/views/cmon/esgHome.vue"),
        props: true,
        meta: {
            requiresAuth: false
        }
    },
]