<template>
    <div class="w1800 cont center">
        <div class="tit_a">결과 조회 권한 관리</div>
        <br><br>
        <div class="search_list_wrap">
            <div class="border_box_n">
                <ul class="search_list">
                    <li>
                        <span class="dot_text">시행연도</span><br>
                        <Dropdown v-model="authBaseParams.srvyEnfcYy" :options="authBaseList.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도"/>
                    </li>
                    <li>
                        <span class="dot_text">설문구분</span><br>
                        <Dropdown v-model="authBaseParams.srvyDivCd" :options="authBaseList.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" />
                    </li>
                    <li>
                        <span class="dot_text">설문명</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srvyNm" placeholder="설문 명" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)" />
                    </li>
                </ul>
            </div>
            <div class="authority_list_wrap">
                <div>
                    <span class="authority_tit">조회자</span>
                    <ul class="search_list authority_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srchUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                            <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                        </li>
                        <li>
                            <span class="dot_text">성명</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srchUserNm" placeholder="성명" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                        </li>
                        <li>
                            <span class="dot_text">ID</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.srchUserId" placeholder="ID" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                        </li>
                    </ul>
                </div>
                <div>
                    <span class="authority_tit">대상자</span>
                    <ul class="search_list authority_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.trgtUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                            <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                        </li>
                        <li>
                            <span class="dot_text">성명</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.trgtUserNm" placeholder="성명" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                        </li>
                        <li>
                            <span class="dot_text">ID</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="authBaseParams.trgtUserId" placeholder="ID" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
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
            >   <template #header>
                    <div style="float:left;">
                        <Button label="권한등록" class="registration_btn p-button-sm" v-on:click="authDetlPopup"></Button>
                    </div>
                    <!-- 행삭제 -->
                    <div style="text-align:right;">
                        <a href="#none" class="table_icons" v-on:click="delRow"><i class="pi pi-minus"></i></a>
                    </div>
                </template>
                <!-- 리스트 -->
                <Column field="result" header="선택">
                    <template #body="{data}">
                        <Checkbox :name="data" :value="data"  v-model="authBaseList.selectedData"></Checkbox>
                    </template>
                </Column>  
                <Column v-for="col of authBaseList.colModelsSrchBase" :key="col.field" :field="col.field" :header="col.header" :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
            </DataTable>
            <a class="btn_next_m" v-on:click="saveRsltSrchAuthData()">저장</a>
        </div>  
    </div>
    <div v-if="showYn">
        <RsltSrchAuthDetl></RsltSrchAuthDetl>
    </div>
</template>

<script>
import InputText     from 'primevue/inputtext'            ;
import Dropdown      from 'primevue/dropdown'             ;
import DataTable     from 'primevue/datatable'            ;
import Column        from 'primevue/column'               ; 
import ColumnGroup   from 'primevue/columngroup'          ;
import Row           from 'primevue/row'                  ;
import Button        from 'primevue/button'               ;
import Checkbox      from 'primevue/checkbox'             ;
import baseMixins    from '@/views/mixins/baseMixins.vue' ;
import {SessionUtil} from '@/utils/sessionUtil.js'        ;

