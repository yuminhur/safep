<template>
    <header>
        <header-slot>
            <template v-slot:header>

            </template>
        </header-slot>
    </header>

    <main-slot>
        <template v-slot:main>

        </template>
    </main-slot>

    <footer>
        <footer-slot>
            <template v-slot:footer>
                
            </template>
        </footer-slot>
    </footer>

</template>

<script>
// primevue 프레임웍
import 'primevue/resources/themes/saga-blue/theme.css'       //theme
import 'primevue/resources/primevue.min.css'                 //core css
import 'primeicons/primeicons.css'                           //icons

// custom
import '@/static/css/common.css'
import '@/static/css/component.css'

// @ is an alias to /src
import headerSlot from '@/slot/headerSlot.vue'
import mainSlot from '@/slot/mainSlot.vue'
import footerSlot from '@/slot/footerSlot.vue'

import { SessionUtil } from '@/utils/sessionUtil.js'

import * as types from '@/store/mutation-types'

export default {
    components: {
        'header-slot' : headerSlot,
        'main-slot'   : mainSlot,
        'footer-slot' : footerSlot,
    },
    data: function() {
        return {
            // IS_SHOW_NAVI: false,
            // NO_SHOW_NAVI_URL_LIST: ['login', 'signUpMember'],   // 보여줄것으로 관리함//
            // SHOW_NAVI_URL_LIST: ['home','iwCntn','kakao']
        }
    },
    methods: {
        init: function() {
            let $this = this;
            // console.log(this.$store.getters.userNm);
            // console.log(SessionUtil.getUserInfo().empNm);
            if ( !!SessionUtil.getUserInfo() ) {
                $this.$store.commit(types.USER_NM, SessionUtil.getUserInfo().empNm);
                $this.$store.commit(types.ROLE_CD, SessionUtil.getUserInfo().roleCd);
            }
        },
        // viewer: function(opt) {
        //     return viewer.get(opt);
        // },
        // loader: function(to) {
        //     console.log(to);
        // },
        // setShowNavi: function(path) {
        //     this.IS_SHOW_NAVI = false;
        //     for ( let i = 0 ; i < this.SHOW_NAVI_URL_LIST.length ; i++ ) {
        //         if ( path.indexOf(this.SHOW_NAVI_URL_LIST[i]) > -1 ) {
        //             this.IS_SHOW_NAVI = true;
        //         }
        //     }
        //     // console.log(path + "/" + this.IS_SHOW_NAVI);
        // }
    },
    watch: {
        // $route (to, from) {
        //     // this.loader(to.path);
        //     // console.log(from.path + '->' + to.path);
        //     this.setShowNavi(to.path);

        //     if ( from.path.indexOf('signUpMember') > -1 && to.path.indexOf('login') > -1 ) {
        //         router.push('/home');
        //     }

        //     // LayerUtil.init();
        // }
    },
    computed: {
        
    },
    mounted() {
        this.init();
        // this.loader(this.$router.currentRoute.path);
    }
}
</script>