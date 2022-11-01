<template>
    <div class="wrap treetable_wrap">
        <div class="wrap_cont">
            <div class="border_box" style="margin-left:0 !important">
                <div class="tit_d">평가 실시 현황 및 이력</div>
                <div class="wrap_chart">
                    <TreeTable
                    :resizableColumns="true"
                    columnResizeMode="fit"
                    :paginator="true"
                    :value="codes.evlExecStatList"
                    v-model:rows="paging.rowCount"
                    :rowsPerPageOptions="paging.rowsPerPageOptions" 
                    v-model:first="params.first"
                    :scrollable="true"
                    scrollHeight="flex"
                    :lazy="true" 
                    :totalRecords="params.totalCount"
                    :loading="params.loading"
                    @page="onPage($event)"
                    :rowHover="true" 
                    @nodeExpand="onExpand"
                    :expandedKeys="params.expandedKeys"
                    >
                        <template #header>
                            <div style="overflow: hidden;">
                                <div class="excel_btn">
                                    <span>정렬개수 : </span>
                                    <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel()"></Button>
                                </div>
                                <div class="search_area">
                                    <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="selectSrvyDivCd" />
                                    <InputText v-model="params.srvyNm" v-on:keyup.enter="searchEvlExecStat(true)" placeholder="설문명"/>
                                    <Dropdown v-model="params.jobDivCd"  :options="codes.jobDivCdList"  optionLabel="cdNm" optionValue="cdVal" v-on:change="searchEvlExecStat(true)"/>
                                    <Button label="검색" class="p-button-sm" v-on:click="searchEvlExecStat(true)" ></Button>
                                </div>
                            </div>
                        </template>
                        <!-- 리스트 -->
                        <Column field= "srvyNm"       header="설문 명"    :expander="true" style="min-width:200px"/>
                        <Column field= "srvyPerTo"    header="설문 기한"  bodyStyle="text-align: center"/>
                        <!-- <Column field= "remdProd"     header="남은 일자"  bodyStyle="text-align: center"/> -->
                        <Column field= "workAreaNm"   header="대상"       bodyStyle="text-align: center"/>
                        <Column field= "trgtUserCnt"  header="대상자"     bodyStyle="text-align: center"/>
                        <Column field= "cplUserCnt"   header="실시자"     bodyStyle="text-align: center"/>
                        <Column field= "incplUserCnt" header="미실시자 "  bodyStyle="text-align: center"/>
                        <Column field= "cplPer"       header="참여율(%)"  bodyStyle="text-align: center"/>
                        <Column header="알림유형">
                            <template #body="data">
                                <Dropdown disabled
                                    v-model="data.node.data.notiTypeCd"
                                    :options="codes.notiDivCdList"
                                    optionLabel="cdNm"
                                    optionValue="cdVal">
                                </Dropdown>
                            </template>
                        </Column>
                        <Column header ="알림 전송">
                            <template #body="data">
                                <Button type="button" label="보내기" class="p-button-primary" :disabled="sendDtCheck(data.node)" v-on:click="sendAlim(data.node)"></Button>  
                            </template>  
                        </Column>
                        <Column field= "sendDt"      header="전송 일시" />
                        <Column field= "sendUserId"  header="전송자"    />
                        <Column header ="대상자리스트">
                            <template #body="data">
                                <Button type="button" label="다운로드" class="p-button-primary" v-on:click="downExcel(data.node)"></Button>  
                            </template>  
                        </Column>
                        <!--
                        <template #empty>
                            <div class="nodata_alret">{{paging.noData}}</div>
                        </template>
                        -->
                    </TreeTable>
                </div>  
            </div>
        </div>
    </div>
</template>
<script> 

import baseMixins      from '@/views/mixins/baseMixins.vue'
import Dropdown        from 'primevue/dropdown'
import InputText       from 'primevue/inputtext'
import Column          from 'primevue/column'
import Button          from 'primevue/button'
import TreeTable       from 'primevue/treetable'
import { DateUtil, DATE_FORMAT_WITHOUT_DELIMETER} from '@/utils/dateUtil.js'
import moment from 'moment'
import { WebUtil } from '@/utils/webUtil'

