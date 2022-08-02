<template>

    <body>
        <div class="cont">
            <div class="wrap1200">
                <div class="tit_box center">
                    <div class="tit_a">{{params.srvyDivCd}}</div>
                    <div class="sub_tit_a">{{srvyInfo.srvyDivCdNm}} : {{srvyInfo.charEvlQustCnt}}문항 · 사고경험 : {{srvyInfo.acdtExprQustCnt}}문항 | 총 {{srvyInfo.qustTotCnt}}문항</div>
                    <ul class="progress_bar center">
                        <li v-for="(item,idx) in qustInfoList" v-bind:key="idx" class="progress_bar_on">{{idx+1}}</li>
                    </ul>
                </div>
                <div class="user_data_list">
                    <span class="dot_text"><strong>소속    </strong> : {{srvyTargetInfo.blngOrg}} </span> 
                    <span class="dot_text"><strong>직책    </strong> : {{srvyTargetInfo.titleNm}} </span> 
                    <span class="dot_text"><strong>성명    </strong> : {{srvyTargetInfo.empNm}}   </span> 
                    <span class="dot_text"><strong>사번    </strong> : {{srvyTargetInfo.empNo}}   </span> 
                    <span class="dot_text"><strong>근속연수</strong> : {{srvyTargetInfo.withTerm}}</span> 
                    <span class="dot_text"><strong>성별    </strong> : {{srvyTargetInfo.sex}}     </span> 
                </div>
                <!--설문조사-->
                <div class="survey_list_a">
                    <div class="survey_tit">보행 중 휴대전화기를 사용하지 않으려고 노력한다.</div>
                    <div class="survey_wrap">
                        <ul class="survey_radio center">
                            <li>
                                <RadioButton name="list" value="1" ></RadioButton>
                                <div class="radio_caption">전혀 아니다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="2" ></RadioButton>
                                <div class="radio_caption">아니다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="3"></RadioButton>
                                <div class="radio_caption">보통이다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="4"></RadioButton>
                                <div class="radio_caption">그렇다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="5" ></RadioButton>
                                <div class="radio_caption">매우 그렇다</div>
                            </li>
                        </ul>
                        <div class="radio_line"></div>
                    </div>
                </div>
                <div class="srvy_btn_wrap">
                    <a hef="#" class="btn_next_lg center" v-on:click="moveSrvyPage(next)">{{btnText}}</a>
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

import RadioButton     from 'primevue/radiobutton'

export default {
    mixins    : [baseMixins],
    components: {RadioButton: RadioButton},
    data      : function() {
        return {
            btnText           : '다음' //버튼_글자
          , srvyPrcsYn        : 'N'//설문_진행_여부
          , params : {
                userId        : '' //아이디
              , srvyNo        : '' //설문_번호
              , srvyDivCd     : '' //설문_구분_코드 
            },
            //설문_정보
            srvyInfo      : {
                srvyNo          : '' , //설문_번호
                srvyNm          : '' , //설문_명
                srvyDivCd       : '' , //설문_구분_코드
                srvyDivCdNm     : '' , //설문_구분_코드_명 
                qustTotCnt      : '' , //총_평가_문항_수
                charEvlCnt      : '' , //특성_평가_문항_수
                acdtQustCnt     : '' , //사고_경험_문항_수
                qustTypeList    : [] , //질문_유형_정보_리스트
            },
            //설문_대상_정보
            srvyTargetInfo: {
                userId       : '', //아이디
                empNo        : '', //사원_번호
                empNm        : '', //사원_명
                orgId        : '', //부서_아이디
                blngOrg      : '', //부서_명
                titleCd      : '', //직책_코드
                titleNm      : '', //직책_명
                withTerm     : '', //근속_기간
                sex          : '', //성별
                srvyRd       : '', //설문_회차
                srvyPerFr    : '', //설문_시작_일시
                srvyPerTo    : '', //설문_종료_일시
                runTm        : '', //소요_시간 
                prcsStatCd   : '', //진행_상태_코드
            },
            //질문_정보_리스트
            qustInfoList: [],
            //타이머
            timer: {
                setTime    : '', //동작_시간
                timerStat  : '', //타이머_상태(진행/일시정지)
            },
            
        }

    },
    methods: {
        init: function () {

            let $this = this;
            $this.initData();
            $this.searchQustList();

        },
        initData: function () {

            let $this = this;

            let userInfo = SessionUtil.getUserInfo();

            if (WebUtil.isNotNull(userInfo)) { 
                $this.params.userId           = userInfo.userId 
                $this.srvyTargetInfo.userId   = userInfo.userId  ; // 아이디
                $this.srvyTargetInfo.empNo    = userInfo.empNo   ; // 사원번호
                $this.srvyTargetInfo.empNm    = userInfo.empNm   ; // 사원명
                $this.srvyTargetInfo.orgId    = userInfo.orgId   ; // 부서아이디
                $this.srvyTargetInfo.blngOrg  = userInfo.blngOrg ; // 부서명
                $this.srvyTargetInfo.titleCd  = userInfo.titleCd ; // 직책코드
                $this.srvyTargetInfo.titleNm  = userInfo.titleNm ; // 직책명
                $this.srvyTargetInfo.withTerm = userInfo.withTerm; // 근속기간
                $this.srvyTargetInfo.sex      = userInfo.sex     ; // 성별
                }

            let srvyInfo = SessionUtil.getStorageData('srvyInfo');
            
            if (WebUtil.isNotNull(srvyInfo)){
                $this.params.srvyNo        = srvyInfo.srvyNo        ; //설문_번호
                $this.params.srvyDivCd     = srvyInfo.srvyDivCd     ; //설문_구분_코드 
            }else{
                router.push({name: 'home'});
            }

            SessionUtil.removeStorageData('srvyInfo');

        },
        //타이머

        //질문_리스트_조회
        searchQustList: function(){

            let $this  = this;
            let params = $this.params;

            $this.doPost("/ses/srvy/srvyPrcs/searchQustList.ss",params).then(function(response){
                if( response.data.rtnCd !='00' ){
                    $this.alert("조회 오류");
                }
                console.log(response.data.rtnData.qustList);
            })
            
            


        },
        //답변_선택
        selectAnsr: function(){

        },

        //설문_페이지_이동
        moveSrvyPage: function(){
        

        },

        //설문_답변_저장
        saveSrcyAnsr: function(){

        },
    },
    mounted: function () {
        let $this = this;
        $this.init();
    }
};
</script>