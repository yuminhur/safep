<template>
    <div>
        <h1>담당자정보</h1>
        담당부서
        <InputText :disabled="false" v-model="prpsInfo.chrgOrgNm" type="text" />
        <br>
        담당자
        <InputText :disabled="false" v-model="prpsInfo.chrgUserNm" type="text" />
        <br>
        예상완료일자
        <Calendar :disabled="false" v-model="prpsInfo.epctCplDt" dateFormat="yy-mm-dd" selectionMode="single" />
        <br>
        실제완료일자
        <Calendar :disabled="false" v-model="prpsInfo.realCplDt" dateFormat="yy-mm-dd" selectionMode="single" />
        <br>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import InputText        from 'primevue/inputtext'
import Calendar         from 'primevue/calendar'

export default {
    mixins: [baseMixins],
    components: {InputText, Calendar},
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

        }
    },
    watch: {
    
    },
    mounted: function() {

    }   
}
</script>
