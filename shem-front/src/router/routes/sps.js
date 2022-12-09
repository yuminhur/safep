export default [
	// 신고하기
	{
		path: '/sps/proposal/register',
		name: 'ProposalRegister',
		component: () => import('@/views/sps/prps/ProposalRegister.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P100010',
		},
	},
	// 신고완료
	{
		path: '/sps/proposal/complete',
		name: 'ProposalComplete',
		component: () => import('@/views/sps/prps/ProposalComplete.vue'),
		meta: {
			requiresAuth: false,
		},
	},
	// 신고현황
	{
		path: '/sps/proposal/list',
		name: 'ProposalList',
		component: () => import('@/views/sps/prps/ProposalList.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P200010',
		},
	},
	// 신고현황 리스트 (사업장 전체 확인 가능)
	{
		path: '/sps/stat/statRprt',
		name: 'sps/stat/statRprt',
		component: () => import('@/views/sps/stat/statRprt.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P200010',
		},
	},
	// 사업장리포트
	{
		path: '/sps/stat/factRprt',
		name: 'sps/stat/factRprt',
		component: () => import('@/views/sps/stat/factRprt.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P200020',
		},
	},
	// 팀리포트
	{
		path: '/sps/stat/teamRprt',
		name: 'sps/stat/teamRprt',
		component: () => import('@/views/sps/stat/teamRprt.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P200030',
		},
	},
	// 평가현황
	{
		path: '/sps/stat/evlStat',
		name: 'sps/stat/evlStat',
		component: () => import('@/views/sps/stat/evlStat.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P200040',
		},
	},

	// 평가기준관리
	{
		path: '/sps/stnd/evlStndMng',
		name: 'sps/stnd/evlStndMng',
		component: () => import('@/views/sps/stnd/evlStndMng.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P300010',
		},
	},
	// 안전등급관리
	{
		path: '/sps/stnd/safeGrdeMng',
		name: 'sps/stnd/safeGrdeMng',
		component: () => import('@/views/sps/stnd/safeGrdeMng.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P300020',
		},
	},
	// 평가점수및보상금관리
	{
		path: '/sps/stnd/evlRwrdMng',
		name: 'sps/stnd/evlRwrdMng',
		component: () => import('@/views/sps/stnd/evlRwrdMng.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P300030',
		},
	},
	// 담당자관리
	{
		path: '/sps/stnd/evlChrgMng',
		name: 'sps/stnd/evlChrgMng',
		component: () => import('@/views/sps/stnd/evlChrgMng.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P300040',
		},
	},
];
