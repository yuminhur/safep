export default [
    {
        path: '/pubMain',
        name: 'pubMain',
        component: () => import('@/views/pub/pubMain.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // {
    //     path: '/pub01',
    //     name: 'pub01',
    //     component: () => import('@/views/pub/pub01.vue')
    // },
]