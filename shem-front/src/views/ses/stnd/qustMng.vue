<template>
    <div class="w1800 cont center">
        <div class="tit_a">질문 관리</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown 
                        v-model="params.srvyEnfcYy"
                        :options="codes.srvyEnfcYyList"
                        optionLabel="cdNm"
                        optionValue="cdVal" placeholder="시행연도" @change="selectSrvyEnfcYy"/>
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" @change="selectSrvyDivCd"/>
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <Dropdown v-model="params.srvyNo" :options="codes.srvyNmList" optionLabel="srvyNm" optionValue="srvyNo" placeholder="설문명" :disabled="params.srvyDivCd == '' || codes.srvyNmList == '' " v-on:change="searchQustInfo"/>
                </li>
            </ul>
            <a class="btn_next_m" @click="searchQustInfo">검색</a>
        </div>

        <div class="border_box">

            <!-- 테이블 시작 -->
            <div v-for="(qustType, idx) in qustTypeList" :key="idx">
                {{qustType.qustTypeNmMid}} > {{qustType.qustTypeNmSml}}
                
                <a class="btn_next_m" @click="addRow(idx)">행추가</a>
                <a class="btn_next_m" @click="delRow(idx)">행삭제</a>

                <Dropdown
                    v-model="qustType.examTypeNo"
                    :options="codes.examList"
                    placeholder="보기유형"
                    optionLabel="examTypeNm"
                    optionValue="examTypeNo"
                    @change="onChangeAllValue(idx, 'examTypeNo')">
                </Dropdown>
                <Dropdown
                    v-model="qustType.safeKnlgYn"
                    :options="codes.ynList"
                    placeholder="안전소양"
                    optionLabel="cdNm"
                    optionValue="cdVal"
                    @change="onChangeAllValue(idx, 'safeKnlgYn')">
                </Dropdown>
                <Dropdown
                    v-model="qustType.pstgYn"
                    :options="codes.ynList"
                    placeholder="게시여부"
                    optionLabel="cdNm"
                    optionValue="cdVal"
                    @change="onChangeAllValue(idx, 'pstgYn')">
                </Dropdown>

                <DataTable
                    :paginator="false"
                    responsiveLayout="scroll"
                    :value="qustType.qustList"
                    :lazy="true" 
                    :rowHover="true" 
                    :resizableColumns="true">
                    
                    <!-- 리스트 -->    
                    <Column field="chk" header="선택">
                        <template #body="{data}">
                            <Checkbox :value="data" v-model="qustType.delList" />
                        </template>
                    </Column>
                    <Column field="qustCntn" header="질문내용">
                        <template #body="{data}">
                            <InputText v-model="data.qustCntn" />
                        </template>
                    </Column>
                    <Column field="examTypeNo" header="보기유형">
                        <template #body="{data}">
                            <Dropdown
                                v-model="data.examTypeNo"
                                :options="codes.examList"
                                optionLabel="examTypeNm"
                                optionValue="examTypeNo">
                            </Dropdown>
                        </template>
                    </Column>
                    <Column field="safeKnlgYn" header="안전소양">
                        <template #body="{data}">
                            <Checkbox v-model="data.safeKnlgYn" value="Y">
                            </Checkbox>
                        </template>
                    </Column>
                    <Column field="pstgYn" header="게시">
                        <template #body="{data}">
                            <Checkbox v-model="data.pstgYn" value="Y" />
                        </template>
                    </Column>
                    <Column field="qustOrdr" header="보기순서">
                        <template #body="{data}">
                            <InputNumber v-model="data.qustOrdr" />
                        </template>
                    </Column>
                </DataTable>
            </div>
        <a class="btn_next_m" @click="saveData">저장</a>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import { DateUtil } from '@/utils/dateUtil.js'
import moment from "moment";

import Dropdown    from 'primevue/dropdown'
import DataTable   from 'primevue/datatable'
import Column      from 'primevue/column'
import Checkbox    from 'primevue/checkbox'
import InputText   from 'primevue/inputtext'
import InputNumber from 'primevue/inputnumber'

