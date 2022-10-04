<template>
    <div class="w1800 center">
        <div class="border_box_n">
            <div class="tit_d">질문 관리</div>
            <ul class="input_lg search_area_a">
                <li style="margin-right:15px;">
                    <span class="dot_text">설문구분</span>
                    <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" @change="selectSrvyDivCd"/>
                </li>
                <li>
                    <span class="dot_text">질문유형</span>
                    <Dropdown v-model="params.qustTypeGrpNo" :options="codes.qustTypeGrpList" optionLabel="qustTypeGrpNm" optionValue="qustTypeGrpNo" placeholder="질문유형" v-on:change="searchQustInfo"/>
                </li>
                <li><a class="search_btn" @click="searchQustInfo">검색</a></li>
            </ul>
        </div>

        <div class="border_box qustmng_table tests" style="min-height:calc(100vh - 345px)">
            <Panel v-show="qustTypeList.length>0" v-for="(qustType, idx) in qustTypeList" :key="idx"
                :header="qustType.questTypeNm" :toggleable="true" v-model:collapsed="qustType.isCollapsed"> 
                <DataTable 
                    :paginator="false"
                    responsiveLayout="scroll"
                    :value="qustType.qustList"
                    :lazy="true" 
                    :rowHover="true" 
                    :resizableColumns="true">

                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:7%"></Column>
                            <Column />
                            <Column style="width:17% !important;">
                                <template #header>
                                    <Dropdown
                                        v-model="qustType.examTypeNo"
                                        :options="codes.examList"
                                        placeholder="보기유형"
                                        optionLabel="examTypeNm"
                                        optionValue="examTypeNo"
                                        @change="onChangeAllValue(idx, 'examTypeNo')">
                                    </Dropdown>
                                </template>
                            </Column>
                            <Column style="width:7% !important;">
                                <template #header>
                                    <Dropdown
                                        v-model="qustType.safeKnlgYn"
                                        :options="codes.ynList"
                                        placeholder="안전소양"
                                        optionLabel="cdNm"
                                        optionValue="cdVal"
                                        @change="onChangeAllValue(idx, 'safeKnlgYn')">
                                    </Dropdown>
                                </template>
                            </Column>
                            <Column style="width:7% !important;">
                                <template #header>
                                    <Dropdown
                                        v-model="qustType.pstgYn"
                                        :options="codes.ynList"
                                        placeholder="게시여부"
                                        optionLabel="cdNm"
                                        optionValue="cdVal"
                                        @change="onChangeAllValue(idx, 'pstgYn')">
                                    </Dropdown>
                                </template>
                            </Column>
                            <Column style="width:7% !important;" />
                        </Row>
                        <Row>
                            <Column style="width:7%">
                                <template #header>
                                    <Checkbox v-model="qustType.chk" value="Y" :binary="true" true-value="Y" false-value="N" @change="onChangeQustTypeList(idx)"/>
                                </template>
                            </Column>
                            <Column header="질문내용" />
                            <Column style="width:17% !important;" header="보기유형" />
                            <Column style="width:7% !important;" header="안전소양" />
                            <Column style="width:7% !important;" header="게시"     />
                            <Column style="width:7% !important;" header="게시순서" />
                        </Row>
                    </ColumnGroup>


                    <Column>
                        <template #body="{data}">
                            <Checkbox v-model="data.chk" value="Y" :binary="true" true-value="Y" false-value="N" />
                        </template>
                    </Column>
                    <Column>
                        <template #body="{data}">
                            <InputText class="p-inputtext-sm" type="text" v-model="data.qustCntn" maxlength="200" placeholder="ex) 수시로 업무에 필요한 장비 및 공구의 이상유무 확인을 노력한다."/>
                        </template>
                    </Column>

                    <Column style="text-align:left;">
                        <template #body="{data}">
                            <Dropdown
                                v-model="data.examTypeNo"
                                :options="codes.examList"
                                optionLabel="examTypeNm"
                                optionValue="examTypeNo"
                                placeholder="선택">
                            </Dropdown>
                        </template>
                    </Column>
                    <Column>
                        <template #body="{data}">
                            <Checkbox v-model="data.safeKnlgYn" value="Y" :binary="true" true-value="Y" false-value="N"/>
                        </template>
                    </Column>
                    <Column>
                        <template #body="{data}">
                            <Checkbox v-model="data.pstgYn" value="Y" :binary="true" true-value="Y" false-value="N"/>
                        </template>
                    </Column>
                    <Column>
                        <template #body="{data}">
                            <InputNumber v-model="data.qustOrdr" :min="0" :max="100" />
                        </template>
                    </Column>
                    <template #empty>
                        {{paging.noData}}
                    </template>
                    <template #footer>
                        <div style="text-align:right">
                            <a class="table_icons" @click="addRow(idx)"><i class="pi pi-plus"></i></a>
                            <a class="table_icons" @click="delRow(idx)"><i class="pi pi-minus"></i></a>
                        </div>
                    </template>                    
                </DataTable>
            </Panel>
            <div v-show="qustTypeList.length===0" style="margin-top:31vh;">
                질문유형을 선택해주세요
            </div>
        <a v-if="qustTypeList.length>0" class="btn_next_m" @click="saveData">저장</a>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

