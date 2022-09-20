<template>
        <!-- 검색 영역 -->
        <ul class="search_list">
            <li>
                <span class="dot_text">소속</span><br>
                <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.unitFullName" placeholder="소속" v-on:keyup.enter="searchRsltSrchAuth(true)"/>
                <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
            </li>
            <li>
                <span class="dot_text">성명</span><br>
                <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.displayName" placeholder="성명" v-on:keyup.enter="searchRsltSrchAuth(true)"/>
            </li>
            <li>
                <span class="dot_text">ID</span><br>
                <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.socialPerId" placeholder="ID" v-on:keyup.enter="searchRsltSrchAuth(true)"/>
            </li>
            <li>
                <Button label="검색" class="authority_btn p-button-sm" v-on:click="searchRsltSrchAuth(true)" />
            </li>
        </ul>
        <div class="line"></div>

        <!-- 조회목록 -->
        <DataTable  
            class="p-datatable-sm"  
            dataKey="id"
            :value="srch.rsltList"
            v-model:first="params.first"
            v-model:rows="paging.rowCount"
            :lazy="true" 
            :rowHover="true" 
            :paginator="true"
            :rowsPerPageOptions="paging.rowsPerPageOptions" 
            @page="onPage($event)"
            responsiveLayout="scroll">    
            <template #header>
                <span class="authority_list_tit">조회목록</span>
                <div style="text-align:right">
                    <Button icon="pi pi-plus" class="table_icons_s" v-on:click="plusBtn('List',null)"></Button>
                </div>
            </template>
            <ColumnGroup type="header">
                <Row>
                    <Column style="width:6%">
                        <template #header>
                            <Checkbox :binary="true" value="N" trueValue="Y" falseValue="N" v-model="srch.checkAll" v-on:change="checkAll('srch')" />
                        </template>
                    </Column>
                    <Column header="소속" />
                    <Column header="성명" style="width:16%" />
                    <Column header="ID"   style="width:12%" />
                    <Column header=""     style="width:6%"/>
                </Row>
            </ColumnGroup>
            <Column>
                <template #body={data}>
                    <Checkbox :binary="true" value="N"  trueValue="Y" falseValue="N" v-model="data.checkYn" v-on:change="checkBoxSelect('srch')"/>
                </template>
            </Column>
            <Column field="unitFullName" style="text-align:left;"></Column>
            <Column field="displayName"  style="width:16%" ></Column>
            <Column field="socialPerId"  style="width:12%" ></Column>
            <Column style="width:6%">
                <template #body={data}>
                    <Button icon="pi pi-plus" class="table_icons_s" v-on:click="plusBtn('one',data)"></Button>
                </template>
            </Column>
        </DataTable>
        <div class="line"></div>

        <!-- 저장목록 -->
        <DataTable  
            class="p-datatable-sm"  
            dataKey="id2"
            responsiveLayout="scroll"
            :value="insrt.rsltList"
            :rowHover="true" 
        >   
            <template #header>
                <span class="authority_list_tit"> 저장목록</span>
                <div style="text-align:right;">
                    <Button  icon="pi pi-minus" class="table_icons_s" style="background-color: #F5F5F5;" v-on:click="miusBtn('List', null)"></Button>
                </div>
            </template>
            <ColumnGroup type="header">
                <Row>
                    <Column style="width:6%">
                        <template #header>
                            <Checkbox :binary="true" value="N" trueValue="Y" falseValue="N" v-model="insrt.checkAll" v-on:change="checkAll('insrt')" />
                        </template>
                    </Column>
                    <Column header="소속" />
                    <Column header="성명" style="width:16%"/>
                    <Column header="ID"   style="width:12%"/>
                    <Column header=""     style="width:6%"/>
                </Row>
            </ColumnGroup>
            <Column field="result">
                <template #body="{data}">
                    <Checkbox :binary="true" value="N"  trueValue="Y" falseValue="N" v-model="data.checkYn" v-on:change="checkBoxSelect('insrt')"/>
                </template>
            </Column>  
            <Column field="unitFullName" style="text-align:left;"></Column>
            <Column field="displayName"  style="width:16%" ></Column>
            <Column field="socialPerId"  style="width:12%" ></Column>
            <Column style="width:6%">
                <template #body={data}>
                    <Button icon="pi pi-minus" class="table_icons_s" :value="data" v-on:click="miusBtn('one', data)"></Button>
                </template>
            </Column>
        </DataTable>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil} from '@/utils/webUtil.js'
import InputText     from 'primevue/inputtext' 
import Button        from 'primevue/button'
import DataTable     from 'primevue/datatable'
import ColumnGroup   from 'primevue/columngroup'
import Column        from 'primevue/column'
import Row           from 'primevue/row'
import Checkbox      from 'primevue/checkbox'
import { SessionUtil } from '@/utils/sessionUtil'


