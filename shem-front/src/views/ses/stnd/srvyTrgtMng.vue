<template> 
    <div class="w1800 center srvytrgtmg">
        <!-- 설문대상 조회 영역-->
        <div class="border_box_n">
            <div class="tit_d">설문 대상 관리</div>
             <ul class="input_lg search_area_a">
                <li>
                    <span class="dot_text">설문구분</span>
                    <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="설문구분" v-on:change="changeSrvyDivCd"/>
                </li>
                <li>
                    <span class="dot_text">설문명</span>
                    <Dropdown v-model="params.srvyNo"         :options="codes.srvyNmList"   optionLabel="srvyNm" optionValue="srvyNo" v-on:change="changeSrvyNm" />
                    <!-- <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.srvyNm" placeholder="설문 명" v-on:keyup.enter="searchSrvyTrgtBase(true)" /> -->
                </li>
                <li>
                    <span class="dot_text">소속</span>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.trgtUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchSrvyTrgtBase(true)" />
                    <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                </li>
                <li>
                    <span class="dot_text">성명</span>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.trgtUserNm" placeholder="성명" v-on:keyup.enter="searchSrvyTrgtBase(true)" />
                </li>
                <!-- <li>
                    <span class="dot_text">ID</span>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="params.trgtUserId" placeholder="ID" v-on:keyup.enter="searchSrvyTrgtBase(true)" />
                </li> -->
                <li><a class="search_btn" v-on:click="searchSrvyTrgtBase(true)">검색</a></li>
            </ul>
        </div>
        <!-- 리스트 영역 -->
        <div class="border_box" style="height:calc(100vh - 345px);overflow-y:auto;">
            <DataTable 
            ref="dt"
            dataKey="id"
            :paginator="true"
            v-model:rows="paging.rowCount"
            :rowsPerPageOptions=paging.rowsPerPageOptions
            responsiveLayout="scroll"
            v-model:first="params.first"
            :scrollable="true"
            scrollHeight="flex"

            :value="codes.srvyTrgtList"
            :lazy="true" 
            :totalRecords="params.totalCount"
            :loading="params.loading"
            @page="onPageBase($event)"
            :rowHover="true" 
            :resizableColumns="true" 
            >   
                <template #header>
                    <div style="text-align:right;">
                        <Button label="대상등록" class="registration_btn p-button-sm" v-on:click="regAuth"></Button>
                    </div>
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <Column header="시행 연도" style="width:6%;border-left:0;" />
                        <Column header="설문 구분" style="width:10%" />
                        <Column header="설문 명"   style="width:14%" />
                        <Column header="소속"      style="width:40%" />
                        <Column header="성명"      style="width:10%"/>
                        <Column header="직급"      style="width:10%"/>
                        <Column header="ID"        style="width:10%"/>
                    </Row>
                </ColumnGroup>
                <!-- 리스트 -->
                <Column v-for="col of codes.colModels" :key="col.field" :field="col.field"  :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
                <template #empty>
                    <div class="nodata_alret" style="background-color:#fff;margin-top:20px">{{paging.noData}}</div>
                </template>
            </DataTable>
        </div>
    </div>
    <div v-if="showYn">
        <SrvyTrgtDetl ref="srvyTrgtDetl"></SrvyTrgtDetl>
    </div>
</template>