import RsltSrchAuthDetl   from '@/views/ses/stnd/rsltSrchAuthDetl.vue'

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
      , RsltSrchAuthDetl
    },
    data: function() {
        return {            
            showYn: false
            //결과 조회 권한 기본 params
          , authBaseParams : {
                paging            : 'Y'
              , rowCount          : 5
              , currentIndex      : 0
              , totalCount        : 0
              , changeCount       : 0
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
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , rsltSrchAuthList  : [] //결과_조회_권한_리스트
              , selectedData      : null //선택된 행
              , delList           : []   //삭제 리스트
              , colModelsSrchBase : ''
            },
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initGridSrchBase();               //그리드 생성(상단)
            $this.initData(); 
            $this.searchRsltSrchAuthBaseList(true); //결과조회권한 기본 리스트 조회
        },
        initData: function()
        {
            let $this = this;
            $this.initCdList();
            
            //사용자 id
            let userInfo = SessionUtil.getUserInfo();
            $this.authBaseParams.userId = userInfo.userId;
        },
        initCdList: function()
        {
            let $this = this;
            $this.getCurYrList(5,$this.authBaseList.srvyEnfcYyList);            //설문_시행_년_목록
            $this.getCmonCdList("SRVY_DIV_CD",$this.authBaseList.srvyDivCdList); //설문_구분_코드_리스트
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
                {field: "srchUserOrgFullNm"  , header: "조회자 소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "srchUserNm"         , header: "조회자 성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "srchUserId"         , header: "조회자 ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "trgtUserOrgFullNm"  , header: "대상자 소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     },
                {field: "trgtUserNm"         , header: "대상자 성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
                {field: "trgtUserId"         , header: "대상자 ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }     }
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
        valid: function()
        {
            let $this = this;
            
            if($this.authBaseList.selectedData == null)
            {
                alert("선택 된  데이터가 없습니다.");
                return false;
            }
            if($this.authBaseList.selectedData.length == 0 )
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
            if($this.authBaseParams.changeCount == 0 )
            {
                alert("변경 데이터가 없습니다.");
                return false;
            }
            let params =  
            {
                'crud'    : 'D'
              , 'userId'  : $this.authBaseParams.userId 
              , 'delList' : $this.authBaseList.delList
            };
            $this.doPost("/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.authBaseList.selectedData  = []; //선택 리스트 초기화
                    $this.authBaseList.delList       = []; //삭제 리스트 초기화
                    $this.authBaseParams.changeCount = []; //변경 리스트 초기화
                    $this.alert('저장 완료되었습니다');    
                }
                else
                {
                    $this.alert(response.data.rtnMsg);    
                }
            });
        },
        //    
        //    
        // //행_추가
        // addRow(data) {
        //     let $this = this;
        //     // $this.authDetlParams.first = $this.authDetlList.length();
        //     _.forEach(data, function(data){
        //         //현재 페이지에 있는 값인지
        //         let oldValied = _.findIndex($this.authDetlList.rsltSrchAuthList, function(oldData)
        //         {
        //             return oldData.srchUserId == data.srchUserId && oldData.trgtUserId == data.trgtUserId;
        //         });
                
        //         if( oldValied == -1){
        //             $this.authDetlParams.rowCount = $this.authDetlParams.rowCount+1;

        //             $this.authDetlList.rsltSrchAuthList.push({
        //             'Seq'               : $this.authDetlList.rsltSrchAuthList.length+1
        //             , 'crud'              : 'C'
        //             , 'srchAuthNo'        : ''
        //             , 'srchUserId'        : 'test'
        //             , 'srchUserNm'        : data.srchUserNm
        //             , 'srchUserOrgFullNm' : data.srchUserOrgFullNm
        //             , 'srvyDivCd'         : $this.authDetlParams.srvyDivCd
        //             , 'srvyDivCdNm'       : $this.authDetlParams.srvyDivCdNm
        //             , 'srvyEnfcYy'        : $this.authDetlParams.srvyEnfcYy
        //             , 'srvyNm'            : $this.authDetlParams.srvyNm 
        //             , 'srvyNo'            : $this.authDetlParams.srvyNo    
        //             , 'trgtUserId'        : data.trgtUserId
        //             , 'trgtUserNm'        : data.trgtUserNm
        //             , 'trgtUserOrgFullNm' : data.trgtUserOrgFullNm
        //             });
        //         }
        //     });
        // },

        //행_삭제
        delRow() 
        {
            let $this = this;

            $this.valid();

            $this.authBaseParams.changeCount = $this.authBaseList.selectedData.length;
            
            _.forEach($this.authBaseList.selectedData, function(selectData)
            {
                //삭제 리스트에 없는 값이면 삭제 리스트에 추가
                if(_.findIndex($this.authBaseList.delList, selectData) == -1)
                {
                    $this.authBaseList.delList.push(selectData);
                }
                //화면에 보여지는 리스트에서 제거
                let idx = _.findIndex($this.authBaseList.rsltSrchAuthList, selectData);
                $this.authBaseList.rsltSrchAuthList.splice(idx, 1);

                //선택데이터 초기화
                $this.authBaseList.selectedData = [];
            });
        },
        closePopup: function()
        {
            let $this = this;
            $this.authDetlPopup();
            $this.searchRsltSrchAuthBaseList(true);
        },
        //권한상세 팝업
        authDetlPopup: function()
        {
            let $this = this;       
            $this.showYn = !$this.showYn;
        },
        // {
        //     let $this = this;
        //     //$this.authReg.modalShow = true;
        //     $this.$refs.orgPersonTreePopup.openPopup();
        // },
        // onNodeSelect: function(node) {
        //     console.log('onNodeSelect');
        //     console.log(node);
        //     console.log(this.selectedKeys3);
        // },
        // onNodeUnselect: function(node) {
        //     console.log('onNodeUnselect');
        //     console.log(node);
        //     console.log(this.selectedKeys3);
        // }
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
