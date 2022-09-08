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
                <div class="wrap_chart">
                    <DataTable 
                    ref="dt"
                    dataKey="id"
                    :paginator="true"
                    v-model:rows="params.rowCount"
                    :rowsPerPageOptions="paging.rowsPerPageOptions"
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
                            <div style="overflow: hidden;">
                                <div class="excel_btn">
                                    <span>정렬개수 : </span>
                                    <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                                </div>
                                <div class="search_area">
                                    <Dropdown v-model="params.srvyEnfcYy"     :options="codeList.srvyEnfcYyList"     optionLabel="cdNm"  selectedValue="''" optionValue="cdVal"  v-on:change="selectSrvyEnfcYy" placeholder="시행년도" />
                                    <Dropdown v-model="params.srvyNo"         :options="codeList.srvyNmList"         optionLabel="srvyNm" optionValue="srvyNo" placeholder="평가명" v-on:change="changeSrvyNm" />
                                    <Dropdown v-model="params.srvyPrcsStatCd" :options="codeList.srvyPrcsStatCdList" optionLabel="cdNm"   optionValue="cdVal"  placeholder="전체/실시/미실시" v-on:change="changeSrvyStatCd"/>
                                    <Button label="검색" class="p-button-sm" v-on:click="searchWorkCharRprtList(true)"></Button>
                                </div>
                            </div>
                        </template>
                        <!-- 헤더 -->
                        <ColumnGroup type="header">
                            <Row>
                                <Column header="인사정보" :colspan="5" :rowspan="2" style="width:35%"/>
                                <Column header="설문회차" :rowspan="2" style="width:4%"/>
                                <Column header="불안전행동" :colspan="5" />
                                <Column header="안전행동" :colspan="5" />
                                <Column header="기타" :colspan="4" />
                            </Row>
                            <Row>
                                <Column header="준수" style="width:3.5%"/>
                                <Column header="습관" style="width:3.5%"/>
                                <Column header="주의력" style="width:3.5%"/>
                                <Column header="안전지식" style="width:4.5%"/>
                                <Column header="평균/등급" style="width:5.5%"/>
                                <Column header="준수" style="width:3.5%"/>
                                <Column header="습관" style="width:3.5%"/>
                                <Column header="주의력" style="width:3.5%"/>
                                <Column header="안전지식" style="width:4.5%"/>
                                <Column header="평균/등급" style="width:5.5%"/>
                                <Column header="이탈행동" style="width:4.5%"/>
                                <Column header="안전소양/등급" style="width:6%"/>
                                <Column header="사고경험정도" style="width:5.5%"/>
                                <Column header="분석표" style="width:4%"/>
                            </Row>
                        </ColumnGroup> 
                        <!-- 리스트 -->
                        <Column v-for="col of colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                        <Column field="result" header="분석표 보기">
                            <template #body="{data}">
                                <a class="report_view" v-on:click="openAnal(data)" >보기</a>
                            </template>
                        </Column>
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
            let userInfo = SessionUtil.getUserInfo();
            if(WebUtil.isNotNull(userInfo)){
                $this.params.userId = userInfo.userId;
            }
            $this.params.srvyEnfcYy = $this.codeList.srvyEnfcYyList[1].cdVal;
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
        //시행_연도-선택
        selectSrvyEnfcYy: function()
        {
            let $this = this;
            $this.params.srvyDivCd      = '' ;
            $this.params.srvyNo         = '' ;
            $this.params.srvyPrcsStatCd = '' ;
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
                    
                    $this.searchWorkCharRprtList(true);
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
            
        },
        //설문_명 선택
        changeSrvyNm: function()
        {
            let $this = this;
            $this.searchWorkCharRprtList(true);
        },
        //설문_진행_상태 선택
        changeSrvyStatCd: function()
        {
            let $this = this;
            $this.searchWorkCharRprtList(true);
        },
        initGrid: function(){
            let $this = this;
            $this.colModels  = 
            ([
                {field: "upprOrgId3"         , header: "최상위"         , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId2"         , header: "상위"           , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId1"         , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "empNm"              , header: "이름"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "titleNm"            , header: "직급"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srvyRd"             , header: "설문 회차"      , hidden : false ,  sortable: true , bodyStyle: {}                           },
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
                    _.forEach($this.rprtData.rprtList, function(rprt) {
                        let blngOrg = $this.setBlngOrgInfo(rprt);
                        rprt.upprOrgId3 = blngOrg[0];
                        rprt.upprOrgId2 = blngOrg[1];
                        rprt.upprOrgId1 = blngOrg[2];
                    });
                    
                    $this.params.totalCount = response.data.totalCount;
                }
                else
                { 
                    $this.params.totalCount = 0;
                    $this.alert(response.data.rtnMsg);
                }
            });
        },
        setBlngOrgInfo: function(data) {

            const arrRemoveOrgNm = ['사장', '생산담당(생)', '생산당담(생)'];
            let empType = 'C';

            if ( data.unitFullId.indexOf('DKSM') > -1 ) {
                empType = 'M';
            } 

            let blngOrg = data.unitFullName.split('\\').slice(3);
            _.forEach(arrRemoveOrgNm, function(removeOrgNm) {
                let fidx = _.findIndex(blngOrg, function(orgNm) { return orgNm === removeOrgNm; });
                if ( fidx > -1 ) {
                    blngOrg.splice(fidx, 1);
                }
            });
            
            while(blngOrg.length < 3) {
                if ( empType === 'M' ) {
                    if ( blngOrg.length === 1 ) {
                        if ( blngOrg.some(orgNm => orgNm === '비서팀') ) {
                            blngOrg.unshift('');
                        } else {
                            blngOrg.push('');
                        }
                    }
                    
                    blngOrg.unshift('');
                    
                } else {
                    blngOrg.push('');
                }
            }
            // console.log(blngOrg);
            return blngOrg;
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