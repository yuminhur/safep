<template>
    <div class="w1800 center">
            <div class="border_box_n">
                <div class="tit_d">결과 조회 권한 관리</div>
                <ul class="input_lg search_area_a rsltsrchauth">
                    <!-- 시행 연도 제거
                        <li>
                        <span class="dot_text">시행연도</span><br>
                        <Dropdown v-model="params.srvyEnfcYy" :options="codes.srvyEnfcYyList" optionLabel="cdNm" optionValue="cdVal" placeholder="시행연도"/>
                    </li> -->
                    <li>
                        <span class="dot_text">설문구분</span><br>
                        <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="changeSrvyDivCd"/>
                    </li>
                    <li>
                        <span class="dot_text">설문명</span><br>
                        <Dropdown v-model="params.srvyNo" :options="codes.srvyNmList" optionLabel="srvyNm"  optionValue="srvyNo"  v-on:change="changeSrvyNm"/>
                    </li>
                    <!--조회자-->
                    <li class="rsltsrchauth_tit">조회자</li>
                    <li>
                        <span class="dot_text">소속</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.srchUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                    </li>
                    <li>
                        <span class="dot_text">성명</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.srchUserNm" placeholder="성명" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                    </li>
                    <!-- <li>
                        <span class="dot_text">ID</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.srchUserId" placeholder="ID" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                    </li> -->
                    <!--대상자-->
                    <li class="rsltsrchauth_tit">대상자</li>
                    <li>
                        <span class="dot_text">소속</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.trgtUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                    </li>
                    <li>
                        <span class="dot_text">성명</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.trgtUserNm" placeholder="성명" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                    </li>
                    <!-- <li>
                        <span class="dot_text">ID</span><br>
                        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.trgtUserId" placeholder="ID" v-on:keyup.enter="searchRsltSrchAuthBaseList(true)"/>
                    </li> -->
                    <li><a class="search_btn" v-on:click="searchRsltSrchAuthBaseList(true)">검색</a></li>
                </ul>
            </div>
        <!-- 권한 기본 리스트 영역 -->
        <div class="border_box" style="height:calc(100vh - 378px);">
            <DataTable
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="paging.rowCount"
            :rowsPerPageOptions="paging.rowsPerPageOptions" 
            responsiveLayout="scroll"
            v-model:first="params.first"
            :scrollable="true"
            scrollHeight="flex"

            :value="codes.rsltSrchAuthList"
            :lazy="true" 
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPageAuthBase($event)"
            :rowHover="true" 
            :resizableColumns="true" 
            >
            <template #header>
                    <div style="float:left;">
                        <Button label="권한등록" class="registration_btn p-button-sm" v-on:click="regAuth"></Button>
                    </div>
                    <!-- 행삭제 -->
                    <div style="text-align:right;">
                        <a href="#none" class="table_icons" v-on:click="delRow"><i class="pi pi-minus"></i></a>
                        <a class="btn_save" style="margin:0 0 0 5px !important" v-on:click="saveRsltSrchAuthData()">저장</a>
                    </div>
                </template>
                <!-- 리스트 -->
                <ColumnGroup type="header">
                    <Row>
                        <Column header="선택"        style="width:5%" />
                        <Column header="시행 년도"   style="width:5%" />
                        <Column header="설문 구분"   style="width:10%" />
                        <Column header="설문 명"     style="width:10%" />
                        <Column header="조회자 소속" style="width:20%" />
                        <Column header="조회자 성명" style="width:5%" />
                        <Column header="조회자 ID"   style="width:10%"/>
                        <Column header="대상자 소속" style="width:20%" />
                        <Column header="대상자 성명" style="width:5%" />
                        <Column header="대상자 ID"   style="width:10%"/>
                    </Row>
                </ColumnGroup>
                <Column field="result" header="선택" style="width:5.05%">
                    <template #body="{data}">
                        <Checkbox :name="data" :value="data"  v-model="codes.selectedData"></Checkbox>
                    </template>
                </Column>  
                <Column v-for="col of codes.colModelsSrchBase" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle"  ></Column>
                <template #empty> 
                    <div class="nodata_alret" style="background-color:#fff;margin-top:20px">{{paging.noData}}</div>
                </template>
            </DataTable>
        </div>  
    </div>
    <div v-if="showYn">
        <RsltSrchAuthDetl 
         @closePopup      = "closePopup" 
         v-model:srvyNo   = "params.srvyNo" 
         v-model:srvyDivCd= "params.srvyDivCd"
         ref="rsltSrchAuthDetl"></RsltSrchAuthDetl
         >
    </div>
