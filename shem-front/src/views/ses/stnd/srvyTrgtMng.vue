<template> 
    <div class="w1800 cont center">
        <div class="tit_a">설문 대상 관리</div>
        <br><br>
        <!-- 설문대상 조회 영역-->
        <div class="border_box_n">
             <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="trgtBaseParams.srvyEnfcYy" :options="trgtBaseList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도" />
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="trgtBaseParams.srvyDivCd" :options="trgtBaseList.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" />
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.srvyNm" placeholder="설문 명" v-on:keyup.enter="searchSrvyTrgtBaseList(true)" />
                </li>
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.trgtUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchSrvyTrgtBaseList(true)" />
                    <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.trgtUserNm" placeholder="성명" v-on:keyup.enter="searchSrvyTrgtBaseList(true)" />
                </li>
                <li>
                    <span class="dot_text">ID</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.trgtUserId" placeholder="ID" v-on:keyup.enter="searchSrvyTrgtBaseList(true)" />
                </li>
            </ul>
            <a class="btn_next_m" v-on:click="searchSrvyTrgtBaseList(true)">검색</a>
        </div>
        <!-- 리스트 영역 -->
        <div class="border_box">
            <DataTable 
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="trgtBaseParams.rowCount"
            :rowsPerPageOptions="[5,10,15]" 
            responsiveLayout="scroll"
            v-model:first="trgtBaseParams.first"

            :value="trgtBaseList.srvyTrgtList"
            :lazy="true" 
            :totalRecords="trgtBaseParams.totalCount"
            :loading="trgtBaseParams.loading"
            @page="onPageBase($event)"
            :rowHover="true" 
            :resizableColumns="true" 
            >   
                <template #header>
                    <div style="text-align:right;">
                        <Button label="대상등록" class="registration_btn p-button-sm" v-on:click="srvyTrgtDetlPopup"></Button>
                    </div>
                </template>
                <!-- 리스트 -->
                <Column v-for="col of trgtBaseList.colModels" :key="col.field" :field="col.field" :header="col.header" :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
            </DataTable>
        </div>
    </div>
    <div v-if="showYn">
        <SrvyTrgtDetl></SrvyTrgtDetl>
    </div>
</template>

<script>
import InputText   from 'primevue/inputtext'            ;
import Dropdown    from 'primevue/dropdown'             ;
import DataTable   from 'primevue/datatable'            ;
import Button      from 'primevue/button'               ; 
import Column      from 'primevue/column'               ; 
import baseMixins  from '@/views/mixins/baseMixins.vue' ;
import {WebUtil  } from '@/utils/webUtil.js'            ;
import { SessionUtil} from '@/utils/sessionUtil.js'     ; 
import SrvyTrgtDetl from '@/views/ses/stnd/srvyTrgtDetl.vue'

export default {
    mixins : [baseMixins],
    components: {
        InputText
      , Dropdown
      , DataTable
      , Column
      , Button
      , SrvyTrgtDetl
      
    },
    data: function() {
        return {            
            showYn : false
            //설문 대상 기본 
          , trgtBaseParams : {
                paging            : 'Y'
              , rowCount          : 5
              , currentIndex      : 0
              , totalCount        : 0
              , first             : 0
              , userId            : '' //사용자_ID
              , srvyEnfcYy        : '' //설문_시행_년
              , srvyDivCd         : '' //설문_구문_코드
              , srvyNm            : '' //설문_명
              , trgtUserOrgFullNm : '' //대상_자_부서_전체_명
              , trgtUserNm        : '' //대상_자_명
              , trgtUserId        : '' //대상_자_ID
            },
            trgtBaseList: {
                srvyEnfcYyList    : [] //설문_시행_년_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , srvyTrgtList      : [] //설문_대상_리스트
              , colModels : ''
            },
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initGridSrchBase();
            $this.initData();
            $this.searchSrvyTrgtBaseList(true);
        },
        initData: function()
        {
            let $this = this;
            $this.initCdList();

            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {   
                $this.trgtBaseList.userId     = userInfo.userId;
            }
        },
        initCdList: function()
        {
            let $this = this;   
            $this.getCurYrList(5,$this.trgtBaseList.srvyEnfcYyList);            //설문_시행_년_목록
            $this.getCmonCdList("SRVY_DIV_CD",$this.trgtBaseList.srvyDivCdList); //설문_구분_코드_리스트
        },
        //설문대상 기본 그리드 init
        initGridSrchBase: function()
        {
            let $this = this;
            $this.trgtBaseList.colModels  = 
            ([          
                {field: "srvyEnfcYy"         , header: "시행 연도"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srvyDivCdNm"        , header: "설문 구분"      , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "srvyNm"             , header: "설문 명"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "trgtUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "trgtUserNm"         , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
            ])
        },
        //설문대상 기본 조회
        searchSrvyTrgtBaseList: function(isSearch)
        {
            let $this = this;
            
            $this.trgtBaseList.srvyTrgtList = [];

            if ( isSearch ) 
            {
                $this.trgtBaseParams.currentIndex = 0;
                $this.trgtBaseParams.first        = 0;
            }
            let params = _.extend({}, $this.trgtBaseParams);

            $this.doPost("/ses/stnd/srvyTrgtMng/searchSrvyTrgtBaseList.ss", params).then(function(response)
            {      
                if ( response.data.rtnCd === '00' )
                {
                    $this.trgtBaseList.srvyTrgtList = response.data.rtnData.srvyTrgtList;
                    $this.trgtBaseParams.totalCount = response.data.totalCount;
                }
                else
                {
                    $this.trgtBaseParams.totalCount = 0;
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageBase(event) {
            console.log(event);
            this.trgtBaseParams.currentIndex = event.page;
            this.searchSrvyTrgtBaseList(false);
        },
        //설문대상 팝업 
        srvyTrgtDetlPopup: function()
        {
            let $this = this;
            $this.showYn = !$this.showYn;
            this.searchSrvyTrgtBaseList(true);
        },
        //팝업 닫기
        closePopup: function()
        {
            let $this = this;
            $this.srvyTrgtDetlPopup();
        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
