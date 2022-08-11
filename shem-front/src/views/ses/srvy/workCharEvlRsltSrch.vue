<template>

    <div>
        <button @click="TESTsave()"><span>저장 테스트</span></button>
    </div>
    <div>
        <button @click="searchWorkCharEvlRslt()"><span>조회</span></button>

        <li v-for='(item, index) in rsltDataList' :key="item" :index="index">
            <tr>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.empNm}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.titleNm}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.levelNm}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.blngOrd}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.safeBhvrAvgVal}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.safeBhvrAvgGrad}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.iscrBhvrAvgVal}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.iscrBhvrAvgGrad}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.safeKnlgVal}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    {{item.safeKnlgGrad}}
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    결과보기
                </td>
                <td style="padding-left: 10px; padding-rigth: 10px;">
                    재평가
                </td>
            </tr>
        </li>

    </div>

    <div class="w1200 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText Disabled class="p-inputtext-sm" type="text" v-model="value1" placeholder="S1CCL" />
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText Disabled class="p-inputtext-sm" type="text" v-model="value1" placeholder="김동국" />
                </li>
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">평가명</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="2022 직무스트레스 평가" />
                </li>
            </ul>
        </div>
        <div>
            <button @click="openAnal()"> 분석표 보기 </button>
        </div>
        <div class="border_box">
            테이블..ddd
        </div>
    </div>    
    <WorkAnal
        ref="workCharEvlAnal" 
        :srvyNo="params.srvyNo"
        :srvyRd="params.srvyRd"
        :trgtUserId="params.trgtUserId"
    >
    </WorkAnal>
</template>

<script>
import baseMixins   from '@/views/mixins/baseMixins.vue';
import { WebUtil }  from '@/utils/webUtil.js';

import WorkAnal     from '@/views/ses/srvy/workCharEvlAnal.vue'
import InputText    from 'primevue/inputtext';
import Dropdown     from 'primevue/dropdown';

export default {
    mixins: [baseMixins],
    components: {
        InputText: InputText,
        Dropdown: Dropdown,
        WorkAnal
    },
    data: function() {
		return {
            params: {
                srvyNo: 0,
                srvyRd: 0,
                trgtUserId: '',
                paging: 'Y',
                totalCount: 0,
                rowCount: 5,
                currentPage: 1,
                currentIndex: 0
            },
            selectedCity: null,
            cities: [
                {name: '직무스레스 평가', code: 'NY'},
                {name: '안전특성 평가', code: 'PRS'}
            ],
            rsltDataList: []
        }
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
        },
        initData: function() {
            let $this = this;
            
            // jcw test Data
            $this.params.srvyNo = 1;
            $this.params.srvyRd = 1;
            $this.params.trgtUserId = 'jeonghwa.jeong';

        },
        searchWorkCharEvlRslt: function() {
            let $this = this;
            const params = $this.params;

            if(WebUtil.isNotNull(params)) {
                $this.doPost('/ses/srvy/workCharEvlRsltSrch/searchWorkCharEvlRslt.ss', params).then(function(response) {
                    
                    if(response.data["rtnCd"] == '00') {

                        if (!!response.data["rtnData"] && response.data["rtnData"]["result"].length > 0) {
                            
                            $.each(response.data["rtnData"]["result"], function (index, item) {

                                $this.rsltDataList.push(item);
                                
                            })

                        }

                    } else {
                        console.log("jcw response 결과 실패",response.data["rtnCd"]);
                    }
                }, 
                function(error) {
                    $this.alert(error.response.data["rtnMsg"]);
                });
            }
        },
        // jcw test
        TESTsave: function () {
            let $this = this;
            const params = $this.params;

            console.log("jcw 저장 테스트 params :: ", params);
            if(WebUtil.isNotNull(params)) {
                $this.doPost('/ses/srvy/saveWorkCharEvlRsltTest.ss', params).then(function(response) {

                    console.log("jcw 저장 테스트 response DATA :: ", response);
                    if(response.data.rtnCd == '00') {
                        
                        console.log("저장이 완료되었습니다.");

                    } else {
                        console.log("jcw response 결과 실패 (저장)", response.data.rtnCd);
                    }
                })
            }
        },
        openAnal: function() {            
            this.$refs.workCharEvlAnal.openPopup();
        }
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
