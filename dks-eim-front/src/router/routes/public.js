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
