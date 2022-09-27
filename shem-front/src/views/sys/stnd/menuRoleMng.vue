<template>
    <div class="w1800 center">
        <div class="box_wrap">
            <div class="tit_d">메뉴 역할 관리</div>
            <div class="left">
                <div class="border_box" style="margin-bottom:13px;">
                    <div class="input_lg examtypemng">
                        <span class="dot_text">메뉴명</span>
                        <InputText  class="p-inputtext-sm" type="text" v-model="params.menuNm" placeholder="메뉴명" v-on:keyup.enter="searchMenuBaseList()"  />
                        <a v-on:click="searchMenuBaseList()">검색</a>
                    </div>
                </div>
                <div class="border_box">
                    <div class="list_area">
                        <DataTable 
                        :value="codes.menuBaseList"
                        responsiveLayout="scroll"
                        :scrollable="true"
                        scrollHeight="flex"
                        :rowHover="true" 
                        :resizableColumns="true" 
                        >   
                            <ColumnGroup type="header">
                                <Row>
                                    <Column header="메뉴번호" style="width:20%"/>
                                    <Column header="메뉴 명" style="width:30%"/>
                                    <Column header="내용"    style="width:50%"/>
                                </Row>
                            </ColumnGroup>
                            <Column field="menuNo"    style="width:20%"/>
                            <Column field="menuNm"    style="width:30%"/>
                            <Column field="menuDesc"  style="width:50%"/>
                            <template #empty> 
                                <div>{{paging.noData}}</div>
                            </template>
                        </DataTable>
                    </div>
                </div>
            </div>
            <div>
            </div>        
            <Button style="float:left; margin:17% 0% 0% 1%; "  class="p-button p-component p-button-icon-only"><i class="pi pi-angle-double-right"></i></Button>
            <div class="left" style="margin-left:40px;" >
                <div class="border_box" style="margin-bottom:13px;">
                    <div class="input_lg examtypemng">
                        <span class="dot_text">역할</span>
                        <Dropdown v-model="params.roleCd" :options="codes.roleCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="searchMenuRole()"/>
                        <div class="header_btns"> 
                            <span class="dot_text" style="margin-left:30px">메뉴명</span>
                            <InputText style="width:25% !important;" class="p-inputtext-sm" type="text" v-model="params.menuNm" placeholder="메뉴명" v-on:keyup.enter="searchMenuRole()"  />
                            <a v-on:click="searchMenuBaseList()" style="margin-right:0px">검색</a>
                        </div>     
                    </div>
                </div>   
                <div class="border_box">
                    <div class="list_area_r">
                        <DataTable
                        :value="codes.menuBaseList"
                        responsiveLayout="scroll"
                        :scrollable="true"
                        scrollHeight="flex"
                        :rowHover="true" 
                        :resizableColumns="true" 
                        >   
                            <ColumnGroup type="header">
                                <Row>
                                    <Column header="메뉴번호"  style="width:20%"/>
                                    <Column header="메뉴 명"  style="width:30%"/>
                                    <Column header="내용"     style="width:50%"/>
                                </Row>
                            </ColumnGroup>
                            <Column field="menuNo"   style="width:20%"/>
                            <Column field="menuNm"   style="width:30%"/>
                            <Column field="menuDesc" style="width:50%"/>
                            <template #empty> 
                                <div>{{paging.noData}}</div>
                            </template>
                        </DataTable>
                    </div>
                </div>
            </div>  
        </div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import Button           from 'primevue/button'
import InputText        from 'primevue/inputtext' 
import Dropdown         from 'primevue/dropdown' 
import DataTable        from 'primevue/datatable'
import Row              from 'primevue/row'
import ColumnGroup      from 'primevue/columngroup'
import Column           from 'primevue/column'

export default {
    components: {
        InputText
      , Dropdown
      , Row
      , ColumnGroup
      , Column
      , DataTable
      , Button
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {        
                menuNm : '' //메뉴_명
              , roleCd : '' //역할_코드

            }   
          , codes : {
                menuBaseList : [] //메뉴_기본_목록
              , roleCdList   : [] //역할_코드_목록
          }      
        }
            
    },
    methods: {
        init(){
            let $this = this;
            $this.initData();
            $this.initCodesList();
        }
      , initData(){
            let $this = this;
      } 
      , initCodesList(){
            let $this = this;
            $this.searchMenuBaseList(); //메뉴_기본_목록
            $this.searchRoleCdList();   //역할_코드_목록
            
        }
        //메뉴기본목록 조회
      , searchMenuBaseList(){
            let $this = this;
            $this.doPost("/sys/stnd/menuRoleMng/searchMenuBaseList.sm", $this.params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.codes.menuBaseList = response.data.rtnData.resultList;
                }
            });
        }  
        //역할코드목록 조회
      , searchRoleCdList(){
            let $this = this;
            $this.doPost("/sys/stnd/menuRoleMng/searchRoleCdList.sm", $this.params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.codes.roleCdList = response.data.rtnData.resultList;
                }
            });
        }  
    },
    mounted() {
        let $this = this;
        $this.init();
    }   
}
</script>
<style scoped>
    .left       {width:47%;  }
    .p-dropdown {float:left; width:25%;}
</style>