<template>
    <div class="w1800 cont center">
        <div class="tit_a">결과 조회 권한 관리</div>
        <br><br>
        <div class="search_list_wrap">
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
                </ul>
            </div>
            <div class="authority_list_wrap">
                <div>
                    <span class="authority_tit">조회자</span>
                    <ul class="search_list authority_list">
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
                    </ul>
                </div>
                <div>
                    <span class="authority_tit">대상자</span>
                    <ul class="search_list authority_list">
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
                </div>
            </div>
        </div>
        <div><a class="btn_next_m" v-on:click="searchRsltSrchAuthBaseList(true)">검색</a></div>
        <br><br>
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
                <!-- 리스트 -->
                <Column v-for="col of authBaseList.colModelsSrchBase" :key="col.field" :field="col.field" :header="col.header" :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
            </DataTable>
            <br><br><br>
            <DataTable 
                ref="dt"
                dataKey="id"
                :paginator="true"
                v-model:rows="authDetlParams.rowCount"
                :rowsPerPageOptions="[5,10,15]" 
                responsiveLayout="scroll"
                v-model:first="authDetlParams.first"
                paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink CurrentPageReport RowsPerPageDropdown" 
                
                :value="authDetlList.rsltSrchAuthList"
                :lazy="true" 
                :totalRecords="authDetlParams.totalCount"
                @page="onPageAuthDetl($event)"
                v-model:selection="authDetlList.selectedData" 
                :rowHover="true" 
                :resizableColumns="true" 
            >   
                <template #header>
                    <div class="table_header_wrap_l">
                        <div style="text-align:left">
                            <div>
                                <Dropdown v-model="authDetlParams.srvyEnfcYy" :options="authBaseList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도" v-on:change="selectDetlSrvyEnfcYy"/>
                            </div>
                            <div>
                                <Dropdown v-model="authDetlParams.srvyDivCd" :options="authBaseList.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" v-on:change="selectSrvyDivCd"/>
                            </div>
                            <div>
                                <Dropdown v-model="authDetlParams.srvyNo" :options="authDetlList.srvyNmList" optionLabel="srvyNm" optionValue="srvyNo" placeholder="설문명" :disabled="authDetlParams.srvyDivCd == '' || authDetlList.srvyNmList == '' " v-on:change="selectSrvyNm"/>
                            </div>
                        </div>
                        <div>
                            <Button label="권한등록" class="authority_btn p-button-sm" v-on:click="regSrchAuth" :disabled="authDetlParams.srvyNo == '' "/>
                        </div>
                    </div>
                    <!-- 행추가 행삭제 -->
                    <div style="text-align:right">
                        <!-- <a class="table_icons"  v-on:click="addRow"><i class="pi pi-plus" ></i></a> -->
                        <a href="#none" class="table_icons"  v-on:click="delRow"><i class="pi pi-minus" ></i></a>
                    </div>
                </template>
                <!-- 헤더 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column style="width:5%">
                            <template #header>
                                <Checkbox name="" :value="authDetlList.colModelsSrchDetl"  v-model="authDetlList.selectedData"/>
                            </template>
                        </Column>                                           
                        <Column v-for="col of authDetlList.colModelsSrchDetl" :key="col.field" :header="col.header" :hidden="col.hidden"  :field="col.field" :selectionMode="col.selectionMode" :headerStyle="col.headerStyle" ></Column>
                    </Row>
                </ColumnGroup> 
                <!-- 리스트 -->    
                <Column field="result" header="선택">
                    <template #body="{data}">
                        <Checkbox :value="data"  v-model="authDetlList.selectedData"></Checkbox>
                    </template>
                </Column>  
                <Column v-for="col of authDetlList.colModelsSrchDetl" :key="col.field" :field="col.field"  :header="col.header"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" :selectionMode="col.selectionMode" :headerStyle="col.headerStyle" ></Column>
            </DataTable>
            <a class="btn_next_m" v-on:click="saveRsltSrchAuthData()">저장</a>
        </div>  
    </div>
    <!--검색 트리-->
    <!-- <div class="popup_wrap" v-show="authReg.modalShow">
        <div class="popup_box center">
            <a class="popup_close" v-on:click="authReg.modalShow= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="trees_wrap center">
                <ul>
                    <li v-for = "(item, idx) in authDetlList.rsltSrchAuthList" :key = "idx">
                        <Checkbox :value="item"  v-model="authReg.selectedData" v-on:click="checkedData"></Checkbox>
                        <span>{{item.srchUserNm}}</span> <span>{{item.trgtUserNm}}</span>
                    </li>
                </ul>
                <div>
                    <div class="tit_c">조회자</div>
                    <div class="tree_wrap">
                        <Tree :value="authDetlList.rsltSrchAuthList" selectionMode="checkbox" v-model:selectionKeys="authReg.selectedKeys3"
                            @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                        </Tree>
                    </div>
                </div>
                <div>
                    <div class="tit_c">대상자</div>
                    <div class="tree_wrap">
                        <Tree :value="authReg.nodes" selectionMode="checkbox" v-model:selectionKeys="authReg.selectedKeys3"
                            @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                        </Tree>
                    </div>
                </div>
            </div>
            <a class="btn_next_sm" v-on:click="selectData">선택</a>
        </div>
    </div> -->
    <orgPersonTree ref="orgPersonTreePopup" @selectOrg="selectedOrgList"></orgPersonTree>
