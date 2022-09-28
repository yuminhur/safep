<template>
    <div class="w1800 center cont">
        <div class="tit_a">공통 코드 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="left border_box">
                <div class="input_lg">
                    <span class="dot_text">코드그룹</span>
                    <InputText class="p-inputtext-sm" type="text" v-model="srchCdGrp" placeholder="코드그룹" @keyup.enter="enterKey()"/>
                    <a @click="searchCmonCdGrp()">검색</a>
                </div>
                <div class="line"></div>
                <div class="header_btns" style="text-align:right">
                    <a class="table_icons" @click="addRowBase()"><i class="pi pi-plus"></i></a>
                    <a class="table_icons" @click="delRowBase()"><i class="pi pi-minus"></i></a>
                </div>
                <div class="list_area">
                    <DataTable 
                        :value="gridBase"
                        selectionMode="single"
                        @rowSelect="searchCmonCdSpec"
                    >
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%;">
                                    <template #header>
                                        <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllBase" @change="chkAllHdBase()"/>
                                    </template>
                                </Column>
                                <Column header="코드그룹"   />
                                <Column header="코드그룹명" />
                                <Column header="사용여부"   />
                                <Column header="등록자"     />
                                <Column header="수정자"     />
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body="row">
                                <Checkbox :disabled="row.data.crud=='U'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>
                        <Column field="cdGrp">
                            <template #body="row">
                               <InputText v-if="row.data.crud == 'I'" class="p-inputtext-sm" type="text" v-model="row.data.cdGrp" maxlength="20" />
                               <template v-else>{{row.data.cdGrp}}</template>
                            </template>
                        </Column>
                        <Column field="cdGrpNm">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.cdGrpNm" maxlength="50" />
                            </template>
                        </Column>
                        <Column field="useYn">
                            <template #body="row">
                                <Dropdown v-model="row.data.useYn" :options="ynCdList" optionValue="key" optionLabel="val" />
                            </template>
                        </Column>
                        <Column field="creatUserId">
                            <template #body="row">
                                {{row.data.creatUserId}}
                            </template>
                        </Column>
                        <Column field="updateUserId">
                            <template #body="row">
                                {{row.data.updateUserId}}
                            </template>
                        </Column>
                        <template #empty>
                            {{noDataBase}}
                        </template>
                    </DataTable>
                </div>
                <a class="btn_next_m center" @click="saveCmonCdGrp()">저장</a>
            </div>
            <div>
            </div>
            <div class="right border_box">
                <div class="input_lg">
                    <span class="dot_text">코드그룹명</span>
                    <InputText :disabled="true" class="p-inputtext-sm" type="text" v-model="seltCdGrpNm" placeholder="코드그룹 명" />
                </div>                
                <div class="line"></div>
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
                                <Column header="코드그룹"   />
                                <Column header="코드"       />
                                <Column header="코드명"     />
                                <Column header="비고"       />
                                <Column header="값1"        />
                                <Column header="값2"        />
                                <Column header="값3"        />
                                <Column header="정렬순서"   />
                                <Column header="사용여부"   />
                                <Column header="등록자"     />
                                <Column header="수정자"     />
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body="row">
                                <Checkbox :disabled="row.data.crud=='U'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />                                
                            </template>
                        </Column>
                        <Column field="cdGrp">
                            <template #body="row">
                                {{row.data.cdGrp}}
                            </template>
                        </Column>
                        <Column field="cdVal">
                            <template #body="row">
                               <InputText v-if="row.data.crud == 'I'" class="p-inputtext-sm" type="text" v-model="row.data.cdVal" maxlength="20" />
                               <template v-else>{{row.data.cdVal}}</template>
                            </template>
                        </Column>
                        <Column field="cdNm">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.cdNm" maxlength="40" />
                            </template>
                        </Column>
                        <Column field="cdDesc">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.cdDesc" maxlength="2000" />
                            </template>
                        </Column>
                        <Column field="filtVal1">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.filtVal1" maxlength="20" />
                            </template>
                        </Column>
                        <Column field="filtVal2">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.filtVal2" maxlength="20" />
                            </template>
                        </Column>
                        <Column field="filtVal3">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.filtVal3" maxlength="20" />
                            </template>
                        </Column>
                        <Column field="sortOrdr">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="number" v-model="row.data.sortOrdr" :min="0" :max="9999999" maxlength="7" />
                            </template>
                        </Column>
                        <Column field="useYn">
                            <template #body="row">
                                <Dropdown class="p-inputtext-sm" type="text" v-model="row.data.useYn" :options="ynCdList" optionValue="key" optionLabel="val" />
                            </template>
                        </Column>
                        <Column field="creatUserId">
                            <template #body="row">
                                {{row.data.creatUserId}}
                            </template>
                        </Column>
                        <Column field="updateUserId">
                            <template #body="row">
                                {{row.data.updateUserId}}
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
                    <a class="btn_next center" @click="saveCmonCdSpec()">저장</a>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'

