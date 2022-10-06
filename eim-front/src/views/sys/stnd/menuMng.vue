<template>
    <div class="w1800 center cont">
        <div class="tit_a">메뉴 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="border_box">
                <div class="input_lg">
                    <span class="dot_text">메뉴번호</span>
                    <InputText class="p-inputtext-sm" type="text" v-model="srchMenuNo" placeholder="메뉴번호 또는 메뉴명 검색" @keyup.enter="enterKey()"/>
                    <a @click="searchMenuBase()">검색</a>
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
                        @rowSelect="rowSelected"
                    >
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%;">
                                    <template #header>
                                        <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllBase" @change="chkAllHdBase()"/>
                                    </template>
                                </Column>
                                <Column header="메뉴번호"   />
                                <Column header="상위메뉴번호"/>
                                <Column header="메뉴URL"    />
                                <Column header="메뉴명"     />
                                <Column header="비고"       />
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
                        <Column field="menuNo">
                            <template #body="row">
                               <InputText v-if="row.data.crud == 'I'" class="p-inputtext-sm" type="text" v-model="row.data.menuNo" maxlength="20" />
                               <template v-else>{{row.data.menuNo}}</template>
                            </template>
                        </Column>
                        <Column field="upprMenuNo">
                            <template #body="row">
                               <InputText v-if="row.data.crud == 'I'" class="p-inputtext-sm" type="text" v-model="row.data.upprMenuNo" maxlength="20" />
                               <template v-else>{{row.data.upprMenuNo}}</template>
                            </template>
                        </Column>
                        <Column field="menuUrl">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.menuUrl" maxlength="50" />
                            </template>
                        </Column>
                        <Column field="menuNm">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.menuNm" maxlength="50" />
                            </template>
                        </Column>
                        <Column field="menuDesc">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.menuDesc" maxlength="60" />
                            </template>
                        </Column>
                        <Column field="sortOrdr">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.sortOrdr" maxlength="60" />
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
                        <template #empty>
                            {{noDataBase}}
                        </template>
                    </DataTable>
                </div>
                <a class="btn_next_m center" @click="saveMenuBase()">저장</a>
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
                menuNo:         '',
                userId:         ''
            },
            gridBase: [{
                crud:           '',
                chkYn:          '',
                menuNo:         '',
                upprMenuNo:     '',
                menuUrl:        '',
                menuNm:         '',
                menuDesc:       '',
                sortOrdr:       0,
                useYn:          '',
                creatUserId:    '',
                updateUserId:   ''
            }],
            seltMenuNo:         '',
            seltMenuUrl:        '',
            noDataBase:         '',
            srchMenuNo:         '',            
            chkAllBase:         'N',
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
            $this.searchMenuBase();
        },
        initData: function() {
            let $this = this;

            // $this.params            = {};
            $this.gridBase          = [];
            $this.seltMenuUrl       = '';
            $this.seltMenuNo        = '';
            $this.chkAllBase        = 'N';

            let userId = SessionUtil.getUserId();
            if(WebUtil.isNotNull(userId)) {
                $this.params.userId = userId;
            }
            else {
                alert("로그인 사용자 정보 입수 실패");
                return false;
            }
        },
        async searchMenuBase() {
            let $this = this;
            
            $this.params.menuNo = $this.srchMenuNo;

            await $this.doPost('/sys/stnd/menuMng/searchMenuBaseList.sm', $this.params).then(
                function(response) {
                    
                    $this.initData();                    
                    $this.noDataBase = '';

                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['menuBaseList'].length > 0) {
                            $.each(response.data['rtnData']['menuBaseList'], function(index, item) {
                                $this.gridBase.push({
                                    crud:           'U',
                                    chkYn:          'N',
                                    menuNo:         item.menuNo,
                                    upprMenuNo:     item.upprMenuNo,
                                    menuUrl:        item.menuUrl,
                                    menuNm:         item.menuNm,
                                    menuDesc:       item.menuDesc,
                                    sortOrdr:       item.sortOrdr,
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
        async saveMenuBase() {
            let $this = this;

            if(!await $this.chkValidBase()) {
                return false;
            }
            
            if(!await $this.chkDupSaveBase()) {
                return false;
            }

            let paramBase = $this.gridBase;

            await $this.doPost('/sys/stnd/menuMng/saveMenuBaseList.sm', paramBase).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchMenuBase();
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

            let menuNoArr   = [];
            let menuUrlArr  = [];
            $.each(paramBase, function(index, item) {
                menuNoArr.push(item.menuNo);
                menuUrlArr.push(item.menuUrl);
            });

            let menuNoSet   = new Set(menuNoArr);
            let menuUrlSet  = new Set(menuUrlArr);
            if(menuNoSet.size != menuNoArr.length) {
                alert('신규 입력 데이터 중 중복된 메뉴번호가 존재합니다.');
                return false;
            }
            if(menuUrlSet.size != menuUrlArr.length) {
                alert('신규 입력 데이터 중 중복된 메뉴URL이 존재합니다.');
                return false;
            }

            await $this.doPost('/sys/stnd/menuMng/chkDupSaveBase.sm', paramBase).then(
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
            let menuNoTemp      = '';
            let upprMenuNoTemp  = '';
            let menuUrlTemp     = '';
            let menuNmTemp      = '';

            for(let i = $this.gridBase.length -1; i >= 0 ; i--) {
                
                if(WebUtil.isNull($this.gridBase[i].menuNo)) {
                    alert((i+1) + " 번째 행 메뉴번호가 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNull($this.gridBase[i].menuNm) && WebUtil.isNotNull($this.gridBase[i].menuNo)) {
                    alert((i+1) + " 번째 행 메뉴명이 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNull($this.gridBase[i].upprMenuNo) && WebUtil.isNotNull($this.gridBase[i].menuNo) && $this.gridBase[i].menuNo != '0') {
                    alert((i+1) + " 번째 행 상위메뉴번호가 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNull($this.gridBase[i].menuUrl) && WebUtil.isNotNull($this.gridBase[i].menuNo)) {
                    alert((i+1) + " 번째 행 메뉴URL이 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridBase[i].menuNo) 
                    && WebUtil.isNotNull($this.gridBase[i].menuNm) 
                    && ((WebUtil.isNotNull($this.gridBase[i].upprMenuNo) && $this.gridBase[i].menuNo != '0') 
                    || (WebUtil.isNull($this.gridBase[i].upprMenuNo) && $this.gridBase[i].menuNo == '0')) 
                    && WebUtil.isNotNull($this.gridBase[i].menuUrl)) {

                    if(WebUtil.isNotNull($this.gridBase[i].upprMenuNo)) {
                        upprMenuNoTemp  = $this.gridBase[i].upprMenuNo.trim().toUpperCase();
                    }
                    else {
                        upprMenuNoTemp  = $this.gridBase[i].upprMenuNo;
                    }

                    menuNoTemp      = $this.gridBase[i].menuNo.trim().toUpperCase();
                    menuUrlTemp = $this.gridBase[i].menuUrl.trim();
                    menuNmTemp      = $this.gridBase[i].menuNm.trim();


                    if ($this.gridBase[i].crud == 'I') {                        
                        if(await $this.getByteB(menuNoTemp) > 20) {
                            alert((i+1) + " 번째 행 메뉴번호 데이터 길이 20 byte를 초과하였습니다.");
                            return false;
                        }
                        if(await $this.getByteB(upprMenuNoTemp) > 20) {
                            alert((i+1) + " 번째 행 상위메뉴번호 데이터 길이 20 byte를 초과하였습니다.");
                            return false;
                        }
                        if(await $this.getByteB(menuUrlTemp) > 200) {
                            alert((i+1) + " 번째 행 메뉴URL 데이터 길이 200 byte를 초과하였습니다.");
                            return false;
                        }
                    }
                    
                    gridBaseTemp.push({
                        crud:           $this.gridBase[i].crud,
                        chkYn:          $this.gridBase[i].chkYn,
                        menuNo:         menuNoTemp,
                        upprMenuNo:     upprMenuNoTemp,
                        menuUrl:        menuUrlTemp,
                        menuNm:         menuNmTemp,
                        menuDesc:       $this.gridBase[i].menuDesc,
                        sortOrdr:       $this.gridBase[i].sortOrdr,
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
                    menuNo:         gridBaseTemp[i].menuNo,
                    upprMenuNo:     gridBaseTemp[i].upprMenuNo,
                    menuUrl:        gridBaseTemp[i].menuUrl,
                    menuNm:         gridBaseTemp[i].menuNm,
                    menuDesc:       gridBaseTemp[i].menuDesc,
                    sortOrdr:       gridBaseTemp[i].sortOrdr,
                    useYn:          gridBaseTemp[i].useYn,
                    creatUserId:    gridBaseTemp[i].creatUserId,
                    updateUserId:   gridBaseTemp[i].updateUserId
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
        chkDelAble: function(gridData) {
            let rtn = true;
            $.each(gridData, function(index, item) {
                if(item.crud != 'I' && item.chkYn == 'Y') {                    
                    return rtn = false;
                }
            });
            return rtn;
        },
        rowSelected(row) {
            let $this = this;

            $this.seltMenuNo    = row.data.menuNo;
            $this.seltMenuUrl   = row.data.menuUrl;
        },
        addRowBase: function() {
            let $this = this;
            
            $this.gridBase.push({
                crud:           'I',
                chkYn:          'N',
                menuNo:         '',
                upprMenuNo:     $this.seltMenuNo,
                menuUrl:        $this.seltMenuUrl,
                menuNm:         '',
                menuDesc:       '',
                sortOrdr:       0,
                useYn:          'Y',
                creatUserId:    $this.params.userId,
                updateUserId:   $this.params.userId
            });
        },
        delRowBase: function() {
            let $this = this;
            let gridBaseTemp = $this.gridBase;

            if($this.chkDelAble(gridBaseTemp)) {
                $this.gridBase = gridBaseTemp.filter(item => item.chkYn == 'N');
            }
            else {
                alert("이미 등록된 메뉴번호는 삭제할 수 없습니다.");
                return false;
            }
        },
        enterKey: function() {
            let $this = this;
            $this.searchMenuBase();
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
