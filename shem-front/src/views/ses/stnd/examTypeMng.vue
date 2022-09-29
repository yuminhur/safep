<template>
    <div class="w1800 center">
        <div class="box_wrap">
            <div class="left">
                <div class="border_box" style="margin-bottom:13px;">
                    <div class="tit_d">보기 유형 관리</div>
                    <div class="input_lg examtypemng">
                        <span class="dot_text">보기유형명</span>
                        <InputText class="p-inputtext-sm" type="text" v-model="srchExamTypeNm" placeholder="보기유형" @keyup.enter="enterKey()"/>
                        <a @click="searchExamBase()">검색</a>
                    </div>
                </div>
                <div class="border_box">
                    <div class="header_btns" style="text-align:right">
                        <a class="table_icons" @click="addRowBase()"><i class="pi pi-plus"></i></a>
                        <a class="table_icons" @click="delRowBase()"><i class="pi pi-minus"></i></a>
                    </div>
                    <div class="list_area">
                        <DataTable 
                            :value="gridBase"
                            selectionMode="single"
                            @rowSelect="searchExamDetl"
                        >
                            <ColumnGroup type="header">
                                <Row>
                                    <Column style="width:7%">
                                        <template #header>
                                            <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllBase" @change="chkAllHdBase()"/>
                                        </template>
                                    </Column>
                                    <Column header="보기유형" style="width:40%;" />
                                    <Column header="비고" />
                                </Row>
                            </ColumnGroup>
                            <Column>
                                <template #body="row">
                                    <Checkbox :disabled="row.data.delAbleYn=='N'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                                </template>
                            </Column>
                            <Column field="examTypeNm">
                                <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.examTypeNm"/>
                                </template>
                            </Column>
                            <Column field="note">
                                <template #body="row">
                                    <InputText class="p-inputtext-sm" type="text" v-model="row.data.note"/>
                                </template>
                            </Column>
                            <template #empty>
                                {{noDataBase}}
                            </template>
                        </DataTable>
                    </div>
                    <a class="btn_next_m center" @click="saveExamBase()">저장</a>
                </div>
            </div>
            <div>
            </div>
            <div class="right border_box">
                <div class="input_lg">
                    <span class="dot_text">보기유형명</span>
                    <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="seltExamTypeNm" placeholder="보기유형 명" />
                </div>                
                <div class="line" style="margin-bottom:15px;"></div>
                <div class="header_btns" style="text-align:right">
                    <a class="table_icons" @click="addRowDetl()"><i class="pi pi-plus" ></i></a>
                    <a class="table_icons" @click="delRowDetl()"><i class="pi pi-minus"></i></a>
                </div>                
                <div class="list_area_r">
                    <DataTable :value="gridDetl">
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%">
                                    <template #header>
                                        <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllDetl" @change="chkAllHdDetl()" />
                                    </template>
                                </Column>
                                <!-- <Column header="보기번호" /> -->
                                <Column header="보기내용" />
                                <Column header="보기순서" />
                                <Column header="배점" />
                            </Row>
                        </ColumnGroup>

                        <Column>
                            <template #body="row">
                                <Checkbox :disabled="row.data.delAbleYn=='N'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>
                        <!-- <Column field="examNo">
                            <template #body="row">
                                <InputText :disabled="row.data.delAbleYn=='N'" class="p-inputtext-sm" type="text" v-model="row.data.examNo" />
                            </template>
                        </Column> -->
                        <Column field="examCntn">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.examCntn" />
                            </template>
                        </Column>
                        <Column field="examOrdr">
                            <template #body="row">
                                <InputText :disabled="row.data.delAbleYn=='N'" class="p-inputtext-sm" type="Number" v-model="row.data.examOrdr" />
                            </template>
                        </Column>
                        <Column field="indc">
                            <template #body="row">
                                <InputText :disabled="row.data.delAbleYn=='N'" class="p-inputtext-sm" type="Number" v-model="row.data.indc" />
                            </template>
                        </Column>
                        <template #empty >
                            <div>{{paging.noData}}</div>
                        </template>
                        <!--
                        <template #empty>
                            {{noDataDetl}}
                        </template>
                        -->
                    </DataTable>
                </div>
                <div class="center">
                    <router-link to="/ses/stnd/srvyMng" class="btn_pre_m center"> 돌아가기 </router-link>
                    <a class="btn_next center" @click="saveExamDetl()">저장</a>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import InputText        from 'primevue/inputtext' 
