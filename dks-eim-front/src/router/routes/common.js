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
		component: () => import('@/views/admin/AdminHome.vue'),
		props: true,
		meta: {
			requiresAuth: false,
		},
	},
	{
		path: '/login',
		name: 'login',
		component: () => import('@/views/admin/AdminLogin.vue'),
		meta: {
			layout: {
				hasHeader: true,
				hasMenu: false,
			},
			requiresAuth: false,
		},
	},
];
