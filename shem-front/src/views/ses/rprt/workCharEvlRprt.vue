<template>
    <div class="w1920 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과 리포트</div>
        <br><br>
        <!-- 검색조건 영역 -->
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행 년도</span><br>
                    <select style="width:120px;" v-model="params.srvyEnfcYy">
                        <option value="">최근 5년</option>
                        <option v-for="(item, idx) in codeList.srvyEnfcYyList" v-bind:key="idx" :value="item.cdVal" v-text="item.cdNm"></option>
                    </select>
                </li>
                <li>
                    <span class="dot_text">설문 명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="params.srvyNm" placeholder="" />
                </li>
                <li>
                    <span class="dot_text">부서 명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="params.orgId" placeholder="" />
                    <button @click="openOrgTree">부서</button>
                </li>
                <li>
                    <span class="dot_text">이름</span><br>          
                    <InputText class="p-inputtext-sm" type="text" v-model="params.empNm" placeholder="" />       
                </li>
                <li>
                    <span class="dot_text">사번</span><br>     
                    <InputText class="p-inputtext-sm" type="text" v-model="params.empNo" placeholder="" />              
                </li>
            </ul>
            <button type="button" class="btn btn-w-m btn-primary" v-on:click="searchWorkCharRprtList()"><span>조회</span></button>
        </div>    
        <!-- 리스트 영역 --> 
        <div>
            <DataTable 
            ref="dt"
            dataKey="id"
            :value="rprtData.rprtList"
            :lazy="true" 
            :paginator="true"
            :rows="params.rowCount"
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPage($event)"
            v-model:selection="rprtData.selectedCustomers" 
            :selectAll="rprtData.selectAll"
            @select-all-change="onSelectAllChange"
            @row-select="onRowSelect"
            @row-unselect="onRowUnselect"
            :resizableColumns="true" 
            >
                <Column v-for="col of colModels" :field="col.field" :header="col.header" :hidden="col.hidden" :bodyStyle="col.bodyStyle"  :key="col.field" ></Column>
            </DataTable>
        </div>  
    </div>
    <!-- <OrgTree ref="orgTreePopup" @selectOrg="selectedOrgList"></OrgTree> -->
</template>
<script>

import InputText from 'primevue/inputtext'
import baseMixins from '@/views/mixins/baseMixins.vue'
import OrgTree    from '@/components/orgTree.vue'
import DataTable  from 'primevue/datatable';
import Column     from 'primevue/column';


export default {
    mixins : [baseMixins],
    components: {
        DataTable, Column, OrgTree, InputText
    },
    data() {
        return {            
            params : {
                paging          : 'Y'
              , rowCount        : 5
              , currentIndex    : 0
              , totalCount      : 0
              , userId          : '' //사용자 ID
              , srvyEnfcYy      : '' //시행 년도  
              , srvyEnfcYyPerFr : '' //시행 년도 기간 FR
              , srvyEnfcYyPerTo : '' //시행 년도 기간 TO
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
            selectedCustomers: null,
            selectAll: false,
            colModels :'',
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initData();
            $this.initGrid();
            $this.searchWorkCharRprtList();
        },
        initGrid: function(){
            let $this = this;
            $this.colModels  = 
            ([
                {field: "srvyNo"         , header: "설문 번호"      , hidden: true   ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"     , header: "대상 자 ID"     , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "srvyRd"         , header: "설문 회차"      , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "srvyNm"         , header: "설문 명"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "srvyEnfcYy"     , header: "설문 시행 년"   , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "upprOrgId1"     , header: "상위 부서 ID 1" , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId2"     , header: "상위 부서 ID 2" , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "upprOrgId3"     , header: "상위 부서 ID 3" , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "orgId"          , header: "부서 ID"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "empNm"          , header: "사원 이름"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "empNo"          , header: "사원 번호"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "jobDivCd"       , header: "직무 구분 코드" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "levelNm"        , header: "직급 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "titleNm"        , header: "직책 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "pstnNm "        , header: "직위 명"	    , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "cnsvPer"        , header: "근속 기간"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "age"            , header: "나이"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "sex"            , header: "성별"	        , hidden : true  ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "obsrVal"        , header: "준수"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "habiVal"        , header: "습관"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "attnVal"        , header: "주의력"         , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeKnowVal"    , header: "안전 지식"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeBhvrAvgVal" , header: "평균 값"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeBhvrAvgGrad", header: "평균 등급"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeBhvrAvgValGrad", header: "평균"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "mstkVal"        , header: "실수"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "ofnsVal"        , header: "위반"	        , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "mtalConfVal"    , header: "심적 갈등"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "hlthPrblVal"    , header: "건강 문제"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "iscrBhvrAvgVal" , header: "평균 값"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "iscrBhvrAvgGrad", header: "평균 등급"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "iscrBhvrAvgValGrad" , header: "평균"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "brkBhvrVal"     , header: "이탈 행동"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "safeKnlgVal"    , header: "안전 소양 값"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "safeKnlgGrad"   , header: "안전 소양 등급" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "safeKnlgValGrad"    , header: "안전 소양"	    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}      },
                {field: "acdtExprDgrVal" , header: "사고 경험 정도" , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: ""               , header: "보기"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },  
            ])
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
        searchWorkCharRprtList: function()
        {
            let $this = this;

            let params = _.extend({}, $this.params);

            $this.doPost("/ses/rprt/workCharEvlRprt/searchWorkCharRprtList.ss", params).then(function(response)
            { 
                if( response.data.rtnCd !='00' )
                {
                    $this.alert("조회 오류");
                }
                else if( response.data.rtnData.workCharRprtList != null)
                { 
                    $this.rprtData.rprtList=response.data.rtnData.workCharRprtList;
                    $this.params.totalCount = response.data.totalCount;
                }
            },
            function(error){
                console.log(error);
            });
        },
        // openOrgTree: function() {
        //     this.$refs.orgTreePopup.openPopup();
        // },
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