<template>
    <body>
        <div class="cont">
            <div class="wrap1200">
                <div class="tit_box center">
                    <div class="tit_a">{{params.srvyDivCd}}</div>
                </div>
                <div class="user_data_list" v-if="srvyPrcsYn=='N'">
                    <div>
                        <span>설문 기간이 아니거나 평가 대상이 아닙니다</span>
                    </div>
                </div>
                <div class="user_data_list" v-else>
                    <ul style="text-align: left; width:500px; margin:auto">
                        <li><strong>설문기간 </strong>{{srvyInfo.srvyPerFr}}~{{srvyInfo.srvyPerTo}}</li>
                        <li><strong>조사대상</strong> {{srvyInfo.srvyTrgt}}</li>
                        <li><strong>문항/소요시간</strong> {{qustTotCnt}}문항 / 약{{runTm}}분 소요 예상</li>
                        <li><strong>문 의 처</strong> {{orgNm}} ({{telNo}})</li>
                    </ul>
                </div>
                 <div class="srvy_btn_wrap">
                    <a hef="#" class="btn_next_lg center" v-on:click="srvyGuideBtn">{{btnText}}</a>
                </div>    
            </div>
        </div>
    </body>
</template>

<script>

import baseMixins      from '@/views/mixins/baseMixins.vue'
import { SessionUtil } from '@/utils/sessionUtil.js'
import { WebUtil     } from '@/utils/webUtil.js'
import router from '@/router'

export default {
     props: [
        'srvyDivCds'
    ],
    mixins    : [baseMixins],
    data      : function() {
        return {
            //화면_정보
            srvyPrcsYn        : 'N'                                   //설문_진행_여부
          , btnText           : '메인 홈으로'                          //버튼_텍스트
          , orgNm             : '각 사업장 안전환경팀 및 안전환경기획팀' //문의_부서
          , telNo             : '02-317-1184'                         //전화_번호
          , qustTotCnt        : ''                                    //총_문항_수
          , runTm             : '30'                                  //소요_시간
            
            //설문_기본_정보
          , params : {
                userId        : ''                      //사용자_ID
              , srvyDivCd     : ''                      //설문_구분_코드
            },
            
            //설문_정보
            srvyInfo : {
                srvyTrgt      : '사업장 소속의 전 근로자' //설문_대상
              , btnActvPerFr  : ''                      //버튼_활성화_기간_FR
              , btnActvPerTo  : ''                      //버튼_활성화_기간_TO
              , qustSeqYn     : ''                      //질문_순차_여부
              , qustTypeGrpNo : ''                      //질문_유형_그룹_번호
              , refNo         : ''                      //참고치_번호
              , retryPerFr    : ''                      //재평가_기간_FR
              , retryPerTo    : ''                      //재평가_기간_TO
              , rsltSrchPerFr : ''                      //결과_조회_기간_FR
              , rsltSrchPerTo : ''                      //결과_조회_기간_TO
              , srvyDivCd     : ''                      //설문_구분_코드 
              , srvyDivCdNm   : ''                      //설문_구분_코드_명
              , srvyEnfcYy    : ''                      //설문_시행_년
              , srvyNm        : ''                      //설문_명
              , srvyNo        : ''                      //설문_번호
              , srvyPerFr     : ''                      //설문_기간_FR
              , srvyPerTo     : ''                      //설문_기간_TO
            }, 
        }

    },
    methods: {
        init: function () {

            let $this = this;
            $this.initData();
            $this.searchSrvyInfo();
        },
        initData: function () {
            
            let $this = this;
            
            $this.params.srvyDivCd = $this.$route.params.srvyDivCds;

            let userInfo = SessionUtil.getUserInfo();
            
            if(WebUtil.isNotNull(userInfo)){
                $this.params.userId = userInfo.userId;
            }
            
        },
        // 설문_진행_정보_조회
        searchSrvyInfo: function(){

            let $this = this;

            let params = $this.params;

             $this.doPost("/ses/srvy/srvyGuide/searchSrvyInfo.ss", params).then(function(response) {
                 
                if ( response.data.rtnCd != '00' ) {
                    $this.alert("조회 오류");
                }
                if (response.data.rtnData.srvyInfo != null){ 
                    
                    $this.srvyPrcsYn  = 'Y';  
                    $this.btnText     = '평가 참여하기';
                    $this.qustTotCnt  = response.data.rtnData.srvyInfo.qustTotCnt;
                    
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
            if($this.srvyPrcsYn == 'N'){
                router.push({name: 'home'});
            }else{
                WebUtil.setStorageData('srvyInfo',{
                    srvyNo        : $this.srvyInfo.srvyNo         //설문_번호
                  , srvyDivCd     : $this.srvyInfo.srvyDivCd      //설문_구분_코드 
                })
                router.push({name: 'srvy/srvyPrcs'});
            }
        },
        resetDate: function(){
            
            let $this = this;
            let userInfo = SessionUtil.getUserInfo();
            let userId ;
            if(WebUtil.isNotNull(userInfo)){
                 userId = userInfo.userId;
            }
            $this.srvyPrcsYn = 'N'           //설문_진행_여부
            $this.btnText    = '메인 홈으로' //버튼_텍스트 

            $this.params = {
                userId        : userId                      //사용자_ID
              , srvyDivCd     : ''                      //설문_구분_코드
            },
            
            //설문_정보
            $this.srvyInfo = {
                srvyTrgt      : '사업장 소속의 전 근로자' //설문_대상
              , btnActvPerFr  : ''                      //버튼_활성화_기간_FR
              , btnActvPerTo  : ''                      //버튼_활성화_기간_TO
              , qustSeqYn     : ''                      //질문_순차_여부
              , qustTypeGrpNo : ''                      //질문_유형_그룹_번호
              , refNo         : ''                      //참고치_번호
              , retryPerFr    : ''                      //재평가_기간_FR
              , retryPerTo    : ''                      //재평가_기간_TO
              , rsltSrchPerFr : ''                      //결과_조회_기간_FR
              , rsltSrchPerTo : ''                      //결과_조회_기간_TO
              , srvyDivCd     : ''                      //설문_구분_코드 
              , srvyDivCdNm   : ''                      //설문_구분_코드_명
              , srvyEnfcYy    : ''                      //설문_시행_년
              , srvyNm        : ''                      //설문_명
              , srvyNo        : ''                      //설문_번호
              , srvyPerFr     : ''                      //설문_기간_FR
              , srvyPerTo     : ''                      //설문_기간_TO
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