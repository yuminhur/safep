export default [
	{
		path: '/pub/eimGuide',
		name: 'pub/eimGuide',
		component: () => import('@/views/pub/eimGuide.vue'),
		meta: {
			layout: 'Pub',
			requiresAuth: false,
		},
	},
	{
		path: '/pub/eimDataSheet',
		name: 'pub/eimDataSheet',
		component: () => import('@/views/pub/eimDataSheet.vue'),
		meta: {
			layout: 'Pub',
			requiresAuth: false,
		},
	},
	{
		path: '/pub/main',
		name: 'pub/main',
		component: () => import('@/views/pub/pubMain.vue'),
		meta: {
			requiresAuth: false,
		},
	},
];
