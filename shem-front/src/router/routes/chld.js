export default [
    {
        path: '/chldMain/:scrnDiv',
        name: 'chldMain',
        component: () => import('@/views/chld/chldMain.vue'),
        props: true
    },
    {
        path: '/main',
        name: 'main',
        component: () => import('@/views/main.vue')
    },
    {
        path: '/safeMain',
        name: 'safeMain',
        redirect: '/chldMain/safe'
    },
    // 성장지수_메인
    {
        path: '/gidxMain',
        name: 'gidxMain',
        redirect: '/chldMain/gidx'
    },
    // 성장지수_영양섭취가이드1
    {  
        path: '/chldMain/gidx/gidxNutrEatGuid01/:gfixDt/:stndDt',
        name: 'gidxNutrEatGuid01',
        component: () => import('@/views/chld/gidx/gidxNutrEatGuid01.vue'),
        props: true
    },
    // 성장지수_영양섭취가이드2
    {  
        path: '/chldMain/gidx/gidxNutrEatGuid02/:stndDt/:nutrCd',
        name: 'gidxNutrEatGuid02',
        component: () => import('@/views/chld/gidx/gidxNutrEatGuid02.vue'),
        props: true
    },
    // 성장지수_신체활동가이드
    {  
        path: '/chldMain/gidx/gidxPhysActGuid/:gfixDt',
        name: 'gidxPhysActGuid',
        component: () => import('@/views/chld/gidx/gidxPhysActGuid.vue'),
        props: true
    },
    // 성장지수_영양소별_식품목록
    {  
        path: '/chldMain/gidx/gidxNutrFoodList/:nutrCd',
        name: 'gidxNutrFoodList',
        component: () => import('@/views/chld/gidx/gidxNutrFoodList.vue'),
        props: true
    },
    {
        path: '/fidxMain',
        name: 'fidxMain',
        redirect: '/chldMain/fidx'
    },
    //비만예측 조사1
    {  
        path: '/fprdtQustInsp01',
        name: 'fprdtQustInsp01',
        component: () => import('@/views/chld/fidx/fprdtQustInsp01.vue')
    },
    //비만예측 조사2
    {  
        path: '/fprdtQustInsp02',
        name: 'fprdtQustInsp02',
        component: () => import('@/views/chld/fidx/fprdtQustInsp02.vue')
    },
    //비만지수추이
    {
        path: '/fidxTrnd',
        name: 'fidxTrnd',
        component: () => import('@/views/chld/fidx/fidxTrnd.vue')
    },
    //영양섭취가이드1
    {  
        path: '/fidxNutrEatGuid01/:stdtNo/:gfixDt',
        name: 'fidxNutrEatGuid01',
        component: () => import('@/views/chld/fidx/fidxNutrEatGuid01.vue'),
        props: true
    },
    //영양섭취가이드2
    {
        path: '/fidxNutrEatGuid02/:stdtNo/:gfixDt/:nutrCd/:nutrNm',
        name: 'fidxNutrEatGuid02',
        component: () => import('@/views/chld/fidx/fidxNutrEatGuid02.vue'),
        props: true
    },
    //영양소별 식품목록
    {
        path: '/fidxNutrFoodList/:nutrCd/:nutrNm',
        name: 'fidxNutrFoodList',
        component: () => import('@/views/chld/fidx/fidxNutrFoodList.vue'),
        props: true
    },
    //신체활동가이드(비만)
    {
        path: '/fidxPhysActGuid',
        name: 'fidxPhysActGuid',
        component: () => import('@/views/chld/fidx/fidxPhysActGuid.vue')
    },
    {
        path: '/bifoMain',
        name: 'bifoMain',
        redirect: '/chldMain/bifo'
    },
    {
        path: '/strsMain',
        name: 'strsMain',
        redirect: '/chldMain/strs'
    },
    {
        path: '/cbeeMain',
        name: 'cbeeMain',
        redirect: '/chldMain/cbee'
    },

    {
        path: '/locMain',
        name: 'locMain',
        component: () => import('@/views/chld/safe/locMain.vue')
    },

    {
        path: '/zoneDetl',
        name: 'zoneDetl',
        component: () => import('@/views/chld/safe/zoneDetl.vue'),
        props: true
    },

    // 신체지수 
    {
        path: '/bifoSubMain',
        name: 'bifoSubMain',
        component: () => import('@/views/chld/bifo/bifoSubMain.vue')        
    },

    // 운동기록
    {
        path: '/excsList',
        name: 'excsList',
        component: () => import('@/views/chld/bifo/excsList.vue')
    },
    // 건강/활동량
    {
        path: '/eatStat',
        name: 'eatStat',
        component: () => import('@/views/chld/bifo/eatStat.vue')
    },

    // 식단등록
    {
        path: '/eatRegi/:etimDivNm',
        name: 'eatRegi',
        component: () => import('@/views/chld/bifo/eatRegi.vue'),
        props: true
    },

    // 식단표조회
    {
        path: '/fmenuList',
        name: 'fmenuList',
        component: () => import('@/views/chld/bifo/fmenuList.vue')
    },
     // 식단표등록
     {
        path: '/fmenuRegi',
        name: 'fmenuRegi',
        component: () => import('@/views/chld/bifo/fmenuRegi.vue')
    },
    // QnA목록
    {
        path: '/qnaList/:ansDiv',
        name: 'qnaList',
        component: () => import('@/views/etc/qna/qnaList.vue'),
        props: true
    },
    // QnA등록
    {
        path: '/qnaRegi/:qnaNo/:ansDiv',
        name: 'qnaRegi',
        component: () => import('@/views/etc/qna/qnaRegi.vue'),
        props: true
    },
    // QnA상세
    {
        path: '/qnaDetl/:qnaNo/:ansDiv',
        name: 'qnaDetl',
        component: () => import('@/views/etc/qna/qnaDetl.vue'),
        props: true
    },
    
]
