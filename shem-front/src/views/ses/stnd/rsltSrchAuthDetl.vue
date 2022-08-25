<template>
    <div class="popup_wrap">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="closePopup"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <!-- 설문 선택 영역 -->
            <div class="authority_search">
                <ul class="search_list">
                    <li>
                        <span class="dot_text">시행 연도</span><br>
                        <Dropdown 
                        v-model="srvyInfo.srvyEnfcYy" :options="codes.srvyEnfcYyList"  optionLabel="cdNm"   optionValue="cdVal" placeholder="시행연도" @change="selectSrvyEnfcYy"/>
                    </li>
                    <li>
                        <span class="dot_text">설문 구분</span><br>
                        <Dropdown v-model="srvyInfo.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" @change="selectSrvyDivCd"/>
                    </li>
                    <li>
                        <span class="dot_text">설문 명</span><br>
                        <Dropdown v-model="srvyInfo.srvyNo" :options="codes.srvyNmList" optionLabel="srvyNm"  optionValue="srvyNo" placeholder="설문명" :disabled="srvyInfo.srvyDivCd == '' || codes.srvyNmList == '' " v-on:change="test"/>
                    </li>
                    <li>
                    </li>
                </ul>
            </div>
            <br>
            <div class="authority_popup_tit">
                <div class="dot_text left">조회자</div>
                <div class="dot_text left">대상자</div>
            </div>
            <!-- 조회자 영역 -->
            <div class="authority_popup">
                <div class=" border_box left">
                    <!-- 검색 영역 -->
                    <ul class="search_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.srchUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchSrchAuth(true)"/>
                            <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                        </li>
                        <li>
                            <span class="dot_text">성명</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.srchUserNm" placeholder="성명" v-on:keyup.enter="searchSrchAuth(true)"/>
                        </li>
                        <li>
                            <span class="dot_text">ID</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.srchUserId" placeholder="ID" v-on:keyup.enter="searchSrchAuth(true)"/>
                        </li>
                        <li>
                            <Button label="검색" class="authority_btn p-button-sm" v-on:click="searchSrchAuth(true)" />
                        </li>
                    </ul>
                    <div class="line"></div>

                    <!-- 조회자 조회목록 -->
                    <DataTable  
                        class="p-datatable-sm"  
                        dataKey="id1"
                        :paginator="true"
                        v-model:rows="srchAuthInfo.rowCount"
                        :rowsPerPageOptions="[5,10,15]" 
                        responsiveLayout="scroll"
                        v-model:first="srchAuthInfo.first"

                        :value="srchAuthInfo.srchRsltList"
                        :lazy="true" 
                        :totalRecords="srchAuthInfo.totalCount"
                        @page="onPageSrchAuth($event)"
                        :rowHover="true" 
                    >   
                        <template #header>
                            <span class="authority_list_tit">조회목록</span>
                            <div style="text-align:right;">
                                <Button v-if="srchAuthInfo.selectedData.length !== 0 " class="table_icons_s" icon="pi pi-plus"  v-on:click="moveRow('srch')"></Button>
                                <Button v-else icon="pi pi-plus" class="table_icons_s" style="background-color: #F5F5F5;" ></Button>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:6%">
                                    <template #header>
                                        <Checkbox name="srchRslt" v-model="srchAuthInfo.rsltCheckAll" value="Y" :binary="true" true-value="Y" false-value="N"  v-on:change="selectAll(srchAuthInfo.srchRsltList)" />
                                    </template>
                                </Column>
                                <Column v-for="col of srchAuthInfo.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :headerStyle="col.headerStyle"></Column>
                                <Column style="width:6%"></Column>
                           </Row>
                        </ColumnGroup>
                        <Column field="result" header="선택">
                            <template #body="{data}">
                                <Checkbox :name="data" :value="data" v-model="srchAuthInfo.selectedData"></Checkbox>
                            </template>
                        </Column>  
                        <Column v-for="col of srchAuthInfo.colModels" :key="col.field" :field="col.field" :hidden="col.hidden" :bodyStyle="col.bodyStyle" :headerStyle="col.headerStyle"></Column>
                        <Column field="result" header="추가">
                            <template #body="{data}">
                                <Button icon="pi pi-plus" class="table_icons_s"  :name="data" :value="data"  v-model="srchAuthInfo.selectedData"  v-on:click="rowPlusBtn(data,'srch')"></Button>
                            </template>
                        </Column>  
                    </DataTable>
                    <div class="line"></div>

                    <!-- 조회자  저장목록 -->
                    <DataTable  
                        class="p-datatable-sm"  
                        dataKey="id2"
                        responsiveLayout="scroll"
                        :value="srchAuthInfo.insertList"
                        :rowHover="true" 
                    >   
                        <template #header>
                            <!-- 아래로 추가 -->
                            <span class="authority_list_tit"> 저장목록</span>
                            <div style="text-align:right;">
                                <Button v-if="srchAuthInfo.insertSelectedData.length !== 0 " class="table_icons_s" icon="pi pi-minus"  v-on:click="delRow('srch')"></Button>
                                <Button v-else icon="pi pi-minus" class="table_icons_s" style="background-color: #F5F5F5;" ></Button>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:6%">
                                    <template #header>
                                        <Checkbox name="srchInsert" v-model="srchAuthInfo.isrtCheckAll" value="Y" :binary="true" true-value="Y" false-value="N"  v-on:change="selectAll(srchAuthInfo.insertList)" />
                                    </template>
                                </Column>
                                <Column v-for="col of srchAuthInfo.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :headerStyle="col.headerStyle"></Column>
                                <Column style="width:6%"></Column>
                           </Row>
                        </ColumnGroup>
                        <Column field="result">
                            <template #body="{data}">
                                <Checkbox :name="data" :value="data"  v-model="srchAuthInfo.insertSelectedData"></Checkbox>
                            </template>
                        </Column>  
                        <Column v-for="col of srchAuthInfo.insertColModels" :key="col.field" :field="col.field" :header="col.header" :hidden="col.hidden" :bodyStyle="col.bodyStyle" :headerStyle="col.headerStyle" ></Column>
                        <Column field="result" header="삭제">
                            <template #body="{data}">
                             <Button icon="pi pi-minus" class="table_icons_s" :name="data" :value="data"  v-model="srchAuthInfo.insertSelectedData"  v-on:click="rowMinusBtn(data,'srch')"></Button>
                            </template>
                        </Column>  
                    </DataTable>
                </div>
                <!-- 대상자 영역 -->
                <div class=" border_box right">
                    <ul class="search_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.trgtUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchTrgtAuth(true)"/>
                            <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                        </li>
                        <li>
                            <span class="dot_text">성명</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.trgtUserNm" placeholder="성명" v-on:keyup.enter="searchTrgtAuth(true)"/>
                        </li>
                        <li>
                            <span class="dot_text">ID</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.trgtUserId" placeholder="ID" v-on:keyup.enter="searchTrgtAuth(true)"/>
                        </li>
                        <li>
                            <Button label="검색" class="authority_btn p-button-sm" v-on:click="searchTrgtAuth(true)" />
                        </li>
                    </ul>
                    <div class="line"></div>
                    <!-- 대상자 조회목록 -->
                    <DataTable  
                        class="p-datatable-sm"  
                        dataKey="id3"
                        :paginator="true"
                        v-model:rows="trgtAuthInfo.rowCount"
                        :rowsPerPageOptions="[5,10,15]" 
                        responsiveLayout="scroll"
                        v-model:first="trgtAuthInfo.first"

                        :value="trgtAuthInfo.trgtRsltList"
                        :lazy="true" 
                        :totalRecords="trgtAuthInfo.totalCount"
                        @page="onPageTrgtAuth($event)"
                        :rowHover="true" 
                    >   
                        <template #header>
                            <!-- 아래로 추가 -->
                            <span class="authority_list_tit">조회목록</span>
                            <div style="text-align:right;">
                                <Button v-if="trgtAuthInfo.selectedData.length !== 0 " class="table_icons_s" icon="pi pi-plus"  v-on:click="moveRow('trgt')"></Button>
                                <Button v-else icon="pi pi-plus" class="table_icons_s" style="background-color: #F5F5F5;" ></Button>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:6%">
                                    <template #header>
                                        <Checkbox name="trgtRslt" v-model="trgtAuthInfo.rsltCheckAll" value="Y" :binary="true" true-value="Y" false-value="N"  v-on:change="selectAll(trgtAuthInfo.trgtRsltList)" />
                                    </template>
                                </Column>
                                <Column v-for="col of trgtAuthInfo.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :headerStyle="col.headerStyle"></Column>
                                <Column style="width:6%"></Column>
                           </Row>
                        </ColumnGroup>
                        <Column field="result">
                            <template #body="{data}">
                                <Checkbox :name="data" :value="data"  v-model="trgtAuthInfo.selectedData"></Checkbox>
                            </template>
                        </Column>  
                        <Column v-for="col of trgtAuthInfo.colModels" :key="col.field" :field="col.field" :hidden="col.hidden" :bodyStyle="col.bodyStyle" :headerStyle="col.headerStyle" ></Column>
                        <Column field="result" header="추가">
                            <template #body="{data}">
                                <Button icon="pi pi-plus" class="table_icons_s"  :name="data" :value="data"  v-model="trgtAuthInfo.selectedData"  v-on:click="rowPlusBtn(data,'trgt')"></Button>
                            </template>
                        </Column>  
                    </DataTable>
                    <div class="line"></div>
                    <!-- 조회자  저장목록 -->
                    <DataTable  
                        class="p-datatable-sm"  
                        dataKey="id4"
                        responsiveLayout="scroll"
                        :value="trgtAuthInfo.insertList"
                        :rowHover="true" 
                    >   
                        <template #header>
                            <!-- 아래로 추가 -->
                            <span class="authority_list_tit"> 저장목록</span>
                            <div style="text-align:right;">
                                <Button v-if="trgtAuthInfo.insertSelectedData.length !== 0 " class="table_icons_s" icon="pi pi-minus"  v-on:click="delRow('trgt')"></Button>
                                <Button v-else icon="pi pi-minus" class="table_icons_s" style="background-color: #F5F5F5;" ></Button>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:6%">
                                    <template #header>
                                        <Checkbox name="trgtInsert" v-model="trgtAuthInfo.isrtCheckAll" value="Y" :binary="true" true-value="Y" false-value="N"  v-on:change="selectAll('trgtInsert')" />
                                    </template>
                                </Column>
                                <Column v-for="col of trgtAuthInfo.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :headerStyle="col.headerStyle"></Column>
                                <Column style="width:6%"></Column>
                           </Row>
                        </ColumnGroup>
                        <Column field="result">
                            <template #body="{data}">
                                <Checkbox :name="data" :value="data"  v-model="trgtAuthInfo.insertSelectedData"></Checkbox>
                            </template>
                        </Column>  
                        <Column v-for="col of trgtAuthInfo.insertColModels" :key="col.field" :field="col.field" :hidden="col.hidden" :bodyStyle="col.bodyStyle" :headerStyle="col.headerStyle" ></Column>
                        <Column field="result" header="삭제">
                            <template #body="{data}">
                             <Button icon="pi pi-minus" class="table_icons_s" :name="data" :value="data"  v-model="trgtAuthInfo.insertSelectedData"  v-on:click="rowMinusBtn(data,'trgt')"></Button>
                            </template>
                        </Column>  
                    </DataTable>
                </div>
            </div>
            <a class="btn_next_m" v-on:click="saveRsltSrchAuth">저장</a>
        </div>
    </div>
