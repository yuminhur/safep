<template>
    <div class="cont_s">
        <div class="w1200 survey_end center">
            <div class="tit_b">
                평가 제출이 완료되었습니다.<br>
                <span class="sub_tit_b">평가에 응해주셔서 감사드립니다.</span>
            </div>
            <br>
            <a hef="#" class="btn_next_lg center" v-on:click="goToRsltPg">평가 결과보기</a>
        </div>
    </div>
</template>
<script>

import {SessionUtil} from '@/utils/sessionUtil.js'
import {WebUtil}     from '@/utils/webUtil.js'
import {DateUtil}    from '@/utils/dateUtil.js'
import moment        from 'moment';
import router        from  '@/router'
import baseMixins from '@/views/mixins/baseMixins.vue'

export default {
    mixins: [baseMixins],
    data() {
        return {
            params : {
                  userId        : '' //사용자_ID
                , srvyNo        : '' //설문_번호     
                , srvyDivCd     : '' //설문_구분_코드
                , rsltSrchPerFr : '' //결과_조회_기간_FR     
                , rsltSrchPerTo : '' //결과_조회_기간_TO  
            }
        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initData();
        },
        initData: function()
        {
            let $this = this;

            //gerData(사용자_ID)
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {    
                $this.params.userId = userInfo.userId;
            }

            //gerData(설문_정보)
            let srvyInfo = SessionUtil.getStorageData('srvyInfo');
            if(WebUtil.isNotNull(srvyInfo)){
                $this.params.srvyNo        = srvyInfo.srvyNo        ; //설문_번호
                $this.params.rsltSrchPerFr = srvyInfo.rsltSrchPerFr ; //결과_조회_기간_FR
                $this.params.rsltSrchPerTo = srvyInfo.rsltSrchPerTo ; //결과_조회_기간_TO
                $this.params.srvyDivCd     = srvyInfo.srvyDivCd     ; //설문_구분_코드
            }
        
        },
        //페이지_이동(평가_결과)
        goToRsltPg: function()
        {
            let $this = this;


            //현재_날짜
            const currDt = DateUtil.getCurrDate(DateUtil.DATE_FORMAT_WITHOUT_DELIMETER);

            //조회_기간_여부
            if(moment(currDt).isBetween($this.params.rsltSrchPerFr, $this.params.rsltSrchPerTo)){
                if($this.params.srvyDivCd =='WORK_CHAR')
                {
                    router.push({name:'ses/srvy/workCharEvlRsltSrch'});
                }else
                {
                    router.push({name:'ses/srvy/jobStrsEvlRsltSrch'});
                }
            }else{
                $this.alert('평가 결과 조회기간이 아닙니다');
            }
        }

    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>