<template>
   
   <div class="w1800 center">
        <div class="border_box_n">
            <div class="tit_d">제안 현황</div>
            <ul class="search_list srvymug">
                <li>
                    <span class="dot_text">장소</span><br>
                    <Dropdown placeholder="장소"      v-model="params.workAreaCd"     :options="codes.workAreaList"     optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <li>
                    <span class="dot_text">안전등급</span><br>
                    <Dropdown placeholder="안전등급"  v-model="params.safeGradCd"     :options="codes.safeGradList"     optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <li>
                    <span class="dot_text">진행상태</span><br>
                    <Dropdown  placeholder="진행상태" v-model="params.prpsPrcsStatCd" :options="codes.prpsPrcsStatList" optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <li>
                    <span class="dot_text">신고유형</span><br>
                    <Dropdown placeholder="신고유형" v-model="params.prpsTypeCd"      :option="codes.prpsTypeList"      optionLabel="cdNm" optionValue="cdVal"/>
                </li>
                <li>
                    <span class="dot_text">담당부서</span><br>
                    <InputText placeholder="담당 부서" v-model="params.chrgOrgNm"/>
                </li>
                <li>
                    <span class="dot_text">등록일자</span><br>
                    <Calendar class="period" v-model="params.prpsRegDtFr" dateFormat="yy-mm-dd" selectionMode="single"  />
                </li>
                <li>
                    <Calendar class="period" v-model="params.prpsRegDtTo" dateFormat="yy-mm-dd" selectionMode="single" style="margin-top:29px"/>
                </li>
                <li> 
                    <div class="checkbox_wrap">
                        <div class="p-field-checkbox">                            
                            <Checkbox v-model="params.myRegChkYn" :binary="true" value="Y" true-value="Y" false-value="N" @change="myRegCheck" />
                            <label for="chkPrgsSchd">본인 작성</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox v-model="params.myChkYn"    :binary="true" value="Y" true-value="Y" false-value="N" @change="myCheck"/>
                            <label for="chkPrgsIng">본인 담당</label>
                        </div>
                    </div>
                </li>
                <li><Button label="검색" class="p-button-sm search_btn"></Button></li>
            </ul>
        </div>
        <div class="border_box test" style="height:calc(100vh - 345px);overflow-y:auto;">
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

                :value="codes.prpsPrcsStatList"
                :lazy="true" 
                :totalRecords="params.totalCount"
                :resizableColumns="true"
                :rowHover="true" 
                @page="onPage($event)"
                >

                <template #header>
                    <div style="text-align:right">
                        <Button label="설문등록" class="registration_btn p-button-sm" ></Button>
                    </div>
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <!-- <Column header="순번"               field="srvyNo" /> -->
                        <Column header="순번"                 style="width:7%"/>
                        <Column header="장소"                 style="width:8%"/>
                        <Column header="상세장소"             style="width:12%"/>
                        <Column header="안전등급"             style="width:8%"/>
                        <Column header="진행상태"             style="width:8%"/>
                        <Column header="신고유형"             style="width:6%"/>
                        <Column header="담당팀"               style="width:6%"/>
                        <Column header="담장자"               style="width:6%"/>
                        <Column header="제목"                 style="width:6%"/>
                        <Column header="등록일자"             style="width:4%"/>
                        <Column header="작성자"               style="width:4%"/>
                        <Column header="완료일자"             style="width:4%"/>
                    </Row>
                </ColumnGroup>
                <!-- <Column field="srvyNo"></Column> -->
                <Column field="prpsNo"           style="width:7.08%">  </Column>
                <Column field="workAreaCdNm"     style="width:8.1%">   </Column>
                <Column field="detlPlac"          style="width:12.13%"> </Column>
                <Column field="safeGradCdNm" style="width:8.1%">   </Column>
                <Column field="prpsPrcsStatCdNm"     style="width:8.068%"> </Column>
                <Column field="prpsTypeCdNm"     style="width:6.06%">  </Column>
                <Column field="담당팀"     style="width:6.06%">  </Column>
                <Column field="담당자"     style="width:6.06%">  </Column>
                <Column field="prpsTitle"        style="width:6.025%"> </Column>
                <Column field="chrgOrgNm"        style="width:6.05%">  </Column>
                <Column field="chrgUserNm"       style="width:6.01%">  </Column>
                <Column field="prpsUserNm"       style="width:4.02%">  </Column>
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
import { SessionUtil } from '@/utils/sessionUtil.js'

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
              , userId          : '' //사용자_ID  
              , prpsNo          : '' //제안_번호
              , workAreaCd      : '' //장소_코드
              , safeGradCd      : '' //안전_등급_코드    
              , prpsTypeCd      : '' //제안_유형_코드
              , chrgOrgNm       : '' //담당_부서_명
              , prpsPrcsStatCd  : '' //제안_진행_상태_코드
              , prpsRegDtFr     : '' //제안_등록_일자_FR
              , prpsRegDtTo     : '' //제안_등록_일자_TO
              , myRegChkYn      : '' //나의_등록_체크_여부
              , myChkYn         : '' //나의_담당_체크_여부

            }
          , codes :{
                prpsStatList    : [] //제안_현황_리스트
              , workAreaList    : [] //장소_리스트
              , safeGradList    : [] //안전_등급_리스트
              , prpsPrcsStatList: [] //제안_진행_상태_리스트
              , prpsTypeList    : [] //신고_유형_리스트
          }
        }
    },
    methods: {
        async init(){
            let $this = this;
            await $this.initData();
            $this.initCodeList();
            $this.searchPrpsStat();
        }
      , async initData(){
            let $this = this;
            //사용자_ID
            $this.params.userId = SessionUtil.getUserInfo().userId;
        }
      , initCodeList(){
            let $this = this;
            $this.getCmonCdList("WORK_AREA_CD"     , $this.codes.workAreaList    , null, 'Y'); //장소_리스트
            $this.getCmonCdList("SAFE_GRAD_CD"     , $this.codes.safeGradList    , null, 'Y'); //안전_등급_리스트
            $this.getCmonCdList("PRPS_PRCS_STAT_CD", $this.codes.prpsPrcsStatList, null, 'Y'); //제안_진행_상태_리스트
            $this.getCmonCdList("PRPS_TYPE_CD"     , $this.codes.prpsTypeList    , null, 'Y'); //신고_유형_리스트
        }
      //제안현황 조회
      , searchPrpsStat(){
            let $this = this;
            $this.params.rowCount = $this.rowCount;
            $this.params.rowCount = $this.paging.rowCount;
            let params = _.extend({}, $this.paging, $this.params);
            $this.doPost("/sps/stat/prpsStat/searchPrpsStat.sp", params).then(function(response){
                if(response.data.rtnCd =='00'){
                    $this.codes.prpsPrcsStatList = response.data.rtnData.resultList;
                    $this.params.totalCount      = response.data.totalCount;
                    console.log($this.codes.prpsPrcsStatList);
                }else{
                    $this.params.totalCount = 0;
                }
            }); 
          }
      //나의등록 선택
      , myRegCheck(){
            let $this = this;
            //등록자 id 에 user id
            //$this.searchPrpsStat();
        }  
      //나의담당 선택
      , myCheck(){
            let $this = this;
            //$this.searchPrpsStat();
        }
      , onPage(){
            let $this = this;
            //페이징
        }
    },
    updated (){
    
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted(){
        let $this = this;
        $this.init();
    }   
}
</script>
