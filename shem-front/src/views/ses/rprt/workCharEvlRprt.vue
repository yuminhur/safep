<template>
    <div class="w1800 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과 리포트</div>
        <br><br>
        <!-- 검색조건 영역 -->
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행 연도</span><br>
                    <Dropdown v-model="params.srvyEnfcYy" :options="codeList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">설문 명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="params.srvyNm" placeholder="" />
                </li>
                <li>
                    <span class="dot_text">부서 명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="params.orgId" placeholder="" />
                    <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                </li>
                <li>
                    <span class="dot_text">성명</span><br>         
                    <InputText class="p-inputtext-sm" type="text" v-model="params.empNm" placeholder="" />       
                </li>
                <li>
                    <span class="dot_text">사번</span><br>     
                    <InputText class="p-inputtext-sm" type="text" v-model="params.empNo" placeholder="" />              
                </li>
            </ul>
            <a class="btn_next_m" v-on:click="searchWorkCharRprtList()">검색</a>
        </div>    
        <!-- 리스트 영역 --> 
        <div class="border_box">
            <DataTable 
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="params.rowCount"
            :rowsPerPageOptions="[params.rowCount,10,15]" 
            responsiveLayout="scroll"
            
            :value="rprtData.rprtList"
            :lazy="true" 
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPage($event)"
            v-model:selection="rprtData.selectedCustomers" 
            :selectAll="rprtData.selectAll"
            @select-all-change="onSelectAllChange"
            @row-select="onRowSelect"
            @row-unselect="onRowUnselect"
            :rowHover="true" 
            :resizableColumns="true" 
            >   
                <!-- 엑셀 다운로드 -->
                <template #header>
                    <div style="text-align: right">
                        <Button label="Exel download" v-on:click="downExcel"></Button>
                    </div>
                </template>
                <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header = "설문 정보"   :colspan = "2" />
                        <Column header = "인사 정보"   :colspan = "8" />
                        <Column header = "불안전 행동" :colspan = "5" />
                        <Column header = "안전 행동"   :colspan = "5" />
                        <Column header = "기타"        :colspan = "5" />
                    </Row>
                    <Row>
                        <Column v-for="col of colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" ></Column>
                        <Column header = "분석표"/>
                    </Row>
                </ColumnGroup> 
                <!-- 리스트 -->
                <Column v-for="col of colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                <Column field="result" header="분석표 보기">
                    <template #body="{data}">
                        <Button type="button" label="보기" class="p-button-primary" v-on:click="openAnal(data)" ></Button>
                    </template>
                </Column>
            </DataTable>
        </div>  
    </div>
    <div>
        <WorkCharEvlAnal ref="workAnal"></WorkCharEvlAnal>
    </div>
    <OrgTree ref="orgTreePopup" @selectOrg="selectedOrgList"></OrgTree>
</template>
<script>
 
import InputText   from 'primevue/inputtext'
import Dropdown    from 'primevue/dropdown'
import DataTable   from 'primevue/datatable'
import Column      from 'primevue/column'
import ColumnGroup from 'primevue/columngroup'
import Row         from 'primevue/row'
import Button      from 'primevue/button'
import OrgTree     from '@/components/orgTree.vue'
import baseMixins  from '@/views/mixins/baseMixins.vue'
import {WebUtil  } from '@/utils/webUtil.js'

import WorkCharEvlAnal   from '@/views/ses/srvy/workCharEvlAnal.vue'

