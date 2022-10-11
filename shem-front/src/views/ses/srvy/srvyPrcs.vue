<template>
    <div class="cont" >
        <div class="w1200">
            <!-- 설문_정보 -->
            <div class="tit_box center">
                <div class="tit_a">{{srvyInfo.srvyTitle}}</div>
                <div v-if="srvyInfo.srvyDivCd == 'WORK_CHAR'" class="sub_tit_a">근로자 특성 평가 : {{srvyInfo.qustTotCnt-srvyInfo.qustAcdtCnt}}문항 · 사고경험 : {{srvyInfo.qustAcdtCnt}}문항 | 총 {{srvyInfo.qustTotCnt}}문항</div>
                <div v-else class="sub_tit_a">직무스트레스 평가 총 {{srvyInfo.qustTotCnt}}문항</div>
                <!--프로그래스_바-->
                <ul class="progress_bar center">
                    <li v-for="(item,idx) in qust.qustInfo" v-bind:key="idx" :class="{progress_bar_on : idx <= pageNo}">{{idx+1}}</li>
                </ul>
            </div>
            <!-- 설문_대상_정보 -->
            <div class="user_data_list">
                <span class="dot_text"><strong>소속    </strong> : {{srvyTrgtInfo.blngOrg}} </span> 
                <span class="dot_text"><strong>직책    </strong> : {{srvyTrgtInfo.titleNm}} </span> 
                <span class="dot_text"><strong>성명    </strong> : {{srvyTrgtInfo.empNm}}   </span> 
                <span class="dot_text"><strong>사번    </strong> : {{srvyTrgtInfo.empNo}}   </span> 
                <span class="dot_text"><strong>근속연수</strong> : {{srvyTrgtInfo.withTerm}}</span> 
                <span class="dot_text"><strong>성별    </strong> : {{srvyTrgtInfo.sexNm}}   </span> 
                <!-- 치트키얌 -->
                <span v-show="true" v-on:click="autoSelectAnsr" style="background-color: #fafafa; border: none; height:400px; width:100px; position:fixed; left:10px; bottom:10px;" >
                </span>
            </div>
            <!--질문 내용-->
            <div class="survey_list_a border_box" v-for="(quest, idx) in qust.qustList" v-bind:key="idx">
                    <div class="survey_tit">{{quest.qustCntn}}</div>
                    <div class="survey_wrap">
                        <ul class="survey_radio center" >
                            <li v-for="(exam, i) in quest.examlist" v-bind:key="i">
                                <label :for="'exam_' + quest.qustNo + i">
                                    <RadioButton :id="'exam_' + quest.qustNo + i" :name="'exam_' + quest.qustNo" :value="exam.examNo" v-model="quest.ansrNo" v-on:click="selectAnsr(quest.indc=exam.indc)"></RadioButton>
                                    <div class="radio_caption">{{exam.examCntn}}</div>
                                </label>
                            </li>
                        </ul>
                        <div class="radio_line"></div>
                    </div>
            </div>
            <!--버튼-->
            <div class="btn_wrap center">           
                <a v-if="srvyInfo.backYn=='Y'&& pageNo !=0" hef="#" class="btn_pre_lg center" v-on:click="moveSrvyPage('prev')">이전</a>                    
                <a :href=href class="btn_next_lg center" v-on:click="moveSrvyPage('next')">{{btnText}}</a>
            </div> 
            <!--일시정지-->
            <div v-if="srvyInfo.pausYn==='Y'">
                <!--타이머-->
                <div class="count">
                    <div class="time">
                        {{minutes}}:{{seconds}}
                    </div>
                    <a class="pause_btn"  v-on:click="timerShow">
                        <i class="pi pi-pause" style="font-size:12px;"></i>
                        <div class="count_caution"><i class="pi pi-info-circle" style="font-size:12px;"></i> 설문을 일시정지 합니다</div>
                    </a>
                </div>
                <!--일시정지_화면-->
                <div class="pause_active center" v-show="timerInfo.pausActive">
                    <div>
                        <a><img :src="require('@/static/img/custom/play_btn.png')" v-on:click="timerShow"></a>
                        <br>
                        <span>재생버튼 클릭 시<br>평가가 재개됩니다</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins      from '@/views/mixins/baseMixins.vue'
