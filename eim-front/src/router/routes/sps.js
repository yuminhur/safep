export default [
    // 제안등록
    {
        path     : '/sps/prps/prpsReg',
        name     : 'sps/prps/prpsReg',
        component: () => import('@/views/sps/prps/prpsReg.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P100010'
        }
    },

    // 제안현황
    {
        path     : '/sps/stat/prpsStat',
        name     : 'sps/stat/prpsStat',
        component: () => import('@/views/sps/stat/prpsStat.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P200010'
        }
    },
    // 사업장리포트
    {
        path     : '/sps/stat/factRprt',
        name     : 'sps/stat/factRprt',
        component: () => import('@/views/sps/stat/factRprt.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P200020'
        }
    },
    // 팀리포트
    {
        path     : '/sps/stat/teamRprt',
        name     : 'sps/stat/teamRprt',
        component: () => import('@/views/sps/stat/teamRprt.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P200030'
        }
    },
    // 평가현황
    {
        path     : '/sps/stat/evlStat',
        name     : 'sps/stat/evlStat',
        component: () => import('@/views/sps/stat/evlStat.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P200040'
        }
    },

    // 평가기준관리
    {
        path     : '/sps/stnd/evlStndMng',
        name     : 'sps/stnd/evlStndMng',
        component: () => import('@/views/sps/stnd/evlStndMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P300010'
        }
    },
    // 안전등급관리
    {
        path     : '/sps/stnd/safeGrdeMng',
        name     : 'sps/stnd/safeGrdeMng',
        component: () => import('@/views/sps/stnd/safeGrdeMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P300020'
        }
    },
    // 평가점수및보상금관리
    {
        path     : '/sps/stnd/evlRwrdMng',
        name     : 'sps/stnd/evlRwrdMng',
        component: () => import('@/views/sps/stnd/evlRwrdMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P300030'
        }
    },
    // 담당자관리
    {
        path     : '/sps/stnd/evlChrgMng',
        name     : 'sps/stnd/evlChrgMng',
        component: () => import('@/views/sps/stnd/evlChrgMng.vue'),
        props    : true,
        meta     : {
            requiresAuth : true,
            menuNo       : 'P300040'
        }
    },
]