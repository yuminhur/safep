/**
 * 공개 페이지
 */
export default [ 
	{
		path: '/public/eimGuide',
		name: 'eimGuide',
		component: () => import('@/views/public/EimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/eimGuide/:userId?',
		name: 'eimGuideUserId',
		component: () => import('@/views/public/EimGuide.vue'),
		props: true,
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/esgDataSheet',
		name: 'esgDataSheet',
		component: () => import('@/views/public/EsgDataSheet.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
			popup: {},
		},
	},


	//sujeong.지주사전환
	{
		path: '/public/dksEimGuide',
		name: 'dksEimGuide',
		component: () => import('@/views/public/DksEimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/dksEimGuide/:userId?',
		name: 'eimGuideUserId',
		component: () => import('@/views/public/DksEimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/dkwEimGuide',
		name: 'dkwEimGuide',
		component: () => import('@/views/public/DkwEimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/dkwEimGuide/:userId?',
		name: 'eimGuideUserId',
		component: () => import('@/views/public/DkwEimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},


	{
		path: '/public/dksEsgDataSheet',
		name: 'dksEsgDataSheet',
		component: () => import('@/views/public/DksEsgDataSheet.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
			popup: {},
		},
	},
	{
		path: '/public/dkwEsgDataSheet',
		name: 'dkwEsgDataSheet',
		component: () => import('@/views/public/DkwEsgDataSheet.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
			popup: {},
		},
	},


];
