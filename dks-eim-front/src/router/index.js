import { createRouter, createWebHistory } from 'vue-router';
import { SessionUtil } from '@/utils/sessionUtil.js';
import { ComUtil } from '@/utils/commonUtil.js';
// import * as types from '@/store/mutation-types';
// import store from '@/store';
// import mitt from 'mitt'

const requireRoute = require.context('./routes', false, /\.js$/); // Get js files inside routes folder
const routes = [];
// const emitter = mitt()

requireRoute.keys().forEach((fileName) => {
	// Avoid the index.js file
	if (fileName === './index.js') {
		return;
	}

	// 레이아웃
	const arr = requireRoute(fileName).default;
	arr.forEach((r) => {
		if (!r.meta) {
			r.meta = {};
		}
		let l = {};
		if (typeof r.meta.layout === 'string') {
			l.name = r.meta.layout;
		} else if (typeof r.meta.layout === 'object') {
			l = r.meta.layout;
		}
		r.meta.layout = {
			name: 'Admin',
			hasHeader: true,
			hasMenu: true,
			hasFooter: true,
			...l,
		};
		r.meta.layout.name = r.meta.layout.name + 'Layout';
	});

	routes.push(...arr);
});

const router = createRouter({
	history: createWebHistory(process.env.BASE_URL),
	// mode: 'history',
	routes: [...routes],
});

router.beforeEach((to, from, next) => {
	//console.log(from.path + '->' + to.path);
	// console.log(to);
 
	if (!to.matched.some((data) => data.meta)) {
		alert('라우트 정보에 메타정보를 입력하시기 바랍니다.');
		next(false);
	}

	const record = to.matched.find((data) => data.meta.requiresAuth);
	if (record) {
		 
		if (SessionUtil.getToken()) {
			// 권한체크
			const menuList = SessionUtil.getMenuAuthList();

			//console.log("menuList="+JSON.stringify(menuList))
 			if (!menuList || menuList.length === 0) {
				ComUtil.clearSession();
				next({
					name: 'login',
					query: {
						redirect: to.fullPath,
					},
				});
			}

			if (
				!record.meta.menuCd ||
				!menuList.some((data) => data.menuCd === record.meta.menuCd)
			) {
				alert(
					'해당 메뉴에 대한 권한이 없습니다.\n관리자에게 문의하시기 바랍니다.',
				);
				next(false);
			} else {
				next();
			}
		} else {
			next({
				name: 'login',
				query: {
					redirect: to.fullPath,
				},
			});
		}
	} else {
		next();
	}
});

export default router;
