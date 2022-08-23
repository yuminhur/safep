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
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.srvyNm" placeholder="설문 명" />
                </li>
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.trgtUserOrgFullNm" placeholder="소속" />
                    <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.trgtUserNm" placeholder="성명" />
                </li>
                <li>
                    <span class="dot_text">ID</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="trgtBaseParams.trgtUserId" placeholder="ID" />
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
              <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header ="설문 정보"   :colspan="3" ></Column>
                        <Column header ="설문 대상 정보" :colspan="3" ></Column>                                          
                    </Row>
                    <Row>
                        <Column v-for="col of trgtBaseList.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" ></Column>
                    </Row>
                </ColumnGroup> 
                <!-- 리스트 -->
                <Column v-for="col of trgtBaseList.colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
            </DataTable>
        </div>
        <!-- 설문대상 등록/삭제 영역-->
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="trgtDetlParams.srvyEnfcYy" :options="trgtBaseList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도" v-on:change="selectDetlSrvyEnfcYy"/>
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="trgtDetlParams.srvyDivCd" :options="trgtBaseList.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" v-on:change="selectSrvyDivCd"/>
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <Dropdown v-model="trgtDetlParams.srvyNo" :options="trgtDetlList.srvyNmList" optionLabel="srvyNm" optionValue="srvyNo" placeholder="설문명" :disabled="trgtDetlParams.srvyDivCd == '' || trgtDetlList.srvyNmList == '' " v-on:change="selectSrvyNm"/>
                </li>
            </ul>
            <Button :disabled="trgtDetlParams.srvyNo == ''">권한등록</Button>
        </div>
        <!-- 리스트 영역 -->
        <div class="border_box" v-if = "trgtDetlList.srvyTrgtList != '' && trgtDetlList.srvyTrgtList != null ">
            <DataTable 
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="trgtDetlParams.rowCount"
            :rowsPerPageOptions="[5,10,15]" 
            responsiveLayout="scroll"
            v-model:first="trgtDetlParams.first"
            
            :value="trgtDetlList.srvyTrgtList"
            :lazy="true" 
            :totalRecords="trgtDetlParams.totalCount"
            @page="onPageDetl($event)"
            v-model:selection="trgtDetlList.selectedData" 
            :rowHover="true" 
            :resizableColumns="true" 
            >   
                <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header ="설문 대상 정보" :colspan="4" ></Column>      
                    </Row>
                    <Row>                                          
                        <Column header ="선택" ></Column>        
                        <Column v-for="col of trgtDetlList.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" :headerStyle="col.headerStyle" ></Column>
                    </Row>
                </ColumnGroup> 
                <!-- 리스트 -->    
                <Column field="result" header="선택">
                    <template #body="{data}">
                        <Checkbox :name="data" :value="data"  v-model="trgtDetlList.selectedData"></Checkbox>
                    </template>
                </Column>  
                <Column v-for="col of trgtDetlList.colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" :selectionMode="col.selectionMode" :headerStyle="col.headerStyle" ></Column>
            </DataTable>
            <div class="center">
                <a class="btn_pre_lg center"  v-on:click='saveSrvyTrgtData("D")'>삭제</a>
                <a class="btn_next_lg center" v-on:click='saveSrvyTrgtData("C")'>저장</a>
            </div>
        </div>
    </div>
    <!--검색 트리-->
    <!-- <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_s center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">소속 선택</div>
            <div class="tree_wrap">
                <Tree 
                    :value="nodes" 
                    selectionMode="checkbox"
                    v-model:selectionKeys="selectedKeys3"
                    @nodeSelect="onNodeSelect"
                    @nodeUnselect="onNodeUnselect">
                </Tree>
            </div>
            <a class="btn_next_sm">선택</a>
        </div>
    </div> -->
</template>

