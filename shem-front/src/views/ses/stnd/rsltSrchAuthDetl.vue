<template>
    <div class="popup_wrap">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="closePopup"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <!-- 설문 선택 영역(상단) -->
            <div class="authority_search">
                <ul class="input_lg">
                    <li>
                        <span class="dot_text">설문 구분</span>
                        <Dropdown v-model="srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal"  v-on:change="selectSrvyDivCd"/>
                    </li>
                    <li>
                        <span class="dot_text">설문 명</span>
                        <Dropdown v-model="srvyNo" :options="codes.filterSrvyNmList" optionLabel="srvyNm"  optionValue="srvyNo"  v-on:change="selectSrvyNo"/>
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
            <div class="authority_popup">
                <!-- 조회자(좌)  -->
                <div class=" border_box left">
                    <RsltSrchAuth v-model:srvyNo    ="srvyNo" 
                                  v-model:srvyDivCd ="srvyDivCd"  
                                  trgt-type="srch" ref="srch"></RsltSrchAuth>
                </div>
                <!-- 대상자(우)  -->
                <div class=" border_box right">
                    <RsltSrchAuth v-model:srvyNo    ="srvyNo" 
                                  v-model:srvyDivCd ="srvyDivCd"  
                                  trgt-type="trgt" ref="trgt"></RsltSrchAuth>
                </div>
            </div>
            <a class="btn_save" v-on:click="saveBtn">저장</a>
        </div>
    </div>
</template>

<script>
import baseMixins    from '@/views/mixins/baseMixins.vue'    
import {SessionUtil} from '@/utils/sessionUtil' 
import Dropdown      from 'primevue/dropdown'
import RsltSrchAuth  from '@/components/rsltSrchAuth.vue'

export default {
    mixins: [baseMixins],
    props:{
        'srvyNo' : {
            type : Number
        },
        'srvyDivCd' : {
            type : String
        }
    },
    emits:[
        'update:srvyNo','update:srvyDivCd' ,'closePopup' ,'srvyNo' ,'srvyDivCd'
    ],
    components: {
        Dropdown
      , RsltSrchAuth
    },
    data() {
        return {
            params:{    
                crud              : 'C'           
              , srchInsertList    : [] //조회자_저장_리스트
              , trgtInsertlist    : [] //대상자_저장_리스트
              , saveYn            : 'N'//저장_여부
            },
            codes:{
                srvyEnfcYyList    : [] //설문_시행_년_리스트
              , srvyDivCdList     : [] //설문_구분_코드_리스트
              , srvyNmList        : [] //설문_명_리스트
              , filterSrvyNmList  : [] //설문_명_필터_리스트
            }
        }
    },
    methods: {
        async init() {
            let $this = this;
            $this.initCodeList();
        }
      , async initCodeList() {
            let $this = this;
            await $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList);
            await $this.searchSrvyNm();
        }
      , async openPopup(srvyNo, srvyDivCd){
            let $this = this;
            $this.$emit('update:srvyNo'   , srvyNo);
            $this.$emit('update:srvyDivCd', srvyDivCd);
        }
        //설문구분코드 선택
      , selectSrvyDivCd(data){
            let $this = this;
            $this.searchSrvyNm();
            $this.$emit('update:srvyDivCd',data.value);
            $this.$emit('update:srvyNo',null);
        }
        //설문명 선택
      , selectSrvyNo(data){
            let $this = this;
            //설문_구분_역선택
            let _srvyDivCd = $this.codes.srvyNmList.filter(item=> item.srvyNo == $this.srvyNo);
            $this.$emit('update:srvyDivCd',_srvyDivCd[0].srvyDivCd);
            $this.$emit('update:srvyNo',data.value);
        } 
        //저장버튼 선택
      , saveBtn(){
            let $this = this;
            $this.params.srchInsertList = $this.$refs.srch.insrtListExtr();
            $this.params.trgtInsertlist = $this.$refs.trgt.insrtListExtr();


            $this.saveRsltSrchAuth()
        } 
        //저장
      , saveRsltSrchAuth()
        {
            let $this = this;
            if($this.valid()==false)
            {
                return false;
            }
            let params = 
                {  'crud'           : $this.params.crud
                 , 'saveYn'         : $this.params.saveYn
                 , 'srchInsertList' : $this.params.srchInsertList
                 , 'trgtInsertlist' : $this.params.trgtInsertlist
                 , 'srvyNo'         : $this.srvyNo
                 , 'srvyDivCd'      : $this.srvyDivCd
                };
            $this.doPost("/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss", params).then(function(response)
            {
                if(response.data.rtnCd==='00'){
                    $this.params.saveYn = 'Y';
                    $this.alert('저장이 완료되었습니다');
                    SessionUtil.setStorageData('srvyMngSrchAuth',{
                        'srvyNo'    : $this.srvyNo   
                       ,'srvyDivCd' : $this.srvyDivCd
                    })
                    //$this.closePopup();     
                }
                else
                {
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        }
        //설문명 검색
      , async searchSrvyNm(){
            let $this  = this;
            
            const params =  {  srvyDivCd  : $this.srvyDivCd //설문_구분_코드
                             //, divCd      : 'rsltSrchAuth'         //설문_기간_구분_코드(설문 종료 일 이하)
            };
            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' ){
                    $this.codes.srvyNmList       = response.data.rtnData.srvyNmList;
                    $this.codes.filterSrvyNmList = response.data.rtnData.srvyNmList;
                }
                else{
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        }
        //설문명 필터
      , filterSrvyNm(){
            let $this = this;
            $this.codes.filterSrvyNmList = $this.codes.srvyNmList.filter(item => item.srvyDivCd == $this.srvyDivCd);
            $this.srvyNo = $this.codes.filterSrvyNmList[0].srvyNo;
      }
      , valid(){
            let $this = this;
            if ( !$this.srvyDivCd  ) {
                $this.alert('설문 구분을 선택해주세요')
                return false;
            }
            if ( !$this.srvyNo) {
                $this.alert('설문 명을 선택해주세요')
                return false;
            }
            if ( !$this.params.srchInsertList || $this.params.srchInsertList.length == 0 ) {
                $this.alert('조회자 저장목록이 없습니다')
                return false;
            }
            if ( !$this.params.trgtInsertlist || $this.params.trgtInsertlist.length == 0 ) {
                $this.alert('대상자 저장목록이 없습니다')
                return false;
            }
        } 
        //닫기
      , closePopup(){
            let $this = this;
            $this.$emit('closePopup', $this.params.saveYn);
        },
    },
    mounted() {
        let $this = this;
        $this.init();
    }  
};
</script>