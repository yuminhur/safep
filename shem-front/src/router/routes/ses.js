export default [
    // 설문 가이드
    {
        path     : '/ses/srvy/srvyGuide/:srvyDivCds',
        name     : 'ses/srvy/srvyGuide',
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
        name     : 'ses/srvy/srvyPrcs',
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
        name     : 'ses/srvy/srvyEnd',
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
        name     : 'ses/srvy/workCharEvlRsltSrch',
        component: () => import('@/views/ses/srvy/workCharEvlRsltSrch.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200020'
        }
    },
    // 직무 스트레스 평가 결과 조회
    {
        path     : '/ses/srvy/jobStrsEvlRsltSrch',
        name     : 'ses/srvy/jobStrsEvlRsltSrch',
        component: () => import('@/views/ses/srvy/jobStrsEvlRsltSrch.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'E200030'
        }
    },
    // 근로자 특성 평가 리포트
    {
        path     : '/ses/rprt/workCharEvlRprt',
        name     : 'ses/rprt/workCharEvlRprt',
        component: () => import('@/views/ses/rprt/workCharEvlRprt.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E300010'
        }
    },
    // 직무 스트레스 평가 리포트
    {
        path     : '/ses/rprt/jobStrsEvlRprt',
        name     : 'ses/rprt/jobStrsEvlRprt',
        component: () => import('@/views/ses/rprt/jobStrsEvlRprt.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E300020'
        }
    },

    // 설문관리
    {
        path     : '/ses/stnd/srvyMng',
        name     : 'ses/stnd/srvyMng',
        component: () => import('@/views/ses/stnd/srvyMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100010'
        }
    },

    // 질문유형관리
    {
        path     : '/ses/stnd/qustTypeMng',
        name     : 'ses/stnd/qustTypeMng',
        component: () => import('@/views/ses/stnd/qustTypeMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100020'
        }
    },

    // 보기유형관리
    {
        path     : '/ses/stnd/examTypeMng',
        name     : 'ses/stnd/examTypeMng',
        component: () => import('@/views/ses/stnd/examTypeMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100030'
        }
    },

    // 질문관리
    {
        path     : '/ses/stnd/qustMng',
        name     : 'ses/stnd/qustMng',
        component: () => import('@/views/ses/stnd/qustMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100040'
        }
    },

    // 결과조회 권한관리
    {
        path     : '/ses/stnd/rsltSrchAuthMng',
        name     : 'ses/stnd/rsltSrchAuthMng',
        component: () => import('@/views/ses/stnd/rsltSrchAuthMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100050'
        }
    },

    // 설문대상관리
    {
        path     : '/ses/stnd/srvyTrgtMng',
        name     : 'ses/stnd/srvyTrgtMng',
        component: () => import('@/views/ses/stnd/srvyTrgtMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100060'
        }
    },

    // 직무스트레스평가 참고치관리
    {
        path     : '/ses/stnd/jobStrsEvlRefMng',
        name     : 'ses/stnd/jobStrsEvlRefMng',
        component: () => import('@/views/ses/stnd/jobStrsEvlRefMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100070'
        }
    },
    
    // 평가실시현황
    {
        path     : '/ses/stnd/evlExecStat',
        name     : 'ses/stnd/evlExecStat',
        component: () => import('@/views/ses/stnd/evlExecStat.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'E100080'
        }
    },

]