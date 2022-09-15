<template>
    <header>
        <template v-if="getSafetyYn">
            <HeaderSlot>
                <template v-slot:header>

                </template>
            </HeaderSlot>
        </template>
        <template v-else>
            <EsgHeaderSlot>
                <template v-slot:esgHeader>

                </template>
            </EsgHeaderSlot>
        </template>
    </header>

    <MainSlot>
        <template v-slot:main>

        </template>
    </MainSlot>
<!--
    <footer>
        <FooterSlot>
            <template v-slot:footer>
                
            </template>
        </FooterSlot>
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
import HeaderSlot    from '@/slot/headerSlot.vue'
import EsgHeaderSlot from '@/slot/esgHeaderSlot.vue'
import MainSlot      from '@/slot/mainSlot.vue'
// import FooterSlot from '@/slot/footerSlot.vue'

import { SessionUtil } from '@/utils/sessionUtil.js'
import * as types from '@/store/mutation-types'

import router from '@/router'

export default {
    components: {
        HeaderSlot, EsgHeaderSlot, MainSlot
        // FooterSlot
    },
    data: function() {
        return {

        }
    },
    methods: {
        init: function() {
            let $this = this;
            if ( !!SessionUtil.getUserInfo() ) {
                $this.$store.commit(types.USER_ID, SessionUtil.getUserInfo().userId);
                $this.$store.commit(types.USER_NM, SessionUtil.getUserInfo().empNm);
                $this.$store.commit(types.ROLE_CD, SessionUtil.getUserInfo().roleCd);
            }
        },
    },
    computed: {
        getSafetyYn() {
            if ( !!router.currentRoute.value.path && router.currentRoute.value.path.indexOf('esg') > 0 ) {
                return false;
            } else {
                return true;
            }
        }
    },
    mounted() {
        this.init();
    }
}
</script>