export default {
    mixins : [baseMixins],
    components: {
        InputText
      , Dropdown
      , DataTable
      , Column
      , ColumnGroup
      , Row
      , Button
      , OrgTree
      , WorkCharEvlAnal
    },
    data() {
        return {            
            params : {
                paging          : 'Y'
              , rowCount        : 5
              , currentIndex    : 0
              , totalCount      : 0
              , userId          : '' //사용자 ID
              , srvyEnfcYy      : '' //시행 연도  
              , srvyEnfcYyPerFr : '' //시행 연도 기간 FR
              , srvyEnfcYyPerTo : '' //시행 연도 기간 TO
              , srvyNm          : '' //설문 명
              , orgId           : '' //부서 명
              , empNm           : '' //사원 이름
              , empNo           : '' //사원 번호
            },
            codeList: {
                srvyEnfcYyList : [] //설문 시행 년
            },
            rprtData: {
                rprtList : []
            }
          , selectedCustomers: null
          , selectAll: false
          , colModels :''
        }
    },
    methods: {
        init: function()
        {
            let $this = this;

            $this.initGrid();
            $this.initData();
            $this.searchWorkCharRprtList();
        },
        initData: function()
        {
            let $this = this;
            $this.initCdList();
        },
        initCdList: function()
        {
            let $this = this;
            $this.getCurYrList(5,$this.codeList.srvyEnfcYyList);    
        },
        initGrid: function(){
            let $this = this;
            $this.colModels  = 
            ([
                {field: "srvyEnfcYy"         , header: "시행 연도"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srvyNm"             , header: "설문 명"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId1"         , header: "실(공장)"       , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId2"         , header: "담당"           , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId3"         , header: "팀"             , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "orgId"              , header: "소속(파트)"     , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "empNm"              , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "empNo"              , header: "사번"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobDivCd"           , header: "직무 구분"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "cnsvPer"            , header: "근속 기간"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "obsrVal"            , header: "준수"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "habiVal"            , header: "습관"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "attnVal"            , header: "주의력"         , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeKnowVal"        , header: "안전 지식"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeBhvrAvgValGrad" , header: "평균/등급"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "mstkVal"            , header: "실수"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "ofnsVal"            , header: "위반"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "mtalConfVal"        , header: "심적 갈등"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "hlthPrblVal"        , header: "건강 문제"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "iscrBhvrAvgValGrad" , header: "평균/등급"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "brkBhvrVal"         , header: "이탈 행동"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeKnlgValGrad"    , header: "안전 소양/등급" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "acdtExprDgrVal"     , header: "사고 경험 정도" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srvyNo"             , header: "설문 번호"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"         , header: "대상 자 ID"     , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srvyRd"             , header: "설문 회차"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "iscrBhvrAvgVal"     , header: "평균 값"        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "levelNm"            , header: "직급 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "titleNm"            , header: "직책 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "pstnNm "            , header: "직위 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "age"                , header: "나이"	        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "sex"                , header: "성별"	        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeBhvrAvgVal"     , header: "평균 값"        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeBhvrAvgGrad"    , header: "평균 등급"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "iscrBhvrAvgGrad"    , header: "평균 등급"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeKnlgVal"        , header: "안전 소양 값"	, hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeKnlgGrad"       , header: "안전 소양 등급" , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
            ])
        },
        //리포트 리스트 조회  
        searchWorkCharRprtList: function()
        {
            let $this = this;

            let params = _.extend({}, $this.params);
            
            $this.rprtData.rprtList = [];

            $this.doPost("/ses/rprt/workCharEvlRprt/searchWorkCharRprtList.ss", params).then(function(response)
            { 
                if( response.data.rtnCd =='ECOM028' )
                {
                    $this.alert(response.data.rtnMsg);
                }
                else if( response.data.rtnData.workCharRprtList != null)
                { 
                    $this.rprtData.rprtList=response.data.rtnData.workCharRprtList;
                    $this.params.totalCount = response.data.totalCount;
                }
            });
        },
        //분석표 팝업
        openAnal: function(data)
        {
            let $this = this;       
            WebUtil.setStorageData('openAnalInfo',
            {
                srvyNo     : data.srvyNo
              , srvyRd     : data.srvyRd
              , trgtUserId : data.trgtUserId
            });
            $this.$refs.workAnal.openPopup();
        },
        //엑셀다운로드
        downExcel: function() 
        {
            let $this  = this;
            let params = _.extend({}, $this.params);
            this.doDownExcel('/ses/rprt/workCharEvlRprt/searchWorkCharRprtList/excel.ss', params, 'workCharEvlRprt.xls');
        },
    //    calculateCustomerTotal: function(phclEvmtVal) {
    //         let total = 0;
    //         let $this = this;
    //         if ($this.workCharRprtList) {
    //             _.forEach(function($this.workCharRprtList, list){

    //             })
    //             for (let workCharRprtList of this.$this.workCharRprtList) {
    //                 if (workCharRprtList.phclEvmtVal === phclEvmtVal) {
    //                     total++;
    //                 }
    //             }
    //         }

    //         return total;
    //     },
        selectedOrgList: function(data) {
            console.log(data);
        },
        onPage(event) {
            console.log(event);
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList();
        },
        onSort(event) {
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList();
        },
        onSelectAllChange(event) {
            const selectAll = event.checked;

            // if (selectAll) {
            //     this.customerService.getCustomers().then(data => {
            //         this.selectAll = true;
            //         this.selectedCustomers = data.customers;
            //     });
            // }
            // else {
            //     this.selectAll = false;
            //     this.selectedCustomers = [];
            // }
        },
        onRowSelect() {
            console.log( this.rprtData.selectAll );
            this.rprtData.selectAll = this.rprtData.selectedCustomers.length === this.rprtData.totalRecords

        },
        onRowUnselect() {
            this.rprtData.selectAll = false;
        }
        // openOrgTree: function() {
        //     this.$refs.orgTreePopup.openPopup();
        // },
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>