export default 
{
    mixins : [baseMixins]
  , props  : {
        'trgtType': {
            type     : String
          , default  : 'srch'
          , required : true
        }
    }    
  , components: {
        InputText
      , Button 
      , DataTable
      , ColumnGroup
      , Column
      , Row
      , Checkbox
  }           
  , data   (){
        return{
            params: {    
                paging       : 'Y'
              , currentIndex : 0
              , totalCopunt  : 0
              , first        : 0
              , unitFullName : '' //소속
              , displayName  : '' //성명
              , socialPerId  : '' //ID
              , trgtType     : ''
            }
          , codes : {
           }  
          , srch  : {
                rsltList     : []  //조회_목록
              , checkAll     : 'N' //조회목록_전체선택
              , selectData   : []  //선택_데이터
          }
          , insrt  : {
                rsltList     : []  //저장_목록
              , checkAll     : 'N' //저장목록_전체선택
              , selectData   : []  //선택_데이터
          }
        }
    }
  , methods: {
        init(){
            let $this = this;
            $this.initData();
        }
      , initData(){
            let $this = this;
        
      }
      , initCodes(){

      }
      , searchRsltSrchAuth(isSearch){
            let $this = this;    
            
            let srvyInfo = SessionUtil.getStorageData('rsltSrchAuthSrvyinfo');
            $this.params.srvyDivCd = srvyInfo.srvyDivCd;
            $this.params.srvyNo    = srvyInfo.srvyNo;
            
            $this.codes.srchRsltList = [];

            if ( isSearch ) 
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            let params = _.extend({}, $this.paging, $this.params);
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthDetlList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.srch.rsltList      = response.data.rtnData.rsltSrchAuthList;
                    $this.params.totalCount  = response.data.totalCount;

                    $this.srch.rsltList.forEach(function(item){
                        item['checkYn'] = 'N';
                    })
                }
                else
                {
                    $this.params.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        }
        //체크박스_개별선택
      , checkBoxSelect(div)
       {
        let $this = this;
        //전체선택 해지 기능
        // let checkYnCnt = $this[div].rsltList.filter(item => item.checkYn == 'N');
        
        // if(checkYnCnt.length == 0){
        //     $this[div].checkAll = 'Y'
        // }else{
        //     $this[div].checkAll = 'N'
        //}
       }
        //체크박스_전체선택
      , checkAll(div) 
        {
            let $this = this;
            if($this[div].checkAll == 'Y') {
                $this[div].rsltList.forEach(item => item.checkYn = 'Y');
            } else {
                $this[div].rsltList.forEach(item => item.checkYn = 'N');
            }
        }
      , plusBtn(div,data){
            let $this = this;

            if(div=='one'){
                $this.srch.selectData = [];
                $this.srch.selectData.push(_.cloneDeep(data));
            }else{
                let selectData        = [...new Set([...$this.insrt.rsltList, ...$this.srch.rsltList.filter(item => item.checkYn == 'Y')])];
                $this.srch.selectData =  _.cloneDeep(selectData);
                //$this.srch.checkAll   = 'N'
            }
            console.log($this.srch.selectData);

            $this.srch.selectData.forEach(function(item){
                item.checkYn ='N';    
                if(_.findIndex($this.insrt.rsltList, item) == -1){
                    $this.insrt.rsltList.push(item);
                }
            });

            //체크해지
            if(div != 'one'){
                $this.srch.checkAll   = 'N'
            }
            $this.insrt.rsltList.forEach(function(insrtItem){
                $this.srch.rsltList.forEach(function(srchItem){ 
                    if(srchItem.socialPerId == insrtItem.socialPerId)
                    { srchItem.checkYn = 'N'}
                });
            });
        } 
      , miusBtn(div,data){
            let $this = this;

            if(div=='one'){
                $this.insrt.selectData = [];
                $this.insrt.selectData.push(_.cloneDeep(data));
                $this.insrt.rsltList[0].checkYn = 'N';
            }else{
                let selectData         = $this.insrt.rsltList.filter(item => item.checkYn == 'Y');
                $this.insrt.selectData =  _.cloneDeep(selectData);
                $this.insrt.checkAll   = 'N'
            }
            $this.insrt.selectData.forEach(function(item){
                
                let idx = _.findIndex($this.insrt.rsltList, item)
                $this.insrt.rsltList.splice(idx, 1);
            });
            if($this.insrt.rsltList.length==0){
                $this.insrt.checkAll   = 'N'
            }
        } 
        //insrt.rsltList 추가
      , rsltListAdd(){
            let $this = this;
            
            let rsltList = [...new Set([...$this.insrt.rsltList, ...$this.srch.rsltList.filter(item => item.checkYn == 'Y')])];

            $this.insrt.rsltList = _.cloneDeep(rsltList);
            $this.srch.checkAll  = 'N' ;
            $this.insrt.checkAll = 'N' ;
            $this.srch.rsltList.forEach(item => item.checkYn = 'N');
            $this.insrt.rsltList.forEach(item => item.checkYn = 'N');
        } 
        //더하기_개별
      , plusOne(data){
            let $this = this;
            if(data.checkYn == 'Y'){
                data.checkYn = 'N'
            }
            let selectData=[]
            selectData.push(data);
            let a = []
            a = [...new Set([...$this.insrt.rsltList, ...selectData])];
            $this.insrt.rsltList = _.cloneDeep(a);
            //$this.onEmit();
        }
      , onPage(event){
            this.params.currentIndex = event.page;
            this.searchRsltSrchAuth(false);
        }
      , onEmit(){
            let $this = this;
            this.$parent.rsltList($this.srvyInfo.saveYn);
            //$this.$emit("rsltList",$this.insrt.rsltList);
      }
    }
  , mounted(){
        let $this = this;
        $this.params.trgtType = this.trgtType;
        $this.init();
  } 
}

</script>