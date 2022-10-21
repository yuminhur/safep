/**
 * 관리자 > ESG 지표관리
 */
export default [
	// 카테고리 관리
	{
		path: '/esg/categoryMng',
		component: () => import('@/views/admin/esg/CategoryMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I100',
			menuNm: '카테고리 관리',
		},
	},
	// 키 이슈 관리
	{
		path: '/esg/keyIssueMng',
		component: () => import('@/views/admin/esg/KeyIssueMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I200',
			menuNm: '키 이슈 관리',
		},
	},
	// 인덱스 관리
	{
		path: '/esg/indexMng',
		component: () => import('@/views/admin/esg/IndexMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I300',
		},
	},
	// 인덱스별 데이터 관리
	{
		path: '/esg/dataMng',
		component: () => import('@/views/admin/esg/DataMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I400',
		},
	},
];
