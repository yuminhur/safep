<template>
    <div class="wrap">
        <div class="wrap_cont" >
            <div class="border_box" style="width:98%">
                <div class="tit_d">평가 실시 이력 및 현황</div>
                <div class="wrap_chart" style="height: calc(100vh - 143px)">
                    <TreeTable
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
                    columnResizeMode="expand"
                    >
                    <template #header>
                            <div style="overflow: hidden;">
                                <div class="excel_btn">
                                    <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                                </div>
                                <div class="search_area">
                                    <Dropdown v-model="params.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal"  v-on:change="selectSrvyDivCd"/>
                                    <Dropdown v-model="params.srvyNo" :options="codes.filterSrvyNmList" optionLabel="srvyNm"  optionValue="srvyNo"  v-on:change="selectSrvyNo"/>
                                    <Button label="검색" class="p-button-sm" v-on:click="btnSearch(true)"></Button>
                                </div>
                            </div>
                        </template>
                        <!-- 리스트 -->
                        <Column field= "srvyNm"       header="설문 명" style="color:red; text-align:center;" headerStyle="width:40%"  bodyStyle="'width':'4%''" :expander="true"/>
                        <Column field= "remdProd"     header="남은 일자"  />
                        <Column field= "workAreaNm"   header="대상"   />
                        <Column field= "cplUserCnt"   header="실시자"     />
                        <Column field= "icplUserCnt"  header="미실시자 "  />
                        <Column field= "cplPer"       header="참여율(%)"  />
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
                                <Button type="button" label="보내기" class="p-button-primary" v-on:click="sendAlim(data.node)"></Button>  
                            </template>  
                        </Column>
                        <Column field= "sendDt"      header="전송 일자"  />
                        <Column field= "sendUserId"  header="전송자"     />
                        <template #empty>
                            <div class="nodata_alret">{{paging.noData}}</div>
                        </template>
                    </TreeTable>
                </div>  
            </div>
        </div>
    </div>
</template>
<script> 

import baseMixins      from '@/views/mixins/baseMixins.vue'
import Dropdown        from 'primevue/dropdown'
import Column          from 'primevue/column'
import ColumnGroup     from 'primevue/columngroup'
import Row             from 'primevue/row'
import Button          from 'primevue/button'
import TreeTable from 'primevue/treetable'