</template>

<script>
import baseMixins    from '@/views/mixins/baseMixins.vue'    
import {SessionUtil} from '@/utils/sessionUtil';
import InputText     from 'primevue/inputtext' 
import Dropdown      from 'primevue/dropdown'
import Checkbox      from 'primevue/checkbox'
import DataTable     from 'primevue/datatable'
import Row           from 'primevue/row'
import ColumnGroup   from 'primevue/columngroup'
import Column        from 'primevue/column'
import Button        from 'primevue/button'
import { WebUtil } from '@/utils/webUtil';

export default {
    mixins: [baseMixins],
    components: {
        InputText
      , Dropdown
      , DataTable
      , Column
      , Button
      , ColumnGroup
      , Row
      , Checkbox
    },
    data: function() {
        return {
            params:{
                userId:'' 
              , srchUserOrgFullNm : '' //조회자_부서_전체_명
              , srchUserNm        : '' //조회자_명
              , srchUserId        : '' //조회자_ID
              , trgtUserOrgFullNm : '' //대상자_부서_전체_명
              , trgtUserNm        : '' //대상자_명
              , trgtUserId        : '' //대상자_ID  
            },
            srvyInfo:{            
                srvyEnfcYy: ''             //설문_시행_년             
              , srvyDivCd : ''             //설문_구분_코드
              , srvyNo    : ''             //설문_번호
              , divCd     : 'rsltSrchAuth' //설문명_조회_시_구분_코드
            },
            //조회자권한정보
            srchAuthInfo:{
                paging        : 'Y'
              , rowCount      : 5
              , currentIndex  : 0
              , totalCount    : 0
              , first         : 0
              , colModels     : []
              , srchRsltList  : [] //조회자_결과_리스트
              , selectedData  : [] //선택 리스트
              , insertSelectedData : [] // 삭제 선택 리스트
              , insertList    : [] //삭제 리스트
              , rsltCheckAll  :''
              , isrtCheckAll  :''
            },
            //대상자권한정보
            trgtAuthInfo:{
                paging        : 'Y'
              , rowCount      : 5
              , currentIndex  : 0
              , totalCount    : 0
              , first         : 0
              , colModels     : []
              , insertColModels : []
              , trgtRsltList  : [] //조회자_결과_리스트
              , selectedData  : [] //선택 리스트
              , insertSelectedData : [] // 삭제 선택 리스트
              , insertList    : [] //삭제 리스트
              , rsltCheckAll  :''
              , isrtCheckAll  :''
            },
            codes:{
                srvyEnfcYyList: [] //설문_시행_년_리스트
              , srvyDivCdList : [] //설문_구분_코드_리스트
              , srvyNmList    : [] //설문_명_리스트

            }
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initData();
        },
        initData: function() 
        {
            let $this = this;
            $this.initCodeList();
            $this.initGridSrchAuth();
            
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {   
                $this.params.userId     = userInfo.userId;
            }
        },
        initCodeList() 
        {
            let $this = this;
            $this.getCurYrList(5, $this.codes.srvyEnfcYyList);             // 시행년도 
            $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList); // 설문구분
        },
        //시행_연도-선택
        selectSrvyEnfcYy: function()
        {
            let $this = this;
            $this.srvyInfo.srvyDivCd = '' ;
            $this.srvyInfo.srvyNo    = '' ;
        }, 
        //설문_구분_선택
        selectSrvyDivCd: function()
        {
            let $this = this;
            $this.srvyInfo.srvyNo = '' ;
            $this.srvyInfo.srvyNm = '' ;
            $this.searchSrvyNm();
        },
        //설문_명 조회
        searchSrvyNm: function()
        {
            let $this  = this;
            const params = _.cloneDeep($this.srvyInfo);

            $this.codes.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.srvyNmList = response.data.rtnData.srvyNmList;
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        //조회자 조회 그리드 init
        initGridSrchAuth: function()
        {
            let $this = this;
            $this.srchAuthInfo.colModels  = 
            ([  
                {field: "unitFullName"  , header: "소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }                                    },
                {field: "displayName"   , header: "성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle:{ 'width':'16%' }     },
                {field: "socialPerId"   , header: "ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }, headerStyle:{ 'width':'12%' }     },
            ]);
            
            $this.srchAuthInfo.insertColModels  = 
            ([  
                {field: "unitFullName"  , header: "소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'   }                                     },
                {field: "displayName"   , header: "성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center' },  headerStyle:{ 'width':'16%' }     },
                {field: "socialPerId"   , header: "ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'   },  headerStyle:{ 'width':'12%' }     },
            ]);
            
            $this.trgtAuthInfo.colModels  = 
            ([  
                {field: "unitFullName"  , header: "소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }                                     },
                {field: "displayName"   , header: "성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'},  headerStyle:{ 'width':'16%' }     },
                {field: "socialPerId"   , header: "ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  },  headerStyle:{ 'width':'12%' }     },
            ]);
            
            $this.trgtAuthInfo.insertColModels  = 
            ([  
                {field: "unitFullName"  , header: "소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }                                     },
                {field: "displayName"   , header: "성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'},  headerStyle:{ 'width':'16%' }     },
                {field: "socialPerId"   , header: "ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  },  headerStyle:{ 'width':'12%' }     },
            ]);
        },
        //조회자 조회
        searchSrchAuth: function(isSearch)
        {
            let $this = this;    
            $this.srchAuthInfo.srchRsltList = [];

            if ( isSearch ) 
            {
                $this.srchAuthInfo.currentIndex = 0;
                $this.srchAuthInfo.first        = 0;
            }
            let params = {
               'paging'            : $this.srchAuthInfo.paging       
             , 'rowCount'          : $this.srchAuthInfo.rowCount     
             , 'currentIndex'      : $this.srchAuthInfo.currentIndex 
             , 'totalCount'        : $this.srchAuthInfo.totalCount   
             , 'srchUserOrgFullNm' : $this.params.srchUserOrgFullNm  //조회자_부서_전체_명
             , 'srchUserNm'        : $this.params.srchUserNm         //조회자_명
             , 'srchUserId'        : $this.params.srchUserId         //조회자_ID
            }
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthDetlList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.srchAuthInfo.srchRsltList = response.data.rtnData.rsltSrchAuthList;
                    $this.srchAuthInfo.totalCount   = response.data.totalCount;
                }
                else
                {
                    $this.srchAuthInfo.totalCount = 0;
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageSrchAuth(event) 
        {
            console.log(event);
            this.srchAuthInfo.currentIndex = event.page;
            this.searchSrchAuth(false);
        },
        //대상자 조회
        searchTrgtAuth: function(isSearch)
        {
            let $this = this;    
            $this.trgtAuthInfo.srchRsltList = [];

            if ( isSearch ) 
            {
                $this.trgtAuthInfo.currentIndex = 0;
                $this.trgtAuthInfo.first        = 0;
            }
            let params = {
                'paging'            : $this.trgtAuthInfo.paging       
              , 'rowCount'          : $this.trgtAuthInfo.rowCount     
              , 'currentIndex'      : $this.trgtAuthInfo.currentIndex 
              , 'totalCount'        : $this.trgtAuthInfo.totalCount   
              , 'trgtUserOrgFullNm' : $this.params.trgtUserOrgFullNm //조회자_부서_전체_명
              , 'trgtUserNm'        : $this.params.trgtUserNm        //조회자_명
              , 'trgtUserId'        : $this.params.trgtUserId        //조회자_ID
            }
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthDetlList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.trgtAuthInfo.trgtRsltList = response.data.rtnData.rsltSrchAuthList;
                    $this.trgtAuthInfo.totalCount   = response.data.totalCount;
                }
                else
                {
                    $this.trgtAuthInfo.totalCount = 0;
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageTrgtAuth(event) 
        {
            console.log(event);
            this.trgtAuthInfo.currentIndex = event.page;
            this.searchTrgtAuth(false);
        },
        rowPlusBtn: function(data,div)
        {
            let $this = this;
            if(div=='srch'){
                $this.srchAuthInfo.selectedData.push(data);
            }else{
                $this.trgtAuthInfo.selectedData.push(data);
            }
            $this.moveRow(div);
        },
        rowMinusBtn: function(data,div)
        {
            let $this = this;
            if(div=='srch'){
                $this.srchAuthInfo.insertSelectedData.push(data);
            }else{
                $this.trgtAuthInfo.insertSelectedData.push(data);
            }
            $this.delRow(div);
        },
        //insertList에 추가
        moveRow: function(div)
        {
            let $this        = this;
            //$this.valid(div);            
            let selectData   = $this.srchAuthInfo.selectedData ; //선택 데이터
            let insertList   = $this.srchAuthInfo.insertList   ; //추가 리스트
            let srchRsltLsit = $this.srchAuthInfo.srchRsltList ; //조회 리스트      
            
            if(div !== 'srch')
            {
                selectData   = $this.trgtAuthInfo.selectedData;  
                insertList   = $this.trgtAuthInfo.insertList  ;  
                srchRsltLsit = $this.trgtAuthInfo.trgtRsltList ; 
            }
            _.forEach(selectData, function(selectData)
            {
                //insertList에 없는 값이면 추가
                if(_.findIndex(insertList, selectData) == -1)
                {
                    insertList.push(selectData);
                }
                //srchRsltList에서 제거
                let idx = _.findIndex(srchRsltLsit, selectData);
                srchRsltLsit.splice(idx, 1);
            });
            //선택데이터 초기화
            if(div == 'srch')
            {
                $this.srchAuthInfo.selectedData = [];
            }else{
                $this.trgtAuthInfo.selectedData = []; 
            }

        },
        //insertList에서 제거
        delRow(div) 
        {          
            let $this = this;
            let insertSelectedData = $this.srchAuthInfo.insertSelectedData ; //선택 데이터
            let insertList         = $this.srchAuthInfo.insertList         ; //제거 리스트

            if(div !== 'srch')
            {
                insertSelectedData = $this.trgtAuthInfo.insertSelectedData ;  
                insertList         = $this.trgtAuthInfo.insertList         ;  
            }
            //리스트에서 제거
            _.forEach(insertSelectedData, function(selectData)
            {    
                let idx = _.findIndex(insertList, selectData);
                insertList.splice(idx, 1);
            });
            
            //선택데이터 초기화
            if(div == 'srch')
            {
                $this.srchAuthInfo.insertSelectedData = [];
            }else{
                $this.trgtAuthInfo.insertSelectedData = []; 
            }
        },
        //결과조회권한 저장
        saveRsltSrchAuth: function()
        {
            // 조회자/대상자 모두 선택 되었는지
            let $this = this;
            if($this.valid()==false)
            {
                return false;
            }
            let params = {
                'crud'           : 'C'
              , 'srchInsertlist' : $this.srchAuthInfo.insertList
              , 'trgtInsertlist' : $this.trgtAuthInfo.insertList
              , 'srvyNo'         : $this.srvyInfo.srvyNo
            }; 
            $this.doPost("/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss", params).then(function(response)
            {
                if(response.data.rtnCd==='00')
                {
                    $this.alert('저장이 완료되었습니다');
                    $this.closePopup();     
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        selectAll: function(div)
        {
            console.log(div);
        },
        valid: function()
        {
            let $this = this;
            if(WebUtil.isNull($this.srvyInfo.srvyNo))
            {
                alert("설문을 선택해주세요");
                return false;
            }
            if($this.srchAuthInfo.insertList == null || $this.srchAuthInfo.insertList.length == 0 )
            {
                alert("조회자를 저장목록에 추가해주세요");
                return false;
            }
            if($this.trgtAuthInfo.insertList == null || $this.trgtAuthInfo.insertList.length == 0 )
            {
                alert("대상자를 저장목록에 추가해주세요");
                return false;
            }
            return true;
        },
        //닫기
        closePopup: function(){
            this.$parent.closePopup();
        },
        test: function(){
            console.log(this.srvyInfo);
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }  
};
</script>