import InputText        from 'primevue/inputtext' 
import Dropdown         from 'primevue/dropdown' 
import DataTable        from 'primevue/datatable'
import Row              from 'primevue/row'
import ColumnGroup      from 'primevue/columngroup'
import Column           from 'primevue/column'
import Checkbox         from 'primevue/checkbox'
import { SessionUtil }  from '@/utils/sessionUtil'

export default {
    components: {
        InputText, Dropdown, DataTable, Row, ColumnGroup, Column, Checkbox
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {                
                cdGrp:          '',
                userId:         ''
            },
            gridBase: [{
                crud:           '',
                chkYn:          '',
                cdGrp:          '',
                cdGrpNm:        '',
                useYn:          '',
                creatUserId:    '',
                updateUserId:   ''
            }],
            gridDetl: [{
                crud:           '',
                chkYn:          '',
                cdGrp:          '',
                cdVal:          '',
                cdNm:           '',
                cdDesc:         '',
                filtVal1:       '',
                filtVal2:       '',
                filtVal3:       '',
                sortOrdr:       null,
                useYn:          '',
                creatUserId:    '',
                updateUserId:   '',
            }],
            seltCdGrpNm:        '',
            seltCdGrp:          null,
            noDataBase:         '',
            noDataDetl:         '',
            srchCdGrp:          '',            
            chkAllBase:         'N',
            chkAllDetl:         'N',
            ynCdList: [
                {
                    key:    'Y',
                    val:    '예'
                },
                {
                    key:    'N',
                    val:    '아니오'
                }
            ],
        }
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
            $this.searchCmonCdGrp();
        },
        initData: function() {
            let $this = this;

            // $this.params            = {};
            $this.gridBase          = [];
            $this.gridDetl          = [];
            $this.seltCdGrpNm       = '';
            $this.seltCdGrp         = '';
            $this.chkAllBase        = 'N';
            $this.chkAllDetl        = 'N';

            let userId = SessionUtil.getUserId();
            if(WebUtil.isNotNull(userId)) {
                $this.params.userId = userId;
            }
            else {
                alert("로그인 사용자 정보 입수 실패");
                return false;
            }
        },
        searchCmonCdGrp: function() {
            let $this = this;
            
            $this.params.cdGrp = $this.srchCdGrp;

            $this.doPost('/sys/stnd/cmonCdMng/searchCmonCdGrpList.sm', $this.params).then(
                function(response) {
                    
                    $this.initData();                    
                    $this.noDataBase = '';

                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['cmonCdGrpList'].length > 0) {
                            $.each(response.data['rtnData']['cmonCdGrpList'], function(index, item) {
                                $this.gridBase.push({
                                    crud:           'U',
                                    chkYn:          'N',
                                    cdGrp:          item.cdGrp,
                                    cdGrpNm:        item.cdGrpNm,
                                    useYn:          item.useYn,
                                    creatUserId:    item.creatUserId,
                                    updateUserId:   item.updateUserId
                                });
                            });
                        }
                        else {
                            $this.noDataBase = '조회된 데이터가 없습니다.';
                        }
                    }
                    else {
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

            $this.gridDetl          = [];
            $this.noDataDetl        = '';
        },
        searchCmonCdSpec: function(row) {
            let $this = this;

            if(!!row) {
                $this.seltCdGrpNm       = row.data.cdGrpNm;
                $this.seltCdGrp         = row.data.cdGrp;
                $this.params.cdGrp      = row.data.cdGrp;
            }

            $this.clearDetl();

            if(!$this.params.cdGrp) {
                alert('선택된 코드그룹이 없습니다.');
                return false;
            }

            $this.doPost('/sys/stnd/cmonCdMng/searchCmonCdSpecList.sm', $this.params).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['cmonCdSpecList'].length > 0) {                        
                            $.each(response.data['rtnData']['cmonCdSpecList'], function(index, item) {
                                $this.gridDetl.push({
                                    crud:           'U',
                                    chkYn:          'N',
                                    cdGrp:          item.cdGrp,
                                    cdVal:          item.cdVal,
                                    cdNm:           item.cdNm,
                                    cdDesc:         item.cdDesc,
                                    filtVal1:       item.filtVal1,
                                    filtVal2:       item.filtVal2,
                                    filtVal3:       item.filtVal3,
                                    sortOrdr:       item.sortOrdr,
                                    useYn:          item.useYn,
                                    creatUserId:    item.creatUserId,
                                    updateUserId:   item.updateUserId
                                })
                            });
                        } else {
                            $this.noDataDetl = '선택한 코드 그룹에 해당하는 상세 데이터가 없습니다.'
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
        async saveCmonCdGrp() {
            let $this = this;

            if(!await $this.chkValidBase()) {
                return false;
            }
            
            if(!await $this.chkDupSaveBase()) {
                return false;
            }

            let paramBase = $this.gridBase;

            await $this.doPost('/sys/stnd/cmonCdMng/saveCmonCdGrpList.sm', paramBase).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchCmonCdGrp();
                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                }, 
                function(error) {
                    $this.alert(error.response.data['rtnMsg']);
                }
            );
        },
        async saveCmonCdSpec() {
            let $this = this;
            
            if(!await $this.chkValidDetl()) {
                return false;
            }

            if(!await $this.chkDupSaveDetl()) {
                return false;
            }

            let paramDetl = $this.gridDetl;
            console.log('jcw gridDetl saveCmonCdSpec paramDetl :: ', paramDetl);
            await $this.doPost('/sys/stnd/cmonCdMng/saveCmonCdSpecList.sm', paramDetl).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchCmonCdSpec();
                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }
                }, 
                function(error) {
                    $this.alert(error.response.data['rtnMsg']);
                }
            );
        },
        async chkDupSaveBase() {
            let $this = this;
            let rtn = true;

            let paramBase = $this.gridBase.filter(item => item.crud == 'I');

            if(paramBase.length < 1) {
                return true;
            }

            let cdGrpArr    = [];
            $.each(paramBase, function(index, item) {
                cdGrpArr.push(item.cdGrp);
            });

            let cdGrpSet    = new Set(cdGrpArr);
            if(cdGrpSet.size != cdGrpArr.length) {
                alert('신규 입력 데이터 중 중복된 코드그룹이 존재합니다.');
                return false;
            }

            await $this.doPost('/sys/stnd/cmonCdMng/chkDupSaveBase.sm', paramBase).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['dupCnt'] > 0) {
                            $this.alert('이미 등록된 코드가 존재합니다.');
                            return rtn = false;
                        }
                        else {
                            return rtn = true;
                        }

                    } else {
                        $this.alert(response.data['rtnMsg']);
                        return rtn = false;
                    }
                },
                function(error) {
                    $this.alert(error.response.data['rtnMsg']);
                    return rtn = false;
                }
            );
            return rtn;
        },
        async chkDupSaveDetl() {
            let $this = this;
            let rtn = true;

            let paramDetl = $this.gridDetl.filter(item => item.crud == 'I');

            if(paramDetl.length < 1) {
                return true;
            }

            let cdValArr    = [];
            $.each(paramDetl, function(index, item) {
                cdValArr.push(item.cdVal);
            });

            let cdValSet    = new Set(cdValArr);
            if(cdValSet.size != cdValArr.length) {
                alert('신규 입력 데이터 중 중복된 코드가 존재합니다.');
                return false;
            }

            await $this.doPost('/sys/stnd/cmonCdMng/chkDupSaveDetl.sm', paramDetl).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['dupCnt'] > 0) {
                            $this.alert('이미 등록된 코드가 존재합니다.');
                            return rtn = false;
                        }
                        else {
                            return rtn = true;
                        }

                    } else {
                        $this.alert(response.data['rtnMsg']);
                        return rtn = false;
                    }
                },
                function(error) {
                    $this.alert(error.response.data['rtnMsg']);
                    return rtn = false;
                }
            );
            return rtn;
        },
        async getByteB(str) {
            var byte = 0;
            for(var i=0; i<str.length; ++i) {
                (str.charCodeAt(i) > 127) ? byte += 3 : byte++ ;
                // if(byte > 50) {
                //     return 9999
                // }
            }
            return byte;
        },
        async chkValidBase() {
            let $this = this;
            let gridBaseTemp    = [];
            let cdGrpTemp       = '';
            let cdGrpNmTemp     = '';

            for(let i = $this.gridBase.length -1; i >= 0 ; i--) {
                if(WebUtil.isNotNull($this.gridBase[i].cdGrp) && WebUtil.isNull($this.gridBase[i].cdGrpNm)) {
                    alert((i+1) + " 번째 행 코드그룹명이 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridBase[i].cdGrpNm) && WebUtil.isNull($this.gridBase[i].cdGrp)) {
                    alert((i+1) + " 번째 행 코드그룹이 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridBase[i].cdGrp) && WebUtil.isNotNull($this.gridBase[i].cdGrpNm)) {
                    cdGrpTemp = $this.gridBase[i].cdGrp.trim().toUpperCase();
                    cdGrpNmTemp = $this.gridBase[i].cdGrpNm.trim();
                    if ($this.gridBase[i].crud == 'I') {                        
                        if(await $this.getByteB(cdGrpTemp) > 20) {
                            alert((i+1) + " 번째 행 코드그룹 데이터 길이 20 byte를 초과하였습니다.");
                            return false;
                        }
                    }
                    // jcw :: 크리티컬한 validation 체크가 아니라서 주석 처리 함..
                    // if(await $this.getByteB(cdGrpNmTemp) > 50) {
                    //     alert((i+1) + " 번째 행 코드그룹명 데이터 길이 50 byte를 초과하였습니다.");
                    //     return false;
                    // }
                    
                    gridBaseTemp.push({
                        crud:           $this.gridBase[i].crud,
                        chkYn:          $this.gridBase[i].chkYn,
                        cdGrp:          cdGrpTemp,
                        cdGrpNm:        cdGrpNmTemp,
                        useYn:          $this.gridBase[i].useYn,
                        creatUserId:    $this.gridBase[i].creatUserId,
                        updateUserId:   $this.gridBase[i].updateUserId
                    });            
                }
            }
            // $this.gridBase = gridBaseTemp;
            $this.gridBase = [];
            for(let i = gridBaseTemp.length -1; i >= 0; i--) {
                $this.gridBase.push({
                    crud:           gridBaseTemp[i].crud,
                    chkYn:          gridBaseTemp[i].chkYn,
                    cdGrp:          gridBaseTemp[i].cdGrp,
                    cdGrpNm:        gridBaseTemp[i].cdGrpNm,
                    useYn:          gridBaseTemp[i].useYn,
                    creatUserId:    gridBaseTemp[i].creatUserId,
                    updateUserId:   gridBaseTemp[i].updateUserId
                })
            }
            return true;
        },
        async chkValidDetl() {
            let $this = this;
            let gridDetlTemp    = [];
            let cdValTemp       = '';
            let cdNmTemp        = '';

            for(let i = $this.gridDetl.length -1; i >= 0 ; i--) {
                if(WebUtil.isNotNull($this.gridDetl[i].cdVal) && WebUtil.isNull($this.gridDetl[i].cdNm)) {
                    alert((i+1) + " 번째 행 코드명이 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridDetl[i].cdNm) && WebUtil.isNull($this.gridDetl[i].cdVal)) {
                    alert((i+1) + " 번째 행 코드가 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridDetl[i].cdVal) && WebUtil.isNotNull($this.gridDetl[i].cdNm)) {
                    cdValTemp = $this.gridDetl[i].cdVal.trim();
                    cdNmTemp = $this.gridDetl[i].cdNm.trim();
                    if ($this.gridDetl[i].crud == 'I') {                        
                        if(await $this.getByteB(cdValTemp) > 20) {
                            alert((i+1) + " 번째 행 코드그룹 데이터 길이 20 byte를 초과하였습니다.");
                            return false;
                        }
                    }
                    // jcw :: 크리티컬한 validation 체크가 아니라서 주석 처리 함..
                    // if(await $this.getByteB(cdNmTemp) > 40) {
                    //     alert((i+1) + " 번째 행 코드그룹명 데이터 길이 40 byte를 초과하였습니다.");
                    //     return false;
                    // }
                    
                    gridDetlTemp.push({
                        crud:           $this.gridDetl[i].crud,
                        chkYn:          $this.gridDetl[i].chkYn,
                        cdGrp:          $this.gridDetl[i].cdGrp,
                        cdVal:          cdValTemp,
                        cdNm:           cdNmTemp,
                        cdDesc:         $this.gridDetl[i].cdDesc,
                        filtVal1:       $this.gridDetl[i].filtVal1,
                        filtVal2:       $this.gridDetl[i].filtVal2,
                        filtVal3:       $this.gridDetl[i].filtVal3,
                        sortOrdr:       $this.gridDetl[i].sortOrdr,
                        useYn:          $this.gridDetl[i].useYn,
                        creatUserId:    $this.gridDetl[i].creatUserId,
                        updateUserId:   $this.gridDetl[i].updateUserId
                    });           
                }
            }
            // $this.gridDetl = gridDetlTemp;
            $this.gridDetl = [];
            for(let i = gridDetlTemp.length -1; i >= 0; i--) {
                console.log('jcw gridDetl for i :: ', i);
                $this.gridDetl.push({
                    crud:           gridDetlTemp[i].crud,
                    chkYn:          gridDetlTemp[i].chkYn,
                    cdGrp:          gridDetlTemp[i].cdGrp,
                    cdVal:          gridDetlTemp[i].cdVal,
                    cdNm:           gridDetlTemp[i].cdNm,
                    cdDesc:         gridDetlTemp[i].cdDesc,
                    filtVal1:       gridDetlTemp[i].filtVal1,
                    filtVal2:       gridDetlTemp[i].filtVal2,
                    filtVal3:       gridDetlTemp[i].filtVal3,
                    sortOrdr:       gridDetlTemp[i].sortOrdr,
                    useYn:          gridDetlTemp[i].useYn,
                    creatUserId:    gridDetlTemp[i].creatUserId,
                    updateUserId:   gridDetlTemp[i].updateUserId
                })
            }
            return true;
        },
        chkAllHdBase: function() {
            let $this = this;

            let chkAllBase = $this.chkAllBase;

            if(chkAllBase == 'Y') {
                $.each($this.gridBase, function(index, item) {
                    if(item.crud == 'I') {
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
                    if(item.crud == 'I') {
                        item.chkYn = 'Y';
                    }   
                });
            } else if(chkAllDetl == 'N') {
                $.each($this.gridDetl, function(index, item) {
                    item.chkYn = 'N';
                });
            }
        },
        addRowBase: function() {
            let $this = this;
            
            $this.gridBase.push({
                crud:           'I',
                chkYn:          'N',
                cdGrp:          '',
                cdGrpNm:        '',
                useYn:          'Y',
                creatUserId:    $this.params.userId,
                updateUserId:   $this.params.userId
            });
        },
        addRowDetl: function() {
            let $this = this;
            
            let seltCdGrp = $this.seltCdGrp;
            if(WebUtil.isNull(seltCdGrp)) {
                alert("좌측 그리드의 조회된 코드 그룹 행 선택 후 행추가 해주세요.");
                return false;
            }
            else {
                $this.gridDetl.push({
                    crud:           'I',
                    chkYn:          'N',
                    cdGrp:          $this.seltCdGrp,
                    cdVal:          '',
                    cdNm:           '',
                    filtVal1:       '',
                    filtVal2:       '',
                    filtVal3:       '',
                    sortOrdr:       0,
                    useYn:          'Y',
                    creatUserId:    $this.params.userId,
                    updateUserId:   $this.params.userId
                });
            }

        },
        delRowBase: function() {
            let $this = this;
            let gridBaseTemp = $this.gridBase;

            if($this.chkDelAble(gridBaseTemp)) {
                $this.gridBase = gridBaseTemp.filter(item => item.chkYn == 'N');
            }
            else {
                alert("이미 등록된 그룹코드는 삭제할 수 없습니다.");
                return false;
            }
        },
        delRowDetl: function() {
            let $this = this;

            let gridDetlTemp = $this.gridDetl;

            if($this.chkDelAble(gridDetlTemp)) {
                $this.gridDetl = gridDetlTemp.filter(item => item.chkYn == 'N');
            }
            else {
                alert("이미 등록된 코드는 삭제할 수 없습니다.");
                return false;
            }
        },
        chkDelAble: function(gridData) {
            let rtn = true;
            $.each(gridData, function(index, item) {
                if(item.crud != 'I' && item.chkYn == 'Y') {                    
                    return rtn = false;
                }
            });
            return rtn;
        },
        enterKey: function() {
            let $this = this;
            $this.searchCmonCdGrp();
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
