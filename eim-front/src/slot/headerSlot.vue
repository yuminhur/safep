<template>
    <slot name="header">
        <div class="top t1200">
           <h1>
            <img :src="require('@/static/img/custom/h_logo.png')" />
           </h1>
        </div>
    </slot>
</template>

<script>

import { ComUtil } from '@/utils/commonUtil.js'
import { SessionUtil } from '@/utils/sessionUtil.js'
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
            $($(e.target).children('.sub_menu')[0]).stop().slideUp(3);
        },
        logout: function() {
            ComUtil.logout();
        }
    },
    computed: {
        getUserId() {
            return this.$store.getters.userId;
        },
        getUserNm() {
            return this.$store.getters.userNm;
        },
        isOper() {
            if ( this.$store.getters.roleCd === 'SYS' || this.$store.getters.roleCd === 'OPER' ) {
                return true;
            } else {
                return false;
            }
        },
        isSys() {
            if ( this.$store.getters.roleCd === 'SYS') {
                return true;
            } else {
                return false;
            }
        },
        isDevlop() {
            if ( this.$store.getters.userId === 'jaehyun.kim.ptn' || 
                 this.$store.getters.userId === 'chiwon.jang.ptn' || 
                 this.$store.getters.userId === 'hyesu.jung.ptn' )
            {
                return true;
            }
            else
            {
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