export default [
    {
        path: '/sample/main',
        name: 'sample/main',
        component: () => import('@/views/sample/main.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/datepicker',
        name: 'sample/datepicker',
        component: () => import('@/views/sample/picker/datepicker.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/popLayer',
        name: 'sample/popLayer',
        component: () => import('@/views/sample/layer/dialog.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/progress',
        name: 'sample/progress',
        component: () => import('@/views/sample/prog/progress.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/chart',
        name: 'sample/chartMain',
        component: () => import('@/views/sample/chart/chart.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/paging',
        name: 'sample/paging',
        component: () => import('@/views/sample/paging/infiniteScroll.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/setParam',
        name: 'sample/setParam',
        component: () => import('@/views/sample/params/setParam.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/getParam/:id/:name',
        name: 'sample/getParam',
        component: () => import('@/views/sample/params/getParam.vue'),
        props: true,
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/excel',
        name: 'sample/excel',
        component: () => import('@/views/sample/download/excel.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/pdf',
        name: 'sample/pdf',
        component: () => import('@/views/sample/download/pdf.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/tree',
        name: 'sample/tree',
        component: () => import('@/views/sample/tree/checkTree.vue'),
        meta: {
             requiresAuth: false
        }
    },
    {
        path: '/sample/upload',
        name: 'sample/upload',
        component: () => import('@/views/sample/upload/fileUpload.vue'),
        meta: {
             requiresAuth: false
        }
    },
]