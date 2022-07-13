export default [
    {
        path: '/notiList',
        name: 'notiList',
        component: () => import('@/views/etc/noti/notiList.vue')
    },
    {
        path: '/notiDetl/:blbdNo',
        name: 'notiDetl',
        component: () => import('@/views/etc/noti/notiDetl.vue'),
        props: true
    },
    {
        path: '/qnaList',
        name: 'qnaList',
        component: () => import('@/views/etc/qna/qnaList.vue')
    },
    {
        path: '/alamHist',
        name: 'alamHist',
        component: () => import('@/views/etc/alam/alamHist.vue')
    },
    {
        path: '/alamSet',
        name: 'alamSet',
        component: () => import('@/views/etc/alam/alamSet.vue')
    },
    {
        path: '/csSupport',
        name: 'csSupport',
        component: () => import('@/views/etc/cs/csSupport.vue')
    },
    {
        path: '/psnlInfo',
        name: 'psnlInfo',
        component: () => import('@/views/etc/cs/psnlInfo.vue')
    },
    {
        path: '/userManual',
        name: 'userManual',
        component: () => import('@/views/etc/cs/userManual.vue')
    },
]