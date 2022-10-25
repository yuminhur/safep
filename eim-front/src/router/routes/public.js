/**
 * 공개 페이지
 */
export default [
	{
		path: '/public/eimGuide',
		name: 'public/eimGuide',
		component: () => import('@/views/public/eimGuide.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
	{
		path: '/public/esgDataSheet',
		name: 'public/esgDataSheet',
		component: () => import('@/views/public/esgDataSheet.vue'),
		meta: {
			layout: 'Public',
			requiresAuth: false,
		},
	},
];
