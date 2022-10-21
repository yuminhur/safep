<template>
    <div>
        <!--<h1>담당자 정보 chrgInfo</h1>-->        
        <Button     :disabled="disableYn" class="authority_btn p-button-sm" @click="openTree()"    label="배정"/>
        <br>
        담당부서
        <InputText  :disabled="disableYn" v-model="prpsInfo.chrgOrgNm" type="text" @click="openTree()" />
        <br>
        담당자
        <InputText  :disabled="disableYn" v-model="prpsInfo.chrgUserNm" type="text" @click="openTree()" />
        <br>
        예상완료일자
        <Calendar   :disabled="disableYn" v-model="prpsInfo.epctCplDt" dateFormat="yy-mm-dd" selectionMode="single" />
        <br>
        실제완료일자
        <Calendar   :disabled="true" v-model="prpsInfo.realCplDt" dateFormat="yy-mm-dd" selectionMode="single" />
        <br>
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
