export default [
    // 설문 가이드
    {
        path     : '/ses/srvy/srvyGuide/:srvyDivCds',
        name     : 'srvy/srvyGuide',
        component: () => import('@/views/ses/srvy/srvyGuide.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200010'
        }
    },
    // 설문 실행 
    {
        path     : '/ses/srvy/srvyPrcs/:srvyDivCds',
        name     : 'srvy/srvyPrcs',
        component: () => import('@/views/ses/srvy/srvyPrcs.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200010'
        }
    },
    // 설문 종료 
    {
        path     : '/ses/srvy/srvyEnd/:srvyDivCds',
        name     : 'srvy/srvyEnd',
        component: () => import('@/views/ses/srvy/srvyEnd.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200010'
        }
    },
    // 근로자 특성 평가 결과 조회
    {
        path     : '/ses/srvy/workCharEvlRsltSrch',
        name     : 'srvy/workCharEvlRsltSrch',
        component: () => import('@/views/ses/srvy/workCharEvlRsltSrch.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200020'
        }
    },
    // 직무 스트레스 평가 결과 조회
    {
        path     : '/ses/srvy/jobStrsEvlRsltSrch',
        name     : 'srvy/jobStrsEvlRsltSrch',
        component: () => import('@/views/ses/srvy/jobStrsEvlRsltSrch.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200030'
        }
    },
    // 근로자 특성 평가 리포트
    {
        path     : '/ses/rprt/workCharEvlRprt',
        name     : 'rprt/workCharEvlRprt',
        component: () => import('@/views/ses/rprt/workCharEvlRprt.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E300010'
        }
    },
    // 근로자 특성 평가 리포트
    {
        path     : '/ses/srvy/workCharEvlAnal',
        name     : 'srvy/workCharEvlAnal',
        component: () => import('@/views/ses/srvy/workCharEvlAnal.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200020'
        }
    },
    // 직무 스트레스 평가 리포트
    {
        path     : '/ses/rprt/jobStrsEvlRprt/:srvyDivCds',
        name     : 'rprt/jobStrsEvlRprt',
        component: () => import('@/views/ses/rprt/jobStrsEvlRprt.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E300020'
        }
    },
]