export default {
    mixins : [baseMixins],
    components: {
    Dropdown
  , Column
  , Button
  , TreeTable
  , InputText
},
    data() {
        return {            
            process: false,
            params : {
                paging          : 'Y'
              , currentIndex    : 0
              , totalCount      : 0
              , first           : 0
              , srvyDivCd       : '' //설문_구분_코드
              , srvyNo          : '' //설문_번호
              , srvyNm          : '' //설문_명
              , todayDt         : '' 
              , expandedKeys    : {}
              , stat            : 'stat'
              , jobDivCd        : '' //직무_구분_코드
            },
            codes: {
                evlExecStatList   : [] //평가_실시_현황_리스트
              , evlExecDetlList   : [] //평가_실시_현황_상세_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , srvyNmList        : [] //설문_명_리스트
              , filterSrvyNmList  : [] //설문_명_필터_리스트
              , notiDivCdList     : []
              , jobDivCdList      : [] //직무_구분_코드_리스트
            }
        }
    },
    methods: {
        init()
        {
            let $this = this;
            $this.initData();
            $this.initCodeList();
            $this.searchEvlExecStat(true);

        },
        async initData()
        {
            let $this = this;
            $this.params.todayDt = DateUtil.getCurrDate(DATE_FORMAT_WITHOUT_DELIMETER);
        },
        initCodeList: function()
        {
            let $this = this;
            $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList, null, 'Y');
            $this.getCmonCdList("NOTI_TYPE_CD", $this.codes.notiDivCdList);
            $this.getCmonCdList("JOB_DIV_CD", $this.codes.jobDivCdList, null, 'Y');
            $this.searchSrvyNm();
        }
        //평가실시현황 조회
      , async searchEvlExecStat(isSearch){
            let $this = this;

            $this.params.expandedKeys = {}
            if (isSearch)
            {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            let params = _.extend({}, $this.params, $this.paging);
            $this.codes.evlExecStatList = [];
            await $this.doPost("/ses/stnd/evlExecStat/searchEvlExecStat.ss", params).then(function(response)
            {
                //직무구분코드 값 세팅
                let jobDivCd = '전체';
                if(!!params.jobDivCd ){
                    jobDivCd = params.jobDivCd == 'DKSM' ? '관리직' : '기능직';
                }
                if ( response.data.rtnCd === '00' ){
                    _.forEach(response.data.rtnData.evlExecStatList, function(item){
                        if(item.sendDt){
                            item.sendDt = moment(String(item.sendDt)).format('YYYY-MM-DD HH:MM:ss')      
                        }
                        let node = {
                            key : item.srvyNo
                          , data :{
                                cplPer        : item.cplPer            
                              , cplUserCnt    : item.cplUserCnt      
                              , incplUserCnt  : item.incplUserCnt      
                              , notiTypeCd    : item.notiTypeCd    ?? 'MAIL'  
                              , notiTypeCdNm  : item.notiTypeCdNm  ?? '메일'
                              , remdProd      : item.remdProd      
                              , sendDt        : item.sendDt      
                              , mailSendAvailYn : item.mailSendAvailYn
                              , sendUserId    : item.sendUserId      
                              , srvyEndYn     : item.srvyEndYn      
                              , srvyNm        : item.srvyNm      
                              , srvyNo        : item.srvyNo      
                              , srvyPerTo     : DateUtil.getDate(item.srvyPerTo)
                              , trgtUserCnt   : item.trgtUserCnt 
                              , workAreaNm    : jobDivCd
                              , workArea      : item.workArea

                            }
                          , children: [{
                                key : item.srvyNo               
                              , data: { workAreaNm   : ''  
                                      , cplUserCnt   : ''               
                                      , incplUserCnt : ''
                                      , cplPer       : ''
                                      , srvyPerTo    : ''                                    
                                      , notiTypeCdNm : ''              
                                      , notiTypeCd   : ''              
                                      , sendDt       : ''          
                                      , sendUserId   : ''             
                                      , trgtUserCnt  : ''               
                                      , workArea     : ''      
                                      , srvyNo       : item.srvyNo            

                                }
                            }]
                        }
                        $this.codes.evlExecStatList.push(node);
                    });
                    $this.params.totalCount = response.data.totalCount;
                }
                else{
                    $this.params.totalCount = 0;
                }
            });
        }
      , onExpand(data){
            let $this = this;                
            $this.searchEvlExecDetl(data.key)        
      }  
        //평가실시현황상세 조회
      , searchEvlExecDetl(srvyNo){
            let $this = this;
        
            let params = { srvyNo : srvyNo
                        , jobDivCd :$this.params.jobDivCd};
            $this.doPost("/ses/stnd/evlExecStat/searchEvlExecDetl.ss", params).then(function(response)
            {
                let idx = $this.codes.evlExecStatList.findIndex(item => item.key == srvyNo);
                $this.codes.evlExecStatList[idx].children = [];        
                if ( response.data.rtnCd === '00' ){  
                    _.forEach(response.data.rtnData.evlExecDetlList, function(item){
                        if(item.sendDt){
                            item.sendDt = moment(String(item.sendDt)).format('YYYY-MM-DD HH:MM:ss')      
                        }
                        let childNode ={
                            key : item.srvyNo               
                          , data: {             
                                      workAreaNm   : item.workAreaNm 
                                    , cplUserCnt   : item.cplUserCnt                 
                                    , incplUserCnt : item.incplUserCnt 
                                    , cplPer       : item.cplPer       
                                    , notiTypeCd   : $this.codes.evlExecStatList[idx].data.notiTypeCd                                    
                                    , notiTypeCdNm : item.notiTypeCdNm ??  $this.codes.evlExecStatList[idx].data.notiTypeCdNm            
                                    , sendDt       : item.sendDt    
                                    , sendUserId   : item.sendUserId               
                                    , trgtUserCnt  : item.trgtUserCnt                
                                    , workArea     : item.workAreaCd      
                                    , srvyNo       : item.srvyNo    
                                    , srvyPerTo    : $this.codes.evlExecStatList[idx].data.srvyPerTo                                    
                            }
                        }
                        $this.codes.evlExecStatList[idx].children.push(childNode);
                    });
                }
            });   
        }
        //설문구분코드 선택
      , selectSrvyDivCd(){
            let $this = this;
            $this.filterSrvyNm();
        }  
        //알림 전송 
      , async sendAlim (node){

            let $this = this;

            if ( $this.process ) {
                $this.alert('전송 중입니다. 잠시후 다시 시도해 주시기 바랍니다.');
                return false;
            }

            let params = {
                  srvyNo     : node.key 
                , trgtDivCd  : node.data.workArea
                , notiTypeCd : node.data.notiTypeCd
            }
            if(!confirm([node.data.workAreaNm + " 평가 대상자에게 "+ node.data.notiTypeCdNm+"을 전송 하시겠습니까?"])) {
                    return false;
            }	
            
            $this.process = true;

            $this.doPost("/ses/stnd/evlExecStat/saveNoti.ss", params).then(function(response)
            {   
                $this.process = false;

                if ( response.data.rtnCd === '00' ){
                    $this.alert('전송 완료되었습니다');
                    
                    $this.searchEvlExecStat(true);
                    $this.params.expandedKeys = {};                    
                }
                else{
                    $this.alert(response.data.rtnMsg);    
                }
            }, function() {
                $this.process = false;
            });
      }
        //알림전송일자 체크
      , sendDtCheck(node){
            let $this = this;

            if(node.data.srvyPerTo.substr(0,10).replaceAll('-','') < $this.params.todayDt){
                return true
            }
            // if((node.data.sendDt != null && node.data.sendDt != '') && node.data.sendDt.substr(0,10).replaceAll('-','') == $this.params.todayDt ){
            //     return true
            // }
            // let parents = $this.codes.evlExecStatList.filter(item => item.key == node.key)[0];
            
            // if((parents.data.sendDt != null && parents.data.sendDt != '') && parents.data.sendDt.substr(0,10).replaceAll('-','') == $this.params.todayDt ){
            //     return true
            // }
            //자식이 모두 비활성화면 부모도 비활성화
            // console.log(node)
            // let parent = $this.codes.evlExecStatList.filter(item => item.data.srvyNo == node.data.srvyNo &&(item.data.mailSendAvailYn == 'N' || item.data.srvyEndYn == 'Y'));
            // if ( node.data.workArea === '00') {
            //     if(node.data.mailSendAvailYn == 'N' ||node.data.srvyEndYn == 'Y'){
            //         return true;
            //     } else {
            //         return false;
            //     }
            // } else {
            //     if(parent.length > 0 || (node.data.notiTypeCd=='MAIL' && (node.data.sendDt != null && $this.params.todayDt == node.data.sendDt.substr(0,10).replaceAll('-','')))){  
            //         return true;
            //     }else{
            //         return false;
            //     }
            // }
      }
        //설문명 검색
      , async searchSrvyNm(){
            let $this  = this;
            const params =  {  srvyDivCd  : $this.params.srvyDivCd }; //설문_구분_코드
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' ){

                    $this.codes.srvyNmList.push({srvyNm: '전체', srvyNo: '', srvyDivCd: ''});
                    response.data.rtnData.srvyNmList.forEach(item => $this.codes.srvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}))
                    
                    $this.codes.filterSrvyNmList.push({srvyNm: '전체', srvyNo: '', srvyDivCd: ''});
                    response.data.rtnData.srvyNmList.forEach(item => $this.codes.filterSrvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}))
                }
                else{
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        }
      , onPage(event) {
            this.params.currentIndex = event.page;
            this.searchEvlExecStat(false);
        }
        //엑셀다운로드
      , downExcel: function(data) 
        {
            let $this  = this;
            let excelFileNm  = '평가실시현황및이력_'+$this.params.todayDt+'.xls';
            let params       = {'stat' :'stat', 'jobDivCd': $this.params.jobDivCd}

            if(data != null){
                excelFileNm = '평가실시대상자_'+($this.codes.evlExecStatList.find(item => item.key == data.key)).data.srvyNm+'_'+data.data.workAreaNm+'_'+$this.params.todayDt +'.xls'
                params      =  { 'stat' : data.data['stat'] = 'trgt'
                              ,  'srvyNo'     : data.key 
                              ,  'workArea'   : data.data.workArea 
                              ,  'jobDivCd'    : $this.params.jobDivCd}
            }
            this.doDownExcel('/ses/stnd/evlExecStat/evlExecStatExcelDownload/excel.ss', params, excelFileNm);
        },
    } 
  , mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>