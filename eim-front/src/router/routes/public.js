/**
 * 공개 페이지
 */
export default [
	{
		path: '/public/eimGuide',
		name: 'eimGuide',
		component: () => import('@/views/public/eimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/eimGuide/:userId?',
		name: 'eimGuideUserId',
		component: () => import('@/views/public/eimGuide.vue'),
		props: true,
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/esgDataSheet',
		name: 'esgDataSheet',
		component: () => import('@/views/public/esgDataSheet.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
			popup: {},
		},
	},
];
