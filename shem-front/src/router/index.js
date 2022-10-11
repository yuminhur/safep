import { createRouter, createWebHistory } from 'vue-router'
import { SessionUtil } from '@/utils/sessionUtil.js'
import { ComUtil } from '@/utils/commonUtil.js'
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
//    console.log(from.path + '->' + to.path);
    
    if ( !to.matched.some(data => data.meta) )
    {
        alert('라우트 정보에 메타정보를 입력하시기 바랍니다.');
        next(false);
    }
    else
    {
        let accessible = true;
        if ( window.location.host === 'she.dongkuk.com' )
        {
            if ( to.path.indexOf('/pub')    > -1 || 
                 to.path.indexOf('/sample') > -1 )
            {
                accessible = false;
            }
        }

        if ( !accessible )
        {
            alert('URL정보가 없습니다.');
            next(false);
        }
        else
        {
            const record = to.matched.find(data => data.meta.requiresAuth);
            if ( record )
            {
                if ( SessionUtil.getToken() )
                {
                    // 권한체크
                    const menuList = SessionUtil.getMenuAuthList();
                    if ( !menuList || menuList.length === 0 )
                    {
                        ComUtil.clearSession();
                        next({
                            name: 'login',
                            query: {
                                redirect: to.fullPath
                            }
                        });
                    }

                    if ( !record.meta.menuNo || !menuList.some(data => data.menuNo === record.meta.menuNo) )
                    {
                        alert('해당 메뉴에 대한 권한이 없습니다.\n관리자에게 문의하시기 바랍니다.');
                        next(false);
                    }
                    else
                    {
                        // 여기서 설문시작페이지와 설문진행페이지가 접근이 되면 설문대상여부를 확인한다.
                        if ( to.path.indexOf('/ses/srvy/srvyGuide') > -1 ||
                            to.path.indexOf('/ses/srvy/srvyPrcs')  > -1 )
                        {
                            const srvyInfo = ComUtil.validSrvyPrcs(to.params.srvyDivCds);
                            if ( !!srvyInfo )
                            {
                                const availInfo = ComUtil.isAvailSrvyPrcsByJobDivCd(srvyInfo);
                                if ( !availInfo.rslt ) {
                                    alert('설문기간은 ' + availInfo.fr + ' ~ ' + availInfo.to + '입니다.');
                                    next(false);
                                } else {
                                    if ( srvyInfo.srvyPrcsStatCd === 'INCPL' ) {
                                        next();
                                    } else {
                                        alert('이미 완료하신 설문입니다.');
                                        next(false);
                                    }                        
                                }
                            }
                            else
                            {
                                alert('대상이 아니거나 설문이 가능한 기간이 아닙니다.');
                                next(false);
                            }
                        }
                        else
                        {
                            next();
                        }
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
        }
    }
});

export default router
