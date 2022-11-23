export default [
    {
        path: '/pub/main',
        name: 'pub/main',
        component: () => import('@/views/pub/pubMain.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 설문관리
    {
        path: '/pub/srvyMng',
        name: 'pub/srvyMng',
        component: () => import('@/views/pub/srvyMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 질문유형관리
    {
        path: '/pub/qustTypeMng',
        name: 'pub/qustTypeMng',
        component: () => import('@/views/pub/qustTypeMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 보기유형관리
    {
        path: '/pub/examTypeMng',
        name: 'pub/examTypeMng',
        component: () => import('@/views/pub/examTypeMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 질문관리
    {
        path: '/pub/qustMng',
        name: 'pub/qustMng',
        component: () => import('@/views/pub/qustMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 설문대상관리
    {
        path: '/pub/srvyTrgtMng',
        name: 'pub/srvyTrgtMng',
        component: () => import('@/views/pub/srvyTrgtMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 결과조회권한관리
    {
        path: '/pub/rsltSrchAtrtMng',
        name: 'pub/rsltSrchAtrtMng',
        component: () => import('@/views/pub/rsltSrchAtrtMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 직무스트레스 참고치관리
    {
        path: '/pub/jobStrsEvlRefMng',
        name: 'pub/jobStrsEvlRefMng',
        component: () => import('@/views/pub/jobStrsEvlRefMng.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 설문시작
    {
        path: '/pub/srvyGuide',
        name: 'pub/srvyGuide',
        component: () => import('@/views/pub/srvyGuide.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 설문진행
    {
        path: '/pub/srvyPrcs',
        name: 'pub/srvyPrcs',
        component: () => import('@/views/pub/srvyPrcs.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 설문종료
    {
        path: '/pub/surveyEnd',
        name: 'pub/surveyEnd',
        component: () => import('@/views/pub/surveyEnd.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 근로자특성평가 결과조회
    {
        path: '/pub/workCharEvlRsltSrch',
        name: 'pub/workCharEvlRsltSrch',
        component: () => import('@/views/pub/workCharEvlRsltSrch.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 근로자특성평가 분석표
    {
        path: '/pub/workCharEvlAnal',
        name: 'pub/workCharEvlAnal',
        component: () => import('@/views/pub/workCharEvlAnal.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 직무 스트레스 평가 결과조회
    {
        path: '/pub/jobStrsEvlRsltSrch',
        name: 'pub/jobStrsEvlRsltSrch',
        component: () => import('@/views/pub/jobStrsEvlRsltSrch.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 직무 스트레스 평가 분석표
    {
        path: '/pub/jobStrsEvlAnal',
        name: 'pub/jobStrsEvlAnal',
        component: () => import('@/views/pub/jobStrsEvlAnal.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 근로자 특성 평가 리포트
    {
        path: '/pub/workCharEvlRprt',
        name: 'pub/workCharEvlRprt',
        component: () => import('@/views/pub/workCharEvlRprt.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 직무 스트레스 평가 리포트
    {
        path: '/pub/jobStrsEvlRprt',
        name: 'pub/jobStrsEvlRprt',
        component: () => import('@/views/pub/jobStrsEvlRprt.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고하기
    {
        path: '/pub/prpsReg',
        name: 'pub/prpsReg',
        component: () => import('@/views/pub/prpsReg.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고하기_완료화면
    {
        path: '/pub/prpsEnd',
        name: 'pub/prpsEnd',
        component: () => import('@/views/pub/prpsEnd.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고현황
    {
        path: '/pub/prpsStat',
        name: 'pub/prpsStat',
        component: () => import('@/views/pub/prpsStat.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고현황_팝업
    {
        path: '/pub/prpsstatPopup',
        name: 'pub/prpsstatPopup',
        component: () => import('@/views/pub/prpsstatPopup.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고현황_조직도팝업
    {
        path: '/pub/prpsstatTreePopup',
        name: 'pub/prpsstatTreePopup',
        component: () => import('@/views/pub/prpsstatTreePopup.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고현황_신고내용조치팝업
    {
        path: '/pub/prpsActionPopup',
        name: 'pub/prpsActionPopup',
        component: () => import('@/views/pub/prpsActionPopup.vue'),
        meta: {
            requiresAuth: false
        }
    },
    // 신고현황_신고내용조치팝업_작성
    {
        path: '/pub/prpsEditPopup',
        name: 'pub/prpsEditPopup',
        component: () => import('@/views/pub/prpsEditPopup.vue'),
        meta: {
            requiresAuth: false
        }
    },
]