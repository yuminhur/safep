/**
 * 관리자 > ESG 지표관리
 */
export default [
	{
		path: '/esg/yearMng',
		component: () => import('@/views/admin/esg/YearMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I050',
			menuNm: '연도 관리',
		},
	},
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
	{
		path: '/esg/indexMng',
		component: () => import('@/views/admin/esg/IndexMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I300',
			menuNm: '인덱스 관리',
		},
	},
	{
		path: '/esg/dataMng',
		component: () => import('@/views/admin/esg/DataMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I400',
			menuNm: '인덱스별 데이터 관리',
		},
	},
	
	{
		path: '/esg/fileMng',
		component: () => import('@/views/admin/esg/fileMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I700',
			menuNm: '첨부파일 관리',
		},
	}, 
 
	{
		path: '/esg/dksdataMng',
		component: () => import('@/views/admin/esg/DksdataMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'I400',
			menuNm: '동국제강 인덱스별 데이터 관리',
		},
	},
];