import DataTable        from 'primevue/datatable'
import Row              from 'primevue/row'
import ColumnGroup      from 'primevue/columngroup'
import Column           from 'primevue/column'
import Checkbox         from 'primevue/checkbox'

export default {
    components: {
        InputText, DataTable, Row, ColumnGroup, Column, Checkbox
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {                
                examTypeNo: null,
                examTypeNm: ''
            },
            rsltBase: [{
                crud:       '',
                chkYn:      '',
                delAbleYn:  'Y',
                seq:        '',
                examTypeNo: null,
                examTypeNm: '',
                note:       ''
            }],
            rsltDetl: [{
                crud:       '',
                chkYn:      '',
                delAbleYn:  '',
                seq:        '',
                examTypeNo: null,
                examNo:     '',
                examCntn:   '',
                examOrdr:   '',
                indc:       ''
            }],
            gridBase: [{
                crud:       '',
                chkYn:      '',
                delAbleYn:  'Y',
                seq:        '',
                examTypeNo: null,
                examTypeNm: '',
                note:       ''
            }],
            gridDetl: [{
                crud:       '',
                chkYn:      '',
                delAbleYn:  'Y',
                seq:        '',
                examTypeNo: null,
                examNo:     '',
                examCntn:   '',
                examOrdr:   '',
                indc:       ''
            }],
            reqDataBase:    [],
            reqDataDetl:    [],
            seltExamTypeNm: '',
            seltExamTypeNo: null,
            chkAllBase:     'N',
            chkAllDetl:     'N',
            noDataBase:     '',
            noDataDetl:     '',
            srchExamTypeNm: ''
        }
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
            $this.searchExamBase();
        },
        initData: function() {
            let $this = this;

            // $this.params            = {};
            $this.rsltBase          = [];
            $this.rsltDetl          = [];
            $this.gridBase          = [];
            $this.gridDetl          = [];
            $this.reqDataBase       = [];
            $this.reqDataDetl       = [];
            $this.seltExamTypeNm    = '';
            $this.seltExamTypeNo    = null;
            $this.chkAllBase        = 'N';
            $this.chkAllDetl        = 'N';
        },
        chkAllHdBase: function() {
            let $this = this;

            let chkAllBase = $this.chkAllBase;

            if(chkAllBase == 'Y') {
                $.each($this.gridBase, function(index, item) {
                    if(item.delAbleYn == 'Y') {
                        item.chkYn = 'Y';
                    }
                });
            } else if(chkAllBase == 'N') {
                $.each($this.gridBase, function(index, item) {
                    item.chkYn = 'N';
                });
            }

        },
        chkAllHdDetl: function() {
            let $this = this;

            let chkAllDetl = $this.chkAllDetl;

            if(chkAllDetl == 'Y') {
                $.each($this.gridDetl, function(index, item) {
                    if(item.delAbleYn == 'Y') {
                        item.chkYn = 'Y';
                    }
                });
            } else if(chkAllDetl == 'N') {
                $.each($this.gridDetl, function(index, item) {
                    item.chkYn = 'N';
                });
            }

        },
        chkAddAble: function() {
            let $this = this;

            let examTypeNo = $this.seltExamTypeNo;
            let filData = $this.gridBase.filter(item => item.examTypeNo == examTypeNo);
            
            return filData[0].delAbleYn;
        },
        chkDelAble: function(gridData) {
            let $this = this;

            let rtn = true; 
            let msg = '';
            $.each(gridData, function(index, item) {
                if(item.delAbleYn != 'Y' && item.chkYn == 'Y') {
                    if(item.examTypeNm === undefined && WebUtil.isNotNull($this.seltExamTypeNm)) {
                        msg = $this.seltExamTypeNm;
                    } else if (!!item.examTypeNm) {
                        msg = item.examTypeNm;
                    } else {
                        msg = '해당';
                    }
                    alert(msg + " 보기는 이미 설문에 사용된 보기이므로 삭제 및 수정할 수 없습니다.");
                    return rtn = false;
                }
            });
            return rtn;            
        },
        addRowBase: function(row) {
            let $this = this;
            
            $this.gridBase.push({
                crud:       'I',
                chkYn:      'N',
                delAbleYn:  'Y',
                seq:        $this.gridBase.length,
                examTypeNo: null,
                examTypeNm: '',
                note:       ''
            });
        },
        delRowBase: function() {
            let $this = this;
            let gridBase = $this.gridBase;

            if($this.chkDelAble(gridBase)) {

                let filData = gridBase.filter(item => item.chkYn == 'Y' && item.crud == 'U')
                $.each(filData, function(index, item) { 

                    $this.reqDataBase.push({
                        crud :      'D',
                        chkYn:      '',
                        delAbleYn:  '',
                        seq:        '',
                        examTypeNo: item.examTypeNo,
                        examTypeNm: item.examTypeNm,
                        note:       item.note
                    });

                });
                $this.gridBase      = gridBase.filter(item => item.chkYn == 'N');

            }
        },
        addRowDetl: function() {
            let $this = this;
            
            let seltExamTypeNo = $this.seltExamTypeNo;
            if(WebUtil.isNull(seltExamTypeNo)) {
                alert("좌측 조회된 보기 유형을 먼저 선택 후 행추가 해주세요.");
                return false;
            } else if($this.chkAddAble() == 'N') {
                alert("이미 설문에 사용된 보기이므로 행추가 할 수 없습니다.");
                return false;
            } else {
                $this.gridDetl.push({
                    crud:       'I',
                    chkYn:      'N',
                    delAbleYn:  'Y',
                    seq:        $this.gridDetl.length,                
                    examTypeNo: $this.seltExamTypeNo,
                    examNo:     null,
                    examCntn:   '',
                    examOrdr:   null,
                    indc:       null
                });
            }

        },
        delRowDetl: function() {
            let $this = this;

            let gridDetl = $this.gridDetl;

            if($this.chkDelAble(gridDetl)) {

                let filData = gridDetl.filter(item => item.chkYn == 'Y' && item.crud == 'U')
                $.each(filData, function(index, item) { 

                    $this.reqDataDetl.push({
                        crud :      'D',
                        chkYn:      '',
                        delAbleYn:  '',
                        seq:        '',
                        examTypeNo: item.examTypeNo,
                        examNo:     item.examNo,
                        examCntn:   '',
                        examOrdr:   '',
                        indc:       ''
                    });

                });
                $this.gridDetl      = gridDetl.filter(item => item.chkYn == 'N');

            }
            
        },
        searchExamBase: function() {
            let $this = this;
            
            $this.params.examTypeNm = $this.srchExamTypeNm;

            $this.doPost('/ses/stnd/examTypeMng/searchExamBaseList.ss', $this.params).then(
                function(response) {
                    
                    $this.initData();                    
                    $this.noDataBase = '';

                    if(response.data['rtnCd'] == '00') {

                        if(response.data['rtnData']['examBaseList'].length > 0) {

                            $.each(response.data['rtnData']['examBaseList'], function(index, item) {
                                $this.rsltBase.push({
                                    crud:       'U',
                                    chkYn:      'N',
                                    delAbleYn:  item.delAbleYn,
                                    seq:        index,
                                    examTypeNo: item.examTypeNo,
                                    examTypeNm: item.examTypeNm,
                                    note:       item.note
                                });
                            });
                            $this.gridBase = $this.rsltBase;
                        } else {
                            $this.noDataBase = '조회된 데이터가 없습니다.';
                        }

                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                }, 
                function(error) {
                    alert(error.response.data['rtnMsg']);
                }
            );
        },
        clearDetl() {
            let $this = this;

            $this.rsltDetl          = [];
            $this.gridDetl          = [];
            $this.noDataDetl        = '';
            $this.reqDataDetl       = [];
            $this.chkAllBase        = 'N';
            $this.chkAllDetl        = 'N';
        },
        searchExamDetl: function(row) {
            let $this = this;

            // $this.rsltDetl          = [];
            // $this.gridDetl          = [];            
            // $this.seltExamTypeNm    = '';
            // $this.seltExamTypeNo    = null;            
            // $this.params.examTypeNo = null;
    
            // if(!row.data.examTypeNo) {
            //     return false;
            // }
            if(!!row) {
                $this.seltExamTypeNm    = row.data.examTypeNm;
                $this.seltExamTypeNo    = row.data.examTypeNo;
                $this.params.examTypeNo = row.data.examTypeNo;
            }

            $this.clearDetl();

            if(!$this.params.examTypeNo) {
                return false;
            }

            $this.doPost('/ses/stnd/examTypeMng/searchExamDetlList.ss', $this.params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['examDetlList'].length > 0) {                        
                            $.each(response.data['rtnData']['examDetlList'], function(index, item) {
                                $this.gridDetl.push({
                                    crud:       'U',
                                    chkYn:      'N',
                                    delAbleYn:  item.delAbleYn,
                                    seq:        index,
                                    examTypeNo: item.examTypeNo,
                                    examNo:     item.examNo,
                                    examCntn:   item.examCntn,
                                    examOrdr:   item.examOrdr,
                                    indc:       item.indc
                                })
                            });
                        } else {
                            $this.noDataDetl = '선택한 보기 유형에 해당하는 상세 데이터가 없습니다.'
                        }
                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                },
                function(error) {
                    alert(error.response.data['rtnMsg']);
                }
            );
        },
        saveExamBase: function() {
            let $this = this;

            if(!$this.chkValidBase()) {      
                return false;
            }
            
            let params = $this.reqDataBase.concat($this.gridBase);

            $this.doPost('/ses/stnd/examTypeMng/saveExamBaseList.ss', params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchExamBase();
                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                }, 
                function(error) {
                    $this.alert(error.response.data['rtnMsg']);
                }
            );
        },        
        saveExamDetl: function() {
            let $this = this;

            if(!$this.chkValidDetl()) {      
                return false;
            }
            
            let params = $this.reqDataDetl.concat($this.gridDetl);

            $this.doPost('/ses/stnd/examTypeMng/saveExamDetlList.ss', params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchExamDetl();
                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                }, 
                function(error) {
                    $this.alert(error.response.data['rtnMsg']);
                }
            );
        },
        chkValidBase: function() {
            let $this = this;

            let gridBaseObj = [];
            $.each($this.gridBase, function(index, item) {
                if(WebUtil.isNotNull(item.examTypeNm) || WebUtil.isNotNull(item.note)) {
                    gridBaseObj.push(item);
                }
            });
            $this.gridBase = gridBaseObj;
            
            let filData = $this.gridBase.filter(item =>
                WebUtil.isNull(item.examTypeNm) || WebUtil.isNull(item.note) || WebUtil.isNull(item.crud)
            );

            if(!!filData.length) {
                alert((filData[0].seq + 1) + "번째 행에 빈 값이 존재 합니다.");
                return false;
            }

            if(!$this.gridBase.length && !$this.reqDataDetl.length) {
                alert("저장할 데이터가 없습니다.");
                return false;
            }

            return true;
        },        
        chkValidDetl: function() {
            let $this = this;

            let gridDetlObj = [];
            $.each($this.gridDetl, function(index, item) {
                if(WebUtil.isNotNull(item.examCntn) || WebUtil.isNotNull(item.examOrdr) || WebUtil.isNotNull(item.indc)) {
                    gridDetlObj.push(item);
                }
            });
            $this.gridDetl = gridDetlObj;

            let filData = $this.gridDetl.filter(item =>                
                WebUtil.isNull(item.examCntn) || WebUtil.isNull(item.examOrdr) || WebUtil.isNull(item.indc) || WebUtil.isNull(item.crud)
            );
            
            if(!!filData.length) {
                alert((filData[0].seq + 1) + "번째 행에 빈 값이 존재 합니다.");
                return false;
            }

            if(!$this.gridDetl.length) {
                alert("저장할 데이터가 없습니다.");
                return false;
            }

            return true;
        },
        enterKey: function() {
            let $this = this;
            $this.searchExamBase();
        }
    },
    updated: function () {
    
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
