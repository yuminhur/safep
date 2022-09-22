<template>
    <div class="wrap">
        <div class="wrap_cont" >
            <div class="border_box" style="width:98%">
                <div class="tit_d">평가 실시 이력 및 현황</div>
                <div class="wrap_chart" style="height: calc(100vh - 143px)">
                    <DataTable 
                    ref="dt"
                    dataKey="id"
                    :paginator="true"
                    v-model:rows="paging.rowCount"
                    :rowsPerPageOptions="paging.rowsPerPageOptions" 
                    responsiveLayout="scroll"
                    v-model:first="params.first"
                    
                    :value="codes.evlExecStatList"
                    :scrollable="true"
                    scrollHeight="flex"
                    :lazy="true" 
                    :totalRecords="params.totalCount"
                    :loading="params.loading"
                    @page="onPage($event)"
                    v-model:expandedRows="expandedRows"
                    @rowExpand="onRowExpand"
                    @rowCollapse="onRowCollapse"
                    :rowHover="true" 
                    :resizableColumns="true" 
                    >     <template #header>
                            <div style="overflow: hidden;">
                                <div class="excel_btn">
                                    <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                                </div>
                                <div class="search_area">
                                    <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal"  v-on:change="selectSrvyDivCd"/>
                                    <Dropdown v-model="params.srvyNo" :options="codes.filterSrvyNmList" optionLabel="srvyNm"  optionValue="srvyNo"  v-on:change="selectSrvyNo"/>
                                    <Button label="검색" class="p-button-sm" v-on:click="btnSearch(true)"></Button>
                                </div>
                            </div>
                        </template>
                        <!-- 헤더 -->
                        <ColumnGroup type="header">
                            <Row>
                                <Column header="설문정보" colspan="2"/>
                                <Column header="참여정보" colspan="3"/>
                                <Column header="알림정보" colspan="4"/>
                            </Row>
                            <Row>
                                <Column header="설문 명"   style="width:15%"/>
                                <Column header="남은 일자" style="width:12%"/>
                                <Column header="실시자"    style="width:12%"/>
                                <Column header="미실시자 " style="width:12%"/>
                                <Column header="참여율(%)" style="width:11%"/>
                                <Column header="알림 유형" style="width:12%"/>
                                <Column header="전송 일자" style="width:12%"/>
                                <Column header="전송자"    colspan ="2" style="width:14%"/>
                            </Row>
                        </ColumnGroup> 
                        <!-- 리스트 -->
                        <Column v-for="col of colModels" :key="col.field" :field="col.field" :bodyStyle="col.bodyStyle"></Column>
                        <Column  field="result"  bodyStyle="width:2%" :expander="true">
                            <template  #body="{data}">
                                <a>펼치기</a>
                            </template>
                        </Column>

                        <template #expansion="data" >
                            <div class="orders-subtable">
                                <DataTable :value="data" responsiveLayout="scroll">
                                    <ColumnGroup type="header">
                                        <Row>
                                            <Column header="설문정보" colspan="2"/>
                                            <Column header="참여정보" colspan="3"/>
                                            <Column header="알림정보" colspan="4"/>
                                        </Row>
                                        <Row>
                                            <Column header="설문 명"   style="width:15%"/>
                                            <Column header="남은 일자" style="width:12%"/>
                                            <Column header="실시자"    style="width:12%"/>
                                            <Column header="미실시자 " style="width:12%"/>
                                            <Column header="참여율(%)" style="width:11%"/>
                                            <Column header="알림 유형" style="width:12%"/>
                                            <Column header="전송 일자" style="width:12%"/>
                                            <Column header="전송자"    colspan ="2" style="width:14%"/>
                                        </Row>
                                    </ColumnGroup> 
                                    <!-- 리스트 -->
                                    <Column v-for="col of colModels" :key="col.field" :field="col.field" :bodyStyle="col.bodyStyle"></Column>
                                    <Column :expander="true" field="result"  bodyStyle="width:2%" >
                                        <template  #body="{data}">
                                            <a>펼치기</a>
                                        </template>
                                    </Column>
                                </DataTable>
                            </div>
                        </template>

                        <template #empty>
                            <div class="nodata_alret">{{paging.noData}}</div>
                        </template>

                    </DataTable>
                </div>  
            </div>
        </div>
    </div>
</template>
<script> 

import baseMixins      from '@/views/mixins/baseMixins.vue'
import Dropdown        from 'primevue/dropdown'
import DataTable       from 'primevue/datatable'
import Column          from 'primevue/column'
import ColumnGroup     from 'primevue/columngroup'
import Row             from 'primevue/row'
import Button          from 'primevue/button'
import { DateUtil }     from '@/utils/dateUtil.js';


