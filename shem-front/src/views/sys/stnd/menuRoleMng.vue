<template>
    <div class="w1800 center">
        <div class="box_wrap">
            <div class="left">
                <div class="border_box" style="margin-bottom:13px;">
                    <div class="tit_d">메뉴 역할 관리</div>
                    <div class="input_lg">
                        <span class="dot_text">메뉴명</span>
                        <InputText class="p-inputtext-sm" type="text" v-model="params.menuNm" placeholder="메뉴명" v-on:keyup.enter="searchMenuBaseList()"  />
                        <a v-on:click="searchMenuBaseList()">검색</a>
                    </div>
                </div>
                <div class="border_box">
                    <div class="header_btns" style="text-align:right">
                        <a class="table_icons" v-on:click="addRow()"><i class="pi pi-plus"></i></a>
                    </div>
                    <div class="list_area">
                        <DataTable 
                        :value="codes.menuBaseList"
                        responsiveLayout="scroll"
                        scrollHeight="flex"
                        :rowHover="true" 
                        :resizableColumns="true" 
                        v-model:selection="codes.selectMenuData"
                        >   
                            <Column selectionMode="multiple" headerStyle="width: 3em" />
                            <Column field="level"    header="Level"    style="width:10%; text-align:center"/>
                            <Column field="menuNo"   header="메뉴번호"  style="width:20%; text-align:left"/>
                            <Column field="menuNm"   header="메뉴명"   style="width:20%; text-align:left"/>
                            <Column field="menuDesc" header="내용"      style="width:50%; text-align:left"/>
                            <template #empty> 
                                <div>{{paging.noData}}</div>
                            </template>
                        </DataTable>
                    </div>
                </div>
            </div>
            <div  class="right border_box">
                <div class="input_lg">
                        <span class="dot_text">역할</span>
                        <Dropdown v-model="params.roleCd" :options="codes.roleCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="searchMenuRoleList()"/>
                    <!-- <ul class="input_lg qusttypemng" style="width:600px;">
                        <li> 
                        </li>
                        <li>
                            <span class="dot_text">메뉴명</span>
                            <InputText class="p-inputtext-sm" style="width:200px !important;" type="text" v-model="params.menuNmRole" placeholder="메뉴명" v-on:keyup.enter="filterMenuRoleList()"  />
                        </li>
                        <li>
                            <a v-on:click="filterMenuRoleList()" >검색</a>
                        </li>
                    </ul> -->
                </div>
                <div class="line"></div>
                <div class="header_btns" style="text-align:right">
                    <a class="table_icons" v-on:click="delRow()"><i class="pi pi-minus"></i></a>
                </div>
                <div class="list_area_r">
                    <DataTable
                    :value="codes.menuRoleList"
                    responsiveLayout="scroll"
                    scrollHeight="flex"
                    :rowHover="true" 
                    :resizableColumns="true" 
                    v-model:selection="codes.selectRoleData"
                    >   
                        <Column selectionMode="multiple" headerStyle="width: 3em" />
                        <Column field="level"    header="Level"    style="width:10%; text-align:center"/>
                        <Column field="menuNo"   header="메뉴번호"  style="width:20%; text-align:left"/>
                        <Column field="menuNm"   header="메뉴명"   style="width:20%; text-align:left"/>
                        <Column field="menuDesc" header="내용"      style="width:50%; text-align:left"/>
                        <template #empty> 
                            <div>{{paging.noData}}</div>
                        </template>
                    </DataTable>
                </div>
                <div class="center">
                    <a hef="#" class="btn_next center" @click="saveMenuRoleList()">저장</a>
                </div>
            </div>  
        </div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import InputText        from 'primevue/inputtext' 
import Dropdown         from 'primevue/dropdown' 
import DataTable        from 'primevue/datatable'
import Column           from 'primevue/column'

