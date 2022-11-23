<template>
    <div class="w1800 center">
        <div class="box_wrap">
            <div class="left">
                <div class="border_box" style="margin-bottom:13px;">
                    <div class="tit_d">사용자 역할 관리</div>
                    <ul class="input_lg qusttypemng">
                        <li>
                            <span class="dot_text">소속</span>
                            <InputText style="width:165px;margin-right:10px;" class="p-inputtext-sm" type="text" v-model="params.orgNm"  placeholder="소속 명" v-on:keyup.enter="searchUserBaseList()"  />
                        </li>
                        <li>
                            <span class="dot_text">사용자 명</span>
                            <InputText style="width:165px" class="p-inputtext-sm" type="text" v-model="params.userNm" placeholder="사용자 명" v-on:keyup.enter="searchUserBaseList()"  />
                        </li>  
                        <li>
                            <a v-on:click="searchUserBaseList()">검색</a>
                        </li>
                    </ul>
                </div>
                <div class="border_box">
                    <div class="header_btns" style="text-align:right">
                        <a class="table_icons" v-on:click="addRow()"><i class="pi pi-plus"></i></a>
                    </div>
                    <div class="list_area">
                        <DataTable 
                        :paginator="true"
                        v-model:rows="paging.rowCount"
                        :rowsPerPageOptions="paging.rowsPerPageOptions" 
                        v-model:first="params.firstBase"
                        :totalRecords="params.totalCountBase"
                        @page="onPageBase($event)"
                        :lazy="true" 

                        :value="codes.userBaseList"
                        responsiveLayout="scroll"
                        scrollHeight="flex"
                        :rowHover="true" 
                        :resizableColumns="true" 
                        v-model:selection="codes.selectUserData"
                        >   
                            <Column selectionMode="multiple" headerStyle="width: 3em" />
                            <Column field="orgNm"   header="소속"  style="width:60%; text-align:left"/>
                            <Column field="userNm"  header="성명"  style="width:20%; text-align:center" />
                            <Column field="title"   header="직급"  style="width:10%; text-align:center"  />
                            <Column field="userId"  header="ID"    style="width:10%; text-align:left"  />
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
                        <Dropdown v-model="params.roleCd" :options="codes.roleCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="searchUserRoleList(true)"/>
                </div>
                <div class="line"></div>
                <div class="header_btns" style="text-align:right;margin-top:10px;">
                    <a class="table_icons" v-on:click="delRow()"><i class="pi pi-minus"></i></a>
                </div>
                <div class="list_area_r">
                    <DataTable
                    :paginator="true"
                    v-model:rows="paging.rowCount"
                    :rowsPerPageOptions="paging.rowsPerPageOptions" 
                    v-model:first="params.firstRole"
                    :totalRecords="params.totalCountRole"
                    @page="onPageRole($event)"
                    :lazy="true" 

                    :value="codes.userRoleList"
                    responsiveLayout="scroll"
                    scrollHeight="flex"
                    :rowHover="true" 
                    :resizableColumns="true" 
                    v-model:selection="codes.selectRoleData"
                    >   
                        <Column selectionMode="multiple" headerStyle="width: 3em" />
                        <Column field="orgNm"   header="소속"  style="width:60%; text-align:left"/>
                        <Column field="userNm"  header="성명"  style="width:20%; text-align:center" />
                        <Column field="title"   header="직급"  style="width:10%; text-align:center"  />
                        <Column field="userId"  header="ID"    style="width:10%; text-align:left"  />
                        <template #empty> 
                            <div>{{paging.noData}}</div>
                        </template>
                    </DataTable>
                </div>
                <div class="center">
                    <a hef="#" class="btn_save" @click="saveUserRoleList()">저장</a>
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
import Row              from 'primevue/row'

