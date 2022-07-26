export default [
    // 평가 진행 
    {
        path: '/ses/evlPrcs',
        name: 'ses/evlPrcs',
        component: () => import('@/views/ses/evl/evlPrcs.vue')
    },
    // 결과 조회
    {
        path: '/ses/rsltSrch',
        name: 'ses/rsltSrch',
        component: () => import('@/views/ses/evl/rsltSrch.vue')
    },
]