<template>
    <div>
        <h1>설문대상관리</h1>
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
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
