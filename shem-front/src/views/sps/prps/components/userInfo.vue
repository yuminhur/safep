<template>
    <div>
        <h1>사용자 정보 userInfo</h1>
        제안일자
        <Calendar   :disabled="disableYn" v-model="prpsInfo.prpsRegDt" dateFormat="yy-mm-dd" selectionMode="single" />
        <br>
        제안자
        <InputText  :disabled="disableYn" v-model="prpsInfo.prpsUserNm" type="text" />
        <br>
        제안자 메일주소
        <InputText  :disabled="disableYn" v-model="prpsInfo.prprMailAddr" type="text" />
        <br>
        공장
        <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm1" type="text" />
        <br>
        팀
        <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm2" type="text" />
        <br>
        소속
        <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm3" type="text" />
        <br>        
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'
import { SessionUtil }  from '@/utils/sessionUtil.js'
import InputText        from 'primevue/inputtext'
import Calendar         from 'primevue/calendar'

export default {
    mixins: [baseMixins],
    components: {InputText, Calendar},
    props: {
        prpsInfo: Object,
        disableYn: Boolean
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