</template>

<script>
import InputText   from 'primevue/inputtext'            ;
import Dropdown    from 'primevue/dropdown'             ;
import DataTable   from 'primevue/datatable'            ;
import Column      from 'primevue/column'               ; 
import ColumnGroup from 'primevue/columngroup'          ;
import Row         from 'primevue/row'                  ;
import Button      from 'primevue/button'               ;
import Checkbox    from 'primevue/checkbox'             ;
//import orgPersonTree     from '@/components/orgPersonTree.vue'      ;
import baseMixins  from '@/views/mixins/baseMixins.vue' ;
import {WebUtil  } from '@/utils/webUtil.js'            ;
import { SessionUtil} from '@/utils/sessionUtil.js'     ;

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
      , Checkbox
      , orgPersonTree
      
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
              , srvyNo            : '1' //설문_번호
              , srvyEnfcYy        : '' //설문_시행_년
              , srvyDivCd         : '' //설문_구문_코드
              , srvyNm            : '' //설문_명
            },
            authDetlList : {
                userId            : ''   //사용자_ID
              , srvyNmList        : []   //설문_명_리스트
              , rsltSrchAuthList  : []   //결과_조회_권한_리스트
              , selectedData      : null //선택된 행
              , delList           : []   //삭제 리스트
              , insertList        : []   //추가 리스트
              , colModelsSrchDetl : ''
            },
            //권한등록
            authReg : 
            {
                modalShow     : false
              , nodes         : []
              , selectedKeys3 : null
              , selectedData  : []
            }
        }
    },
    methods: {
        selectedOrgList: function(data) {
            console.log(data);
        },
        //모달 내용 체크 시
        checkedData: function()
        {
            let $this = this;
            console.log($this.authReg.selectedData);
        },
        selectData: function(){
            let $this = this;
            $this.authReg.modalShow = false;
            $this.addRow($this.authReg.selectedData);
        },  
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
            
            //행추가 행삭제 테스트용
            $this.searchRsltSrchAuthDetlList(true); //결과조회권한 기본 리스트 조회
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

                    _.forEach($this.authDetlList.rsltSrchAuthList, function(detlAuth){
                        detlAuth['crud']='U';
                    });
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
            
            if($this.authDetlList.selectedData == null)
            {
                alert("선택 된  데이터가 없습니다.");
                return false;
            }
            if($this.authDetlList.selectedData.length == 0 )
            {
                alert("선택 된  데이터가 없습니다.");
                return false;
            }
            return true;
        },
        //결과조회권한 저장
        saveRsltSrchAuthData: function()
        {
            let $this = this;
            if(!$this.valid())
            {
                return false;
            }            
            _.forEach($this.authDetlList.selectedData, function(selectedData)
            {    
                //insertList에 저장 된 값인지
                let newValied = _.findIndex($this.authDetlList.insertList, function(insertData)
                {
                    return selectedData.srchUserId == insertData.srchUserId && selectedData.trgtUserId == insertData.trgtUserId;
                });

                //insert리스트에 추가
                if(selectedData.crud == 'C' && newValied == -1 )
                {
                    $this.authDetlList.insertList.push(selectedData);
                }
            });

            console.log('삭제리스트얌');
            console.log($this.authDetlList.delList);
            
            console.log('추가리스트얌');
            console.log($this.authDetlList.insertList);


            //변경 내용 없을 시 조회만 실행
            if($this.authDetlList.delList.length == 0 || $this.authDetlList.delList == null  && $this.authDetlList.insertList.length == 0 || $this.authDetlList.insertList == null )
            {
                $this.searchRsltSrchAuthBaseList(false);
                $this.searchRsltSrchAuthDetlList(false);
                 
                console.log('저장 안 탔지롱');
                return false;
            }
            let params =  {
                'userId'       : $this.authDetlList.userId 
              , 'delList'      : $this.authDetlList.delList
              , 'insertList'   : $this.authDetlList.insertList
            };

            $this.doPost("/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss", params).then(function(response)
            {
                console.log('저장 타버렸지롱');
                if ( response.data.rtnCd === '00' )
                {
                    
                    $this.authDetlList.selectedData = []; //선택 리스트 초기화
                    $this.authDetlList.delList      = []; //삭제 리스트 초기화
                    $this.authDetlList.insertList   = []; //추가 리스트 초기화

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
        },
        //행_추가
        addRow(data) {
            let $this = this;
            // $this.authDetlParams.first = $this.authDetlList.length();
            _.forEach(data, function(data){
                //현재 페이지에 있는 값인지
                let oldValied = _.findIndex($this.authDetlList.rsltSrchAuthList, function(oldData)
                {
                    return oldData.srchUserId == data.srchUserId && oldData.trgtUserId == data.trgtUserId;
                });
                
                if( oldValied == -1){
                    $this.authDetlParams.rowCount = $this.authDetlParams.rowCount+1;

                    $this.authDetlList.rsltSrchAuthList.push({
                    'Seq'               : $this.authDetlList.rsltSrchAuthList.length+1
                    , 'crud'              : 'C'
                    , 'srchAuthNo'        : ''
                    , 'srchUserId'        : 'test'
                    , 'srchUserNm'        : data.srchUserNm
                    , 'srchUserOrgFullNm' : data.srchUserOrgFullNm
                    , 'srvyDivCd'         : $this.authDetlParams.srvyDivCd
                    , 'srvyDivCdNm'       : $this.authDetlParams.srvyDivCdNm
                    , 'srvyEnfcYy'        : $this.authDetlParams.srvyEnfcYy
                    , 'srvyNm'            : $this.authDetlParams.srvyNm 
                    , 'srvyNo'            : $this.authDetlParams.srvyNo    
                    , 'trgtUserId'        : data.trgtUserId
                    , 'trgtUserNm'        : data.trgtUserNm
                    , 'trgtUserOrgFullNm' : data.trgtUserOrgFullNm
                    });
                }
            });
        },
        //행_삭제
        delRow() 
        {
            let $this = this;
            _.forEach($this.authDetlList.selectedData, function(selectData)
            {
                //삭제 리스트에 없는 값 && crud가 'U' 이면 추가 리스트에 추가
                if(selectData.crud == 'U' && _.findIndex($this.authDetlList.delList, selectData) == -1)
                {
                    $this.authDetlList.delList.push(selectData);
                }
                //화면에 보여지는 리스트에서 제거
                let idx = _.findIndex($this.authDetlList.rsltSrchAuthList, selectData);
                $this.authDetlList.rsltSrchAuthList.splice(idx, 1);

                //선택데이터 초기화
                $this.authDetlList.selectedData = [];
            });
        },
        //권한등록
        regSrchAuth: function()
        {
            let $this = this;
            //$this.authReg.modalShow = true;
            $this.$refs.orgPersonTreePopup.openPopup();
        },
        onNodeSelect: function(node) {
            console.log('onNodeSelect');
            console.log(node);
            console.log(this.selectedKeys3);
        },
        onNodeUnselect: function(node) {
            console.log('onNodeUnselect');
            console.log(node);
            console.log(this.selectedKeys3);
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
