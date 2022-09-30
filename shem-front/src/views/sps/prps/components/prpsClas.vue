<template>
    <div>
        <h1>제안장소 및 안전등급</h1>
        <Checkbox v-model="prpsInfo.myImprYn" value="Y" :binary="true" true-value="Y" false-value="N">본인개선여부</Checkbox>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

import Checkbox    from 'primevue/checkbox'

export default {
    mixins: [baseMixins],
    components: {Checkbox},
    props: {
        prpsParams: Object,
        prpsInfo: Object
    },
    emits: ['update:prpsInfo'],
    data: function() {
		return {
            params: {
                prpsNo: '',
                prpsPrcsStatCd: '',
            },
        }
    },
    methods: {
        init: function() {

        }
    },
    watch: {
        'prpsParams.prpsNo'(nv, ov) {
            console.log(nv, ov);
        },
        'prpsParams.prpsPrcsStatCd'(nv, ov) {
            console.log(nv, ov);
        }
    },
    mounted: function() {
        
    }   
}
</script>