export default {
    mixins : [baseMixins],
    components: {
    Dropdown
  , DataTable
  , Column
  , ColumnGroup
  , Row
  , Button
},
    data() {
        return {            
            params : {
                paging          : 'Y'
              , currentIndex    : 0
              , totalCount      : 0
              , first           : 0
              , srvyDivCd       : '' //설문_구분_코드
              , srvyNo          : '' //설문_번호
              , srvyNm          : '' //설문_명
              , todayDt         : '' //오늘_날짜
            },
            codes: {
                evlExecStatList   : [] //평가_실시_현황_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , srvyNmList        : [] //설문_명_리스트
              , filterSrvyNmList  : [] //설문_명_필터_리스트
              , expandedRows      : []

            }
          , colModels :''
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initData();
            $this.initGrid()
            $this.initCodeList();
            $this.searchEvlExecStat();
        }
      , initData: function()
        {
            let $this = this;
        }
      , onRowExpand(){
            let $this = this;
            $this.codes.expandedRows = $this.codes.evlExecStatList;
        }
      , onRowCollapse(){
            let $this = this;
            console.log($this.codes.expandedRows)
        }
      , initCodeList: function()
        {
            let $this = this;
            $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList, null, 'Y');
            $this.searchSrvyNm();
        }
        //평가실시현황 조회
      , searchEvlExecStat(){
            let $this = this;

            let params = _.extend({}, $this.params, $this.paging);
            $this.doPost("/ses/stnd/evlExecStat/searchEvlExecStat.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' ){
                    $this.codes.evlExecStatList = response.data.rtnData.evlExecStatLsit;
                    $this.params.totalCount     = response.data.totalCount;
                }
                else{
                    $this.params.totalCount = 0;
                }
            });
        }
      , initGrid: function(){
            let $this = this;
            $this.colModels  = 
            ([
                {field: "srvyNm"      , header: "설문명"    , hidden : false ,  sortable: true , bodyStyle: {'width':'15%'} },
                {field: "remdProd"    , header: "남은 일자" , hidden : false ,  sortable: true , bodyStyle: {'width':'12%'} },
                {field: "cplUserCnt"  , header: "실시자"    , hidden : false ,  sortable: true , bodyStyle: {'width':'12%'} },
                {field: "icplUserCnt" , header: "미실시자"  , hidden : false ,  sortable: true , bodyStyle: {'width':'12%'} },
                {field: "cplPer"      , header: "참여율"    , hidden : false ,  sortable: true , bodyStyle: {'width':'11%'} }, 
                {field: "notiTypeCd"  , header: "알림 유형" , hidden : false ,  sortable: true , bodyStyle: {'width':'12%'} },   
                {field: "sendDt"      , header: "전송 일자"	, hidden : false ,  sortable: true , bodyStyle: {'width':'12%'} }, 
                {field: "sendUserId"  , header: "전송자ID"	, hidden : false ,  sortable: true , bodyStyle: {'width':'12%'} }, 
            ]);
        }    
        //설문구분코드 선택
      , selectSrvyDivCd(){
            let $this = this;
            $this.filterSrvyNm();
        }
        //설문명 선택
      , selectSrvyNo(){
            let $this = this;
            //설문_구분_역선택
            let _srvyDivCd = $this.codes.srvyNmList.filter(item=> item.srvyNo == $this.params.srvyNo);
            $this.params.srvyDivCd = _srvyDivCd[0].srvyDivCd
        } 
        //설문명 검색
      , async searchSrvyNm(){
            let $this  = this;
            const params =  {  srvyDivCd  : $this.params.srvyDivCd }; //설문_구분_코드
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' ){

                    $this.codes.srvyNmList.push({srvyNm: '전체', srvyNo: '', srvyDivCd: ''});
                    response.data.rtnData.srvyNmList.forEach(item => $this.codes.srvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}))
                    
                    $this.codes.filterSrvyNmList.push({srvyNm: '전체', srvyNo: '', srvyDivCd: ''});
                    response.data.rtnData.srvyNmList.forEach(item => $this.codes.filterSrvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}))
                }
                else{
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        }
        //설문명 필터
      , filterSrvyNm(){
            let $this = this;
            $this.codes.filterSrvyNmList = $this.codes.srvyNmList.filter(item => item.srvyDivCd == $this.params.srvyDivCd || item.srvyNo == '');
            $this.params.srvyNo = $this.codes.filterSrvyNmList[0].srvyNo;
        }
      , downExcel: function() 
        {
            let $this  = this;

            if($this.valid()==false)
            {
                return false;
            }
        },
    } 
  , mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>