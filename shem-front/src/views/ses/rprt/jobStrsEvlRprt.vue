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
                <div class="wrap_chart">
                    <DataTable
                        ref="dt"
                        dataKey="id"
                        :paginator="true"
                        v-model:rows="paging.rowCount"
                        :rowsPerPageOptions="paging.rowsPerPageOptions" 
                        responsiveLayout="scroll"
                        v-model:first="params.first"
            
                        :value="rprtData.rprtList"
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
                                    <Dropdown v-model="params.srvyEnfcYy"     :options="codeList.srvyEnfcYyList"     optionLabel="cdNm"   optionValue="cdVal"  placeholder="시행년도" />
                                    <Dropdown v-model="params.srvyNo"         :options="codeList.srvyNmList"         optionLabel="srvyNm" optionValue="srvyNo" placeholder="평가명" />
                                    <Dropdown v-model="params.srvyPrcsStatCd" :options="codeList.srvyPrcsStatCdList" optionLabel="cdNm"   optionValue="cdVal"  placeholder="전체/실시/미실시" />
                                    <Button label="검색" class="p-button-sm" v-on:click="btnSearch"></Button>
                                </div>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column header="인사정보" :colspan="5" :rowspan="2"/>
                                <Column header="설문회차" :rowspan="2" style="width:5%"/>
                                <Column header="점수"     :colspan="8" />
                                <Column header="분석표"   :rowspan="2" style="width:5%"/>
                            </Row>
                            <Row>
                                <Column v-for="col of valColModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" ></Column>
                            </Row>
                        </ColumnGroup>
                        <!-- 리스트 -->
                        <Column v-for="col of empColModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                        <Column field="srvyRd"></Column>
                        <Column v-for="col of valColModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                        <Column field="result" header="분석표 보기">
                            <template #body="{data}">
                                <a class="report_view" v-on:click="openAnal(data)">보기</a>
                            </template>
                        </Column>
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
import { DateUtil, YEAR_FORMAT }  from '@/utils/dateUtil.js'
import { WebUtil }                from '@/utils/webUtil.js'
          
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
              , rowCount        : 50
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
            empColModels :'',
            valColModels :'',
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
            $this.params.srvyEnfcYy = DateUtil.getCurrDate(YEAR_FORMAT);
        },
        initCdList: function()
        {
            let $this = this;

            // 시행년도
            $this.getCurYrList(5,$this.codeList.srvyEnfcYyList);    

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
        //시행_연도-선택
        selectSrvyEnfcYy: function()
        {
            let $this = this;
            $this.params.srvyDivCd      = '' ;
            $this.params.srvyNo         = '' ;
            $this.params.srvyPrcsStatCd = '' ;
        }, 
        //설문_명 선택
        changeSrvyNm: function()
        {
            let $this = this;
            $this.searchJobStrsRprtList(true);
        },
        //설문_진행_상태 선택
        changeSrvyStatCd: function()
        {
            let $this = this;
            $this.searchJobStrsRprtList(true);
        },
        initGrid: function(){
            let $this = this;
            $this.empColModels = 
            ([
                {field: "upprOrgId3"    , header: "최상위", hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId2"    , header: "상위"  , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId1"    , header: "소속"  , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "empNm"         , header: "이름"  , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.5%'}          },
                {field: "titleNm"       , header: "직급"  , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'4.6%'}          },
            ]);

            $this.valColModels = 
            ([
                {field: "phclEvmtVal"   , header: "물리환경"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "jobRqstVal"    , header: "직무요구"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "jobUserperVal" , header: "직무자율"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "relConfVal"    , header: "관계갈등"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "jobUstbVal"    , header: "직무불안정" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "cmpsIaptVal"   , header: "보상부적절" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "grpSysVal"     , header: "조직체계"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
                {field: "jobCltrVal"    , header: "직장문화"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle: {'width':'5.8%'}     },
            ]);
        },  
        //리포트 리스트 조회  
        searchJobStrsRprtList: function(isSearch)
        {
            let $this = this;

            if ( $this.WebUtil.isNull($this.params.orgId) && $this.WebUtil.isNull($this.params.userId) ) {
                this.alert('조직도에서 조회할 부서를 선택하세요');
                return false;
            }

            $this.rprtData.rprtList = [];

            if (isSearch)
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }

            let params = _.extend({}, $this.paging,$this.params);
            console.log(params);
            $this.doPost("/ses/rprt/jobStrsEvlRprt/searchJobStrsRprtList.ss", params).then(function(response)
            { 
                if ( response.data.rtnCd === '00' )
                {
                    $this.rprtData.rprtList = response.data.rtnData.jobStrsRprtList;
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
        //검색 버튼
        btnSearch: function()
        {
            let $this = this;
            if($this.params.orgId =='' || $this.params.userId)
            {
                $this.alert('조직도에서 대상을 선택해주세요')    
                return false;
            }
            $this.searchJobStrsRprtList(false);
        },  
        //분석표 팝업
        openAnal: function(data)
        {
            let $this = this;       
            $this.$refs.jobAnal.openPopup(data.srvyNo, data.srvyRd, data.trgtUserId);
        },
        //엑셀다운로드
        downExcel: function() 
        {
            let $this  = this;
            if($this.params.orgId =='' || $this.params.userId)
            {
                $this.alert('조직도에서 대상을 선택해주세요')    
                return false;
            }
            let params = _.extend({}, $this.params);
            this.doDownExcel('/ses/rprt/jobStrsEvlRprt/searchJobStrsRprtList/excel.ss', params, 'jobStrsEvlRprt.xls');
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