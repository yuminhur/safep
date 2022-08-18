<template> 
    <div class="w1800 cont center">
        <div class="tit_a">결과 조회 권한 관리</div>
        <br><br>
        <div class="border_box_n">
             <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="authBaseParams.srvyEnfcYy" :options="authBaseList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도" />
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="authBaseParams.srvyDivCd" :options="authBaseList.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" />
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srvyNm" placeholder="설문 명" />
                </li>
                <!-- 조회자 -->
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srchUserOrgFullNm" placeholder="소속" />
                    <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srchUserNm" placeholder="성명" />
                </li>
                <li>
                    <span class="dot_text">ID</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srchUserId" placeholder="ID" />
                </li>
                <!-- 대상자 -->
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.trgtUserOrgFullNm" placeholder="소속" />
                    <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.trgtUserNm" placeholder="성명" />
                </li>
                <li>
                    <span class="dot_text">ID</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.trgtUserId" placeholder="ID" />
                </li>
            </ul>
            <a class="btn_next_m" v-on:click="searchRsltSrchAuthBaseList(true)">검색</a>
        </div>
        <!-- 권한 기본 리스트 영역 -->
        <div class="border_box">
            <DataTable 
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="authBaseParams.rowCount"
            :rowsPerPageOptions="[5,10,15]" 
            responsiveLayout="scroll"
            v-model:first="authBaseParams.first"

            :value="authBaseList.rsltSrchAuthList"
            :lazy="true" 
            :totalRecords="authBaseParams.totalCount"
            :loading="authBaseParams.loading"
            @page="onPageAuthBase($event)"
            :rowHover="true" 
            :resizableColumns="true" 
            >   
              <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header ="설문 정보"   :colspan="3" ></Column>
                        <Column header ="조회자 정보" :colspan="3" ></Column>
                        <Column header ="대상자 정보" :colspan="3" ></Column>                                                
                    </Row>
                    <Row>
                        <Column v-for="col of authBaseList.colModelsSrchBase" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" ></Column>
                    </Row>
                </ColumnGroup> 
                <!-- 리스트 -->
                <Column v-for="col of authBaseList.colModelsSrchBase" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
            </DataTable>
        </div>
        <!-- 결과 조회 권한 상세 -->
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="authDetlParams.srvyEnfcYy" :options="authBaseList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도" v-on:change="selectDetlSrvyEnfcYy"/>
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="authDetlParams.srvyDivCd" :options="authBaseList.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" v-on:change="selectSrvyDivCd"/>
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <Dropdown v-model="authDetlParams.srvyNo" :options="authDetlList.srvyNmList" optionLabel="srvyNm" optionValue="srvyNo" placeholder="설문명" :disabled="authDetlParams.srvyDivCd == '' || authDetlList.srvyNmList == '' " v-on:change="selectSrvyNm"/>
                </li>
            </ul>
            <Button :disabled="authDetlParams.srvyNo == ''">권한등록</Button>
        </div>
        <!-- 권한 상세 리스트 영역 -->
        <div class="border_box" v-if = "authDetlList.rsltSrchAuthList != '' && authDetlList.rsltSrchAuthList != null ">
            <!-- 테이블 시작 -->
            <DataTable 
                ref="dt"
                dataKey="id"
                :paginator="true"
                v-model:rows="authDetlParams.rowCount"
                :rowsPerPageOptions="[5,10,15]" 
                responsiveLayout="scroll"
                v-model:first="authDetlParams.first"
                
                :value="authDetlList.rsltSrchAuthList"
                :lazy="true" 
                :totalRecords="authDetlParams.totalCount"
                @page="onPageAuthDetl($event)"
                v-model:selection="authDetlList.selectedData" 
                :rowHover="true" 
                :resizableColumns="true" 
            >   
                <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header ="선택"       :rowspan="2"></Column>
                        <Column header ="조회자 정보" :colspan="3" ></Column>
                        <Column header ="대상자 정보" :colspan="3" ></Column>                                                
                    </Row>
                    <Row>
                        <Column v-for="col of authDetlList.colModelsSrchDetl" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" :selectionMode="col.selectionMode" :headerStyle="col.headerStyle" ></Column>
                    </Row>
                </ColumnGroup> 
                <!-- 리스트 -->    
                <Column field="result" header="선택">
                    <template #body="{data}">
                        <Checkbox :name="data" :value="data"  v-model="authDetlList.selectedData"></Checkbox>
                    </template>
                </Column>  
                <Column v-for="col of authDetlList.colModelsSrchDetl" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" :selectionMode="col.selectionMode" :headerStyle="col.headerStyle" ></Column>
            </DataTable>
            <div class="center">
                <a class="btn_pre_lg center"  v-on:click="saveRsltSrchAuthData('D')">삭제</a>
                <a class="btn_next_lg center" v-on:click="saveRsltSrchAuthData('C')">저장</a>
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
            //결과 조회 권한 기본 params
            authBaseParams : {
                paging            : 'Y'
              , rowCount          : 5
              , currentIndex      : 0
              , totalCount        : 0
              , first             : 0
              , userId            : '' //사용자_ID
              , srvyEnfcYy        : '' //설문_시행_년
              , srvyDivCd         : '' //설문_구문_코드
              , srvyNm            : '' //설문_명
              , srchUserOrgFullNm : '' //조회_자_부서_전체_명
              , srchUserNm        : '' //조회_자_명
              , srchUserId        : '' //조회_자_ID
              , trgtUserOrgFullNm : '' //대상_자_부서_전체_명
              , trgtUserNm        : '' //대상_자_명
              , trgtUserId        : '' //대상_자_ID
            },
            authBaseList: {
                srvyEnfcYyList    : [] //설문_시행_년_리스트
              , srvyDivCdList     : [ {cdVal:'WORK_CHAR', cdNm:'근로자 특성'}
                                     ,{cdVal:'JOB_STRS' , cdNm:'직무 스트레스'}
                                    ] //설문_구분_코드_리스트
              , rsltSrchAuthList  : [] //결과_조회_권한_리스트
              , colModelsSrchBase : ''
            },
            //결과 조회 권한 상세 params
            authDetlParams : {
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
            authDetlList : {
                crud              : ''
              , userId            : ''   //사용자_ID
              , srvyNmList        : []   //설문_명_리스트
              , rsltSrchAuthList  : []   //결과_조회_권한_리스트
              , selectedData      : null //선택된 행
              , colModelsSrchDetl : ''
            }
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initGridSrchBase();               //그리드 생성(상단)
            $this.initGridSrchDetl();               //그리드 생성(하단)
            $this.initData(); 
            $this.searchRsltSrchAuthBaseList(true); //결과조회권한 기본 리스트 조회
        },
        initData: function()
        {
            let $this = this;
            $this.initCdList();

            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {   
                $this.authDetlList.userId     = userInfo.userId;
            }
            
            //설문 관리에서 넘어올 시
            let rsltSrchAuthInfo = WebUtil.getStorageData('');
            if(WebUtil.isNotNull(rsltSrchAuthInfo))
            {
                $this.authDetlParams.srvyEnfcYy = rsltSrchAuthInfo.srvyEnfcYy ;
                $this.authDetlParams.srvyDivCd  = rsltSrchAuthInfo.srvyDivCd  ;
                $this.authDetlParams.srvyNo     = rsltSrchAuthInfo.srvyNo     ;
                
                $this.searchRsltSrchAuthDetlList(true);
            }
            WebUtil.removeStorageData('');
            
        },
        initCdList: function()
        {
            let $this = this;
            $this.getCurYrList(5,$this.authBaseList.srvyEnfcYyList);    
        },
        //결과 조회 권한 기본 그리드 init
        initGridSrchBase: function()
        {
            let $this = this;
            $this.authBaseList.colModelsSrchBase  = 
            ([          
                {field: "srvyEnfcYy"         , header: "시행 연도"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srvyDivCdNm"        , header: "설문 구분"      , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "srvyNm"             , header: "설문 명"        , hidden : false ,  sortable: true , bodyStyle: {}                           },
                {field: "srchUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "srchUserNm"         , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srchUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "trgtUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "trgtUserNm"         , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     }
            ])
        },
        //결과 조회 권한 기본 리스트 조회
        searchRsltSrchAuthBaseList: function(isSearch)
        {
            let $this = this;
            
            $this.authBaseList.rsltSrchAuthList = [];

            if ( isSearch ) 
            {
                $this.authBaseParams.currentIndex = 0;
                $this.authBaseParams.first        = 0;
            }
            let params = _.extend({}, $this.authBaseParams);
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthBaseList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.authBaseList.rsltSrchAuthList = response.data.rtnData.rsltSrchAuthList;
                    $this.authBaseParams.totalCount     = response.data.totalCount;
                }
                else
                {
                    $this.authBaseParams.totalCount = 0;
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageAuthBase(event) {
            console.log(event);
            this.authBaseParams.currentIndex = event.page;
            this.searchRsltSrchAuthBaseList(false);
        },
        //결과 조회 권한 상세 그리드 init
        initGridSrchDetl: function()
        {
            let $this = this;
            $this.authDetlList.colModelsSrchDetl  = 
            ([
                {field: "srchUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'}       },
                {field: "srchUserNm"         , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srchUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'}       },
                {field: "trgtUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'}       },
                {field: "trgtUserNm"         , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'}       },
            ])
        },
        //시행_연도-선택
        selectDetlSrvyEnfcYy: function()
        {
            let $this = this;
            $this.authDetlParams.srvyDivCd = '' ;
            $this.authDetlParams.srvyNo    = '' ;
            $this.authDetlParams.srvyNm    = '' ;
            $this.authDetlList.rsltSrchAuthList = [];
        }, 
        //설문_구분_선택
        selectSrvyDivCd: function()
        {
            let $this = this;
            $this.authDetlParams.srvyNm = '' ;
            $this.authDetlParams.srvyNo = '' ;
            $this.authDetlList.rsltSrchAuthList = [];
            $this.searchSrvyNm();
        },
        //설문_명_선택
        selectSrvyNm: function()
        {
            let $this = this;
            $this.searchRsltSrchAuthDetlList(true);
        },
        //설문_명 조회
        searchSrvyNm: function()
        {
            let $this  = this;
            let params = {
                srvyEnfcYy : $this.authDetlParams.srvyEnfcYy 
              , srvyDivCd  : $this.authDetlParams.srvyDivCd 
              , divCd      : 'rsltSrchAuth'
            };

            $this.authDetlList.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.authDetlList.srvyNmList = response.data.rtnData.srvyNmList;
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        //결과 조회 권한 상세 리스트 조회
        searchRsltSrchAuthDetlList: function(isSearch)
        {
            let $this  = this;
            $this.authDetlList.rsltSrchAuthList = [];
            // $this.authDetlList.selectedData     = null;
            if ( isSearch ) 
            {
                $this.authDetlParams.currentIndex = 0;
                $this.authDetlParams.first        = 0;
            }
            let params = _.extend({}, $this.authDetlParams);
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthDetlList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.authDetlList.rsltSrchAuthList = response.data.rtnData.rsltSrchAuthList;
                    $this.authDetlParams.totalCount     = response.data.totalCount;
                }
                else
                {
                    $this.authBaseParams.totalCount = 0;
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageAuthDetl(event) 
        {
            console.log(event);
            this.authDetlParams.currentIndex = event.page;
            this.searchRsltSrchAuthDetlList(false);
        },
        valid: function()
        {
            let $this = this;
            
            if(WebUtil.isNull($this.authDetlList.selectedData)) 
            {
                alert("저장 데이터가 없습니다.");
                return false;
            }
            return true;
        },
        //결과조회권한 저장
        saveRsltSrchAuthData: function(crud)
        {
            let $this = this;
            
            if(!$this.valid())
            {
                return false;
            }
            $this.authDetlList.crud = crud;

            let params =  {
                'crud'         : $this.authDetlList.crud
              , 'userId'       : $this.authDetlList.userId 
              , 'selectedData' : $this.authDetlList.selectedData
            };
            
            $this.doPost("/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.searchRsltSrchAuthBaseList(false);
                    $this.searchRsltSrchAuthDetlList(false);
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                    $this.searchRsltSrchAuthBaseList(true);
                    $this.searchRsltSrchAuthDetlList(true);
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
