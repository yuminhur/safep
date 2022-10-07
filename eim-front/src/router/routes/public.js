/**
 * 공개 페이지
 */
export default [
	{
		path: '/eim/public/eimGuide',
		name: 'public/eimGuide',
		component: () => import('@/views/public/eim-guide.vue'),
		meta: {
			requiresAuth: false
		}
	},
	{
		path: '/eim/public/esgDataSheet',
		name: 'public/esgDataSheet',
		component: () => import('@/views/public/esg-data-sheet.vue'),
		meta: {
			requiresAuth: false
		}
	},
]