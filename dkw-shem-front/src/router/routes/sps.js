export default [
	{
		// 신고하기
		path: '/sps/proposal/register',
		name: 'ProposalRegister',
		component: () => import('@/views/sps/prps/ProposalRegister.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P100010',
		},
	},
	{
		// 신고완료
		path: '/sps/proposal/complete',
		name: 'ProposalComplete',
		component: () => import('@/views/sps/prps/ProposalComplete.vue'),
		meta: {
			requiresAuth: false,
		},
	},
	{
		// 사업장 신고현황 통계
		path: '/sps/proposal/statistics',
		name: 'ProposalStatistics',
		component: () => import('@/views/sps/prps/ProposalStatistics.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P100040',
		},
	},
	{
		// 사업장 신고현황 통계 > 공장별 상세 화면
		path: '/sps/proposal/statistics/:place1Cd',
		name: 'ProposalStatisticsDetail',
		component: () => import('@/views/sps/prps/ProposalStatisticsDetail.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P100040',
		},
	},
	{
		// 나의 신고현황
		path: '/sps/proposal/list',
		name: 'ProposalList',
		component: () => import('@/views/sps/prps/ProposalList.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P100020',
		},
	},
	{
		// 전체 신고현황
		path: '/sps/proposal/wholeList',
		name: 'ProposalWholeList',
		component: () => import('@/views/sps/prps/ProposalWholeList.vue'),
		meta: {
			requiresAuth: true,
			menuNo: 'P100030',
		},
	},


	{
		// 전체 신고현황
		path: '/sps/proposal/updater/:proposalSeq',
		name: 'ProposalUpdater',
		component: () => import('@/views/sps/prps/ProposalUpdater.vue'),
 		meta: {
			requiresAuth: true,
			menuNo: 'P100010',
		},
	},



];
