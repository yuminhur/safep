<template>
    <body>
        <div class="cont">
            <div class="wrap1200">
                <div class="tit_box center">
                    <div class="tit_a">{{srvyInfo.srvyDivCd}}</div>
                </div>
                <!-- <div class="user_data_list" v-if="srvyPrcsYn=='N'">
                    <div>
                        <span>설문 기간이 아니거나 평가 대상이 아닙니다</span>
                    </div>
                </div> -->
                <div class="user_data_list" >
                    <ul style="text-align: left; width:500px; margin:auto">
                        <li><strong>설문기간 </strong>{{srvyInfo.srvyPerFr}}~{{srvyInfo.srvyPerTo}}</li>
                        <li><strong>조사대상</strong> {{srvyInfo.srvyTrgt}}</li>
                        <li><strong>문항/소요시간</strong> {{srvyInfo.qustTotCnt}}문항 / 약{{srvyInfo.lmitTm/60}}분 소요 예상</li>
                        <li><strong>문 의 처</strong> {{srvyInfo.cntnTeam}} ({{srvyInfo.cntnTelNo}})</li>
                    </ul>
                </div>
                 <div class="srvy_btn_wrap">
                    <a hef="#" class="btn_next_lg center" v-on:click="srvyGuideBtn">평가 참여하기</a>
                </div>    
            </div>
        </div>
    </body>
</template>

<script>

import baseMixins from '@/views/mixins/baseMixins.vue'
import { SessionUtil } from '@/utils/sessionUtil.js'
import { WebUtil     } from '@/utils/webUtil.js'
import { ComUtil }     from '@/utils/commonUtil.js'
import router          from '@/router'

export default {
     props: [
        'srvyDivCds'
    ],
    mixins    : [baseMixins],
    data      : function() {
        return {
            //설문_기본_정보
            params : {
                userId        : ''        //사용자_ID
            },
            //설문_정보
            srvyInfo : {
                 srvyNo	       : ''         //설문_번호	    
               , srvyDivCd	   : ''         //설문_구분_코드
               , srvyPerFr     : ''         //설문_기간_FR	      
               , srvyPerTo     : ''         //설문_기간_TO	      
               , btnActvPerFr  : ''         //버튼_활성화_기간_FR    
               , btnActvPerTo  : ''         //버튼_활성화_기간_TO    
               , retryPerFr    : ''         //재평가_기간_FR	      
               , retryPerTo    : ''         //재평가_기간_TO	      
               , rsltSrchPerFr : ''         //결과_조회_기간_FR     
               , rsltSrchPerTo : ''  	    //결과_조회_기간_TO     
               , qustSeqYn	   : ''         //질문_순차_여부	    
               , backYn        : ''         //뒤로가기_여부       
               , pausYn        : ''         //일시정지_여부       
               , lmitTm        : ''         //제한_시간         
               , refNo	       : ''         //참고치_번호	        
               , qustTypeGrpNo : ''         //질문_유형_그룹_번호  
               , srvyTrgt      : '전 근로자' //설문_대상
               , qustTotCnt    : ''         //총_문항_수
               , qustAcdtCnt   : ''         //사고_경험_문항_수
               , cntcTeam      : ''         //문의_팀
               , cntcTelNo     : ''         //문의_전화_번호
            }, 	
        }

    },
    methods: {
        init: function () {

            let $this = this;
            $this.initData();
            $this.validSrvyPrcs();
            $this.searchSrvyInfo();
        },
        initData: function () {
            
            let $this = this;
            
            $this.srvyInfo.srvyDivCd = $this.$route.params.srvyDivCds;

            //정보 받기 (사용자_id)
            let userInfo = SessionUtil.getUserInfo();
            if(WebUtil.isNotNull(userInfo)){
                $this.params.userId = userInfo.userId;
            }

            //공통코드안댐
            //baseMixins.getCmonCdList('CONTACT_CD', $this.srvyInfo.cntcTeam);
            //console.log($this.srvyInfo.cntcTeam);
        },
        //정보 받기 (설문_번호)
        validSrvyPrcs: function(){
            
            let $this    = this;
            $this.srvyInfo.srvyNo = ComUtil.validSrvyPrcs($this.srvyInfo.srvyDivCd).srvyNo;

        },
        // 설문_정보_조회
        searchSrvyInfo: function(){

            let $this = this;

            let params = {  srvyNo    : $this.srvyInfo.srvyNo 
                          , srvyDivCd : $this.srvyInfo.srvyDivCd }
                             
             $this.doPost("/ses/srvy/srvyGuide/searchSrvyInfo.ss", params).then(function(response) {
                 
                if ( response.data.rtnCd != '00' ) {
                    $this.alert("조회 오류");
                }
                if (response.data.rtnData.srvyInfo != null){ 

                    _.forEach($this.srvyInfo, function(val, key) {
                        if($this.srvyInfo[key] == ''){
                           $this.srvyInfo[key] = response.data.rtnData.srvyInfo[key] ;
                        }
                    });
                }
                
            }, function(error) {
                console.log(error);
            });

        },
        //평가_참여하기 버튼
        srvyGuideBtn:function(){
            let $this = this;
            //페이지 이동
            WebUtil.setStorageData('srvyInfo',$this.srvyInfo);
            router.push({name: 'srvy/srvyPrcs'});
        },
        resetDate: function(){
            
            let $this = this;

            //설문_정보
            $this.srvyInfo = {
                srvyNo        : ''         //설문_번호
              , srvyDivCd     : ''         //설문_구분_코드
              , srvyDivCdNm   : ''         //설문_구분_코드_명
              , srvyPerFr     : ''         //설문_기간_FR
              , srvyPerTo     : ''         //설문_기간_TO
              , srvyTrgt      : '전 근로자' //설문_대상
              , btnActvPerFr  : ''         //버튼_활성화_기간_FR
              , btnActvPerTo  : ''         //버튼_활성화_기간_TO
              , qustTotCnt    : ''         //문항_수
              , lmitTm        : ''         //제한_시간
              , cntcTeam      : ''         //문의_팀
              , cntcTelNo     : ''         //문의_전화_번호
            } 
        }
    },

    watch: {
        'srvyDivCds': function(){
            
            this.resetDate();           
            this.init();
        }
    },
    mounted: function () {
        let $this = this;
        $this.init();
    }
};
</script>