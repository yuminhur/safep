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
                <div class="tit_d">근로자 안전특성 평가 리포트</div>
                <div class="wrap_chart workrprt" style="height: calc(100vh - 143px)">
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
                    :rowHover="true" 
                    :resizableColumns="true" 
                    >   
                        <template #header>
                            <div style="overflow: hidden;">
                                <div class="excel_btn">
                                    <span style="right:400px !important">정렬개수 : </span>
                                    <Button label="RowData" style="margin-right:10px" icon="pi pi-file-excel" v-on:click="downExcel(true)"></Button>
                                    <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel(false)"></Button>
                                </div>
                                <div class="search_area">
                                    <!-- 시행 연도 제거 -->
                                    <!-- <Dropdown v-model="params.srvyEnfcYy"     :options="codeList.srvyEnfcYyList"     optionLabel="cdNm"  selectedValue="''" optionValue="cdVal"  v-on:change="selectSrvyEnfcYy" placeholder="시행년도" /> -->
                                    <Dropdown v-model="params.srvyNo"         :options="codeList.srvyNmList"         optionLabel="srvyNm" optionValue="srvyNo" v-on:change="changeSrvyNm" />
                                    <Dropdown v-model="params.srvyPrcsStatCd" :options="codeList.srvyPrcsStatCdList" optionLabel="cdNm"   optionValue="cdVal"  v-on:change="changeSrvyStatCd"/>
                                    <Button label="검색" class="p-button-sm" v-on:click="btnSearch(true)"></Button>
                                </div>
                            </div>
                        </template>
                        <!-- 헤더 -->
                        <ColumnGroup type="header">
                            <Row>
                                <Column header="인사정보"   :colspan="5" :rowspan="2" style="width:35%"/>
                                <Column header="설문회차"   :rowspan="2" style="width:4%"/>
                                <Column header="안전행동"   :colspan="5" style="width:20.5%"/>
                                <Column header="불안전행동" :colspan="5"  style="width:20.5%"/>
                                <Column header="기타"      :colspan="4" style="width:20%"/>
                            </Row>
                            <Row>
                                <Column header="준수"         style="width:3.5%"/>
                                <Column header="습관"         style="width:3.5%"/>
                                <Column header="주의력"       style="width:3.5%"/>
                                <Column header="안전지식"     style="width:4.5%"/>
                                <Column header="평균/등급"    style="width:5.5%"/>
                                <Column header="실수"         style="width:3.5%"/>
                                <Column header="위반"         style="width:3.5%"/>
                                <Column header="심적갈등"       style="width:3.5%"/>
                                <Column header="건강문제"     style="width:4.5%"/>
                                <Column header="평균/등급"    style="width:5.5%"/>
                                <Column header="이탈행동"     style="width:4.5%"/>
                                <Column header="안전소양/등급" style="width:6%"/>
                                <Column header="사고경험정도"  style="width:5.5%"/>
                                <Column header="분석표"       style="width:4%"/>
                            </Row>
                        </ColumnGroup> 
                        <!-- 리스트 -->
                        <Column v-for="col of colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                        <Column field="result" style="width:4%;">
                            <template #body="{data}">
                                <a v-if="data.cplYn=='Y'" class="report_view" v-on:click="openAnal(data)" >보기</a>
                                <span v-else class="report_view_disabled">보기</span>
                            </template>
                        </Column>
                        <template #empty>
                            <div class="nodata_alret">{{paging.noData}}</div>
                        </template>
                    </DataTable>
                </div>  
            </div>
        </div>
    </div>
    <div>
        <WorkCharEvlAnal ref="workAnal"></WorkCharEvlAnal>
    </div>
</template>
<script> 

