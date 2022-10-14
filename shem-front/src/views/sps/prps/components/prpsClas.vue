<template>
    <div>
        <h1>제안장소 및 안전등급</h1>
        제안유형
        <Dropdown v-model="prpsInfo.prpsTypeCd" :options="prpsTypeCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="제안유형 선택" />
        <br>
        장소
        <Dropdown v-model="prpsInfo.workAreaCd" :options="workAreaCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="장소 선택" />
        <br>
        세부장소
        <InputText v-model="prpsInfo.detlPlac" type="text" placeholder="세부장소 입력" />
        <br>
        본인개선여부
        <Checkbox v-model="prpsInfo.myImprYn" value="Y" :binary="true" true-value="Y" false-value="N" />
        <br>
        안전등급
        <Dropdown v-model="prpsInfo.safeGradCd" :options="safeGradCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="안전등급 선택" />
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import Dropdown         from 'primevue/dropdown'
import InputText        from 'primevue/inputtext'
import Checkbox         from 'primevue/checkbox'


export default {
    mixins: [baseMixins],
    components: {Dropdown, InputText, Checkbox},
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
            prpsTypeCdList: [],
            workAreaCdList: [],
            safeGradCdList: []
        }
    },
    methods: {
        init: function() {
            let $this = this;

            $this.initData();
        },
        async initData() {
            let $this = this;

            await $this.searchCmonCdList();
        },
        async searchCmonCdList() {
            let $this = this;

            await this.getCmonCdList("PRPS_TYPE_CD", $this.prpsTypeCdList);
            await this.getCmonCdList("WORK_AREA_CD", $this.workAreaCdList);
            await this.getCmonCdList("SAFE_GRAD_CD", $this.safeGradCdList);
        },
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
        let $this = this;

        $this.init();
    }   
}
</script>