export default {
    components: {
        InputText
      , Dropdown
      , Column
      , DataTable
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: { 
                menuNm          : '' //메뉴_명
              , roleCd          : '' //역할_코드
            }    
          , codes : { 
                menuBaseList    : [] //메뉴_기본_목록
              , menuRoleList    : [] //메뉴_역할_목록
              , _menuRoleList   : [] //메뉴_역할_목록_TMP
              , roleCdList      : [] //역할_코드_목록
              , selectMenuData  : [] //선택_메뉴_데이터
              , selectRoleData  : [] //선택_역할_데이터
              , deleteList      : [] //삭제_목록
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
        //역할별 메뉴 추가
      , addRow(){
            let $this = this;
            if(!$this.valid('selectMenuData')){
                return false;
            }
            if($this.params.roleCd == ''){
                $this.alert('역할을 선택해주세요');
                return false;
            }
            $this.codes.selectMenuData.forEach(function(item){
                if($this.codes.menuRoleList.length == null || $this.codes.menuRoleList.length == 0){

                    $this.codes.menuRoleList.push(item);   
                }else{
                    if($this.codes.menuRoleList.findIndex(roleList => item.menuNo == roleList.menuNo) == -1){
                        $this.codes.menuRoleList.push(item);     
                    }
                }
            });
            $this.codes.selectMenuData = [];
        }
        //역할별 메뉴 제거
      , delRow(){
            let $this = this;

            if(!$this.valid('selectRoleData')){
                return false;
            }
            let reverseList = [...$this.codes.selectRoleData].reverse()
            reverseList.forEach(function(item){
                let fidx = $this.codes.menuRoleList.findIndex(idxItem => item.menuNo == idxItem.menuNo)
                if(fidx !== -1){

                    let fidxDelete = $this.codes.deleteList.findIndex(deleteItem => deleteItem.menuNo == item.menuNo)
                    if(fidxDelete == -1 && item.crud !== 'C'){
                        item.crud = 'D';
                        $this.codes.deleteList.push(item);
                    }
                }
                $this.codes.menuRoleList.splice(fidx, 1);
            });
            $this.codes.selectRoleData = [];
        } 
        //저장
      , saveMenuRoleList(){ 
            let $this = this;
            
            if($this.params.roleCd == ''){
                $this.alert('역할을 선택해주세요');
                return false;
            }
            if($this.valid('menuRoleList') == false && $this.valid('deleteList') ==false){
                $this.alert('저장 데이터가 없습니다')
                return false;
            }
            let insertList = $this.codes.menuRoleList.filter(item => item.crud =='C');
            insertList = insertList.concat($this.codes.deleteList);

            if(!insertList.some(item => item.crud == 'C' || item.crud == 'D')){
                $this.alert('변경 데이터가 없습니다');
                return false
            }

            let params = {  'roleCd'     : $this.params.roleCd
                          , 'insertList' : insertList  }
            $this.doPost("/sys/stnd/menuRoleMng/saveMenuRoleList.sm", params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.alert('저장 완료되었습니다');
                    $this.codes.deleteList = [];
                    $this.searchMenuRoleList();
                }else{
                    $this.alert('저장 실패하였습니다');
                }
            });
        }
        //메뉴기본목록 조회
      , searchMenuBaseList(){
            let $this = this;
            $this.doPost("/sys/stnd/menuRoleMng/searchMenuBaseList.sm", $this.params).then(function(response){
                if(response.data.rtnCd == '00'){
                    
                    $this.codes.menuBaseList = response.data.rtnData.resultList;

                    $this.codes.menuBaseList.forEach(function(item){
                        item['crud'] = 'C';
                    });
                }
            });
        }  
        //메뉴역할목록 조회
      , async searchMenuRoleList(){
            let $this = this;
            $this.codes.selectRoleData= [];
            await $this.doPost("/sys/stnd/menuRoleMng/searchMenuRoleList.sm", $this.params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.codes.menuRoleList = response.data.rtnData.resultList;
                    $this.codes.menuRoleList.forEach(function(item){
                        item['crud'] = 'R'
                    });                       
                }
            });

            $this.codes._menuRoleList = _.cloneDeep($this.codes.menuRoleList);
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
        //유효성 
      , valid(div){
            let $this = this;
            if($this.codes[div]  == null || $this.codes[div].length == 0){
                return false;
            }

            return true;
        }  
    },
    mounted() {
        let $this = this;
        $this.init();
    }   
}
</script>