import Panel       from 'primevue/panel'
import DataTable   from 'primevue/datatable'
import ColumnGroup from 'primevue/columngroup'
import Column      from 'primevue/column'
import Row         from 'primevue/row'
import Checkbox    from 'primevue/checkbox'
import InputText   from 'primevue/inputtext'
import InputNumber from 'primevue/inputnumber'
import Dropdown    from 'primevue/dropdown'

export default {
    mixins: [baseMixins],
    components: {Panel, DataTable, ColumnGroup, Row, Column, Dropdown, Checkbox, InputText, InputNumber},
    data: function() {
		return {
            params: {
                srvyEnfcYy   : '',
                srvyDivCd    : '',
                qustTypeGrpNo: '',
            },
            codes: {
                srvyEnfcYyList : [],
                srvyDivCdList  : [],
                qustTypeGrpList: [],
                srvyNmList     : [],
                examList       : [],
                ynList         : [
                    {cdVal: 'Y', cdNm: 'Y'},
                    {cdVal: 'N', cdNm: 'N'}
                ]
            },
            qustTypeGrpList: [],
            qustTypeList: [],
            noData      : ''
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
            let srvyInfo = $this.WebUtil.getStorageData("srvyMngQust");
            if ( !!srvyInfo ) {
                $this.WebUtil.removeStorageData("srvyMngQust")
                $this.params.srvyEnfcYy    = srvyInfo.srvyEnfcYy;
                $this.params.srvyDivCd     = srvyInfo.srvyDivCd;
                $this.params.qustTypeGrpNo = srvyInfo.qustTypeGrpNo;
                // $this.searchSrvyNm();
                $this.searchQustInfo();
            }
        },
        initCodeList() {

            let $this = this;

            // 시행년도 
            $this.getCurYrList(5, $this.codes.srvyEnfcYyList);

            // 설문구분
            $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList);

            // 설문유형그룹
            $this.getQustTypeGrpList();
        },

        //시행_연도-선택
        selectSrvyEnfcYy: function() {
            let $this = this;
            $this.params.srvyDivCd     = '';
            $this.params.qustTypeGrpNo = '';
            $this.qustTypeList         = [];
        }, 
        //설문_구분_선택
        selectSrvyDivCd: function() {
            let $this = this;
            $this.params.qustTypeGrpNo = '';
            $this.qustTypeList         = [];
            $this.filteredQustTypeGrp();
            // $this.searchSrvyNm();
        },
        //설문_명 조회
        // searchSrvyNm: function() {
        //     let $this  = this;
        //     const params = _.cloneDeep($this.params);

        //     $this.codes.srvyNmList = [];

        //     $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
        //     {
        //         if ( response.data.rtnCd === '00' )
        //         {
        //             $this.codes.srvyNmList = response.data.rtnData.srvyNmList;
        //         }
        //         else
        //         {
        //             $this.alert(response.data.rtnMsg);    
        //         }
        //     });
        // },
        getQustTypeGrpList() {

            let $this  = this;
            const params = _.cloneDeep($this.params);

            $this.qustTypeGrpList = [];
            $this.codes.qustTypeGrpList = [];

            $this.doPost("/ses/stnd/qustMng/searchQustTypeGrp.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.qustTypeGrpList = response.data.rtnData.qustTypeGrpList;
                    $this.codes.qustTypeGrpList = response.data.rtnData.qustTypeGrpList;
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        filteredQustTypeGrp() {
            let $this = this;
            console.log($this.params.srvyDivCd);
            let list = _.filter($this.qustTypeGrpList, function(qustTypeGrp) { return qustTypeGrp.srvyDivCd === $this.params.srvyDivCd; });
            console.log(list);
            $this.codes.qustTypeGrpList = list;
        },
        searchQustInfo: function() {
            let $this  = this;
            const params = _.cloneDeep($this.params);

            if ( WebUtil.isNull(params.srvyDivCd) ) {
                $this.alert("설문구분을 선택하세요");
                return false;
            }

            if ( WebUtil.isNull(params.qustTypeGrpNo) ) {
                $this.alert("질문유형을 선택하세요");
                return false;
            }

            $this.qustTypeList = [];

            $this.doPost("/ses/stnd/qustMng/searchQustInfo.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    if(response.data.rtnData.qustTypeList.length > 0) {
                        $this.qustTypeList = response.data.rtnData.qustTypeList;
                        _.forEach($this.qustTypeList, function(qustType) {
                            let qustList = _.filter(response.data.rtnData.qustList, function(qust) {
                                return qustType.qustTypeCdLrg === qust.qustTypeCdLrg &&
                                    qustType.qustTypeCdMid === qust.qustTypeCdMid &&
                                    qustType.qustTypeCdSml === qust.qustTypeCdSml;
                            });

                            if ( $this.params.srvyDivCd === 'WORK_CHAR' ) {
                                qustType['questTypeNm'] = qustType.qustTypeNmMid + ' > ' + qustType.qustTypeNmSml;
                            } else {
                                qustType['questTypeNm'] = qustType.qustTypeNmSml;
                            }
                            qustType['qustList'] = qustList;
                            qustType['delList' ] = [];
                        });
                    } else {
                        $this.noData = '조회된 데이터가 없습니다.';
                    }
                    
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
            // if ( moment().diff(srvyInfo.srvyPerFr, 'minutes') > 0 )
            // {
            //     $this.alert("설문시작일자가 지난 질문은 변경할 수 없습니다.");
            //     return false;
            // }


            let validYn = true;
            _.forEach($this.qustTypeList, function(qustType) {
                
                if ( !qustType.qustList || qustType.qustList.length === 0 )
                {
                    $this.alert('[' + qustType.qustTypeNmMid + '>' + qustType.qustTypeNmSml + ']' + '질문을 입력해 주세요.');
                    validYn = false;
                    return false;
                }
                else
                {
                    _.forEach(qustType.qustList, function(qust) {
                    
                        if ( WebUtil.isNull(qust.qustCntn) ) {
                            $this.alert('[' + qustType.qustTypeNmMid + '>' + qustType.qustTypeNmSml + ']' + '질문내용을 입력해 주세요.');
                            validYn = false;
                            return false;
                        }

                        if ( WebUtil.isNull(qust.examTypeNo) ) {
                            $this.alert('[' + qustType.qustTypeNmMid + '>' + qustType.qustTypeNmSml + ']' + '보기유형을 선택해 주세요.');
                            validYn = false;
                            return false;
                        }
                    });

                    if ( !validYn ) {
                        return false;
                    }
                }
            });

            if ( validYn )
            {
                let params = {
                    'qustTypeList': $this.qustTypeList
                }
                
                $this.doPost("/ses/stnd/qustMng/insertQustBase.ss", params).then(function(response)
                {
                    if ( response.data.rtnCd === '00' )
                    {
                        $this.alert('질문이 저장되었습니다.');
                        $this.searchQustInfo();
                    }
                });
            }
        },
        addRow(idx) {
            let $this = this;
            let id = '';
            let chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
            for ( var i = 0; i < 5; i++ ) {
                id += chars.charAt(Math.floor(Math.random() * chars.length));
            }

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

            let delList = _.filter($this.qustTypeList[idx].qustList, function(qust) { return qust.chk === 'Y'; });
            _.forEach(delList, function(del) {
                $this.qustTypeList[idx].delList.push(del);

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
        onChangeQustTypeList(idx) {
            let $this = this;
            _.forEach($this.qustTypeList[idx].qustList, function(qust) {
                if ( $this.qustTypeList[idx].chk === 'Y' ) {
                    $this.qustTypeList[idx].delList.push(qust);
                } else {
                    const fidx = _.findIndex($this.qustTypeList[idx].delList, qust);
                    $this.qustTypeList[idx].delList.splice(fidx, 1);
                }
            });
        }
    },
    // watch: {
    //     'params.srvyDivCd': function(newVal, oldVal) {
    //         let $this = this;
    //         console.log(newVal);
    //         let list = _.filter($this.qustTypeGrpList, function(qustTypeGrp) { return qustTypeGrp.srvyDivCd === newVal; });
    //         console.log(list);
    //         $this.codes.qustTypeGrpList = list;
    //     }
    // },
    // watch: {
    //     'codes.srvyDivCdList': function(newVal, oldVal) {
    //         console.log(newVal, oldVal);
    //         if ( !!newVal && !oldVal) {
    //             this.searchQustInfo();
    //         }
    //     }
    // },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