export default {
    components: {
        InputText
      , Dropdown
      , DataTable
      , Column
      , Row
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: { 
                paging          : 'Y'
              , currentIndexBase: 0
              , totalCountBase  : 0
              , firstBase       : 0
              , currentIndexRole: 0
              , totalCountRole  : 0
              , firstRole       : 0
              , userNm          : '' //사용자_명
              , orgNm           : '' //소속_명  
              , roleCd          : '' //역할_코드
            }    
          , codes : { 
                userBaseList    : [] //사용자_기본_목록
              , userRoleList    : [] //사용자_역할_목록
              , roleCdList      : [] //역할_코드_목록
              , selectUserData  : [] //선택_사용자_데이터
              , selectRoleData  : [] //선택_역할_데이터
              , deleteList      : [] //삭제_목록
          }      
        }            
    },
    methods: {
        init(){
            let $this = this;
            $this.initCodesList();
        }
      , initCodesList(){
            let $this = this;
            $this.searchUserBaseList(); //사용자_기본_목록
            $this.searchRoleCdList();   //역할_코드_목록            
        }
        //사용자기본목록 조회
      , searchUserBaseList(isSearch){
            let $this = this;
            if (isSearch)
            {
                $this.params.currentIndexBase = 0;
                $this.params.firstBase        = 0;
                $this.codes.userBaseList = [];
                $this.codes.selectBaseData= [];
            }
            let params = {  paging            : $this.params.paging          
                          , currentIndex      : $this.params.currentIndexBase
                          , rowCount          : this.paging.rowCount
                          , totalCount        : $this.params.totalCountBase  
                          , firstBase         : $this.params.firstBase       
                          , userNm            : $this.params.userNm          
                          , orgNm             : $this.params.orgNm           
                          , roleCd            : $this.params.roleCd       
            }
            $this.doPost("/sys/stnd/userRoleMng/searchUserBaseList.sm",params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.codes.userBaseList = response.data.rtnData.resultList;
                    $this.codes.userBaseList.forEach(function(item){
                        item['crud'] = 'C';
                    });
                    $this.params.totalCountBase     = response.data.totalCount;
                }
                else {
                    $this.params.totalCountBase     = 0;
                }
            });
        }  
        //사용자역할목록 조회
      , async searchUserRoleList(isSearch){
            let $this = this;
            if ( isSearch ) 
            {
                $this.params.currentIndexRole = 0;
                $this.params.firstRole        = 0;
                $this.codes.userRoleList = [];
                $this.codes.selectRoleData= [];
            }
            let params = {  paging            : $this.params.paging          
                          , currentIndex      : $this.params.currentIndexRole
                          , rowCount          : this.paging.rowCount
                          , totalCount        : $this.params.totalCountRole  
                          , firstBase         : $this.params.firstRole       
                          , userNm            : $this.params.userNm          
                          , orgNm             : $this.params.orgNm           
                          , roleCd            : $this.params.roleCd       
            }
            await $this.doPost("/sys/stnd/userRoleMng/searchUserRoleList.sm", params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.codes.userRoleList = response.data.rtnData.resultList;
                    $this.codes.userRoleList.forEach(function(item){
                        item['crud'] = 'R'
                    });
                    $this.params.totalCountRole     = response.data.totalCount;                       
                }
                else {
                    $this.params.totalCountRole     = 0;
                }
            });
        }
        //역할코드목록 조회
      , searchRoleCdList(){
            let $this = this;
            $this.doPost("/sys/stnd/userRoleMng/searchRoleCdList.sm", $this.params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.codes.roleCdList = response.data.rtnData.resultList;
                }
            });
        }  
        //사용자 추가
      , addRow(){
            let $this = this;
            if(!$this.valid('selectUserData')){
                return false;
            }
            if($this.params.roleCd == ''){
                $this.alert('역할을 선택해주세요');
                return false;
            }
            $this.codes.selectUserData.forEach(function(item){
                if($this.codes.userRoleList.length == null || $this.codes.userRoleList.length == 0){

                    $this.codes.userRoleList.push(item);   
                }else{
                    if($this.codes.userRoleList.findIndex(roleList => item.userId == roleList.userId) == -1){
                        if($this.codes.userRoleList.length == $this.paging.rowCount)
                        {
                            $this.paging.rowCount = $this.paging.rowCount+1
                        }
                        $this.codes.userRoleList.push(item);     
                    }
                }
            });
            $this.codes.selectUserData = [];
        }
        //사용자 제거
      , delRow(){
            let $this = this;

            if(!$this.valid('selectRoleData')){
                return false;
            }
            let reverseList = [...$this.codes.selectRoleData].reverse()
            reverseList.forEach(function(item){
                let fidx = $this.codes.userRoleList.findIndex(idxItem => item.userId == idxItem.userId)
                if(fidx !== -1){

                    let fidxDelete = $this.codes.deleteList.findIndex(deleteItem => deleteItem.userId == item.userId)
                    if(fidxDelete == -1 && item.crud !== 'C'){
                        item.crud = 'D';
                        $this.codes.deleteList.push(item);
                    }
                }
                $this.codes.userRoleList.splice(fidx, 1);
            });
            $this.codes.selectRoleData = [];
        } 
        //저장
      , saveUserRoleList(){ 
            let $this = this;
            
            if($this.params.roleCd == ''){
                $this.alert('역할을 선택해주세요');
                return false;
            }
            if($this.valid('userRoleList') == false && $this.valid('deleteList') ==false){
                $this.alert('저장 데이터가 없습니다')
                return false;
            }
            let insertList = $this.codes.userRoleList.filter(item => item.crud =='C');
            insertList = insertList.concat($this.codes.deleteList);

            if(!insertList.some(item => item.crud == 'C' || item.crud == 'D')){
                $this.alert('변경 데이터가 없습니다');
                return false
            }

            let params = {  'roleCd'     : $this.params.roleCd
                          , 'insertList' : insertList  }
            $this.doPost("/sys/stnd/userRoleMng/saveUserRoleList.sm", params).then(function(response){
                if(response.data.rtnCd == '00'){
                    $this.alert('저장 완료되었습니다');
                    $this.codes.deleteList = [];
                    $this.searchUserRoleList(true);
                }else{
                    $this.alert(response.data.rtnMsg);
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
      , onPageBase(event) {
            this.params.currentIndexBase = event.page;
            this.searchUserBaseList(false);
        }
      , onPageRole(event) {
            this.params.currentIndexRole = event.page;
            this.searchUserRoleList(false);
        }
    },
    mounted() {
        let $this = this;
        $this.init();
    }   
}
</script>