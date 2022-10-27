<template>
    <div v-show="visibleYn" class="report_form">
        <!--<h1>담당자 정보 chrgInfo</h1>-->
        <!-- <Button     :disabled="disableYn" class="authority_btn p-button-sm" @click="openTree()"    label="배정"/>   -->
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <ul class="form2">
            <li>
                <span class="dot_text">담당부서</span>
                <InputText :disabled="disableYn" v-model="prpsInfo.chrgOrgNm" type="text" @click="openTree()" />
            </li>
            <li>
                <span class="dot_text">담당자</span>
                <InputText :disabled="disableYn" v-model="prpsInfo.chrgUserNm" type="text" @click="openTree()" />
            </li>
        </ul> 
        <div class="line"></div>
        <ul class="form2">
            <li>
                <span class="dot_text">예상완료일</span>
                <Calendar  :disabled="disableYn" v-model="prpsInfo.epctCplDt" dateFormat="yy-mm-dd" selectionMode="single" />
            </li>
            <li>
                <span class="dot_text">실제완료일</span>
                <Calendar  :disabled="true" v-model="prpsInfo.realCplDt" dateFormat="yy-mm-dd" selectionMode="single" />
            </li>
        </ul>
        <div class="line"></div>  
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import InputText        from 'primevue/inputtext'
import Calendar         from 'primevue/calendar'
import Button           from 'primevue/button'

export default {
    mixins: [baseMixins],
    components: {InputText, Calendar, Button},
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

        },
        openTree() {
            let $this = this;
            $this.$parent.openPopup('altnTree');
        }
    },
    watch: {
    
    },
    mounted: function() {

    }   
}
</script>