export default {
    mixins: [baseMixins],
    components: {DataTable, Column, Dropdown, Checkbox, InputText, InputNumber},
    data: function() {
		return {
            params: {
                srvyEnfcYy: '',
                srvyDivCd : '',
                srvyNo    : '',
            },
            codes: {
                srvyEnfcYyList: [],
                srvyDivCdList : [
                    {cdVal:'WORK_CHAR', cdNm:'근로자 특성'  },
                    {cdVal:'JOB_STRS' , cdNm:'직무 스트레스'}
                ],
                srvyNmList    : [],
                examList      : [],
                ynList        : [
                    {cdVal: 'Y', cdNm: 'Y'},
                    {cdVal: 'N', cdNm: 'N'}
                ]
            },
            qustTypeList: [],
        }
    },
    methods: {
        init: function() {
            let $this = this;
            $this.initData();
            $this.initCodeList();

        },
        initData() {
            let $this = this;

        },
        initCodeList() {

            let $this = this;

            // 시행년도 
            $this.getCurYrList(5, $this.codes.srvyEnfcYyList);   

            // 설문구분
            // 정혜수 대리님이 만들어 놓으면 잽싸게 가져다 쓸것.

        },

        //시행_연도-선택
        selectSrvyEnfcYy: function()
        {
            let $this = this;
            $this.params.srvyDivCd = '' ;
            $this.params.srvyNo    = '' ;
            $this.qustTypeList     = [];
        }, 
        //설문_구분_선택
        selectSrvyDivCd: function()
        {
            let $this = this;
            $this.params.srvyNo = '' ;
            $this.qustTypeList  = [];
            $this.searchSrvyNm();
        },
        //설문_명 조회
        searchSrvyNm: function()
        {
            let $this  = this;
            const params = _.cloneDeep($this.params);

            $this.codes.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.srvyNmList = response.data.rtnData.srvyNmList;
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        searchQustInfo: function()
        {
            let $this  = this;
            const params = _.cloneDeep($this.params);

            $this.qustTypeList = [];

            $this.doPost("/ses/stnd/qustMng/searchQustInfo.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.qustTypeList = response.data.rtnData.qustTypeList;
                    _.forEach($this.qustTypeList, function(qustType) {
                        let qustList = _.filter(response.data.rtnData.qustList, function(qust) {
                            return qustType.qustTypeCdLrg === qust.qustTypeCdLrg &&
                                   qustType.qustTypeCdMid === qust.qustTypeCdMid &&
                                   qustType.qustTypeCdSml === qust.qustTypeCdSml;
                        });

                        qustType['qustList'] = qustList;
                    });
                    
                    $this.codes.examList = response.data.rtnData.examList;

                    // console.log(response.data.rtnData.qustTypeList);
                    // console.log(response.data.rtnData.qustList);
                    // console.log(response.data.rtnData.examList);
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        saveData: function() {

            let $this = this;
            const srvyInfo = _.find($this.codes.srvyNmList, function(srvy) { return srvy.srvyNo === $this.params.srvyNo; });
            if ( moment().diff(srvyInfo.srvyPerFr, 'minutes') > 0 )
            {
                $this.alert("설문시작일자가 지난 질문은 변경할 수 없습니다.");
                return false;
            }

            _.forEach($this.qustTypeList, function(qustType) {
                
                _.forEach(qustType.qustList, function(qust) {
                    
                    if ( WebUtil.isNull(qust.qustCntn) ) {
                        $this.alert('[' + qustType.qustTypeNmMid + '>' + qustType.qustTypeNmSml + ']' + '질문내용을 입력해 주세요.');
                        return false;
                    }

                    if ( WebUtil.isNull(qust.examTypeNo) ) {
                        $this.alert('[' + qustType.qustTypeNmMid + '>' + qustType.qustTypeNmSml + ']' + '보기유형을 선택해 주세요.');
                        return false;
                    }

                });
            });
            

            let params = {
                'qustTypeList': $this.qustTypeList
            }

            $this.doPost("/ses/stnd/qustMng/insertQustBase.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.searchQustInfo();
                }
            });
        },
        addRow(idx) {
            let $this = this;
            let id = 'C' + Math.floor((Math.random() * 100000));
            $this.qustTypeList[idx].qustList.push({
                'id'           : id,
                'srvyNo'       : $this.qustTypeList[idx].srvyNo,
                'qustNo'       : '',
                'qustTypeGrpNo': $this.qustTypeList[idx].qustTypeGrpNo,
                'qustOrdr'     : 0,
                'qustCntn'     : '',
                'qustTypeCdLrg': $this.qustTypeList[idx].qustTypeCdLrg,
                'qustTypeCdMid': $this.qustTypeList[idx].qustTypeCdMid,
                'qustTypeCdSml': $this.qustTypeList[idx].qustTypeCdSml,
                'examTypeNo'   : $this.qustTypeList[idx].examTypeNo,
                'safeKnlgYn'   : WebUtil.nvl($this.qustTypeList[idx].safeKnlgYn, 'N'),
                'pstgYn'       : WebUtil.nvl($this.qustTypeList[idx].pstgYn    , 'N'),
            });
        },
        delRow(idx) {
            let $this = this;            
            _.forEach($this.qustTypeList[idx].delList, function(del) {
                const fidx = _.findIndex($this.qustTypeList[idx].qustList, del);
                $this.qustTypeList[idx].qustList.splice(fidx, 1);
            });
        },
        onChangeAllValue(idx, colNm) {
            let $this = this;
            _.forEach($this.qustTypeList[idx].qustList, function(qust) {
                qust[colNm] = $this.qustTypeList[idx][colNm];
            });
        },
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
