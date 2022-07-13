export default [
    {
        path: '/guarTelCert',
        name: 'guarTelCert',
        component: () => import('@/views/member/guar/guarTelCert.vue')
    },
    {
        path: '/guarTermAgre',
        name: 'guarTermAgre',
        component: () => import('@/views/member/guar/guarTermAgre.vue')
    },
    {
        path: '/guarInfo',
        name: 'guarInfo',
        component: () => import('@/views/member/guar/guarInfo.vue')
    },
    {
        path: '/prntInfo',
        name: 'prntInfo',
        component: () => import('@/views/member/prnt/prntInfo.vue')
    },
    {
        path: '/sposInfo',
        name: 'sposInfo',
        component: () => import('@/views/member/prnt/sposInfo.vue')
    },
    {
        path: '/childList',
        name: 'childList',
        component: () => import('@/views/member/stdt/childList.vue')
    },
    {
        path: '/childInfo01',
        name: 'childInfo01',
        component: () => import('@/views/member/stdt/childInfo01.vue')
    },
    {
        path: '/childInfo02',
        name: 'childInfo02',
        component: () => import('@/views/member/stdt/childInfo02.vue')
    },
    {
        path: '/childInfo03',
        name: 'childInfo03',
        component: () => import('@/views/member/stdt/childInfo03.vue')
    },
]