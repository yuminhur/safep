<template>
    <div class="wrap">
        <div class="wrap_cont">
            <div class="group_tree_wrap left">
                <div class="group_tree">
                    <OrgPersonTree
                        selection-mode="single"
                        @onNodeSelect="onNodeSelect">
                    </OrgPersonTree>
                </div>
            </div>
            <div class="w1600 border_box left">
                <div class="tit_d">직무스트레스 평가 리포트</div>
                <div class="wrap_chart" style="height: calc(100vh - 143px)">
                    <DataTable
                        ref="dt"
                        dataKey="id"
                        :paginator="true"
                        v-model:rows="paging.rowCount"
                        :rowsPerPageOptions="paging.rowsPerPageOptions" 
                        responsiveLayout="scroll"
                        v-model:first="params.first"
            
                        :value="rprtData.rprtList"
                        :scrollable="true"
                        scrollHeight="flex"
                        :lazy="true" 
                        :totalRecords="params.totalCount"
                        :loading="params.loading"
                        @page="onPage($event)"
                        v-model:selection="rprtData.selectedCustomers" 
                        :rowHover="true" 
                        :resizableColumns="true">
                        <!-- 엑셀 다운로드 -->
                        <template #header>
                            <div style="overflow: hidden;">
                                <div class="excel_btn">
                                    <span>정렬개수 : </span>
                                    <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                                </div>
                                <div class="search_area">
                                    <!-- 시행 연도 제거 -->
                                    <!-- <Dropdown v-model="params.srvyEnfcYy"     :options="codeList.srvyEnfcYyList"     optionLabel="cdNm"   optionValue="cdVal"  placeholder="시행년도" v-on:change="selectSrvyEnfcYy"/> -->
                                    <Dropdown v-model="params.srvyNo"         :options="codeList.srvyNmList"         optionLabel="srvyNm" optionValue="srvyNo" v-on:change="changeSrvyNm" />
                                    <Dropdown v-model="params.srvyPrcsStatCd" :options="codeList.srvyPrcsStatCdList" optionLabel="cdNm"   optionValue="cdVal"  v-on:change="changeSrvyStatCd"/>
                                    <Button label="검색" class="p-button-sm" v-on:click="btnSearch"></Button>
                                </div>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column header="인사정보" :colspan="5" style="width:35%" :rowspan="2"/>
                                <Column header="설문회차" :rowspan="2" style="width:5%"/>
                                <Column header="점수"     :colspan="8" style="width:55%"/>
                                <Column header="분석표"   :rowspan="2" style="width:5%"/>
                            </Row>
                            <Row>
                                <Column header="물리환경"   style="width:6.875%"/>
                                <Column header="직무요구"   style="width:6.875%"/>
                                <Column header="직무자율"   style="width:6.875%"/>
                                <Column header="관계갈등"   style="width:6.875%"/>
                                <Column header="직무불안정" style="width:6.875%"/>
                                <Column header="보상부적절" style="width:6.875%"/>
                                <Column header="조직체계"   style="width:6.875%"/>
                                <Column header="직장문화"   style="width:6.875%"/>
                            </Row>
                        </ColumnGroup>
                        <!-- 리스트 -->
                        <Column v-for="col of colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                        <Column field="result" style="width:5%">
                            <template #body="{data}" >
                                <a v-if="data.cplYn=='Y' " class="report_view" v-on:click="openAnal(data)">보기</a>
                                <span v-else class="report_view_disabled">보기</span>
                            </template>
                        </Column>

                        <template #empty >
                            <div class="nodata_alret">{{paging.noData}}</div>
                        </template>
                    </DataTable>
                </div>
            </div>
        </div>
    </div>
    <div>
        <JobStrsEvlAnal ref="jobAnal"></JobStrsEvlAnal>
    </div>
</template>
<script>
 
import baseMixins                 from '@/views/mixins/baseMixins.vue'
import {DateUtil,DATE_FORMAT_WITHOUT_DELIMETER,YEAR_FORMAT}      from '@/utils/dateUtil.js'          
import Dropdown                   from 'primevue/dropdown'
import DataTable                  from 'primevue/datatable'
import Column                     from 'primevue/column'
import ColumnGroup                from 'primevue/columngroup'
import Row                        from 'primevue/row'
import Button                     from 'primevue/button'
import OrgPersonTree              from '@/components/orgPersonTree.vue'
import JobStrsEvlAnal             from '@/views/ses/srvy/jobStrsEvlAnal.vue'

