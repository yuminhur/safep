<template>
    <div>
        <h1>사용자정보</h1>
        <input type="text" v-model="prpsInfo.prprDvsnOrgId" />
        <input type="text" v-model="prpsInfo.prprDvsnOrgNm" />
        <input type="text" v-model="prpsInfo.prprMailAddr" />
        <input type="text" v-model="prpsInfo.prprUserId" />
        <input type="text" v-model="prpsInfo.prprUserNm" />
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

import { SessionUtil } from '@/utils/sessionUtil.js'

export default {
    mixins: [baseMixins],
    props: {
        prpsInfo: Object
    },
    data: function() {
		return {
            params: {
                prpsNo: ''
            }
        }
    },
    methods: {
        init: function() {
            this.initData();
        },
        initData() {
            let $this = this;
            
        },
    },
    watch: {
        'prpsParams.prpsNo'(val) {
            this.params.prpsNo = val;
        },
    },
    mounted: function() {

    }   
}
</script>
