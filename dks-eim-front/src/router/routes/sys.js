export default [
	// 메뉴 관리
	{
		path: '/sys/menuMng',
		component: () => import('@/views/admin/sys/MenuMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'S100010',
		},
	},
	// 역할 관리
	{
		path: '/sys/roleMng',
		component: () => import('@/views/admin/sys/RoleMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'S100020',
		},
	},
	// 메뉴 역할 관리
	{
		path: '/sys/menuRoleMng',
		component: () => import('@/views/admin/sys/MenuRoleMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'S100030',
		},
	},
	// 사용자 역할 관리
	{
		path: '/sys/userRoleMng',
		component: () => import('@/views/admin/sys/UserRoleMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'S100040',
		},
	},
	// 공통 코드 관리
	{
		path: '/sys/codeMng',
		component: () => import('@/views/admin/sys/CodeMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'S100050',
		},
	},

		// 데이터지표열람권한관리
	{
		path: '/sys/dataViewRoleMng',
		component: () => import('@/views/admin/sys/DataViewRoleMng.vue'),
		props: true,
		meta: {
			requiresAuth: true,
			menuCd: 'S100060',
		},
	},

];
