<template>
    <div class="w1800 center srvytrgtmg">
        <!-- 사용자 조회 영역-->
        <div class="border_box_n">
            <div class="tit_d">사용자 관리</div>
             <ul class="input_lg search_area_a">
                <li>
                    <span class="dot_text">소속</span>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.unitFullName" placeholder="소속" v-on:keyup.enter="searchUserList(true)" />
                </li>
                <li>
                    <span class="dot_text">성명</span>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.displayName"  placeholder="성명" v-on:keyup.enter="searchUserList(true)" />
                </li>
                <li>
                    <span class="dot_text">ID</span>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.socialPerId"  placeholder="ID" v-on:keyup.enter="searchUserList(true)" />
                </li>
                <li><a class="search_btn" v-on:click="searchUserList(true)">검색</a></li>
            </ul>
        </div>
        <div class="border_box" style="height:calc(100vh - 345px);overflow-y:auto;">
            <DataTable 
            ref         ="dt"
            dataKey     ="id"
            :paginator  ="true"
            v-model:rows="paging.rowCount"
            :rowsPerPageOptions=paging.rowsPerPageOptions
            responsiveLayout="scroll"
            v-model:first="params.first"
            :scrollable="true"
            scrollHeight="flex"

            :value="codes.userList"
            :lazy="true" 
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPage($event)"
            :rowHover="true" 
            :resizableColumns="true" 
            >   
                <ColumnGroup type="header">
                    <Row>
                        <Column header="소속"     style="width:39%"      />
                        <Column header="성명"     style="width:12.75%"   />
                        <Column header="직급"     style="width:12.7%"    />
                        <Column header="ID"       style="width:12.75%"   />
                        <Column header="공용 여부" style="width:9.80%"    />
                        <Column header="패스워드"  style="width:10.75%"   />
                    </Row>
                </ColumnGroup>
                <Column field="unitFullName"      style="text-align: left;   width:40%;" /> 
                <Column field="displayName"       style="text-align: center; width:13%;" /> 
                <Column field="titleName"         style="text-align: center; width:13%;" />
                <Column field="socialPerId"       style="text-align: left;   width:13%;" />
                <Column field="shareYn"           style="text-align: left;   width:10%;" />
                <Column style="width:10%; text-align:center; " >
                    <template #body="{data}" >
                        <Button type="button" label="동기화" class="p-button-primary" @click="pwInit(data)"></Button>
                    </template>
                </Column>
                <template #empty>
                    <div class="nodata_alret" style="background-color:#fff;margin-top:20px">{{paging.noData}}</div>
                </template>
            </DataTable>
        </div>
    </div>
</template>
<script>

import baseMixins  from '../../mixins/baseMixins.vue'
import InputText   from 'primevue/inputtext'             
import DataTable   from 'primevue/datatable'           
import Button      from 'primevue/button'       
import ColumnGroup from 'primevue/columngroup'
import Column      from 'primevue/column'                
import Row         from 'primevue/row'

export default{
    mixins     : [baseMixins],
    components : { InputText
                 , DataTable
                 , Button     
                 , ColumnGroup
                 , Column     
                 , Row       
    },
    data(){
        return{
            params:{
                paging        : "Y"
              , currentIndex  : 0
              , totalCount    : 0
              , first         : 0
              , unitFullName  : "" //사용자_부서
              , displayName   : "" //사용자_명
              , socialPerId   : "" //사용자_ID
            },
            codes :{
                userList      : [] //사용자_목록
            }
        }
    },
    methods   :{
        init()
        {
            let $this =  this;
            $this.searchUserList(true);
        },
        //사용자 조회
        searchUserList(isSearch)
        {
            let $this = this;
            $this.codes.userList = [];

            if( isSearch )
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }            
            let params = _.extend({}, $this.paging, $this.params);
            
            $this.doPost("/sys/stnd/userMng/searchUserList.sm", params).then(function(response)
            {
                if(response.data.rtnCd == "00")
                {
                    $this.codes.userList    = response.data.rtnData.resultList;
                    $this.params.totalCount = response.data.totalCount;
                }else
                {
                    $this.params.totalCount = 0;
                }
            });
        },
        //비밀번호동기화
        pwInit(data)
        {
            let $this = this;
            if(!confirm([data.displayName + "님의 "+ "비밀번호를 동기화 하시겠습니까?"])) {
                return false;
            }	
            let params = _.cloneDeep(data);
            $this.doPost("/sys/stnd/userMng/pwInit.sm", params).then(function(response){
                if(response.data.rtnCd == "00"){
                    $this.alert('비밀번호가 동기화되었습니다');
                }
            });
        },
        //페이징
        onPage(event){
            let $this = this;
            $this.params.currentIndex = event.page;
            $this.searchUserList(false);
        }
    },
    mounted(){
        this.init();
    }
}
</script>