import baseMixins      from '@/views/mixins/baseMixins.vue'
import {DateUtil,DATE_FORMAT_WITHOUT_DELIMETER}      from '@/utils/dateUtil.js'
import Dropdown        from 'primevue/dropdown'
import DataTable       from 'primevue/datatable'
import Column          from 'primevue/column'
import ColumnGroup     from 'primevue/columngroup'
import Row             from 'primevue/row'
import Button          from 'primevue/button'
import OrgPersonTree   from '@/components/orgPersonTree.vue'
import WorkCharEvlAnal from '@/views/ses/srvy/workCharEvlAnal.vue'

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
  , WorkCharEvlAnal
},
    data() {
        return {            
            params : {
                paging          : 'Y'
              , currentIndex    : 0
              , totalCount      : 0
              , first           : 0
              , srvyDivCd       : 'WORK_CHAR' //설문_구분_코드
              , srvyNo          : '' //설문_번호
              , srvyPrcsStatCd  : '' //설문_진행_상태_코드
              , userId          : '' //사용자 ID
              , srvyEnfcYy      : '' //시행_연도  
              , srvyEnfcYyPerFr : '' //시행_연도_기간_FR
              , srvyEnfcYyPerTo : '' //시행_연도_기간_TO
              , srvyNm          : '' //설문_명
              , orgId           : '' //부서_명
              , empNm           : '' //사원_이름
              , empNo           : '' //사원_번호
            },
            codeList: {
                srvyEnfcYyList     : [] //설문_시행_년_리스트
              , srvyNmList         : [] //설문_명_리스트
              , srvyPrcsStatCdList : [] //설문_진행_상태_코드_리스트
            },
            rprtData: {
                rprtList : []
            }
          , colModels :''
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initCdList();
            $this.initGrid();
            $this.initData();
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
            //설문_시행_년_리스트 
            $this.getCurYrList(5,$this.codeList.srvyEnfcYyList);       

            //설문진행상태(전체/완료/미완료)
            $this.getCmonCdList('SRVY_PRCS_STAT_CD',  $this.codeList.srvyPrcsStatCdList,null, 'Y'); 
            $this.searchSrvyNm();
        },
        //설문_명 조회
        searchSrvyNm: function()
        {
            let $this  = this;
            const params = _.cloneDeep($this.params);

            $this.codeList.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.codeList.srvyNmList = response.data.rtnData.srvyNmList;
                    $this.params.srvyNo = $this.codeList.srvyNmList[0].srvyNo;   
                    
                    // $this.searchWorkCharRprtList(true); 초기조회
                }
                else
                {
                    $this.params.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);    
                }
            });
            
        },
        //시행_연도-선택 제거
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
            //$this.searchWorkCharRprtList(true);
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
            //$this.searchWorkCharRprtList(true);
        },
        initGrid: function(){
            let $this = this;
            $this.colModels  = 
            ([
                {field: "blngOrgNm1"         , header: "최상위"         , hidden : false ,  sortable: true , bodyStyle: {'width':'8%'}                          },
                {field: "blngOrgNm2"         , header: "상위"           , hidden : false ,  sortable: true , bodyStyle: {'width':'10%'}                          },
                {field: "blngOrgNm3"         , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'width':'9%'}                          },
                {field: "empNm"              , header: "이름"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4%'}   },
                {field: "titleNm"            , header: "직급"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4.05%'}   },
                {field: "srvyRd"             , header: "설문 회차"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.96%'  }   },
                {field: "obsrVal"            , header: "준수"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.54%'}   },
                {field: "habiVal"            , header: "습관"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.47%'}   },
                {field: "attnVal"            , header: "주의력"         , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.54%'}   },
                {field: "safeKnowVal"        , header: "안전 지식"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4.48%'}   },
                {field: "safeBhvrAvgValGrad" , header: "평균/등급"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'5.5%'}   },
                {field: "mstkVal"            , header: "실수"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.49%'}   },
                {field: "ofnsVal"            , header: "위반"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.5%'}   },
                {field: "mtalConfVal"        , header: "심적 갈등"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'3.5%'}   },
                {field: "hlthPrblVal"        , header: "건강 문제"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4.5%'}   },
                {field: "iscrBhvrAvgValGrad" , header: "평균/등급"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'5.5%'}   },
                {field: "brkBhvrVal"         , header: "이탈 행동"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'4.5%'}   },
                {field: "safeKnlgValGrad"    , header: "안전 소양/등급" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6%' }   },
                {field: "acdtExprDgrVal"     , header: "사고 경험 정도" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'5.5%'}   },
                {field: "srvyNo"             , header: "설문 번호"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "trgtUserId"         , header: "대상 자 ID"     , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "iscrBhvrAvgVal"     , header: "평균 값"        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "levelNm"            , header: "직급 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "titleNm"            , header: "직책 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "pstnNm "            , header: "직위 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "age"                , header: "나이"	        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "sex"                , header: "성별"	        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "safeBhvrAvgVal"     , header: "평균 값"        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "safeBhvrAvgGrad"    , header: "평균 등급"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "iscrBhvrAvgGrad"    , header: "평균 등급"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "safeKnlgVal"        , header: "안전 소양 값"	, hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
                {field: "safeKnlgGrad"       , header: "안전 소양 등급" , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}                  },
            ]);
        },
        //리포트 리스트 조회  
        searchWorkCharRprtList: function(isSearch)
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
            $this.doPost("/ses/rprt/workCharEvlRprt/searchWorkCharRprtList.ss", params).then(function(response)
            { 
                if ( response.data.rtnCd === '00' )
                {
                    $this.rprtData.rprtList = response.data.rtnData.workCharRprtList;               
                    $this.params.totalCount = response.data.totalCount;
                }
                else
                { 
                    $this.params.totalCount = 0;
                    ////$this.alert(response.data.rtnMsg);
                }
            });
        },
        //검색 버튼
        btnSearch: function()
        {
            let $this = this;
            $this.searchWorkCharRprtList(false);
        },  
        //분석표 팝업
        openAnal: function(data)
        {
            let $this = this;      
            $this.$refs.workAnal.openPopup(data.srvyNo, data.srvyRd, data.trgtUserId);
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
        downExcel: function(isSearch) 
        {
            let $this  = this;

            if($this.valid()==false)
            {
                return false;
            }

            if(!isSearch){
                let currDt = DateUtil.getCurrDate(DATE_FORMAT_WITHOUT_DELIMETER);
                let excelFileNm = '근로자안전특성평가리포트_'+currDt+'.xls';
                
                let params = _.extend({}, $this.params);
                this.doDownExcel('/ses/rprt/workCharEvlRprt/searchWorkCharRprtList/excel.ss', params, excelFileNm);
            }else{
                let currDt = DateUtil.getCurrDate(DATE_FORMAT_WITHOUT_DELIMETER);
                let excelFileNm = '근로자안전특성평가리포트_원천데이터'+currDt+'.xls';
                
                let params = _.extend({}, $this.params);
                this.doDownExcel('/ses/rprt/workCharEvlRprt/searchWorkCharRprtList/rowDataExcel.ss', params, excelFileNm);
            }



        },
        onPage(event) {
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList(false);
        },
        selectOrg: function(node)
        {
            let $this = this;
            $this.params.orgId = node.label;
            $this.searchWorkCharRprtList(true);
        },
        onNodeSelect: function(node) 
        {
            let $this = this;
            $this.params.orgId  = '';
            $this.params.userId = '';
            if ( node.div === 'ORG' ) 
            {
                $this.params.orgId = node.key;
            }
            else if ( node.div === 'EMP' ) 
            {
                $this.params.orgId  = node.orgId;
                $this.params.userId = node.key;
            }
            $this.searchWorkCharRprtList(true);
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>
