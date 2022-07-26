export default [
    // 평가 진행 
    {
        path: '/evlPrcs/:srvyDivCd',
        name: 'evlPrcs',
        component: () => import('@/views/ses/evl/evlPrcs.vue'),
        props: true
    },
    // 결과 조회
    {
        path: '/rsltSrch',
        name: 'rsltSrch',
        component: () => import('@/views/ses/evl/rsltSrch.vue')
    },
]