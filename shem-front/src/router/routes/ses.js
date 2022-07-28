export default [
    // 설문 실행 
    {
        path     : '/srvy/srvyPrcs/:srvyDivCds',
        name     : 'srvy/srvyPrcs',
        component: () => import('@/views/ses/srvy/srvyPrcs.vue'),
        props    : true,
        meta     : {
                     requiresAuth : true,
                     menuNo       : 'E200010'
        }
    },
    // 근로자 특성 펼가 결과 조회
    {
        path     : '/srvy/workCharEvlRsltSrch',
        name     : 'srvy/workCharEvlRsltSrch',
        component: () => import('@/views/ses/srvy/workCharEvlRsltSrch.vue'),
        meta     : {
                     requiresAuth : true,
                     menuNo       : 'E200010'
        }
    },
]