export default {
    mixins : [baseMixins],
    components: {
    Dropdown
  , Column
  , Row
  , Button
  , TreeTable
},
    data() {
        return {            
            params : {
                paging          : 'Y'
              , currentIndex    : 0
              , totalCount      : 0
              , first           : 0
              , srvyDivCd       : '' //설문_구분_코드
              , srvyNo          : '' //설문_번호
              , srvyNm          : '' //설문_명
              , todayDt         : '' //오늘_날짜
              , selectSrvyNo    : ''
            },
            codes: {
                evlExecStatList   : [] //평가_실시_현황_리스트
              , evlExecDetlList   : [] //평가_실시_현황_상세_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , srvyNmList        : [] //설문_명_리스트
              , filterSrvyNmList  : [] //설문_명_필터_리스트
              , notiDivCdList     : []
            }
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initData();
            $this.initCodeList();
            $this.searchEvlExecStat();
        },
        initData: function()
        {
            let $this = this;
        },
        initCodeList: function()
        {
            let $this = this;
            $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList, null, 'Y');
            $this.getCmonCdList("NOTI_TYPE_CD", $this.codes.notiDivCdList);
            $this.searchSrvyNm();
        }
        //평가실시현황 조회
      , searchEvlExecStat(){
            let $this = this;

            let params = _.extend({}, $this.params, $this.paging);
            $this.doPost("/ses/stnd/evlExecStat/searchEvlExecStat.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' ){
                    _.forEach(response.data.rtnData.evlExecStatList, function(item){
                        let node = {
                            key : item.srvyNo
                          , data :{
                                cplPer        : item.cplPer            
                              , cplUserCnt    : item.cplUserCnt      
                              , icplUserCnt   : item.icplUserCnt      
                              , notiTypeCd    : item.notiTypeCd    ?? 'MAIL'  
                              , notiTypeCdNm  : item.notiTypeCdNm
                              , remdProd      : item.remdProd      
                              , sendDt        : item.sendDt      
                              , sendUserId    : item.sendUserId      
                              , srvyEndYn     : item.srvyEndYn      
                              , srvyNm        : item.srvyNm      
                              , srvyNo        : item.srvyNo      
                              , srvyPerTo     : item.srvyPerTo      
                              , trgtUserCnt   : item.trgtUserCnt 
                              , workAreaNm    : item.workAreaNm
                              , workArea      : item.workArea

                            }
                          , children: [
                            {
                                key : item.srvyNo               
                              , data: { workAreaNm   : ''  
                                      , cplUserCnt   : ''               
                                      , icplUserCnt  : ''
                                      , cplPer       : ''                                    
                                      , notiTypeCdNm : ''              
                                      , notiTypeCd   : ''              
                                      , sendDt       : ''          
                                      , sendUserId   : ''             
                                      , trgtUserCnt  : ''               
                                      , workArea     : ''                

                                }
                            }
                          ]
                        }
                        $this.codes.evlExecStatList.push(node);
                        console.log($this.codes.evlExecStatList)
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
            $this.searchEvlExecDetl(data.data.srvyNo, data.key)
      }  
        //평가실시현황상세 조회
      , async searchEvlExecDetl(srvyNo, key){
            let $this = this;

            let params = {srvyNo : srvyNo};
            $this.doPost("/ses/stnd/evlExecStat/searchEvlExecDetl.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' ){

                    let idx = $this.codes.evlExecStatList.findIndex(item => item.key == key);
                    _.forEach(response.data.rtnData.evlExecDetlList, function(item){
                        let childNode ={
                            key : item.srvyNo               
                          , data: {             
                                      workAreaNm   : item.workAreaNm 
                                    , cplUserCnt   : item.cplUserCnt                 
                                    , icplUserCnt  : item.icplUserCnt 
                                    , cplPer       : item.cplPer       
                                    , notiTypeCd   : $this.codes.evlExecStatList[idx].data.notiTypeCd                                    
                                    , notiTypeCdNm : item.notiTypeCdNm ??  $this.codes.evlExecStatList[idx].data.notiTypeCdNm            
                                    , sendDt       : item.sendDt                
                                    , sendUserId   : item.sendUserId               
                                    , trgtUserCnt  : item.trgtUserCnt                
                                    , workArea     : item.workArea      
                            }
                        }
                        if($this.codes.evlExecStatList[idx].children[0].data.workAreaNm == ''){
                            $this.codes.evlExecStatList[idx].children[0] = childNode;
                        }else{
                            $this.codes.evlExecStatList[idx].children.push(childNode);
                        }
                    });
                }
            });   
        }
        //설문구분코드 선택
      , selectSrvyDivCd(){
            let $this = this;
            $this.filterSrvyNm();
        }
        //설문명 선택
      , selectSrvyNo(){
            let $this = this;
            //설문_구분_역선택
            let _srvyDivCd = $this.codes.srvyNmList.filter(item=> item.srvyNo == $this.params.srvyNo);
            $this.params.srvyDivCd = _srvyDivCd[0].srvyDivCd
        }
        //알림 전송 
      , sendAlim (node){
            let $this = this;
            console.log(node.key);
            console.log(node.data.workArea);
            console.log(node.data.notiTypeCd);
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
        //설문명 필터
      , filterSrvyNm(){
            let $this = this;
            $this.codes.filterSrvyNmList = $this.codes.srvyNmList.filter(item => item.srvyDivCd == $this.params.srvyDivCd || item.srvyNo == '');
            $this.params.srvyNo = $this.codes.filterSrvyNmList[0].srvyNo;
        }
        //행 선택 시
      , async onRowSelect(row){
            let $this = this;
            $this.params.selectSrvyNo = row.data.srvyNo;
            await $this.searchEvlExecDetl();
        }

      , downExcel: function() 
        {
            let $this  = this;

            if($this.valid()==false)
            {
                return false;
            }
        },
    } 
  , mounted: function() {
        let $this = this;
        $this.init();
        let files = [];
        for(let i = 0; i < 50; i++) {
            let node = {
                key: i,
                data: {
                    name: 'Item ' + i,
                    size: Math.floor(Math.random() * 1000) + 1 + 'kb',
                    type: 'Type ' + i
                },
                children: [
                    {
                        key: i + ' - 0',
                        data: {
                            name: 'Item ' + i + ' - 0',
                            size: Math.floor(Math.random() * 1000) + 1 + 'kb',
                            type: 'Type ' + i
                        }
                    }
                ]
            };

            files.push(node);
        }

        this.nodes = files;
  
    },
};
</script>