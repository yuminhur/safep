export default [
	{
		path: '/',
		name: 'root',
		redirect: '/login',
		meta: {
			requiresAuth: false,
		},
	},
	{
		path: '/index.html',
		name: 'index',
		redirect: '/login',
		meta: {
			requiresAuth: false,
		},
	},
	{
		path: '/home/:userId?',
		name: 'home',
		component: () => import('@/views/common/home.vue'),
		props: true,
		meta: {
			requiresAuth: false,
		},
	},
	{
		path: '/login',
		name: 'login',
		component: () => import('@/views/user/user-login.vue'),
		meta: {
			layout: {
				hasHeader: true,
				hasMenu: false,
			},
			requiresAuth: false,
		},
	},
];