import { SessionUtil } from '@/utils/sessionUtil.js'
import { WebUtil     } from '@/utils/webUtil.js'
import { DateUtil}     from '@/utils/dateUtil.js'
import router          from '@/router'   

import RadioButton     from 'primevue/radiobutton'

export default {
    mixins    : [baseMixins],
    components: {RadioButton: RadioButton, },
    data      : function() {
        return {
            cheatKeyCnt    : 0,
            pageNo         : 0,      //페이지 번호
            btnText        : '',     //버튼_텍스트(다음/제출)
            href           : '#',
            params   : {
            userId        : '' //아이디
            },
            //설문_정보
            srvyInfo : {
                srvyNo	      : '' //설문_번호	    
              , srvyTitle     : '' //설문_구분_타이틀 
              , srvyDivCd	  : '' //설문_구분_코드	   
              , qustSeqYn	  : '' //질문_순차_여부	    
              , backYn        : '' //뒤로가기_여부       
              , pausYn        : '' //일시정지_여부       
              , lmitTm        : '' //제한_시간         
              , refNo	      : '' //참고치_번호	        
              , qustTypeGrpNo : '' //질문_유형_그룹_번호    
              , qustTotCnt    : '' //총_문항_수
              , qustAcdtCnt   : '' //사고_경험_문항_수
              , srvyBgngDt    : '' //설문_시작_일시
              , srvyEndDt     : '' //설문_종료_일시 
              , runTm         : '' //소요_시간
              , rsltSrchPerFr : '' //결과_조회_기간_FR     
              , rsltSrchPerTo : '' //결과_조회_기간_TO     
              , srvyRd        : '' //설문_회차
            },
            //설문_대상_정보
            srvyTrgtInfo: {
                userId        : '' //아이디
              , empNo         : '' //사원_번호
              , empNm         : '' //사원_명
              , orgId         : '' //부서_아이디
              , blngOrg       : '' //부서_명
              , titleCd       : '' //직책_코드
              , titleNm       : '' //직책_명
              , withTerm      : '' //근속_기간
              , sexCd         : '' //성별_코드
              , sexNm         : '' //성별_코드_명
              , prcsStatCd    : '' //진행_상태_코드
            },
            //질문_정보
            qust : {
                qustInfo  : []  //전체
              , qustList  : []  //질문_정보_리스트
              , idx       : ''  //질문_정보_리스트_사이즈
              , ansrList  : []  //답변_리스트
            },           
            //타이머_정보
            timerInfo : {
                timer       : null     //setInterval
              , lmitTm      : 0        //제한_시간
              , elapseTime  : 0        //소요_시간
              , residueTime : 0        //남은_시간
              , timeOut     : false    //타임_아웃
              , pausActive  : false,   //일시정지_활성

            } 
        }
    },
    methods: {
        init: function ()
        {
            let $this = this;
            $this.initData();
            $this.searchQustList(); //질문_조회
        },
        initData: function () 
        {
            let $this = this;
          
            //getData 설문_시작_일시
            $this.srvyInfo.srvyBgngDt = DateUtil.getCurrDate('YYYYMMDD')+DateUtil.getCurrDateTime('HHmmss');

            //getData 사용자_정보
            $this.getDataUserInfo();  

            //getData 설문_정보
            $this.getDataSrvyInfo();
          
            //setData 설문_타이틀
            $this.setDataSrvyTitle();
        },
        //조회(질문_정보_리스트)
        searchQustList: function()
        {
            let $this  = this;
            let params = {  srvyNo    : $this.srvyInfo.srvyNo   
                          , srvyDivCd : $this.srvyInfo.srvyDivCd 
                          , qustSeqYn : $this.srvyInfo.qustSeqYn}
                          
            $this.qust.questlist = [];
            $this.qust.qustList  = [];

            $this.doPost("/ses/srvy/srvyPrcs/searchQustList.ss",params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {
                    $this.qust.qustInfo = response.data.rtnData.qustList;
                    $this.qust.idx      = response.data.rtnData.qustList.length-1;
                    //정답 값 담는 자리 생성
                    _.forEach($this.qust.qustInfo, function(qustInfo)
                    {
                        _.forEach(qustInfo.questlist, function(qust)
                        {
                            qust['ansrNo'] ='';
                            qust['indc'] ='';
                        })
                    });
                    //setData 페이지별_질문
                    $this.setQustList();
                }
                else 
                {
                    $this.alert(response.data.rtnMsg);
                }
            });
        },
        //setData 페이지별_질문
        setQustList: function()
        {
            let $this = this;
            $this.qust.qustList = $this.qust.qustInfo[$this.pageNo].questlist;
        },
        selectAnsr: function(){
            let $this = this;
        },
        //페이지_이동
        moveSrvyPage: function(val)
        {
            let $this = this;    
            if(val==='prev')
            {
                $this.pageNo -= 1;
                $this.setQustList();
            }else
            {
                if(!$this.ValidAnsrYn())
                {
                    $this.href= '#Redirect';
                    return false;
                }
                else if($this.pageNo == $this.qust.idx)
                {
                    //제출하기
                    $this.srvyInfo.srvyEndDt = DateUtil.getCurrDate('YYYYMMDD')+DateUtil.getCurrDateTime('HHmmss') //설문_종료_일시
                    $this.srvyInfo.runTm = $this.srvyInfo.srvyEndDt - $this.srvyInfo.srvyBgngDt                    //소요_시간
                    $this.saveEvlRslt();
                }else
                {
                    $this.href= '#';
                    $this.pageNo += 1;
                    $this.setQustList();
                }
            }
        },
        //답변_저장
        saveEvlRslt: function()
        {
            let $this = this;

            $this.qust.ansrList  = [];
            
            _.forEach($this.qust.qustInfo, function(qInfoList){
                _.forEach(qInfoList.questlist, function(qList){
                    $this.qust.ansrList.push({'srvyNo' : $this.srvyInfo.srvyNo,'userId' : $this.srvyTrgtInfo.userId,'srvyRd': $this.srvyInfo.srvyRd , 'qustNo' : qList.qustNo, 'ansrNo' : qList.ansrNo, 'indc' : qList.indc});
                })
            })

            let params =  {  ansrList : $this.qust.ansrList
                           , srvyInfo : $this.srvyInfo    }
                           
            $this.doPost("/ses/srvy/srvyPrcs/saveEvlRslt.ss",params).then(function(response)
            {   
                if( response.data.rtnCd !='00' )
                {
                    $this.alert("저장 오류");
                }else{
                        SessionUtil.changeSrvyPrcsStat($this.srvyInfo.srvyDivCd);
                        WebUtil.setStorageData('srvyInfo',
                        {  srvyNo        : $this.srvyInfo.srvyNo
                         , rsltSrchPerFr : $this.srvyInfo.rsltSrchPerFr
                         , rsltSrchPerTo : $this.srvyInfo.rsltSrchPerTo
                         , srvyDivCd     : $this.srvyInfo.srvyDivCd
                        });
                        router.push({name:'ses/srvy/srvyEnd'});
                }
            });
        },
        //답변_여부_검증
        ValidAnsrYn: function()
        {
            let $this = this;

            let ansrCnt = 0;
            _.forEach($this.qust.qustList, function(qList){
                if(WebUtil.isNull(qList.ansrNo)){
                   ansrCnt += 1;
                }
            });
            if(ansrCnt != 0){
                $this.alert('모든 항목을 체크하세요');
                return false;
            }else{
               return true;
            }
        },
        //getData 사용자_정보
        getDataUserInfo: function()
        {
            let $this    = this;
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {                 
                _.forEach($this.srvyTrgtInfo, function(val, key){
                    $this.srvyTrgtInfo[key] = userInfo[key];
                });
                $this.srvyInfo.trgtUserId = userInfo.userId;
                $this.srvyInfo.sexCd      = userInfo.sexCd;
            } 
        },
        //getData 설문_정보
        getDataSrvyInfo: function()
        {
            let $this    = this;
            let srvyInfo = SessionUtil.getStorageData('srvyInfo');
            if (WebUtil.isNotNull(srvyInfo))
            {
               _.forEach($this.srvyInfo, function(val, key)
               {
                    if($this.srvyInfo[key] == '')
                    {
                        $this.srvyInfo[key] = srvyInfo[key];
                    }
                });
                $this.timerInfo.lmitTm      = $this.srvyInfo.lmitTm;
                $this.timerInfo.residueTime = $this.srvyInfo.lmitTm;
            }
            SessionUtil.removeStorageData('srvyInfo');
        },
        //setData 설문_타이틀
        setDataSrvyTitle: function(){
            let $this = this;
            if( $this.srvyInfo.srvyDivCd     == 'WORK_CHAR' )
            {   $this.srvyInfo.srvyTitle      = '근로자 안전특성 평가';
            }
            else if($this.srvyInfo.srvyDivCd == 'JOB_STRS')
            {       $this.srvyInfo.srvyTitle  = '직무 스트레스 평가';
            }
        },
        timerShow: function()
        {
            let $this = this;
            $this.timerInfo.pausActive = !$this.timerInfo.pausActive;
        },
        setTimer: function()
        {
            let $this = this;    
            if($this.timerInfo.pausActive === true)
            {
                clearInterval($this.timerInfo.timer);
            }else
            {
                $this.timerInfo.timer = setInterval(function()
                {
                    if($this.timerInfo.residueTime === 0)
                    {
                        $this.timerInfo.timeOut = true;
                    }
                    //일시_정지 false인 경우 시간 경과
                    if ($this.timerInfo.pausActive === false)
                    {
                        $this.timerInfo.elapseTime  = $this.timerInfo.elapseTime + 1;
                        $this.timerInfo.residueTime = $this.timerInfo.lmitTm - $this.timerInfo.elapseTime;
                    }
                },1000); 
            }
        },
        //반자동 답변 선택
        autoSelectAnsr: function()
        {
            let $this = this;
            if ( window.location.host !== 'she.dongkuk.com' )
            {
                $this.cheatKeyCnt = $this.cheatKeyCnt+1;

                function shuffle(array) 
                {
                    array.sort(() => Math.random() - 0.5);
                }
                if($this.cheatKeyCnt <= $this.qust.qustInfo.length)
                {   
                    _.forEach($this.qust.qustList, function(qust)
                    {
                        shuffle(qust.examlist);

                        qust.ansrNo = qust.examlist[0].examNo;
                        qust.indc   = qust.examlist[0].indc;
                    });
                    
                    $this.moveSrvyPage('next');
                }
            }
        },
        scrollDisable (){
            $('html, body').addClass('hidden');
        },
        scrollAble (){
            $('html, body').removeClass('hidden');
        },
    },
    watch: {
        'pageNo': function(){
            if(this.pageNo == this.qust.idx){
                this.btnText = '제출';
            } else{
                this.btnText = '다음';
            }          
        },
        'timerInfo.timeOut': function(){
            if(this.timerInfo.timeOut===true){
                clearInterval(this.timerInfo.timer);
                WebUtil.setStorageData('timeOutInfo',{'timeOutYn':'Y'});                
                router.replace({name:'ses/srvy/srvyGuide'});

            }
        },
        'timerInfo.pausActive': function(newVal){
            let $this = this;
            if(newVal==true){
                $this.scrollDisable();
            }else{
                $this.scrollAble();
            }
        }
    },  
    computed: {
        //타이머(분)
        minutes: function()
        {
            let $this = this;
            let min  ;
            if($this.timerInfo.residueTime != 0){
                min   = parseInt($this.timerInfo.residueTime / 60 ,10); 
            }else{
                min = 0;
            }            
            min = min < 10 ? "0" + min : min; 
            return min;    
            
        },
        //타이머(초)
        seconds: function()
        {
            let $this = this;
            let sec  ;
            if($this.timerInfo.residueTime != 0){
                sec = parseInt($this.timerInfo.residueTime % 60 ,10);
            }else{
                sec = 0;
            }
            sec = sec < 10 ? "0" + sec : sec;
            return sec;
        },
    },
    mounted: function () 
    {
        let $this = this;
        $this.init();

        //타이머 사용 시        
        if($this.srvyInfo.pausYn=='Y')
        {
            $this.setTimer();
        }
        
        //질문 페이지가 한 페이지 일시
        if($this.pageNo === $this.qust.idx)
        {
            $this.btnText ='제출';
        }else{
            $this.btnText ='다음';
        }
    
    }
}

</script>
<style scoped>
/* .stop-scrolling {
  position:fixed;
  height: 100%;
  overflow: hidden;
  width:100%;
} */
</style>