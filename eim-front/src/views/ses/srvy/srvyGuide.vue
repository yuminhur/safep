<template>
    <div class="cont_s">
        <div class="w800 survey_guide_wrap center">
            <div class="tit_a">
                {{srvyInfo.srvyTitle}}<br>
                <p class="sub_tit_c">
                    본 조사는 전 근로자를 대상으로 실시하는 동국제강의 안전보건 특성 및 수준에 관한 조사입니다.<br>
                    근로자의 소중한 설문조사를 통해 동국제강의 안전보건 수준 향상에 활용하고자 하오니 적극적인 협조바랍니다.<br>
                    <span v-if="srvyInfo.srvyDivCd=='JOB_STRS'" style="text-decoration: underline;color:#383737">본 평가는 한국산업안전보건공단의 직무스트레스 평가에 의거하여 진행됩니다.</span>
                </p>
            </div>
            <br>
            <div class="w800 center border_box">
                <ul class="survey_guide">
                    <li>
                        <span class="dot_text">
                            <strong>설문기간 </strong>&nbsp;:&nbsp;{{srvyInfo.srvyPerFr.replace(/(\d{4})(\d{2})(\d{2})/g, '$1년 $2월 $3일')}} ~ {{srvyInfo.srvyPerTo.replace(/(\d{4})(\d{2})(\d{2})/g, '$1년 $2월 $3일')}}
                        </span>
                    </li>
                    <li>
                        <span class="dot_text">
                            <strong>조사대상</strong>&nbsp;:&nbsp;사업장 소속의 전 근로자
                        </span>
                    </li>
                    <li>
                        <span class="dot_text">
                            <strong>문항 및 소요시간</strong>&nbsp;:&nbsp;{{srvyInfo.qustTotCnt}}문항 / 약 10분 소요 예상
                            <span class="limit_caution">※ 제한시간내 평가 미완료시 평가가 처음부터 재진행 됩니다.</span>
                        </span>
                    </li>
                    <li>
                        <span class="dot_text">
                            <strong>문의처</strong>&nbsp;:&nbsp;<span class="contact_num"> 각 사업장 안전환경팀 및 안전환경기획팀(본사)</span>
                        </span>
                    </li>
                </ul>
                <div class="guide_caution">※ 본 설문은 동국제강 내 안전보건의 목적으로만 활용됩니다. </div>
            </div>
            <br>
            <a hef="#" class="btn_next_lg center" v-on:click="srvyGuideBtn">평가 참여하기</a>
        </div>
    </div>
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
                 srvyNo	       : ''               //설문_번호	    
               , srvyTitle     : ''               //설문_타이틀 
               , srvyDivCd	   : ''               //설문_구분_코드
               , srvyPerFr     : ''               //설문_기간_FR	      
               , srvyPerTo     : ''               //설문_기간_TO	      
               , btnActvPerFr  : ''               //버튼_활성화_기간_FR    
               , btnActvPerTo  : ''               //버튼_활성화_기간_TO    
               , retryPerFr    : ''               //재평가_기간_FR	      
               , retryPerTo    : ''               //재평가_기간_TO	      
               , rsltSrchPerFr : ''               //결과_조회_기간_FR     
               , rsltSrchPerTo : ''  	          //결과_조회_기간_TO  
               , srvyRd        : ''               //설문_회차   
               , qustSeqYn	   : ''               //질문_순차_여부	    
               , backYn        : ''               //뒤로가기_여부       
               , pausYn        : ''               //일시정지_여부       
               , lmitTm        : ''               //제한_시간         
               , refNo	       : ''               //참고치_번호	        
               , qustTypeGrpNo : ''               //질문_유형_그룹_번호  
               , srvyTrgt      : '전 근로자'       //설문_대상
               , qustTotCnt    : ''               //총_문항_수
               , qustAcdtCnt   : ''               //사고_경험_문항_수
               , cntcTeam      : ''               //문의_팀
               , cntcTelNo     : ''               //문의_전화_번호 
            }, 	
        }

    },
    methods: {
        init: function () 
        {
            let $this = this;
            $this.initData();
            $this.searchSrvyInfo();
        },
        initData: function () 
        {
            let $this = this;
            $this.srvyInfo.srvyDivCd = $this.$route.params.srvyDivCds;
            
            if(WebUtil.isNotNull(WebUtil.getStorageData('timeOutInfo'))){
                setTimeout(function(){
                        $this.alert('설문 제한 시간이 만료되었습니다');
                },300);
            }
            WebUtil.removeStorageData('timeOutInfo');

            //정보_세팅 (사용자_id)
            let userInfo = SessionUtil.getUserInfo();
            if(WebUtil.isNotNull(userInfo)){
                $this.params.userId = userInfo.userId;
            }
            
            $this.validSrvyPrcs();
            
            //설문_타이틀
            if($this.srvyInfo.srvyDivCd=='WORK_CHAR')
            {
                $this.srvyInfo.srvyTitle = '근로자 안전특성 평가';
            }else if($this.srvyInfo.srvyDivCd=='JOB_STRS')
            {
                $this.srvyInfo.srvyTitle = '직무 스트레스 평가';
            }
        },
        //정보_세팅 (설문_번호) * ComUtil.validSrvyPrcs : 설문기간, 대상 검증하는 함수
        validSrvyPrcs: function()
        {    
            let $this    = this;
            $this.srvyInfo.srvyNo = ComUtil.getSrvyInfo($this.srvyInfo.srvyDivCd).srvyNo; //설문_번호
            $this.srvyInfo.srvyRd = ComUtil.getSrvyInfo($this.srvyInfo.srvyDivCd).srvyRd; //설문_회차
        },
        // 설문_정보_조회
        searchSrvyInfo: function()
        {
            let $this = this;
            let params = {  srvyNo    : $this.srvyInfo.srvyNo 
                          , srvyDivCd : $this.srvyInfo.srvyDivCd }
            
            $this.doPost("/ses/srvy/srvyGuide/searchSrvyInfo.ss", params).then(function(response) {
                 
                if ( response.data.rtnCd === '00' )
                {
                     _.forEach($this.srvyInfo, function(val, key) {
                        if($this.srvyInfo[key] == ''){
                           $this.srvyInfo[key] = response.data.rtnData.srvyInfo[key] ;
                        }
                    });
                }
                else
                { 
                    $this.alert(response.data.rtnMsg);
                }            
            });

        },
        //평가_참여하기 버튼
        srvyGuideBtn:function()
        {
            let $this = this;
            //페이지 이동
            if($this.srvyInfo.qustTotCnt === 0){
                $this.alert('평가 질문이 등록되지 않았습니다');
            }else{
                WebUtil.setStorageData('srvyInfo',$this.srvyInfo);
                router.push({name: 'ses/srvy/srvyPrcs'});
            }
        },
        resetDate: function()
        {    
            let $this = this;

            //설문_정보
            $this.srvyInfo = {
                srvyNo        : ''         //설문_번호
              , srvyTitle     : ''         //설문_타이틀 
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