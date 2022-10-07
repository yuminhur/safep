<template>
   
   <div class="w1800 center">
        <div class="border_box_n">
            <div class="tit_d">제안 현황</div>
            <ul class="search_list srvymug">
                <li>
                    <span class="dot_text">장소</span><br>
                    <Dropdown placeholder="장소" v-model="params.workAreaCd" :options="codes.workAreaList"/>
                </li>
                <li>
                    <span class="dot_text">안전등급</span><br>
                    <Dropdown placeholder="안전등급" />
                </li>
                <li>
                    <span class="dot_text">진행상태</span><br>
                    <Dropdown  placeholder="진행상태" />
                </li>
                <li>
                    <span class="dot_text">신고유형</span><br>
                    <Dropdown placeholder="신고유형" />
                </li>
                <li>
                    <span class="dot_text">담당 부서</span><br>
                    <InputText placeholder="담당 부서" />
                </li>
                <li>
                    <span class="dot_text">등록일자</span><br>
                    <Calendar class="period" dateFormat="yy-mm-dd" selectionMode="single"  />
                </li>
                <li>
                    <Calendar class="period" dateFormat="yy-mm-dd" selectionMode="single" style="margin-top:29px"/>
                </li>
                <li> 
                    <div class="checkbox_wrap">
                        <div class="p-field-checkbox">                            
                            <Checkbox :binary="true" value="Y" true-value="Y" false-value="N"/>
                            <label for="chkPrgsSchd">본인 작성</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox :binary="true" value="Y" true-value="Y" false-value="N"/>
                            <label for="chkPrgsIng">본인 담당</label>
                        </div>
                    </div>
                </li>
                <li><Button label="검색" class="p-button-sm search_btn" v-on:click="btnSearch"></Button></li>
            </ul>
        </div>
        <div class="border_box test" style="height:calc(100vh - 380px)">
            <DataTable
                ref="dt"
                dataKey="id"
                
                :lazy="true" 
                :paginator="true" 
                :scrollable="true"
                 scrollHeight="flex"
                :rowHover="true" 
                :resizableColumns="true"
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
                        <Column header="순번"           field="srvyEnfcYy" style="width:7%"/>
                        <Column header="장소"           field="srvyDivNm" style="width:8%"/>
                        <Column header="상세장소"             field="srvyNm" style="width:12%"/>
                        <Column header="진행상태"       field="srvyPerFr" style="width:8%"/>
                        <Column header="안전등급"       field="srvyPerTo" style="width:8%"/>
                        <Column header="버튼활성화기간(Fr)" field="btnActvPerFr" style="width:6%"/>
                        <Column header="버튼활성화기간(To)" field="btnActvPerTo" style="width:6%"/>
                        <Column header="결과조회기간(Fr)"   field="rsltSrchPerFr" style="width:6%"/>
                        <Column header="결과조회기간(To)"   field="rsltSrchPerTo" style="width:6%"/>
                        <Column header="진행상태"           field="prgsStatNm" style="width:4%"/>
                        <Column header="질문"               field="qustCnt" style="width:4%"/>
                        <Column header="설문대상"           field="trgtCnt" style="width:4%"/>
                        <Column header="조회권한"           field="srchCnt" style="width:4%"/>
                        <Column header="수정자ID"           field="updateUserId" style="width:7%"/>
                        <Column header="수정/삭제"          field="detlSrch" style="width:8%"/>
                    </Row>
                </ColumnGroup>
                <!-- <Column field="srvyNo"></Column> -->
                <Column field="srvyEnfcYy" style="width:7.08%"></Column>
                <Column field="srvyDivNm" style="width:8.1%"></Column>
                <Column field="srvyNm" style="width:12.13%"></Column>
                <Column field="srvyPerFr" style="width:8.1%"></Column>
                <Column field="srvyPerTo" style="width:8.068%"></Column>
                <Column field="btnActvPerFr" style="width:6.06%"></Column>
                <Column field="btnActvPerTo" style="width:6.025%"></Column>
                <Column field="rsltSrchPerFr" style="width:6.05%"></Column>
                <Column field="rsltSrchPerTo" style="width:6.01%"></Column>
                <Column field="prgsStatNm" style="width:4.02%"></Column>
                <Column field="qustCnt" style="width:4%">
                    <template #body="rslt">
                        <template v-if="rslt.data.qustCnt > 0">
                            <a class="report_view"  >{{rslt.data.qustCnt}}</a>                            
                        </template>
                        <template v-else>
                            <!-- <Button type="button" label="등록" class="p-button-primary" @click="qustReg(rslt.data)"></Button> -->
                            <a class="report_view" >등록하기</a>
                        </template>
                    </template>
                </Column>
                <Column field="trgtCnt" style="width:4%">
                    <template #body="rslt">
                        <template v-if="rslt.data.trgtCnt > 0">
                            <a class="report_view" >{{rslt.data.trgtCnt}}</a>
                        </template>
                        <template v-else>                    
                            <!-- <Button type="button" label="등록" class="p-button-primary" @click="trgtReg()"></Button> -->
                            <!-- <Button type="button" label="등록" class="p-button-primary" v-on:click="srvyTrgtDetlPopup(rslt.data)"></Button> -->
                            <a class="report_view" >등록하기</a>
                        </template>
                    </template>
                </Column>
                <Column field="srchCnt" style="width:3.998%">
                    <template #body="rslt">
                        <template v-if="rslt.data.srchCnt > 0">
                            <a class="report_view"  >{{rslt.data.srchCnt}}</a>
                        </template>
                        <template v-else>                    
                            <!-- <Button type="button" label="등록" class="p-button-primary" @click="rsltSrchAuthDetlPopup(rslt.data)"></Button> -->
                            <a class="report_view">등록하기</a>
                        </template>
                    </template>
                </Column>
                <Column field="updateUserId" style="width:7.05%"></Column>
                <Column field="detlSrch" style="width:8.06%">
                    <template #body="rslt">
                        <Button type="button" label="상세보기" class="p-button-primary" ></Button>  
                    </template>                    
                </Column>
                <template #empty>
                    {{noData}}
                </template>
            </DataTable>
        </div>
    </div>
</template>

<script>
import baseMixins   from '@/views/mixins/baseMixins.vue'
import { WebUtil  } from '@/utils/webUtil.js'
import { DateUtil } from '@/utils/dateUtil.js'
import InputText    from 'primevue/inputtext' 
import Dropdown     from 'primevue/dropdown'
import DataTable    from 'primevue/datatable'
import Row          from 'primevue/row'
import ColumnGroup  from 'primevue/columngroup'
import Column       from 'primevue/column'
import Button       from 'primevue/button'
import Checkbox     from 'primevue/checkbox'
import Calendar     from 'primevue/calendar'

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
                userId          : '' //사용자_ID
              , prpsNo          : '' //제안_번호
              , workAreaCd      : '' //장소_코드
              , safeGradCd      : '' //안전_등급_코드    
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
          }
        }
    },
    methods: {
        init(){

        }
      , initData(){

      }
      , initCodeList(){
            let $this = this;
            $this.getCmonCdList("WORK_AREA_CD"     , $this.codes.workAreaList    , null, 'Y'); //장소_리스트
            $this.getCmonCdList("SAFE_GRAD_CD"     , $this.codes.safeGradList    , null, 'Y'); //안전_등급_리스트
            $this.getCmonCdList("PRPS_PRCS_STAT_CD", $this.codes.prpsPrcsStatList, null, 'Y'); //제안_진행_상태_리스트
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
