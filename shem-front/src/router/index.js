import { createRouter, createWebHistory } from 'vue-router'
import { SessionUtil } from '@/utils/sessionUtil.js'
import * as types from '@/store/mutation-types'
import store from '@/store'
// import mitt from 'mitt'

const requireRoute = require.context('./routes', false, /\.js$/) // Get js files inside routes folder
const routes = []
// const emitter = mitt()

requireRoute.keys().forEach(fileName => {
    // Avoid the index.js file
    if (fileName === './index.js') {
        return;
    }

    const route = requireRoute(fileName).default
    routes.push(...route)
})

const router = createRouter({
    history: createWebHistory(process.env.BASE_URL),
    // mode: 'history',
    routes: [...routes]
})

router.beforeEach(function(to, from, next) {
    console.log(from.path + '->' + to.path);
    
    if ( !to.matched.some(data => data.meta) )
    {
        alert('라우트 정보에 메타정보를 입력하시기 바랍니다.');
        next(false);
    }

    const record = to.matched.find(data => data.meta.requiresAuth);
    if ( record )
    {
        if ( SessionUtil.getToken() )
        {
            // 권한체크
            const menuList = SessionUtil.getMenuAuthList();
            if ( !record.meta.menuNo || !menuList.some(data => data.menuNo === record.meta.menuNo) )
            {
                alert('해당 메뉴에 대한 권한이 없습니다.\n관리자에게 문의하시기 바랍니다.');
                next(false);
            }
            else
            {
                next();
            }
        }
        else
        {
            next({
                name: 'login',
                query: {
                    redirect: to.fullPath
                }
            })
        }
    }
    else
    {
        next();
    }
});

export default router
