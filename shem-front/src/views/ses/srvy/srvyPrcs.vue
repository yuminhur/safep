<template>
    <div class="cont">
        <div class="w1200">
            <div class="tit_box center">
                <div class="tit_a">{{srvyInfo.srvyTitle}}</div>
                <div v-if="srvyInfo.srvyDivCd=='WORK_CHAR'" class="sub_tit_a">근로자 특성 평가 : {{srvyInfo.qustTotCnt-srvyInfo.qustAcdtCnt}}문항 · 사고경험 : {{srvyInfo.qustAcdtCnt}}문항 | 총 {{srvyInfo.qustTotCnt}}문항</div>
                <div else class="sub_tit_a">직무스트레스 평가 총 {{srvyInfo.qustTotCnt}}문항</div>
                <ul class="progress_bar center">
                    <li v-for="(item,idx) in qust.qustInfo" v-bind:key="idx" :class="{progress_bar_on : idx <= pageNo}">{{idx+1}}</li>
                </ul>
            </div>
            <div class="user_data_list">
                <span class="dot_text"><strong>소속    </strong> : {{srvyTrgtInfo.blngOrg}} </span> 
                <span class="dot_text"><strong>직책    </strong> : {{srvyTrgtInfo.titleNm}} </span> 
                <span class="dot_text"><strong>성명    </strong> : {{srvyTrgtInfo.empNm}}   </span> 
                <span class="dot_text"><strong>사번    </strong> : {{srvyTrgtInfo.empNo}}   </span> 
                <span class="dot_text"><strong>근속연수</strong> : {{srvyTrgtInfo.withTerm}}</span> 
                <span class="dot_text"><strong>성별    </strong> : {{srvyTrgtInfo.sex}}     </span> 
            </div>
            <!--설문조사-->
            <div class="survey_list_a border_box" v-for="(quest, idx) in qust.qustList" v-bind:key="idx">
                    <div class="survey_tit">{{quest.qustCntn}}</div>
                    <div class="survey_wrap">
                        <ul class="survey_radio center" >
                            <li v-for="(exam, i) in quest.examlist" v-bind:key="i">
                                <RadioButton :name="'exam_' + quest.qustNo" :value="exam.examNo" v-model="quest.ansrNo" v-on:click="selectAnsr(quest.indc=exam.indc)"></RadioButton>
                                <div class="radio_caption">{{exam.examCntn}}</div>
                            </li>
                        </ul>
                        <div class="radio_line"></div>
                    </div>
            </div>
            <div class="btn_wrap center">           
                <a v-if="srvyInfo.backYn=='Y'&& pageNo !=0" hef="#" class="btn_pre_lg center" v-on:click="moveSrvyPage('prev')">이전</a>                    
                <a hef="#" class="btn_next_lg center" v-on:click="moveSrvyPage('next')">{{btnText}}</a>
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
    components: {RadioButton: RadioButton},
    data      : function() {
        return {
            pageNo  : 0,
            btnText : '다음',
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
              , sex           : '' //성별
              , prcsStatCd    : '' //진행_상태_코드
            },
            qust : {
                qustInfo  : []  //전체
              , qustList  : []  //질문_정보_리스트
              , idx       : ''  //질문_정보_사이즈
              , ansrList  : []  //답변_리스트
            },
            srvyDivCdList : '' 
            
        }
    },
    methods: {
        init: function ()
        {
            let $this = this;
            $this.initData();
            $this.searchQustList();
        },
        initData: function () 
        {
            let $this = this;
          
            //gerData(사용자_정보)
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {                 
                _.forEach($this.srvyTrgtInfo, function(val, key){
                    $this.srvyTrgtInfo[key] = userInfo[key];
                });

                $this.srvyInfo.trgtUserId = userInfo.userId;
            } 
            //gerData(설문_시작_일시);
            $this.srvyInfo.srvyBgngDt = DateUtil.getCurrDate('YYYYMMDD')+DateUtil.getCurrDateTime('HHmmss');
            
            //gerData(설문_정보)
            let srvyInfo = SessionUtil.getStorageData('srvyInfo');
            if (WebUtil.isNotNull(srvyInfo))
            {
               _.forEach($this.srvyInfo, function(val, key){
                    if($this.srvyInfo[key] == '')
                    {
                        $this.srvyInfo[key] = srvyInfo[key];
                    }
                });
            }
            
            //설문_타이틀
            if($this.srvyInfo.srvyDivCd=='WORK_CHAR'){
                $this.srvyInfo.srvyTitle = '근로자 안전특성 평가';
            }else if($this.srvyInfo.srvyDivCd=='JOB_STRS'){
                $this.srvyInfo.srvyTitle = '직무 스트레스 평가';
            }

            SessionUtil.removeStorageData('srvyInfo');

            //setVal(btnText) 질문이 한 페이지인 경우
            if($this.pageNo === $this.qust.idx){
                $this.btnText ='제출';
            }
        },
        //조회(질문_정보_리스트)
        searchQustList: function()
        {
            let $this  = this;
            let params = {  srvyNo    : $this.srvyInfo.srvyNo   
                          , srvyDivCd : $this.srvyInfo.srvyDivCd }
            $this.doPost("/ses/srvy/srvyPrcs/searchQustList.ss",params).then(function(response)
            {
                if( response.data.rtnCd !='00' )
                {
                    $this.alert("조회 오류");
                }
                else if( response.data.rtnData.qustList != null)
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
                    //값_세팅(페이지 별 질문_리스트)
                    $this.setQustList();
                }
            }, function(error) {
                console.log(error);
            });
        },
        //값_세팅(페이지 별 질문_리스트)
        setQustList: function()
        {
            let $this = this;
            $this.qust.qustList = $this.qust.qustInfo[$this.pageNo].questlist;
        },
        selectAnsr: function(){

        },
        //설문_페이지_이동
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
                    $this.pageNo += 1;
                    $this.setQustList();
                }
            }
        },
        //답변_여부_검증
        ValidAnsrYn: function()
        {
            let $this = this;

            // let ansrCnt = 0;
            // _.forEach($this.qust.qustList, function(qList){
            //     if(WebUtil.isNull(qList.ansrNo)){
            //        ansrCnt += 1;
            //     }
            // });
            // if(ansrCnt != 0){
            //     $this.alert('모든 항목을 체크하세요');
            //     return false;
            // }else{
            //    return true;
            // }
            return true;
        },
        //설문_답변_저장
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
                         WebUtil.setStorageData('srvyInfo',
                        {  srvyNo        : $this.srvyInfo.srvyNo
                         , rsltSrchPerFr : $this.srvyInfo.rsltSrchPerFr
                         , rsltSrchPerTo : $this.srvyInfo.rsltSrchPerTo
                        });
                        router.push({name:'srvy/srvyEnd'});
                }
            }, function(error) {
                console.log(error);
            });
            
            //return false;
        },
    },
    watch: {
        'pageNo': function(){
            if(this.pageNo == this.qust.idx){
                this.btnText = '제출';
            } else{
                this.btnText = '다음';
            }          
        }
    },  
    mounted: function () {
        let $this = this;
        $this.init();
    }
};
</script>