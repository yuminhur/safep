<template>
    <slot name="esgHeader">
        <div class="top w1200">
            <router-link to="/home"><img :src="require('@/static/img/custom/logo.png')" class="logo"></router-link>
            <div class="right">
            </div>
        </div>
        <nav>
            <div class="w1200">
                <div>ESG 관리지표 헤더</div>
            </div>
        </nav>
    </slot>
</template>

<script>

import { ComUtil } from '@/utils/commonUtil.js'
import baseMixins from '@/views/mixins/baseMixins.vue'

export default {
    mixins: [baseMixins],
    data: function() {
        return {

        }
    },
    methods: {
        init: function() {
            let $this = this;
            
        },
        onMouseEnter: function(e) {
            $($(e.target).children('.sub_menu')[0]).stop().slideDown();
        },
        onMouseLeave: function(e) {
            $($(e.target).children('.sub_menu')[0]).stop().slideUp();
        },
        logout: function() {
            ComUtil.logout();
        }
    },
    computed: {
        getUserNm() {
            return this.$store.getters.userNm;
        },
        isOper() {
            if ( this.$store.getters.roleCd === 'SYS' || this.$store.getters.roleCd === 'OPER' ) {
                return true;
            } else {
                return false;
            }
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
}
</script>