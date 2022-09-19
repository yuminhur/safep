<template>
    <!-- <div class="w1800 center cont">
        <div class="tit_a">질문 유형 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="left border_box">
                <div class="search_area">
                    <ul class="search_list">
                        <li>
                            <span class="dot_text">보기유형명</span><br>
                            <InputText class="p-inputtext-sm" type="text" v-model="params.qustTypeNm" placeholder="보기유형" @keyup.enter="enterKey()"/>
                        </li>
                    </ul>
                    <a hef="#" class="btn_next_m center" @click="searchQustBase()">검색</a>
                </div>
                <div class="header_btns" style="text-align:right">
                    <a class="table_icons" @click="addRowBase()"><i class="pi pi-plus"></i></a>
                    <a class="table_icons" @click="delRowBase()"><i class="pi pi-minus"></i></a>
                </div>
                <div class="list_area">
                    <DataTable 
                        :value="gridBase"
                        selectionMode="single"
                        @rowSelect="searchQustDetl"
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
                                <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>
                        <Column field="qustTypeNm">
                            <template #body="row">
                               <InputText class="p-inputtext-sm" type="text" v-model="row.data.qustTypeNm"/>
                            </template>
                        </Column>
                        <Column field="note">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.note"/>
                            </template>
                        </Column>
                    </DataTable>
                </div>
                <a class="btn_next_m center" @click="saveQustBase()">저장</a>
            </div>
            <div>
            </div>
            <div class="right border_box">
                <div class="input_lg">
                    <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="seltQustTypeGrpNm" placeholder="보기유형 명" />
                </div>                
                <br>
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
                                <Column header="보기번호" />
                                <Column header="보기내용" />
                                <Column header="보기순서" />
                                <Column header="배점" />
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body="row">
                                <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>
                        <Column field="qustNo">
                            <template #body="row">
                                <InputText :disabled="row.data.delAbleYn=='N'" class="p-inputtext-sm" type="text" v-model="row.data.qustNo" />
                            </template>
                        </Column>
                        <Column field="qustCntn">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.qustCntn" />
                            </template>
                        </Column>
                        <Column field="qustOrdr">
                            <template #body="row">
                                <InputText :disabled="row.data.delAbleYn=='N'" class="p-inputtext-sm" type="Number" v-model="row.data.qustOrdr" />
                            </template>
                        </Column>
                        <Column field="indc">
                            <template #body="row">
                                <InputText :disabled="row.data.delAbleYn=='N'" class="p-inputtext-sm" type="Number" v-model="row.data.indc" />
                            </template>
                        </Column>
                    </DataTable>
                </div>
                <div class="center">
                    <router-link to="/ses/stnd/srvyMng" class="btn_pre_m center"> 돌아가기 </router-link>
                    <a class="btn_next center" @click="saveQustDetl()">저장</a>
                </div>
            </div>
        </div>
    </div> -->

    <div class="w1800 center cont">
        <div class="tit_a">질문 유형 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="left border_box">
                <!--
                <div class="search_area">
                    <ul class="search_list">
                        <li>
                            <span class="dot_text">설문구분</span><br>
                            <Dropdown v-model="srchSrvyDivCd" :options="srchSrvyDivCdList" optionValue="key" optionLabel="val" placeholder="설문구분" />
                        </li>
                        <li>
                            <span class="dot_text">질문유형명</span><br>
                            <InputText class="p-inputtext-sm" type="text" v-model="srchQustTypeGrpNm" placeholder="질문유형" @keyup.enter="enterKey()"/>
                        </li>
                    </ul>
                    <a hef="#" class="btn_next_m center" @click="searchQustBase()">검색</a>
                </div>
                -->

                <div class="input_lg">
                    <span class="dot_text">설문구분</span>
                    <Dropdown v-model="srchSrvyDivCd" :options="srchSrvyDivCdList" optionValue="key" optionLabel="val" placeholder="설문구분" />
                    <span class="dot_text" style="margin-left:15px">질문유형명</span>
                    <InputText class="p-inputtext-sm" style="width:155px" type="text" v-model="srchQustTypeGrpNm" placeholder="질문유형" @keyup.enter="enterKey()"/>
                    <a @click="searchQustBase()">검색</a>
                </div>

                <div class="line"></div>
                <div class="header_btns" style="text-align:right">
                    <a href="#none" class="table_icons" @click="addRowBase()"><i class="pi pi-plus"></i></a>
                    <a href="#none" class="table_icons" @click="delRowBase()"><i class="pi pi-minus"></i></a>
                </div>
                <div class="list_area">
                    <DataTable 
                        :value="gridBase"
                        selectionMode="single"
                        @rowSelect="searchQustDetl"
                    >
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%;">
                                    <template #header>
                                        <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllBase" @change="chkAllHdBase()"/>
                                    </template>
                                </Column>
                                <Column header="설문구분" style="width:40%;"/>
                                <Column header="비고" />
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body="row">
                                <Checkbox :disabled="row.data.delAbleYn=='N'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>
                        <Column field="srvyDivCd">
                            <template #body="row">
                                <Dropdown :disabled="row.data.delAbleYn=='N' || row.data.disable=='Y'" v-model="row.data.srvyDivCd" :options="srvyDivCdList" optionValue="key" optionLabel="val" placeholder="설문구분 선택" />
                            </template>
                        </Column>
                        <Column field="qustTypeGrpNm">
                            <template #body="row">
                               <InputText class="p-inputtext-sm" type="text" v-model="row.data.qustTypeGrpNm"/>
                            </template>
                        </Column>
                        <template #empty>
                            {{noDataBase}}
                        </template>
                    </DataTable>
                </div>
                <a class="btn_next_m center" @click="saveQustBase()">저장</a>
            </div>

            <div class="right border_box">
                <div class="input_lg">
                    <span class="dot_text">질문유형명</span>
                    <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="seltQustTypeGrpNm" placeholder="질문유형 명" />
                </div>
                <!--
                <div>
                    <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="seltRow.qustTypeCd" placeholder="상위코드" />
                </div>
                <div>
                    <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="seltRow.qustTypeNm" placeholder="상위코드명" />
                </div>
                -->
                <div class="line"></div>
                <div class="header_btns" style="text-align:right">
                    <a href="#none" class="table_icons" @click="addRowDetl()"><i class="pi pi-plus"></i></a>
                    <a href="#none" class="table_icons" @click="delRowDetl()"><i class="pi pi-minus"></i></a>
                </div>
                <div class="list_area_r">
                    <DataTable 
                        :value="gridDetl"
                        selectionMode="single"
                        @rowSelect="rowSelectDetl"
                    >
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%">
                                    <template #header>
                                        <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllDetl" @change="chkAllHdDetl()" />
                                    </template>
                                </Column>
                                <Column header="분류" />
                                <Column header="상위코드" />
                                <Column header="코드" />
                                <Column header="코드명" />
                                <Column header="게시순서" />
                                <!-- <Column header="삭제여부" /> -->
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body="row">
                                <Checkbox :disabled="row.data.delAbleYn=='N'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>                        
                        <Column field="levelCd">
                            <template #body="row">
                                <!-- <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="row.data.levelDivNm" /> -->
                                {{row.data.levelDivNm}}
                            </template>
                        </Column>
                        <Column field="upprTypeCd">
                            <template #body="row">
                                <!-- <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="row.data.upprTypeCd" /> -->
                                {{row.data.upprTypeCd}}
                            </template>
                        </Column>
                        <Column field="qustTypeCd">
                            <template #body="row">
                                <!-- <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="row.data.qustTypeCd" /> -->
                                {{row.data.qustTypeCd}}
                            </template>
                        </Column>
                        <Column field="qustTypeNm">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.qustTypeNm" />
                            </template>
                        </Column>
                        <Column field="pstgOrdr">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="Number" v-model="row.data.pstgOrdr" />
                            </template>
                        </Column>
                        <template #empty>
                            {{noDataDetl}}
                        </template>
                        <!-- <Column field="delYn">
                            <template #body="row">
                                <Dropdown :disabled="row.data.delAbleYn=='N'" v-model="row.data.delYn" :options="ynCdList" optionValue="key" optionLabel="val" placeholder="설문구분" />
                            </template>
                        </Column> -->
                        <!-- <Column field="upprTypeCd"></Column>
                        <Column field="qustTypeCd"></Column>
                        <Column field="qustTypeNm"></Column>
                        <Column field="pstgOrdr"></Column>
                        <Column field="delYn"></Column> -->
                    </DataTable>
                </div>
                <div class="center">
                    <router-link to="/ses/stnd/srvyMng" class="btn_pre_m center"> 돌아가기 </router-link>
                    <a hef="#" class="btn_next center" @click="saveQustDetl()">저장</a>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import Dropdown         from 'primevue/dropdown'
