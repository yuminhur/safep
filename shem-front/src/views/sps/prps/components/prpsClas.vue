<template>
    <div class="report_form">
        <!--<h1>제안장소 및 안전등급 prpsClas</h1>-->
        <ul>
            <li>
                <div class="dot_text">제안유형</div>
                <Dropdown   :disabled="disableYn" v-model="prpsInfo.prpsTypeCd" :options="prpsTypeCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="제안유형 선택" />
            </li>
            <!--
            <li>
                <div class="dot_text">안전등급</div>
                <Dropdown  v-model="prpsInfo.safeGradCd" :options="safeGradCdList" optionValue="cdVal" optionLabel="cdNm">
                    <template #value="slotProps">
                            <div v-if="slotProps.value">
                                <div style="width:12px; height:12px; display:inline-block; border-radius:20px;"
                                :style="{backgroundColor:(slotProps.value=='BLUE'?'#19AC0C':(slotProps.value=='RED'?'#E80000':(slotProps.value=='YELO'?'#F6B100':'#B6B6B6')))}" 
                                ></div>
                                <div style=" width:100%; display:inline-block; text-align:left;margin-left:8px;">{{getSafeGradNm(slotProps.value)}}</div>
                            </div>
                            <div v-else>
                            </div>
                        </template>
                        <template #option="slotProps">
                                <div style="width:12px; height:12px; display:inline-block; border-radius:20px;"
                                :style="{backgroundColor:(slotProps.option.cdVal=='BLUE'?'#19AC0C':(slotProps.option.cdVal=='RED'?'#E80000':(slotProps.option.cdVal=='YELO'?'#F6B100':'#B6B6B6')))}" 
                                ></div>
                                <div style=" width:100%; display:inline-block; text-align:left;margin-left:8px;">{{slotProps.option.cdNm}}</div>
                        </template>
                </Dropdown>
            </li>
            -->
            <li class="myimpr">
                <!--
                <div class="dot_text">본인개선여부</div>
                <Checkbox   :disabled="disableYn" v-model="prpsInfo.myImprYn" value="Y" :binary="true" true-value="Y" false-value="N" @change="changeMyImprYn()"/>
                -->
            </li>
        </ul>
        <div class="line"></div>
        <ul>
            <li>
                <div class="dot_text">장소</div>
                <Dropdown   :disabled="disableYn" v-model="prpsInfo.workAreaCd" :options="workAreaCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="장소 선택" />
            </li>
            <li>
                <div class="dot_text">라인</div> <!-- 신규 요건. 고팀장님께서 정의해주기로 하셨음 -->
                <Dropdown   :disabled="disableYn" v-model="prpsInfo.workAreaCd" :options="workAreaCdList" optionValue="cdVal" optionLabel="cdNm" placeholder="장소 선택" />
            </li>
            <li>
                <div class="dot_text">세부장소</div>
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
import RadioButton from 'primevue/radiobutton';
import { DateUtil }     from '@/utils/dateUtil'


export default {
    mixins: [baseMixins],
    components: {Dropdown, InputText, Checkbox, RadioButton},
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
        getSafeGradNm(cdVal) {
            let $this = this;
            //return _.filter($this.safeGradCdList, function(item) { return item.cdVal === cdVal; })[0].cdNm;
            if(cdVal!==null){
                if ( !!$this.safeGradCdList && $this.safeGradCdList.length > 0 ) {
                    return $this.safeGradCdList.filter(item => item.cdVal == cdVal)[0]['cdNm']; 
                } else {
                    return '';
                }
            }
        }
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
