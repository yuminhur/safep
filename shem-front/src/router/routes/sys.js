export default [
    // 메뉴 관리
    {
        path     : '/sys/stnd/menuMng',
        name     : 'stnd/menuMng',
        component: () => import('@/views/sys/stnd/menuMng.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'S100010'
        }
    },
    // 역할 관리
    {
        path     : '/sys/stnd/roleMng',
        name     : 'stnd/roleMng',
        component: () => import('@/views/sys/stnd/roleMng.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'S100020'
        }
    },
    // 메뉴 역할 관리
    {
        path     : '/sys/stnd/menuRoleMng',
        name     : 'stnd/menuRoleMng',
        component: () => import('@/views/sys/stnd/menuRoleMng.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'S100030'
        }
    },
    // 사용자 역할 관리
    {
        path     : '/sys/stnd/userRoleMng',
        name     : 'stnd/userRoleMng',
        component: () => import('@/views/sys/stnd/userRoleMng.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'S100040'
        }
    },
    // 공통 코드 관리
    {
        path     : '/sys/stnd/cmonCdMng',
        name     : 'stnd/cmonCdMng',
        component: () => import('@/views/sys/stnd/cmonCdMng.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'S100050'
        }
    },
    // 사용자 관리
    {
        path     : '/sys/stnd/userMng',
        name     : 'stnd/userMng',
        component: () => import('@/views/sys/stnd/userMng.vue'),
        meta     : {
            requiresAuth : true,
            menuNo       : 'S100060'
        }
    }
]