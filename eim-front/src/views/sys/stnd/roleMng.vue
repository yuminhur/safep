<template>
    <div class="w1800 center cont">
        <div class="tit_a">역할 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="border_box">
                <div class="input_lg">
                    <span class="dot_text">역할코드</span>
                    <InputText class="p-inputtext-sm" type="text" v-model="srchRoleCd" placeholder="역할코드 또는 역할코드명 검색" @keyup.enter="enterKey()"/>
                    <a @click="searchRoleBase()">검색</a>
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
                    >
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%;">
                                    <template #header>
                                        <Checkbox :binary="true" trueValue="Y" falseValue="N" v-model="chkAllBase" @change="chkAllHdBase()"/>
                                    </template>
                                </Column>
                                <Column header="역할코드"   />
                                <Column header="역할명" />
                                <Column header="비고"   />
                                <Column header="등록자"     />
                                <Column header="수정자"     />
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body="row">
                                <Checkbox :disabled="row.data.crud=='U'" :binary="true" trueValue="Y" falseValue="N" v-model="row.data.chkYn" />
                            </template>
                        </Column>
                        <Column field="roleCd">
                            <template #body="row">
                               <InputText v-if="row.data.crud == 'I'" class="p-inputtext-sm" type="text" v-model="row.data.roleCd" maxlength="20" />
                               <template v-else>{{row.data.roleCd}}</template>
                            </template>
                        </Column>
                        <Column field="roleNm">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.roleNm" maxlength="50" />
                            </template>
                        </Column>
                        <Column field="roleDesc">
                            <template #body="row">
                                <InputText class="p-inputtext-sm" type="text" v-model="row.data.roleDesc" maxlength="60" />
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
                <a class="btn_next_m center" @click="saveRoleBase()">저장</a>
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
import { SessionUtil }  from '@/utils/sessionUtil'

export default {
    components: {
        InputText, DataTable, Row, ColumnGroup, Column, Checkbox
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {                
                roleCd:         '',
                userId:         ''
            },
            gridBase: [{
                crud:           '',
                chkYn:          '',
                roleCd:         '',
                roleNm:         '',
                roleDesc:       '',
                creatUserId:    '',
                updateUserId:   ''
            }],
            seltRoleNm:         '',
            seltRoleCd:         null,
            noDataBase:         '',
            srchRoleCd:         '',            
            chkAllBase:         'N',
        }
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
            $this.searchRoleBase();
        },
        initData: function() {
            let $this = this;

            // $this.params            = {};
            $this.gridBase          = [];
            $this.seltRoleNm        = '';
            $this.seltRoleCd        = '';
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
        async searchRoleBase() {
            let $this = this;
            
            $this.params.roleCd = $this.srchRoleCd;

            await $this.doPost('/sys/stnd/roleMng/searchRoleBaseList.sm', $this.params).then(
                function(response) {
                    
                    $this.initData();                    
                    $this.noDataBase = '';

                    if(response.data['rtnCd'] == '00') {
                        if(response.data['rtnData']['roleBaseList'].length > 0) {
                            $.each(response.data['rtnData']['roleBaseList'], function(index, item) {
                                $this.gridBase.push({
                                    crud:           'U',
                                    chkYn:          'N',
                                    roleCd:         item.roleCd,
                                    roleNm:         item.roleNm,
                                    roleDesc:       item.roleDesc,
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
        async saveRoleBase() {
            let $this = this;

            if(!await $this.chkValidBase()) {
                return false;
            }
            
            if(!await $this.chkDupSaveBase()) {
                return false;
            }

            let paramBase = $this.gridBase;

            await $this.doPost('/sys/stnd/roleMng/saveRoleBaseList.sm', paramBase).then(
                function(response) {
                    if(response.data['rtnCd'] == '00') {
                        $this.alert("저장되었습니다.");
                        $this.searchRoleBase();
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

            let roleCdArr    = [];
            $.each(paramBase, function(index, item) {
                roleCdArr.push(item.roleCd);
            });

            let roleCdSet    = new Set(roleCdArr);
            if(roleCdSet.size != roleCdArr.length) {
                alert('신규 입력 데이터 중 중복된 역할코드가 존재합니다.');
                return false;
            }

            await $this.doPost('/sys/stnd/roleMng/chkDupSaveBase.sm', paramBase).then(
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
            let roleCdTemp      = '';
            let roleNmTemp      = '';

            for(let i = $this.gridBase.length -1; i >= 0 ; i--) {
                if(WebUtil.isNotNull($this.gridBase[i].roleCd) && WebUtil.isNull($this.gridBase[i].roleNm)) {
                    alert((i+1) + " 번째 행 역할명이 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridBase[i].roleNm) && WebUtil.isNull($this.gridBase[i].roleCd)) {
                    alert((i+1) + " 번째 행 역할코드가 빈 값입니다.");
                    return false;
                }
                else if(WebUtil.isNotNull($this.gridBase[i].roleCd) && WebUtil.isNotNull($this.gridBase[i].roleNm)) {
                    roleCdTemp = $this.gridBase[i].roleCd.trim().toUpperCase();
                    roleNmTemp = $this.gridBase[i].roleNm.trim();
                    if ($this.gridBase[i].crud == 'I') {                        
                        if(await $this.getByteB(roleCdTemp) > 20) {
                            alert((i+1) + " 번째 행 역할코드 데이터 길이 20 byte를 초과하였습니다.");
                            return false;
                        }
                    }
                    
                    gridBaseTemp.push({
                        crud:           $this.gridBase[i].crud,
                        chkYn:          $this.gridBase[i].chkYn,
                        roleCd:         roleCdTemp,
                        roleNm:         roleNmTemp,
                        roleDesc:       $this.gridBase[i].roleDesc,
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
                    roleCd:         gridBaseTemp[i].roleCd,
                    roleNm:         gridBaseTemp[i].roleNm,
                    roleDesc:       gridBaseTemp[i].roleDesc,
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
        addRowBase: function() {
            let $this = this;
            
            $this.gridBase.push({
                crud:           'I',
                chkYn:          'N',
                roleCd:         '',
                roleNm:         '',
                roleDesc:       '',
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
                alert("이미 등록된 역할코드는 삭제할 수 없습니다.");
                return false;
            }
        },
        enterKey: function() {
            let $this = this;
            $this.searchRoleBase();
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
