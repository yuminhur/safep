<template>
   
   <div class="w1800 center">
        <ul class="progress_status">
            <li>
                <div><img :src="require('@/static/img/custom/report.png')" /></div>
                <div>
                    <span>신고</span>
                    <a><b>1</b>&nbsp;건</a>
                </div>
            </li>
            <li>
                <div><img :src="require('@/static/img/custom/accept.png')" /></div>
                <div>
                    <span>접수</span>
                    <a><b>2</b>&nbsp;건</a>
                </div>
            </li>
            <li>
                <div><img :src="require('@/static/img/custom/action.png')" /></div>
                <div>
                    <span>조치</span>
                    <a><b>3</b>&nbsp;건</a>
                </div>
            </li>
            <li>
                <div><img :src="require('@/static/img/custom/completion.png')" /></div>
                <div>
                    <span>완료</span>
                    <a><b>5</b>&nbsp;건</a>
                </div>
            </li>
        </ul>
        <div class="border_box_n">
            <div class="tit_d">신고현황</div>
            <ul class="search_list prpsstat">
                <li>
                    <span class="dot_text">제목</span><br>
                    <InputText placeholder="제목" />
                </li>
                <li>
                    <span class="dot_text">장소</span><br>
                    <Dropdown placeholder="장소"      v-model="params.workAreaCd"     :options="codes.workAreaList"     optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <!--
                <li>
                    <span class="dot_text">안전등급</span><br>
                    <Dropdown v-model="params.safeGradCd" :options="codes.safeGradList" optionLabel="cdNm" optionValue="cdVal" >
                        <template #value="slotProps">
                            <div v-if="slotProps.value">
                                <div style="width:12px; height:12px; display:inline-block; border-radius:20px;"
                                :style="{backgroundColor:(slotProps.value=='BLUE'?'#19AC0C':(slotProps.value=='RED'?'#E80000':(slotProps.value=='YELO'?'#F6B100':'#B6B6B6')))}" 
                                ></div>
                                <div style=" width:100%; display:inline-block; text-align:left;margin-left:8px;">{{getSafeGradNm(slotProps.value)}}</div>
                            </div>
                            <div v-else>
                                <div style="width:12px; height:12px; display:inline-block; border-radius:20px; backgroundColor:#B6B6B6"></div>
                                <span style="width:100%; display:inline-block; text-align:left;margin-left:8px;">전체</span>
                            </div>
                        </template>
                        <template #option="slotProps">
                                <div style="width:12px; height:12px; display:inline-block; border-radius:20px;"
                                :style="{backgroundColor:(slotProps.option.cdVal=='BLUE'?'#19AC0C':(slotProps.option.cdVal=='RED'?'#E80000':(slotProps.option.cdVal=='YELO'?'#F6B100':'#B6B6B6')))}" 
                                ></div>
                                <div style=" width:100%; display:inline-block; text-align:left;margin-left:8px;">{{slotProps.option.cdNm}}</div>
                        </template>
                    </Dropdown>
                </li>
                -->
                <li>
                    <span class="dot_text">진행상태</span><br>
                    <Dropdown  placeholder="진행상태" v-model="params.prpsPrcsStatCd" :options="codes.prpsPrcsStatList" optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <li>
                    <span class="dot_text">신고유형</span><br>
                    <Dropdown placeholder="신고유형" v-model="params.prpsTypeCd"      :options="codes.prpsTypeList"     optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <li>
                    <span class="dot_text">담당부서</span><br>
                    <InputText placeholder="담당 부서" v-model="params.chrgOrgNm" @keyup.enter="searchPrpsStat(true)"/>
                </li>
                <li>
                    <span class="dot_text">등록일자</span><br>
                    <Calendar class="period" v-model="params.prpsRegDtFr" dateFormat="yy-mm-dd" :maxDate="params.todayDt" selectionMode="single" placeholder="제안등록일자(From)" />
                </li>
                <li>
                    <Calendar class="period" v-model="params.prpsRegDtTo" dateFormat="yy-mm-dd" :maxDate="params.todayDt" :minDate="params.prpsRegDtFr"   selectionMode="single" style="margin-top:29px"  placeholder="제안등록일자(To"/>
                </li>
                <li class="checkbox_list"> 
                    <div class="checkbox_wrap">
                        <div class="p-field-checkbox" >                            
                            <Checkbox id="chkMyPrps" v-model="params.myRegChkYn" :binary="true" value="Y" true-value="Y" false-value="N" @change="searchPrpsStat(true)"/>
                            <label for="chkMyPrps">작성</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox id="chkMyChrg" v-model="params.myChkYn"    :binary="true" value="Y" true-value="Y" false-value="N"  @change="searchPrpsStat(true)"/>
                            <label for="chkMyChrg">담당</label>
                        </div>
                    </div>
                </li>
                <li><Button label="검색" class="p-button-sm search_btn" @click="searchPrpsStat(true)"></Button></li>
            </ul>
        </div>
        <div class="border_box test" style="height:calc(100vh - 470px);overflow-y:auto;">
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

                :value="codes.prpsStatList"
                :lazy="true" 
                :totalRecords="params.totalCount"
                :resizableColumns="true"
                :rowHover="true" 
                @page="onPage($event)"
                >

                <template #header>
                    <!--
                    <div style="text-align:right">
                        <Button label="제안등록" class="registration_btn p-button-sm" @click="regPrps" ></Button>
                    </div>
                    -->
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <Column header=""     style="width:3.5%"/>
                        <Column header="등록일자" style="width:7%"/>
                        <Column header="진행상태" style="width:5.3%"/>
                        <Column header="신고유형" style="width:5.3%"/>
                        <!--<Column header="안전등급" style="width:7.6%"/>-->
                        <Column header="접수자"   style="width:6%"/>
                        <Column header="장소"     style="width:6%"/>
                        <Column header="상세장소" style="width:17%"/>
                        <Column header="제목"     style="width:28.6%"/>
                        <Column header="처리부서" style="width:8.3%"/>
                        <Column header="처리"   style="width:6%"/>
                        <Column header="완료일자" style="width:7%"/>
                    </Row>
                </ColumnGroup>

                <Column field="prpsNo"           style="width:3.45%"/> 
                <Column style="width:6.95%">
                     <template #body="{data}">
                         <div>
                             <span>{{formatDt(data.prpsRegDt)}}</span>
                         </div>
                     </template>
                 </Column>
                <Column field="prpsPrcsStatCdNm" style="width:5.25%"></Column>
                <Column field="prpsTypeCdNm" style="width:5.21%"></Column>
                <!--
                <Column style="width:7.53%">
                    <template #body="{data}">
                        <div>
                            <div style="width:12px; height:12px; display:inline-block; margin-right:5px; border-radius:20px;"
                                 :style="{backgroundColor:(data.safeGradCd=='BLUE'?'#19AC0C':(data.safeGradCd=='RED'?'#E80000':'#F6B100'))}" 
                            ></div>
                            <span>{{data.safeGradCdNm}}</span>
                        </div>
                    </template>
                 </Column>
                 -->
                 <Column field="prpsUserNm"    style="width:5.9%"/> 
                 <Column field="workAreaCdNm"     style="width:5.95%"/> 
                 <Column field="detlPlac"         style="width:16.9%; align-items: baseline;"/> 
                 <Column style="width:28.48%;font-weight:bold;text-decoration:underline; align-items: baseline;">
                     <template  #body="{data}">
                         <div @click="pageReDirection(data)">
                             <a>{{data.prpsTitl}}</a>   
                         </div>
                     </template>
                 </Column> 
                 <Column field="chrgOrgNm"        style="width:8.25%"/> 
                 <Column field="chrgUserNm"       style="width:5.91%"/>
                 <Column style="width:6.93%;  " >
                     <template #body="{data}">
                         <div>
                             <span>{{formatDt(data.realCplDt)}}</span>
                         </div>
                     </template>
                 </Column>
                 <template #empty>
                     <div class="nodata_alret" style="background-color:#fff;margin-top:20px">{{paging.noData}}</div>
                 </template>
             </DataTable>
         </div>
     </div>
 </template>
 
 <script>
 import baseMixins      from '@/views/mixins/baseMixins.vue'
 import InputText       from 'primevue/inputtext' 
 import Dropdown        from 'primevue/dropdown'             
 import DataTable       from 'primevue/datatable'            
 import Row             from 'primevue/row'
 import ColumnGroup     from 'primevue/columngroup'
 import Column          from 'primevue/column'
 import Button          from 'primevue/button'
 import Checkbox        from 'primevue/checkbox'
 import Calendar        from 'primevue/calendar'
 import { WebUtil }     from '@/utils/webUtil.js'
 import { SessionUtil } from '@/utils/sessionUtil.js'
 import { DateUtil }    from '@/utils/dateUtil.js'
 import router          from '@/router'
 
 export default {
     mixins: [baseMixins],
     components: {
         InputText   
       , Dropdown    
       , DataTable   
       , Row         
       , ColumnGroup 
       , Column      
       , Button      
       , Checkbox    
       , Calendar    
     },
     data() {
         return {
             params:{   
                 paging          : 'Y'
               , currentIndex    : 0
               , totalCount      : 0
               , first           : 0
               , rowCount        : 0
               , userId          : ''   //사용자_ID  
               , prpsNo          : ''   //제안_번호
               , workAreaCd      : '00' //장소_코드
               , safeGradCd      : ''   //안전_등급_코드    
               , prpsTypeCd      : ''   //제안_유형_코드
               , chrgOrgNm       : ''   //담당_부서_명
               , prpsPrcsStatCd  : ''   //제안_진행_상태_코드
               , prpsRegDtFr     : null //제안_등록_일자_FR
               , prpsRegDtTo     : null //제안_등록_일자_TO
               , myRegChkYn      : 'Y'  //나의_등록_체크_여부
               , myChkYn         : 'Y'  //나의_담당_체크_여부
               , todayDt         : null 
 
             }
           , codes :{
                 prpsStatList    : []   //제안_현황_리스트
               , workAreaList    : []   //장소_리스트
               , safeGradList    : []   //안전_등급_리스트
               , prpsPrcsStatList: []   //제안_진행_상태_리스트
               , prpsTypeList    : []   //신고_유형_리스트
           }
         }
     },
     methods: {
         async init(){
             let $this = this;
             await $this.initData();
             $this.initCodeList();
             $this.searchPrpsStat(true);
         }  
       , async initData(){
             let $this = this;
             //사용자_ID
             $this.params.userId      = SessionUtil.getUserInfo().userId;
             //Calender initDt
             $this.params.todayDt     = new Date();
             $this.params.lastMonth   = new Date();
             $this.params.prpsRegDtTo = new Date();
             $this.params.prpsRegDtFr = new Date($this.params.lastMonth.setMonth($this.params.lastMonth.getMonth() - 1));
         }
       , initCodeList(){
             let $this = this;
             $this.getCmonCdList("WORK_AREA_CD"     , $this.codes.workAreaList               ); //장소_리스트
             $this.getCmonCdList("SAFE_GRAD_CD"     , $this.codes.safeGradList    , null, 'Y'); //안전_등급_리스트
             $this.getCmonCdList("PRPS_PRCS_STAT_CD", $this.codes.prpsPrcsStatList, null, 'Y'); //제안_진행_상태_리스트
             $this.getCmonCdList("PRPS_TYPE_CD"     , $this.codes.prpsTypeList    , null, 'Y'); //신고_유형_리스트
         }
       //제안현황 조회
       , searchPrpsStat(isSearch){
             let $this = this;
             
             $this.codes.prpsStatList = [];
 
             if(isSearch){
                 $this.params.currentIndex = 0;
                 $this.params.first        = 0;
             }
 
             $this.params.rowCount = $this.paging.rowCount;
             let params = _.extend({}, $this.paging, $this.params);
 
             params.prpsRegDtFr   = DateUtil.getDate(params.prpsRegDtFr).replaceAll('-','');
             params.prpsRegDtTo   = DateUtil.getDate(params.prpsRegDtTo).replaceAll('-','');
             if($this.params.workAreaCd =='00'){
                 params.workAreaCd = '';
             }
             
             $this.doPost("/sps/stat/prpsStat/searchPrpsStat.sp", params).then(function(response){
                 if(response.data.rtnCd =='00'){
                     $this.codes.prpsStatList = response.data.rtnData.resultList;
                     $this.params.totalCount  = response.data.totalCount;
                 }else{
                     $this.params.totalCount = 0;
                 }
             }); 
           }
       , //페이지 이동(제목 클릭 시 )
         pageReDirection(data){
             let $this = this;
             WebUtil.setStorageData('PRPS_REG',data);
             router.push({name: 'sps/prps/prpsReg'});
         }
         //제안등록Btn
       , regPrps(){
             let $this = this;
             router.push({name: 'sps/prps/prpsReg'});
       } 
         //페이징
       , onPage(event){
             let $this = this;
             $this.params.currentIndex = event.page;
             $this.searchPrpsStat(false);
         }
         //일자포맷('YYYY-MM-DD')
       , formatDt(data){
             return DateUtil.getDate(data);
       } 
        , getSafeGradNm(cdVal) {
           return _.filter(this.codes.safeGradList, function(item) { return item.cdVal === cdVal; })[0].cdNm;
       }

     }
   , watch: {
         'params.prpsRegDtFr':function(newVal){
             let $this = this;
             if($this.params.prpsRegDtTo < newVal)
             {
                 $this.params.prpsRegDtTo = newVal;
             }
         }
     }
   , mounted(){
         let $this = this;
         $this.init();
     }   
 }
 </script>
 