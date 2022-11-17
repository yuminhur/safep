<template>
    <div class="report_form">
        <!--
        <ul>
            <li>
                <span class="dot_text">제안일자</span>
                <Calendar   :disabled="disableYn" v-model="prpsInfo.prpsRegDt" dateFormat="yy-mm-dd" selectionMode="single" />
            </li>
            <li>
                <span class="dot_text">제안자</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.prpsUserNm" type="text" />
            </li>
            <li>
                <span class="dot_text">이메일</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.prprMailAddr" type="text" />
            </li>
        </ul>
        <div class="line"></div>
        <ul>
            <li>
                <span class="dot_text">공장</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm1" type="text" />
            </li>        
            <li>   
                <span class="dot_text">소속</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm2" type="text" />
            </li>
            <li>
                <span class="dot_text">소속파트</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm3" type="text" />
            </li>
        </ul>
        -->
         <ul>
            <li>
                <span class="dot_text">제안자</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.prpsUserNm" type="text" />
            </li>
            <li>
                <span class="dot_text">소속</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm2" type="text" />
            </li>
            <!--수정필요-->
            <li>
                <span class="dot_text">연락처</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.blngOrgNm2" type="text" />
            </li>
        </ul>
        <div class="line"></div>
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
        disableYn: Boolean,
        visibleYn: Boolean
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
