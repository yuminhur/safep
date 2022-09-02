<template>
    <div class="tree_wrap left">
        <div class="tree_h" style="width:350px; height:600px;" >
            <OrgPersonTree
                selection-mode="single"
                @nodeSelect="onNodeSelect"
                @nodeUnselect="onNodeUnselect"></OrgPersonTree>
        </div>
    </div>
    <div class="w1200 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과 리포트</div>
        <br><br>    
        <!-- 리스트 영역 --> 
        <div class="border_box">
            <DataTable 
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="params.rowCount"
            :rowsPerPageOptions="[5,10,15]" 
            responsiveLayout="scroll"
            v-model:first="params.first"
            
            :value="rprtData.rprtList"
            :lazy="true" 
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPage($event)"
            :rowHover="true" 
            :resizableColumns="true" 
            >   
                <template #header>
                    <div class="table_header_wrap_l">
                        <div style="text-align:">
                            <div>
                                <Dropdown v-model="params.srvyEnfcYy" :options="codeList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행년도" v-on:change="searchWorkCharRprtList(true)"/>
                            </div>
                            <div>
                                <Dropdown v-model="params.srvyEnfcYy" :options="codeList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문명" v-on:change="searchWorkCharRprtList(true)"/>
                            </div>
                            <div>
                                <Button label="검색" class="authority_btn p-button-sm" v-on:click="searchWorkCharRprtList(true)"></Button>
                            </div>
                        </div>
                    </div>
                    <div style="text-align: right" class="excel_btn">
                        <Button label="Excel download" v-on:click="downExcel"></Button>
                    </div>
                </template>
                <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header = "설문 정보"   :colspan = "3" />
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
</template>

<script> 
import InputText   from 'primevue/inputtext'
import Dropdown    from 'primevue/dropdown'
import DataTable   from 'primevue/datatable'
import Column      from 'primevue/column'
import ColumnGroup from 'primevue/columngroup'
import Row         from 'primevue/row'
import Button      from 'primevue/button'
import baseMixins  from '@/views/mixins/baseMixins.vue'
import {SessionUtil} from '@/utils/sessionUtil.js'

import WorkCharEvlAnal   from '@/views/ses/srvy/workCharEvlAnal.vue'
import OrgPersonTree from '@/components/orgPersonTree.vue'
import { WebUtil } from '@/utils/webUtil.js'

export default {
    mixins : [baseMixins],
    components: {
    InputText,
    Dropdown,
    DataTable,
    Column,
    ColumnGroup,
    Row,
    Button,
    WorkCharEvlAnal,
    OrgPersonTree
},
    data() {
        return {            
            params : {
                paging          : 'Y'
              , rowCount        : 5
              , currentIndex    : 0
              , totalCount      : 0
              , first           : 0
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
                srvyEnfcYyList : [] //설문_시행_년_리스트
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

            $this.initGrid();
            $this.initData();
            $this.searchWorkCharRprtList(true);
        },
        initData: function()
        {
            let $this = this;
            let userInfo = SessionUtil.getUserInfo();
            if(WebUtil.isNotNull(userInfo)){
                $this.params.orgId = userInfo.orgNm;
            }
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
                {field: "srvyRd"             , header: "설문 회차"      , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId3"         , header: "실(공장)"       , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId2"         , header: "담당"           , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId1"         , header: "팀"             , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "orgId"              , header: "소속(파트)"     , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "empNm"              , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "empNo"              , header: "사번"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "jobDivCdNm"         , header: "직무 구분"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
             // {field: "jobDivCd"           , header: "직무 구분"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "cnsvPer"            , header: "근속 연수"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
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
                // {field: "srvyRd"             , header: "설문 회차"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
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
        searchWorkCharRprtList: function(isSearch)
        {
            let $this = this;            
            $this.rprtData.rprtList = [];

            if (isSearch)
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            let params = _.extend({}, $this.params);
            $this.doPost("/ses/rprt/workCharEvlRprt/searchWorkCharRprtList.ss", params).then(function(response)
            { 
                if ( response.data.rtnCd === '00' )
                {
                    $this.rprtData.rprtList = response.data.rtnData.workCharRprtList;
                    $this.params.totalCount = response.data.totalCount;
                }
                else
                { 
                   $this.alert(response.data.rtnMsg);
                }
            });
        },
        //분석표 팝업
        openAnal: function(data)
        {
            let $this = this;       
            $this.$refs.workAnal.openPopup(data.srvyNo, data.srvyRd, data.trgtUserId);
        },
        //엑셀다운로드
        downExcel: function() 
        {
            let $this  = this;
            let params = _.extend({}, $this.params);
            this.doDownExcel('/ses/rprt/workCharEvlRprt/searchWorkCharRprtList/excel.ss', params, 'workCharEvlRprt.xls');
        },
        onPage(event) {
            console.log(event);
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList();
        },
        selectOrg: function(node)
        {
            let $this = this;
            $this.params.orgId = node.label;
            $this.searchWorkCharRprtList();
        },
        onNodeSelect: function(node)
        {
            console.log(node);
        },
        nodeUnselect: function(node)
        {
            console.log(node);
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>