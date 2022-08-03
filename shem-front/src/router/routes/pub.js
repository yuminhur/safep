export default [
    {
        path: '/pub/main',
        name: 'pub/main',
        component: () => import('@/views/pub/pubMain.vue'),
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
]