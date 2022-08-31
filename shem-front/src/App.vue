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
<!--
    <footer>
        <footer-slot>
            <template v-slot:footer>
                
            </template>
        </footer-slot>
    </footer>
-->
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
// import footerSlot from '@/slot/footerSlot.vue'

import { SessionUtil } from '@/utils/sessionUtil.js'
import * as types from '@/store/mutation-types'

export default {
    components: {
        'header-slot' : headerSlot,
        'main-slot'   : mainSlot,
        // 'footer-slot' : footerSlot,
    },
    data: function() {
        return {

        }
    },
    methods: {
        init: function() {
            let $this = this;
            if ( !!SessionUtil.getUserInfo() ) {
                $this.$store.commit(types.USER_NM, SessionUtil.getUserInfo().empNm);
                $this.$store.commit(types.ROLE_CD, SessionUtil.getUserInfo().roleCd);
            }
        },
    },
    mounted() {
        this.init();
    }
}
</script>