<script>
import InputText   from 'primevue/inputtext'            ;
import Dropdown    from 'primevue/dropdown'             ;
import DataTable   from 'primevue/datatable'            ;
import Column      from 'primevue/column'               ; 
import ColumnGroup from 'primevue/columngroup'          ;
import Row         from 'primevue/row'                  ;
import Button      from 'primevue/button'               ;
import Toolbar     from 'primevue/toolbar'              ;
import Checkbox    from 'primevue/checkbox'             ;
import OrgTree     from '@/components/orgTree.vue'      ;
import baseMixins  from '@/views/mixins/baseMixins.vue' ;
import {WebUtil  } from '@/utils/webUtil.js'            ;
import { SessionUtil} from '@/utils/sessionUtil.js'     ; 
import { remove } from '@vue/shared';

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
      , Toolbar
      , Checkbox
      
    },
    data: function() {
        return {            
            //설문 대상 기본 
            trgtBaseParams : {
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
              , srvyDivCdList     : [ 
                    { cdVal:'WORK_CHAR', cdNm:'근로자 특성'  }
                  , { cdVal:'JOB_STRS' , cdNm:'직무 스트레스' }
                ]                      //설문_구분_코드_리스트
              , srvyTrgtList      : [] //설문_대상_리스트
              , colModels : ''
            },
            //결과 조회 params
            trgtDetlParams : {
                paging            : 'Y'
              , rowCount          : 5
              , currentIndex      : 0
              , totalCount        : 0
              , first             : 0
              , srvyNo            : '' //설문_번호
              , srvyEnfcYy        : '' //설문_시행_년
              , srvyDivCd         : '' //설문_구문_코드
              , srvyNm            : '' //설문_명
            },
            trgtDetlList : {
                crud              : 'C'
              , userId            : ''   //사용자_ID
              , srvyNmList        : []   //설문_명_리스트
              , srvyTrgtList      : []   //설문_대상_리스트
              , selectedData      : null //선택된 행
              , delList           : null //선택된 행
              , colModels         : ''
            },
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initGridSrchBase();
            $this.initGridSrchDetl();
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
                $this.trgtDetlList.userId     = userInfo.userId;
            }
            //설문 관리에서 넘어올 시
            let srvyTrgtInfo = WebUtil.getStorageData('');
            if(WebUtil.isNotNull(srvyTrgtInfo))
            {
                $this.trgtDetlParams.srvyEnfcYy = srvyTrgtInfo.srvyEnfcYy ;
                $this.trgtDetlParams.srvyDivCd  = srvyTrgtInfo.srvyDivCd  ;
                $this.trgtDetlParams.srvyNo     = srvyTrgtInfo.srvyNo     ;
                
                $this.searchSrvyTrgtDetlList(true);
            }
            WebUtil.removeStorageData('');
            
        },
        initCdList: function()
        {
            let $this = this;
            $this.getCurYrList(5,$this.trgtBaseList.srvyEnfcYyList);    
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
            console.log(params);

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
        //설문대상 상세 그리드 init
        initGridSrchDetl: function()
        {
            let $this = this;
            $this.trgtDetlList.colModels  = 
            ([
                {field: "trgtUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'}       },
                {field: "trgtUserNm"         , header: "이름"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'}       },
            ])
        },
        //시행_연도-선택
        selectDetlSrvyEnfcYy: function()
        {
            let $this = this;
            $this.trgtDetlParams.srvyDivCd = '' ;
            $this.trgtDetlParams.srvyNm    = '' ;
            $this.trgtDetlParams.srvyNo    = '' ;
            $this.trgtDetlList.srvyTrgtList = [];
        }, 
        //설문_구분_선택
        selectSrvyDivCd: function()
        {
            let $this = this;
            $this.trgtDetlParams.srvyNm         = '' ;
            $this.trgtDetlParams.srvyNo         = '' ;
            $this.trgtDetlList.srvyTrgtList = [];
            $this.searchSrvyNm();
        },
        //설문_명_선택
        selectSrvyNm: function()
        {
            let $this = this;
            $this.searchSrvyTrgtDetlList(true);
        },
        //설문_명 조회
        searchSrvyNm: function()
        {
            let $this  = this;
            let params = {
                srvyEnfcYy : $this.trgtDetlParams.srvyEnfcYy 
              , srvyDivCd  : $this.trgtDetlParams.srvyDivCd 
              , divCd      : 'srvyTrgt'
            };

            $this.trgtDetlList.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   console.log(response.data.rtnData);
                if ( response.data.rtnCd === '00' )
                {
                    $this.trgtDetlList.srvyNmList = response.data.rtnData.srvyNmList;
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        //설문대상 상세 조회
        searchSrvyTrgtDetlList: function(isSearch)
        {
            let $this  = this;
            $this.trgtDetlList.srvyTrgtList  = [];
            $this.trgtDetlList.selectedData  = null;
            if ( isSearch ) 
            {
                $this.trgtDetlParams.currentIndex = 0;
                $this.trgtDetlParams.first        = 0;
            }
            let params = _.extend({}, $this.trgtDetlParams);
            $this.doPost("/ses/stnd/srvyTrgtMng/searchSrvyTrgtDetlList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.trgtDetlList.srvyTrgtList = response.data.rtnData.srvyTrgtList;
                    $this.trgtDetlParams.totalCount = response.data.totalCount;
                }
                else
                {
                    $this.trgtBaseParams.totalCount = 0;
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageDetl(event) 
        {
            console.log(event);
            this.trgtDetlParams.currentIndex = event.page;
            this.searchSrvyTrgtDetlList(false);
        },
        valid: function()
        {
            let $this = this;
            
            if(WebUtil.isNull($this.trgtDetlList.selectedData)) 
            {
                alert("선택 된 데이터가 없습니다");
                return false;
            }
            return true;

        },
        //설문대상 저장
        saveSrvyTrgtData: function(crud)
        {
            let $this = this;
            
            if(!$this.valid())
            {
                return false;
            }
            $this.trgtDetlList.crud = crud;

            let params =  {
                'crud'         : $this.authDetlList.crud
              , 'userId'       : $this.authDetlList.userId 
              , 'selectedData' : $this.authDetlList.selectedData
            };
            
            $this.doPost("/ses/stnd/srvyTrgtMng/saveSrvyTrgtData.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.searchSrvyTrgtBaseList(false);
                    $this.searchSrvyTrgtDetlList(false);
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                    $this.searchSrvyTrgtBaseList(true);
                    $this.searchSrvyTrgtDetlList(true);
                }
            });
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
