<template>
    <div v-cloak>
        <div>
            <h3>메인화면</h3>
        </div>
        <div>
            <ul>
                <li>
                    <router-link to="/ses/srvy/workCharEvlRsltSrch" class="navi_home">결과조회</router-link>
                </li>
                <li>
                    <router-link to="/sample/main" class="navi_home">샘플메인</router-link>
                </li>
                <li>
                    <router-link to="/pub/main" class="navi_home">퍼블메인</router-link>
                </li>
            </ul>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            
        }
    },
    methods: {
        init: function() {

        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