<script>
import InputText   from 'primevue/inputtext'            ;
import Dropdown    from 'primevue/dropdown'             ;
import DataTable   from 'primevue/datatable'            ;
import Button      from 'primevue/button'               ; 
import Column      from 'primevue/column'               ; 
import ColumnGroup   from 'primevue/columngroup'
import Row           from 'primevue/row'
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
      , ColumnGroup
      , Row
      
    },
    data() {
        return {            
            showYn : false
          , valStat   : 'Y'
            //설문 대상 기본 
          , params : {
                paging            : 'Y'
              , currentIndex      : 0
              , totalCount        : 0
              , first             : 0
              , userId            : '' //사용자_ID
              , srvyEnfcYy        : '' //설문_시행_년
              , srvyDivCd         : '' //설문_구문_코드
              , srvyNm            : '' //설문_명
              , srvyNo            : '' //설문_명
              , trgtUserOrgFullNm : '' //대상_자_부서_전체_명
              , trgtUserNm        : '' //대상_자_명
              , trgtUserId        : '' //대상_자_ID
            },
            codes: {
                srvyEnfcYyList    : [] //설문_시행_년_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , srvyTrgtList      : [] //설문_대상_리스트
              , srvyNmList        : [] //설문_명_리스트
              , colModels         : ''
            },
        }
    },
    methods: {
        init() 
        {
            let $this = this;
            $this.initGridSrchBase();
            $this.initData();
            $this.initCdList();
        },
        initData()
        {
            let $this = this;

            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo)){   
                $this.params.userId     = userInfo.userId;
            }
            
            let srvyMngTrgt = SessionUtil.getStorageData('srvyMngTrgt');
            if (WebUtil.isNotNull(srvyMngTrgt)){   
                $this.params.srvyNo    = srvyMngTrgt.srvyNo;
                $this.params.srvyDivCd = srvyMngTrgt.srvyDivCd;
                $this.searchSrvyTrgtBase(true);
                
                SessionUtil.removeStorageData('srvyMngTrgt');
            }
            
        },
        initCdList()
        {
            let $this = this;   
            //$this.getCurYrList(5,$this.codes.srvyEnfcYyList);             //설문_시행_년_목록_제거
            $this.getCmonCdList("SRVY_DIV_CD",$this.codes.srvyDivCdList, null, 'Y'); //설문_구분_코드_리스트
            $this.searchSrvyNm();
        },
        //설문_명 조회
        searchSrvyNm()
        {
            let $this  = this;
            const params = _.cloneDeep($this.params);

            $this.codes.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.srvyNmList.push({srvyNm: '전체', srvyNo: '', srvyDivCd: ''});
                    response.data.rtnData.srvyNmList.forEach(item=>$this.codes.srvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}));
                }
                else
                {
                    $this.params.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);    
                }
            });            
        },
        //시행_연도-선택_제거
        // selectSrvyEnfcYy()
        // {
        //     let $this = this;
        //     $this.params.srvyNo         = '' ;
        // },
        //설문_구분_선택
        changeSrvyDivCd()
        {
            let $this = this;
            $this.params.srvyNo = '' ;
            $this.searchSrvyNm(); //설문_명 조회
            //$this.searchSrvyTrgtBase(true);
        },
        //설문_명 선택
        changeSrvyNm()
        {
            let $this = this;
            //설문_구분_역선택
            let _srvyDivCd = $this.codes.srvyNmList.filter(item=> item.srvyNo == $this.params.srvyNo);
            $this.params.srvyDivCd = (_srvyDivCd[0].srvyDivCd);
            //$this.searchSrvyTrgtBase(true);
        },
        //설문대상 기본 그리드 init
        initGridSrchBase()
        {
            let $this = this;
            $this.codes.colModels  = 
            ([          
                {field: "srvyEnfcYy"         , header: "시행 연도"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center','width':'6.01%'}  ,headerStyle: {'max-width':'6%'}   },
                {field: "srvyDivCdNm"        , header: "설문 구분"      , hidden : false ,  sortable: true , bodyStyle: {'width':'10.01%'}                         ,headerStyle: {'max-width':'10%'}     },
                {field: "srvyNm"             , header: "설문 명"        , hidden : false ,  sortable: true , bodyStyle: {'width':'14%'}                         ,headerStyle: {'max-width':'14%'}     },
                {field: "trgtUserOrgFullNm"  , header: "소속"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left' , 'width':'39.99%' , 'align-items' : 'flex-start' , 'display':'flex'}     },
                {field: "trgtUserNm"         , header: "성명"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center', 'width':'10.02%'}     },
                {field: "titleNm"            , header: "직급"           , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center', 'width':'9.99%'}     },
                {field: "trgtUserId"         , header: "ID"             , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left', 'width':'10.01%'}     },
            ])
        },
        //설문대상 기본 조회
        searchSrvyTrgtBase(isSearch)
        {
            let $this = this;
            $this.codes.srvyTrgtList = [];

            if ( isSearch ) 
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            let params = _.extend({}, $this.paging, $this.params);

            $this.doPost("/ses/stnd/srvyTrgtMng/searchSrvyTrgtBaseList.ss", params).then(function(response)
            {      
                if ( response.data.rtnCd === '00' )
                {
                    $this.codes.srvyTrgtList = response.data.rtnData.srvyTrgtList;
                    $this.params.totalCount = response.data.totalCount;
                }
                else
                {
                    $this.params.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageBase(event) {
            this.params.currentIndex = event.page;
            this.searchSrvyTrgtBase(false);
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
        },
        async regAuth()
        {
            let $this = this;
            await $this.openPopup();
            $this.srvyTrgtDetlPopup();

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
                $this.maxSrvyNo();
                $this.valStat = 'N'
            }
        },
        //설문대상 팝업 
        srvyTrgtDetlPopup()
        {
            let $this = this;
            $this.$refs.srvyTrgtDetl.openPopup($this.params.srvyNo, $this.params.srvyDivCd)
        },
        //팝업 닫기
        async closePopup (saveYn, srvyNo, srvyDivCd)
        {
            let $this = this;
            $this.showYn = false;
            if(saveYn == 'Y'){
                $this.params.srvyNo    = srvyNo    ;
                $this.params.srvyDivCd = srvyDivCd ;
                $this.searchSrvyTrgtBase(true);
            }else if($this.valStat =='N'){
                $this.params.srvyNo    = '' ;
                $this.params.srvyDivCd = '' ;
            }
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