</template>

<script>
import InputText     from 'primevue/inputtext'            ;
import Dropdown      from 'primevue/dropdown'             ;
import DataTable     from 'primevue/datatable'            ;
import Column      from 'primevue/column'               ; 
import ColumnGroup   from 'primevue/columngroup'
import Row           from 'primevue/row'
import Button        from 'primevue/button'               ;
import Checkbox      from 'primevue/checkbox'             ;
import baseMixins    from '@/views/mixins/baseMixins.vue' ;
import {SessionUtil} from '@/utils/sessionUtil.js'        ;

import RsltSrchAuthDetl   from '@/views/ses/stnd/rsltSrchAuthDetl.vue'
import { WebUtil } from '@/utils/webUtil';

export default {
    mixins : [baseMixins],
    components: {
        InputText
      , Dropdown
      , DataTable
      , Column
      , Button
      , Checkbox
      , RsltSrchAuthDetl
      , ColumnGroup
      , Row
    },
    data() {
        return {   
            showYn: false
          , valStat: 'Y' 
            //결과 조회 권한 기본 params
          , params : {
                paging            : 'Y'
              , currentIndex      : 0
              , totalCount        : 0
              , changeCount       : 0
              , first             : 0
              , userId            : '' //사용자_ID
              , srvyEnfcYy        : '' //설문_시행_년
              , srvyDivCd         : '' //설문_구문_코드
              , srvyNm            : '' //설문_명
              , srvyNo            : null //설문_번호
              , srchUserOrgFullNm : '' //조회_자_부서_전체_명
              , srchUserNm        : '' //조회_자_명
              , srchUserId        : '' //조회_자_ID
              , trgtUserOrgFullNm : '' //대상_자_부서_전체_명
              , trgtUserNm        : '' //대상_자_명
              , trgtUserId        : '' //대상_자_ID
            },
            codes: {
                srvyEnfcYyList    : [] //설문_시행_년_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , rsltSrchAuthList  : [] //결과_조회_권한_리스트
              , selectedData      : null //선택된 행
              , delList           : []   //삭제 리스트
              , colModelsSrchBase : ''
              , srvyNmList        : [] //설문_명_리스트
            },
        }
    },
    methods: {
        init() 
        {
            let $this = this;
            $this.initGridSrchBase();               //그리드 생성(상단)
            $this.initCdList();
            $this.initData(); 
        }
      , initData()
        {
            let $this = this;
            
            //사용자 id
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo)){   
                $this.params.userId     = userInfo.userId;
            }
            let srvyMngSrchAuth = SessionUtil.getStorageData('srvyMngSrchAuth');
            if (WebUtil.isNotNull(srvyMngSrchAuth)){   
                console.log(srvyMngSrchAuth);
                $this.params.srvyNo    = srvyMngSrchAuth.srvyNo;
                $this.params.srvyDivCd = srvyMngSrchAuth.srvyDivCd;
                $this.searchRsltSrchAuthBaseList(true);

                SessionUtil.removeStorageData('srvyMngSrchAuth');
            }
        }
      , initCdList()
        {
            let $this = this;
            //$this.getCurYrList(5,$this.codes.srvyEnfcYyList);             //설문_시행_년_목록
            $this.getCmonCdList("SRVY_DIV_CD",$this.codes.srvyDivCdList, null, 'Y'); //설문_구분_코드_리스트
            $this.searchSrvyNm();
        }
        //설문_명 조회
      , async searchSrvyNm()
        {
            let $this  = this;
            const params =  _.extend({}, $this.params);

            $this.codes.srvyNmList = [];

            await  $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.srvyNmList.push({srvyNm: '전체', srvyNo: '', srvyDivCd: ''});
                    response.data.rtnData.srvyNmList.forEach(item => $this.codes.srvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}))
                    
                     
                }
                else
                {
                    //$this.alert(response.data.rtnMsg);    
                }
            });
            //WebUtil값 없으면 가장 큰(최신?) 설문 번호 세팅
            //$this.maxSrvyNo();
        }
        //설문_구분_선택
      , changeSrvyDivCd()
        {
            let $this = this;
            $this.params.srvyNo = '' ;
            $this.searchSrvyNm();
        }
        //설문_명 선택
     ,  changeSrvyNm()
        {
            let $this = this;
            //설문_구분_역선택
            let _srvyDivCd = $this.codes.srvyNmList.filter(item=> item.srvyNo == $this.params.srvyNo);
            $this.params.srvyDivCd = (_srvyDivCd[0].srvyDivCd);
            
            //$this.searchRsltSrchAuthBaseList(true);
        }
        //결과 조회 권한 기본 그리드 init
      , initGridSrchBase()
        {
            let $this = this;
            $this.codes.colModelsSrchBase  = 
            ([          
                {field: "srvyEnfcYy"         , header: "시행 연도"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center', 'width' : '5%'}  ,headerStyle:{ 'width' : '10%'}   },
                {field: "srvyDivCdNm"        , header: "설문 구분"      , hidden : false ,  sortable: true , bodyStyle: {'width' : '10%'}                          ,headerStyle:{ 'width' : '10%'}     },
                {field: "srvyNm"             , header: "설문 명"        , hidden : false ,  sortable: true , bodyStyle: {'width' : '10%'}                          ,headerStyle:{ 'width' : '10%'}     },
                {field: "srchUserOrgFullNm"  , header: "조회자 소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  , 'width' : '19.99%', 'align-items': 'flex-start'}  ,headerStyle:{ 'width' : '20%'}      },
                {field: "srchUserNm"         , header: "조회자 성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center', 'width' : '5%'}  ,headerStyle:{ 'width' : '10%'}      },
                {field: "srchUserId"         , header: "조회자 ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  , 'width' : '9.99%'}  ,headerStyle:{ 'width' : '10%'}      },
                {field: "trgtUserOrgFullNm"  , header: "대상자 소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  , 'width' : '20%', 'align-items': 'flex-start'}  ,headerStyle:{ 'width' : '20%'}      },
                {field: "trgtUserNm"         , header: "대상자 성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center', 'width' : '5%'}  ,headerStyle:{ 'width' : '10%'}      },
                {field: "trgtUserId"         , header: "대상자 ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  , 'width' : '10%'}  ,headerStyle:{ 'width' : '10%'}      }
            ])
        }
        //결과 조회 권한 기본 리스트 조회
      , searchRsltSrchAuthBaseList(isSearch)
        {
            let $this = this;
            
            $this.codes.rsltSrchAuthList = [];

            if ( isSearch ) 
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            let params = _.extend({}, $this.params, $this.paging);
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthBaseList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.rsltSrchAuthList = response.data.rtnData.rsltSrchAuthList;
                    $this.params.totalCount     = response.data.totalCount;
                }
                else
                {
                    $this.params.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageAuthBase(event) {
            this.params.currentIndex = event.page;
            this.searchRsltSrchAuthBaseList(false);
        },
        //결과조회권한 저장
        saveRsltSrchAuthData()
        {
            let $this = this;
            if($this.params.changeCount == 0 )
            {
                alert("변경 데이터가 없습니다.");
                return false;
            }
            let params =  
            {
                'crud'    : 'D'
              , 'userId'  : $this.params.userId 
              , 'delList' : $this.codes.delList
            };
            $this.doPost("/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.selectedData  = []; //선택 리스트 초기화
                    $this.codes.delList       = []; //삭제 리스트 초기화
                    $this.params.changeCount = []; //변경 리스트 초기화
                    $this.alert('저장 완료되었습니다');    
                }
                else
                {
                    //$this.alert(response.data.rtnMsg);    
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

            $this.params.changeCount = $this.codes.selectedData.length;
            
            _.forEach($this.codes.selectedData, function(selectData)
            {
                //삭제 리스트에 없는 값이면 삭제 리스트에 추가
                if(_.findIndex($this.codes.delList, selectData) == -1)
                {
                    $this.codes.delList.push(selectData);
                }
                //화면에 보여지는 리스트에서 제거
                let idx = _.findIndex($this.codes.rsltSrchAuthList, selectData);
                $this.codes.rsltSrchAuthList.splice(idx, 1);

            });
                //선택데이터 초기화
                $this.codes.selectedData = [];
        },
        async regAuth()
        {
            let $this = this;
            await $this.openPopup();
            $this.authDetlPopup();

        },
        scrollDisable (){
            $('html, body').addClass('hidden');
        },
        scrollAble (){
            $('html, body').removeClass('hidden');
        },
        async openPopup()
        {
            let $this = this;
            $this.showYn = true;
            if(WebUtil.isNull($this.params.srvyNo)){
                $this.valStat = 'N'
                $this.maxSrvyNo();
            }
        },
        authDetlPopup(){
            let $this = this
            $this.$refs.rsltSrchAuthDetl.openPopup($this.params.srvyNo, $this.params.srvyDivCd);
            
        },
        maxSrvyNo()
        {
            let $this = this;   
            $this.codes.srvyNmList.forEach(function(item){
                if(item.srvyNo > $this.params.srvyNo){
                    $this.params.srvyNo    = item.srvyNo    ;
                    $this.params.srvyDivCd = item.srvyDivCd ;
                }
            });
        }, closePopup(saveYn)
        {
            let $this = this;
            $this.showYn = false;
            //팝업창 저장 시 해당 설문 조회
            if(saveYn=='Y'){
                let srvyMngSrchAuth = SessionUtil.getStorageData('srvyMngSrchAuth');
                if (WebUtil.isNotNull(srvyMngSrchAuth)){   
                    console.log(srvyMngSrchAuth);
                    $this.params.srvyNo    = srvyMngSrchAuth.srvyNo;
                    $this.params.srvyDivCd = srvyMngSrchAuth.srvyDivCd;
                    $this.searchRsltSrchAuthBaseList(true);

                    SessionUtil.removeStorageData('srvyMngSrchAuth');
                }
                $this.searchRsltSrchAuthBaseList(true);
            }
            //팝업창 미저장 시
            else {
                if($this.valStat =='N')
                {
                    $this.params.srvyNo    = '' ;
                    $this.params.srvyDivCd = '' ;
                    $this.valStat = 'Y';
                }
            }
            //$this.searchRsltSrchAuthBaseList(true);
        }
        // {
        //     let $this = this;
        //     //$this.authReg.modalShow = true;
        //     $this.$refs.orgSelectTree.openPopup();
        // },
        , srvyDivCd(){
            let $this = this;
            console.log($this.params.srvyDivCd);
        }
        , srvyNo(){
            let $this = this;
            console.log($this.params.srvyDivCd);
            console.log($this.params.srvyNo);
        }

    },
    updated () {
    
    },
    computed: {
    
    },
    watch: {
        'showYn': function(newVal){
            let $this = this;
            if(newVal==true){
                $this.scrollDisable();
            }else{
                $this.scrollAble();
            }
        }    
    },
    mounted() {
        let $this = this;
        $this.init();
    }   
}
</script>
