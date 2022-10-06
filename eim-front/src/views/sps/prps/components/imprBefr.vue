<template>
    <div>
        <h1>변경전</h1>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                prpsNo: ''
            }
        }
    },
    methods: {
        init: function() {

        }
    },
    watch: {
    
    },
    mounted: function() {

    }   
}
</script>
