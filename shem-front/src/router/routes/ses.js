export default [
    // 평가 진행 
    {
        path: '/evl/evlPrcs/:srvyDivCd',
        name: 'evl/evlPrcs',
        component: () => import('@/views/ses/evl/evlPrcs.vue'),
        props: true
    },
    // 결과 조회
    {
        path: '/evl/rsltSrch',
        name: 'evl/rsltSrch',
        component: () => import('@/views/ses/evl/rsltSrch.vue')
    },
]