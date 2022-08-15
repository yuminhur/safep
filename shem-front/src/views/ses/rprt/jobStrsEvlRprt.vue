<template>
    <div class="w1800 cont center">
        <div class="tit_a">직무 스트레스 평가 결과 리포트</div>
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
            :value="rprtData.rprtList"
            :lazy="true" 
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPage($event)"
            :selectAll="rprtData.selectAll"
            @select-all-change="onSelectAllChange"
            @row-select="onRowSelect"
            @row-unselect="onRowUnselect"
            :rowHover="true" 
            :resizableColumns="true"
            currentPageReportTemplate="Showing {first} to {last} of {totalRecords}"
            rowGroupMode="subheader" groupRowsBy="grObj"
            :rowsPerPageOptions="[5,10,20,50]" responsiveLayout="scroll"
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
                        <Column header = "점수" :colspan = "15" />
                        <!-- <Column header = "이탈행동"   :rowspan = "2" />
                        <Column header = "안전소양"   :rowspan = "2" />
                        <Column header = "사고경험"   :rowspan = "2" />
                        <Column header = "안전행동"   :colspan = "2" /> -->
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
                        <Button type="button" label="보기" class="p-button-primary" v-on:click="openAnal(data)"></Button>
                    </template>
                </Column>
               <template #groupfooter="{data}">
                    <td colspan="10" style="text-align: right">Total Customers</td>
                    <td style="width: 20%" >{{calculateCustomerTotal(data)}}</td>
                </template>
            </DataTable>
        </div>  
    </div>
    <!-- <OrgTree ref="orgTreePopup" @selectOrg="selectedOrgList"></OrgTree> -->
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
import {WebUtil}   from '@/utils/webUtil.js'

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
    },
    data() {
        return {            
            params : {
                paging          : 'Y'
              , rowCount        : 10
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
                rprtList : [],
            },
            upprOrgId1: [],
            selectedCustomers: null,
            selectAll: false,
            colModels :'',
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initGrid();
            $this.initData();
            $this.searchJobStrsRprtList();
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
                {field: "grObj"         , header: "그룹"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "srvyNm"        , header: "설문 명"     , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "srvyEnfcYy"    , header: "시행 연도"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "upprOrgId1"    , header: "실(공장)"    , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId2"    , header: "담당"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId3"    , header: "팀"          , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "orgId"         , header: "소속(파트)"  , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "empNm"         , header: "성명"        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "empNo"         , header: "사번"        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobDivCd"      , header: "직무 구분"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "cnsvPer"       , header: "근속 기간"	, hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "phclEvmtVal"   , header: "물리 환경"	, hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobRqstVal"    , header: "직무 요구"	, hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobUserperVal" , header: "직무 자율"	, hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "relConfVal"    , header: "관계 갈등"	, hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobUstbVal"    , header: "직무 불안정" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "cmpsIaptVal"   , header: "보상 부적절" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "grpSysVal"     , header: "조직 체계"	, hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobCltrVal"    , header: "직장 문화"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
             
          ])
        },  
        //리포트 리스트 조회  
        searchJobStrsRprtList: function()
        {
            let $this = this;

            let params = _.extend({}, $this.params);

            $this.rprtData.rprtList = [];

            $this.doPost("/ses/rprt/jobStrsEvlRprt/searchJobStrsRprtList.ss", params).then(function(response)
            { 
                if( response.data.rtnCd =='ECOM028' )
                {
                    $this.alert(response.data.rtnMsg);
                }
                else if( response.data.rtnData.jobStrsRprtList != null)
                { 
                    $this.rprtData.rprtList = response.data.rtnData.jobStrsRprtList;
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
            this.doDownExcel('/ses/rprt/jobStrsEvlRprt/searchJobStrsRprtList/excel.ss', params, 'jobStrsEvlRprt.xls');
        },
        // openOrgTree: function() {
        //     this.$refs.orgTreePopup.openPopup();
        // },
       calculateCustomerTotal: function(val) 
       {
            let $this = this;

            return  $this.upprOrgId1;
        },
        total: function(){
            let $this = this;
            
            _.forEach(($this.rprtData.rprtList), function(list){

            });
        },

        selectedOrgList: function(data) {
            console.log(data);
        },
        onPage(event) {
            console.log(event);
            this.params.currentIndex = event.page;
            this.searchJobStrsRprtList();
        },
        onSort(event) {
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList();
        },
        onSelectAllChange(event) {
            const selectAll = event.checked;

            if (selectAll) {
                this.customerService.getCustomers().then(data => {
                    this.selectAll = true;
                    this.selectedCustomers = data.customers;
                });
            }
            else {
                this.selectAll = false;
                this.selectedCustomers = [];
            }
        },
        onRowSelect() {
            this.rprtData.selectAll = this.rprtData.selectedCustomers.length === this.rprtData.totalRecords
        },
        onRowUnselect() {
            this.rprtData.selectAll = false;
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>