import InputText        from 'primevue/inputtext' 
import DataTable        from 'primevue/datatable'
import Row              from 'primevue/row'
import ColumnGroup      from 'primevue/columngroup'
import Column           from 'primevue/column'
import Checkbox         from 'primevue/checkbox'

export default {
    components: {
        Dropdown, InputText, DataTable, Row, ColumnGroup, Column, Checkbox
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {                
                qustTypeGrpNo:  null,
                qustTypeGrpNm:  '',
                srvyDivCd:      ''
            },
            rsltBase: [{
                crud:           '',
                chkYn:          '',
                delAbleYn:      'Y',
                seq:            '',
                qustTypeGrpNo:  null,
                qustTypeGrpNm:  '',
                srvyDivCd:      ''
            }],
            rsltDetl: [{
                crud:           '',
                chkYn:          '',
                delAbleYn:      '',
                seq:            '',
                qustTypeGrpNo:  null,
                qustTypeCd:     '',
                qustTypeNm:     '',
                upprTypeCd:     '',
                pstgOrdr:       '',
                delYn:          ''
            }],
            gridBase: [{
                crud:           '',
                chkYn:          '',
                delAbleYn:      'Y',
                seq:            '',
                qustTypeGrpNo:  null,
                qustTypeGrpNm:  '',
                srvyDivCd:      ''
            }],
            gridDetl: [{
                crud:           '',
                chkYn:          '',
                delAbleYn:      'Y',
                seq:            '',
                levelCd:        null,
                levelDivNm:     '',
                qustTypeGrpNo:  null,
                qustTypeCd:     '',
                qustTypeNm:     '',
                upprTypeCd:     '',
                pstgOrdr:       '',
                delYn:          ''
            }],
            reqDataBase:        [],
            reqDataDetl:        [],
            seltQustTypeGrpNm:  '',
            seltQustTypeGrpNo:  null,
            seltSrvyDivCd:      '',
            chkAllBase:         'N',
            chkAllDetl:         'N',
            srvyDivCdList:      [],
            srchSrvyDivCdList:  [],
            srchSrvyDivCd:      '',
            srchQustTypeGrpNm:  '',
            maxMidSeq:          null,
            maxSmlSeq:          null,
            seltRow: {
                levelCd:        null,
                qustTypeCd:     '',
                qustTypeNm:     ''
            },
            ynCdList: [{
                key:            'Y',
                val:            '예'
            },{
                key:            'N',
                val:            '아니오'
            }],
            noDataBase:         '',
            noDataDetl:         ''
        }
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
            $this.searchSrvyDivCdList();
            $this.searchQustBase();
        },
        initData: function() {
            let $this = this;

            $this.params            = {};
            $this.rsltBase          = [];
            $this.rsltDetl          = [];
            $this.gridBase          = [];
            $this.gridDetl          = [];
            $this.reqDataBase       = [];
            $this.reqDataDetl       = [];
            $this.seltQustTypeGrpNm = '';
            $this.seltQustTypeGrpNo = null;
            $this.seltSrvyDivCd     = '';
            $this.chkAllBase        = 'N';
            $this.chkAllDetl        = 'N';
            $this.seltRow           = {};
        },
        searchSrvyDivCdList: function() {
            let $this = this;
            
            $this.srvyDivCdList     = [];            
            $this.doPost('/ses/stnd/qustTypeMng/searchSrvyDivCdList.ss').then(
                function(response) {
                    if(response.data['rtnCd'] == '00' && !!response.data['rtnData']['srvyDivCdList'].length) {
                        $this.srchSrvyDivCdList.push({
                            key:    '',
                            val:    '전체'
                        });
                        $.each(response.data['rtnData']['srvyDivCdList'], function(index, item) {
                            $this.srchSrvyDivCdList.push({
                                key:    item.srvyDivCd,
                                val:    item.srvyDivNm
                            })
                            $this.srvyDivCdList.push({
                                key:    item.srvyDivCd,
                                val:    item.srvyDivNm
                            })
                        });
                    }
                },
                function(error) {
                    this.alert(error.response.data["rtnMsg"]);
                }
            );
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

            let qustTypeGrpNo = $this.seltQustTypeGrpNo;
            let filData = $this.gridBase.filter(item => item.qustTypeGrpNo == qustTypeGrpNo);
            
            return filData[0].delAbleYn;
        },
        chkDelAble: function(gridData) {
            let $this = this;

            let rtn = true;            
            let msg = '';
            $.each(gridData, function(index, item) {
                if(item.delAbleYn != 'Y' && item.chkYn == 'Y') {
                    if(item.qustTypeGrpNm === undefined && WebUtil.isNotNull($this.seltQustTypeGrpNm)) {
                        msg = $this.seltQustTypeGrpNm;
                    } else if (!!item.qustTypeGrpNm) {
                        msg = item.qustTypeGrpNm;
                    } else {
                        msg = '해당';
                    }
                    alert(msg + " 질문은 이미 설문에 사용된 질문이므로 삭제 및 수정할 수 없습니다.");
                    return rtn = false;
                }
            });
            return rtn;
        },
        addRowBase: function(row) {
            let $this = this;
            
            $this.gridBase.push({
                crud:           'I',
                chkYn:          'N',
                delAbleYn:      'Y',
                disable:        'N',
                seq:            $this.gridBase.length,
                qustTypeGrpNo:  null,
                qustTypeGrpNm:  '',
                srvyDivCd:      ''
            });
        },
        delRowBase: function() {
            let $this = this;
            let gridBase = $this.gridBase;

            if($this.chkDelAble(gridBase)) {

                let filData = gridBase.filter(item => item.chkYn == 'Y' && item.crud == 'U')
                $.each(filData, function(index, item) { 

                    $this.reqDataBase.push({
                        crud :          'D',
                        chkYn:          '',
                        delAbleYn:      '',
                        disable:        '',
                        seq:            '',
                        qustTypeGrpNo:  item.qustTypeGrpNo,
                        qustTypeGrpNm:  item.qustTypeGrpNm,
                        srvyDivCd:      item.srvyDivCd
                    });

                });
                $this.gridBase      = gridBase.filter(item => item.chkYn == 'N');

            }
        },
        rowSelectDetl: function(row) {
            let $this = this;

            console.log("jcw detl row select row:: ", row);
            console.log("jcw detl row select gridDetl:: ", $this.gridDetl);
            $this.seltRow = row.data;
        },
        createQustTypeCd: function(levelCd, qustTypeCd) {
            let $this = this;

            if(levelCd == 2) {
                let nSeq = ++$this.maxMidSeq;                
                return qustTypeCd.substr(0,1) + 'A' + String(nSeq).padStart(3,'0');
            }
            if(levelCd == 3) {
                let nSeq = ++$this.maxSmlSeq;
                return qustTypeCd.substr(0,2) + 'A' + String(nSeq).padStart(2,'0');
            }
            
            return false;
        },
        addRowDetl: function() {
            let $this = this;
            
            console.log("jcw 행추가 전 seltRow :: ", $this.seltRow);

            let seltQustTypeGrpNo = $this.seltQustTypeGrpNo;
            if(WebUtil.isNull(seltQustTypeGrpNo)) {
                this.alert("좌측 조회된 질문 유형을 먼저 선택 후 행추가 해주세요.");
                return false;
            } 
            // jcw :: 임시 주석 (다시 풀어야 함.)
            else if($this.chkAddAble() == 'N') {
                this.alert("이미 설문에 사용된 질문이므로 행추가 할 수 없습니다.");
                return false;
            }
            
            let seltRowObj = $this.seltRow;

            console.log("jcw seltRowObj :: ", seltRowObj);

            if($this.seltSrvyDivCd == 'WORK_CHAR') {
                if(WebUtil.isNotNull(seltRowObj.qustTypeCd) && seltRowObj.levelCd != 3) {
                    let level = Number(seltRowObj.levelCd) + 1
                    let qustType = $this.createQustTypeCd(level, seltRowObj.qustTypeCd);

                    if(!qustType) {
                        alert("코드 자동 생성 중 오류가 발생하였습니다.");
                        return false;
                    }
                    
                    $this.gridDetl.push({
                        crud:           'I',
                        chkYn:          'N',
                        delAbleYn:      'Y', 
                        seq:            $this.gridDetl.length,
                        levelCd:        level,
                        levelDivNm:     $this.levelDivNm(level),
                        qustTypeGrpNo:  $this.seltQustTypeGrpNo,
                        qustTypeCd:     qustType,
                        qustTypeNm:     '',
                        upprTypeCd:     seltRowObj.qustTypeCd,
                        pstgOrdr:       null,
                        delYn:          'N'
                    });
                } else if(seltRowObj.levelCd == 3) {
                    alert("선택된 행은 소분류에 해당하므로 하위 코드를 생성할 수 없습니다.");
                } else {
                    alert("상위 분류에 해당하는 행을 먼저 선택해 주세요.");
                }
            }
            else if($this.seltSrvyDivCd == 'JOB_STRS') {
                if(WebUtil.isNotNull(seltRowObj.qustTypeCd) && seltRowObj.levelCd == 2) {
                    let level = Number(seltRowObj.levelCd) + 1
                    let qustType = $this.createQustTypeCd(level, seltRowObj.qustTypeCd);

                    if(!qustType) {
                        alert("코드 자동 생성 중 오류가 발생하였습니다.");
                        return false;
                    }
                    
                    $this.gridDetl.push({
                        crud:           'I',
                        chkYn:          'N',
                        delAbleYn:      'Y', 
                        seq:            $this.gridDetl.length,
                        levelCd:        level,
                        levelDivNm:     $this.levelDivNm(level),
                        qustTypeGrpNo:  $this.seltQustTypeGrpNo,
                        qustTypeCd:     qustType,
                        qustTypeNm:     '',
                        upprTypeCd:     seltRowObj.qustTypeCd,
                        pstgOrdr:       null,
                        delYn:          'N'
                    });
                } else if(seltRowObj.levelCd == 1) {
                    alert("선택된 행은 대분류에 해당하므로 직무스트레스평가에선 하위 코드를 생성할 수 없습니다.\n중분류를 선택해 주세요.");
                } else if(seltRowObj.levelCd == 3) {
                    alert("선택된 행은 소분류에 해당하므로 하위 코드를 생성할 수 없습니다.\n중분류를 선택해 주세요.");
                } else {
                    alert("중분류 행을 먼저 선택해 주세요.");
                }
            }
            
            console.log("jcw 행추가 후 gridDetl :: ", $this.gridDetl);
        },
        delRowDetl: function() {
            let $this = this;

            let gridDetl = $this.gridDetl;

            if($this.chkDelAble(gridDetl)) {

                let filData = gridDetl.filter(item => item.chkYn == 'Y' && item.crud == 'U')
                $.each(filData, function(index, item) { 

                    $this.reqDataDetl.push({
                        crud :          'D',
                        chkYn:          '',
                        delAbleYn:      '',
                        seq:            '',
                        levelCd:        item.levelCd,
                        levelDivNm:     item.levelDivNm,
                        qustTypeGrpNo:  item.qustTypeGrpNo,
                        qustTypeCd:     item.qustTypeCd,
                        qustTypeNm:     item.qustTypeNm,
                        upprTypeCd:     item.upprTypeCd,
                        pstgOrdr:       item.pstgOrdr,
                        delYn:          item.delYn
                    });

                });
                $this.gridDetl      = gridDetl.filter(item => item.chkYn == 'N');

            }
            
        },
        searchQustBase: function() {
            let $this = this;

            const params = $this.params;

            params.srvyDivCd = $this.srchSrvyDivCd;
            params.qustTypeGrpNm = $this.srchQustTypeGrpNm;

            $this.doPost('/ses/stnd/qustTypeMng/searchQustBaseList.ss', params).then(
                function(response) {
                    
                    $this.initData();
                    $this.noDataBase = '';

                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['qustBaseList'].length > 0) {

                            $.each(response.data['rtnData']['qustBaseList'], function(index, item) {
                                $this.rsltBase.push({
                                    crud:           'U',
                                    chkYn:          'N',
                                    delAbleYn:      item.delAbleYn,
                                    disable:        'Y',
                                    seq:            index,
                                    qustTypeGrpNo:  item.qustTypeGrpNo,
                                    qustTypeGrpNm:  item.qustTypeGrpNm,
                                    srvyDivCd:      item.srvyDivCd
                                });
                            });
                            $this.gridBase = $this.rsltBase;
                        } else {
                            $this.noDataBase = '조회된 데이터가 없습니다.'
                        }
                    } else {
                        $this.alert("설문 결과 조회 실패 :: ",response.data["rtnCd"]);
                    }
                }, 
                function(error) {
                    this.alert(error.response.data['rtnMsg']);
                }
            );
        },
        clearDetl() {
            let $this = this;

            $this.rsltDetl          = [];
            $this.gridDetl          = [];
            $this.noDataDetl        = '';
            $this.seltRow           = {};
            $this.maxMidSeq         = null;
            $this.maxSmlSeq         = null;

        },
        searchQustDetl: function(row) {
            let $this = this;
            
            // if(!row.data.qustTypeGrpNo) {
            //     return false;
            // }

            // $this.rsltDetl              = [];
            // $this.gridDetl              = [];            
            // $this.seltQustTypeGrpNm     = '';
            // $this.seltQustTypeGrpNo     = null;            
            // $this.params.qustTypeGrpNo  = null;
            
            console.log("jcw row !!!! :: ", row);
            if(!!row) {
                $this.seltQustTypeGrpNm     = row.data.qustTypeGrpNm;
                $this.seltQustTypeGrpNo     = row.data.qustTypeGrpNo;
                $this.seltSrvyDivCd         = row.data.srvyDivCd;
                $this.params.qustTypeGrpNo  = row.data.qustTypeGrpNo;
            }

            $this.clearDetl();

            if(!$this.params.qustTypeGrpNo) {
                return false;
            }
            
            $this.doPost('/ses/stnd/qustTypeMng/searchQustDetlList.ss', $this.params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['qustDetlList'].length > 0) {
                            let gridDetlAll = [];
                            $.each(response.data['rtnData']['qustDetlList'], function(index, item) {
                                if(item.delYn == 'N') {
                                    $this.gridDetl.push({
                                        crud:           'U',
                                        chkYn:          'N',
                                        delAbleYn:      item.delAbleYn,
                                        seq:            index,
                                        levelCd:        Number(item.levelCd),
                                        levelDivNm:     $this.levelDivNm(Number(item.levelCd)),
                                        qustTypeGrpNo:  item.qustTypeGrpNo,
                                        qustTypeCd:     item.qustTypeCd,
                                        qustTypeNm:     item.qustTypeNm,
                                        upprTypeCd:     item.upprTypeCd,
                                        pstgOrdr:       item.pstgOrdr,
                                        delYn:          item.delYn
                                    });
                                } 
                                gridDetlAll.push({
                                    levelCd:        Number(item.levelCd),
                                    qustTypeCd:     item.qustTypeCd
                                });
                            });
                            $this.maxSeq(gridDetlAll);
                        } else {
                            $this.noDataDetl = '선택한 질문 유형에 해당하는 상세 데이터가 없습니다.'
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
        levelDivNm(levelCd) {
            if(levelCd == 1) {
                return '대분류';
            }
            if(levelCd == 2) {
                return '중분류';
            }
            if(levelCd == 3) {
                return '소분류';
            }
        },
        maxSeq: function(gridDetl) {
            let $this = this;

            console.log("jcw detl 조회 후 gridDetl.qustTypeCd :: ", gridDetl);
            let midSeq = [];
            let smlSeq = [];

            $.each(gridDetl, function(index, item) {
                if(item.levelCd == 2) {
                    console.log('jcw levelCd 2', item);
                    midSeq.push(Number(item.qustTypeCd.substr(3)));
                }
                else if(item.levelCd == 3) {
                    console.log('jcw levelCd 3', item);
                    smlSeq.push(Number(item.qustTypeCd.substr(3)));
                }
            });

            if(!!midSeq.length) {
                console.log('jcw midSeq not Null');
                $this.maxMidSeq = String(Math.max.apply(null, midSeq)).padStart(3,'0');
            }
            if(!!smlSeq.length) {
                console.log('jcw smlSeq not Null');
                $this.maxSmlSeq = String(Math.max.apply(null, smlSeq)).padStart(2,'0');
            }
            
                        

            console.log("jcw detl 조회 후 maxMidSeq :: ", $this.maxMidSeq);
            console.log("jcw detl 조회 후 maxSmlSeq :: ", $this.maxSmlSeq);

        },
        saveQustBase: function() {
            let $this = this;

            if(!$this.chkValidBase()) {      
                return false;
            }
            
            let params = $this.reqDataBase.concat($this.gridBase);
            console.log("jcw saveBase :: ", params);
            $this.doPost('/ses/stnd/qustTypeMng/saveQustBaseList.ss', params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchQustBase();
                    }
                }, 
                function(error) {
                    console.log("jcw error callback :: ", error);
                    $this.alert(error.response.data['rtnMsg']);
                }
            );
        },        
        saveQustDetl: function() {
            let $this = this;

            if(!$this.chkValidDetl()) {      
                return false;
            }
            
            let params = $this.reqDataDetl.concat($this.gridDetl);

            console.log("jcw detl 저장 전 params :: ", params);

            $this.doPost('/ses/stnd/qustTypeMng/saveQustDetlList.ss', params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchQustBase();
                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                    console.log("jcw detl 저장 후 response :: ", response);
                    $this.searchQustDetl();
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
                if(WebUtil.isNotNull(item.qustTypeGrpNm) || WebUtil.isNotNull(item.srvyDivCd)) {
                    gridBaseObj.push(item);
                }
            });
            $this.gridBase = gridBaseObj;
            
            let filData = $this.gridBase.filter(item =>
                WebUtil.isNull(item.qustTypeGrpNm) || WebUtil.isNull(item.srvyDivCd) || WebUtil.isNull(item.crud)
            );

            if(!!filData.length) {
                this.alert((filData[0].seq + 1) + "번째 행에 빈 값이 존재 합니다.");
                return false;
            }

            if(!$this.gridBase.length && !$this.reqDataBase.length) {
                this.alert("저장할 데이터가 없습니다.");
                return false;
            }

            return true;
        },        
        chkValidDetl: function() {
            let $this = this;

            let gridDetlObj = [];
            $.each($this.gridDetl, function(index, item) {
                if(WebUtil.isNotNull(item.qustTypeCd) || WebUtil.isNotNull(item.qustTypeNm) || WebUtil.isNotNull(item.upprTypeCd)) {
                    gridDetlObj.push(item);
                }
            });
            $this.gridDetl = gridDetlObj;

            let filData = $this.gridDetl.filter(item =>
                item.levelCd != 1 && (                
                WebUtil.isNull(item.qustTypeCd) || WebUtil.isNull(item.qustTypeNm) || WebUtil.isNull(item.upprTypeCd) || 
                WebUtil.isNull(item.pstgOrdr) || WebUtil.isNull(item.delYn) || WebUtil.isNull(item.crud))
            );
            
            console.log('jcw filData :: ', filData);
            console.log('jcw filData.levelCd :: ', filData.levelCd);
            if(!!filData.length) {
                this.alert((filData[0].seq + 1) + "번째 행에 빈 값이 존재 합니다.");
                return false;
            }

            if(!$this.gridDetl.length && !$this.reqDataDetl.length) {
                this.alert("저장할 데이터가 없습니다.");
                return false;
            }

            return true;
        },
        enterKey: function() {
            let $this = this;
            $this.searchQustBase();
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

        // jcw :: 2022.09.18
        // 1. 질문유형 상세 조회 시 삭제 가능 여부 쿼리 수정하기. (SRVY_INFO 잘못 됨. 직무스트레스일 경우 중분류도 삭제 불가능 처리)
        // 2. 질문유형 상세 저장 후 해당 저장 내역 재조회 처리.
        // 3. 직무스트레스일 경우 코드 자동 생성 로직 분리 구현 (대분류와 마찬가지로 중분류도 생성 못하도록 등).
        // 4. 기타 직무스트레스일 경우에 해당하는 disable 및 delAble, create코드 등 로직 체크하기

    }   
}
</script>