export default {
    mixins : [baseMixins],
    components: {
        Dropdown
      , DataTable
      , Column
      , ColumnGroup
      , Row
      , Button
      , OrgPersonTree
      , JobStrsEvlAnal
    },
    data() {
        return {            
            params : {
                paging          : 'Y'
              , currentIndex    : 0
              , totalCount      : 0
              , first           : 0
              , userId          : '' //사용자 ID
              , srvyEnfcYy      : '' //시행 연도  
              , srvyEnfcYyPerFr : '' //시행 연도 기간 FR
              , srvyEnfcYyPerTo : '' //시행 연도 기간 TO
              , srvyNo          : '' //설문 번호
              , srvyDivCd       : 'JOB_STRS' //설문 구분 코드
              , srvyNm          : '' //설문 명
              , orgId           : '' //부서 명
              , empNm           : '' //사원 이름
              , empNo           : '' //사원 번호
              , srvyPrcsStatCd  : '' //설문진행상태코드
            },
            codeList: {
                srvyEnfcYyList     : [] //설문 시행 년
              , srvyNmList         : [] //설문명  
              , srvyPrcsStatCdList : [] //설문진행상태코드
            },
            rprtData: {
                rprtList : [], 
            },
            upprOrgId1: [],
            selectedCustomers: null,
            selectAll: false,
            colModels :''
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initGrid();
            $this.initData();
            $this.initCdList();
        },
        initData: function()
        {
            let $this = this;
            //시행 연도 제거
            //$this.params.srvyEnfcYy = $this.codeList.srvyEnfcYyList[0].cdVal;
        },
        initCdList: function()
        {
            let $this = this;

            // 시행년도 제거
            //$this.getCurYrList(5,$this.codeList.srvyEnfcYyList);    

            // 설문명
            $this.getSrvyNmList($this.params.srvyEnfcYy, 'JOB_STRS', function(dataList) {
                $this.codeList.srvyNmList = dataList;
                if ( !!$this.codeList.srvyNmList && $this.codeList.srvyNmList.length > 0 ) {
                    $this.params.srvyNo = $this.codeList.srvyNmList[0].srvyNo;
                }
            });

            // 설문진행상태(전체/완료/미완료)
            $this.getCmonCdList('SRVY_PRCS_STAT_CD', $this.codeList.srvyPrcsStatCdList, null, 'Y');
        },
        //시행_연도_선택_제거
        // selectSrvyEnfcYy: function()
        // {
        //     let $this = this;
        //     $this.params.srvyDivCd      = '' ;
        //     $this.params.srvyNo         = '' ;
        //     $this.params.srvyPrcsStatCd = '' ;
        // }, 
        //설문_명 선택
        changeSrvyNm: function()
        {
            let $this = this;
            //$this.searchJobStrsRprtList(true);
        },
        //설문_진행_상태 선택
        changeSrvyStatCd: function()
        {
            let $this = this;
            if($this.params.srvyNo =='')
            {
                $this.alert('설문 명을 선택해주세요')    
                return false;
            }
            //$this.searchJobStrsRprtList(true);
        },
        initGrid: function(){
            let $this = this;
            $this.colModels = 
            ([
            {field: "blngOrgNm1"    , header: "최상위"     , hidden : false ,  sortable: true , bodyStyle: {'width':'7.1%'}                          },
                {field: "blngOrgNm2"    , header: "상위"       , hidden : false ,  sortable: true , bodyStyle: {'width':'10.3%'}                          },
                {field: "blngOrgNm3"    , header: "소속"       , hidden : false ,  sortable: true , bodyStyle: {'width':'7.5%'}                          },
                {field: "empNm"         , header: "이름"       , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'5.5%'} },
                {field: "titleNm"       , header: "직급"       , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4.65%'} },
                {field: "srvyRd"        , header: "설문 회차"  , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4.96%'} },                  
                {field: "phclEvmtVal"   , header: "물리환경"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.9%'} },
                {field: "jobRqstVal"    , header: "직무요구"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
                {field: "jobUserperVal" , header: "직무자율"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
                {field: "relConfVal"    , header: "관계갈등"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
                {field: "jobUstbVal"    , header: "직무불안정" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
                {field: "cmpsIaptVal"   , header: "보상부적절" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
                {field: "grpSysVal"     , header: "조직체계"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
                {field: "jobCltrVal"    , header: "직장문화"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.875%'} },
            ]);
        },  
        //리포트 리스트 조회  
        searchJobStrsRprtList: function(isSearch)
        {
            let $this = this;     

            if($this.valid()==false)
            {
                return false;
            }            
            $this.rprtData.rprtList = [];
            if (isSearch)
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }

            let params = _.extend({}, $this.paging,$this.params);
            $this.doPost("/ses/rprt/jobStrsEvlRprt/searchJobStrsRprtList.ss", params).then(function(response)
            { 
                if ( response.data.rtnCd === '00' )
                {
                    $this.rprtData.rprtList = response.data.rtnData.jobStrsRprtList;
                    $this.params.totalCount = response.data.totalCount;
                }
                else 
                { 
                    $this.params.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);
                }
            });
        },
        //검색 버튼
        btnSearch: function()
        {
            let $this = this;
            $this.searchJobStrsRprtList(false);
        },  
        //분석표 팝업
        openAnal: function(data)
        {
            let $this = this;       
            $this.$refs.jobAnal.openPopup(data.srvyNo, data.srvyRd, data.trgtUserId);
        },
        valid: function()
        {
          let $this = this;
          if($this.params.orgId =='' && $this.params.userId =='')
            {
                $this.alert('조직도에서 대상을 선택해주세요')    
                return false;
            }
            return true;  
        },
        //엑셀다운로드
        downExcel: function() 
        {
            let $this  = this;

            if($this.valid()==false)
            {
                return false;
            }
            let currDt = DateUtil.getCurrDate(DATE_FORMAT_WITHOUT_DELIMETER);
            let excelFileNm = '직무스트레스평가리포트_'+currDt+'.xls';

            let params = _.extend({}, $this.params);
            this.doDownExcel('/ses/rprt/jobStrsEvlRprt/searchJobStrsRprtList/excel.ss', params, excelFileNm);
        },
        onPage(event) {
            this.params.currentIndex = event.page;
            this.searchJobStrsRprtList(false);
        },
        onNodeSelect: function(node) {
            let $this = this;
            $this.params.orgId  = '';
            $this.params.userId = '';
            if ( node.div === 'ORG' ) {
                $this.params.orgId = node.key;
            } else if ( node.div === 'EMP' ) {
                $this.params.orgId = node.orgId;
                $this.params.userId = node.key;
            }

            $this.searchJobStrsRprtList(true);
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>