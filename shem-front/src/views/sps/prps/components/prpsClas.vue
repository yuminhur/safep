<template>
    <div class="report_form">
        <!--<h1>제안장소 및 안전등급 prpsClas</h1>-->
        <ul>
            <li>
                <span class="dot_text">제안유형</span>
                <Dropdown   :disabled="disableYn" v-model="prpsInfo.prpsTypeCd" :options="prpsTypeCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="제안유형 선택" />
            </li>
            <li>
                <span class="dot_text">안전등급</span>
                <Dropdown   :disabled="disableYn" v-model="prpsInfo.safeGradCd" :options="safeGradCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="안전등급 선택" />
            </li>
            <li class="myimpr">
                <span class="dot_text">본인개선여부</span>
                <Checkbox   :disabled="disableYn" v-model="prpsInfo.myImprYn" value="Y" :binary="true" true-value="Y" false-value="N" @change="changeMyImprYn()"/>
            </li>
        </ul>
        <div class="line"></div>
        <ul class="form2">
            <li>
                <span class="dot_text">장소</span>
                <Dropdown   :disabled="disableYn" v-model="prpsInfo.workAreaCd" :options="workAreaCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="장소 선택" />
            </li>
            <li>
                <span class="dot_text">세부장소</span>
                <InputText  :disabled="disableYn" v-model="prpsInfo.detlPlac" type="text" placeholder="세부장소 입력" />
            </li>
        </ul>
        <div class="line"></div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import Dropdown         from 'primevue/dropdown'
import InputText        from 'primevue/inputtext'
import Checkbox         from 'primevue/checkbox'
import { DateUtil }     from '@/utils/dateUtil'


export default {
    mixins: [baseMixins],
    components: {Dropdown, InputText, Checkbox},
    props: {
        prpsParams: Object,
        prpsInfo: Object,
        disableYn: Boolean,
        visibleYn: Boolean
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
        changeMyImprYn() {
            let $this = this;
            $this.$parent.clickMyImprYn();
        },
    },
    watch: {
        'prpsParams.prpsNo'(nv, ov) {
            console.log(nv, ov);
        },
        'prpsParams.prpsPrcsStatCd'(nv, ov) {
            console.log(nv, ov);
        },
        'disableYn'(nv, ov) {
            console.log(nv, ov);
        }
    },
    mounted: function() {
        let $this = this;

        $this.init();
    }   
}
</script>
