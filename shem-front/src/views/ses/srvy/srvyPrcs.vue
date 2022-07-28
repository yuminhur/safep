<template>

    <body>
        <div class="cont">
            <div class="wrap1200">
                <div class="tit_box center">
                    <div class="tit_a">근로자 안전특성 평가</div>
                    <div class="sub_tit_a">근로자 특성 평가 : 43문항 · 사고경험 : 5문항 | 총 48문항</div>
                    <ul class="progress_bar center">
                        <li class="progress_bar_on">1</li>
                        <li>2</li>
                        <li>3</li>
                        <li>4</li>
                        <li>5</li>
                        <li>6</li>
                        <li>7</li>
                        <li>8</li>
                        <li>9</li>
                    </ul>
                </div>
                <div class="user_data_list">
                    <span class="dot_text"><strong>소속    </strong> : <span v-text="userInfo.orgNm"></span></span>
                    <span class="dot_text"><strong>직책    </strong> : <span v-text="userInfo.titleNm"></span></span>
                    <span class="dot_text"><strong>성명    </strong> : <span v-text="userInfo.empNm"></span></span>
                    <span class="dot_text"><strong>사번    </strong> : <span v-text="userInfo.empNo"></span></span>
                    <span class="dot_text"><strong>근속연수</strong> : <span v-text="userInfo.withTerm"></span></span>
                    <span class="dot_text"><strong>성별    </strong> : <span v-text="userInfo.sex"></span></span>
                </div>
                <!--설문조사-->
                <div class="survey_list_a">
                    <div class="survey_tit">보행 중 휴대전화기를 사용하지 않으려고 노력한다.</div>
                    <div class="survey_wrap">
                        <ul class="survey_radio center">
                            <li>
                                <RadioButton name="list" value="none" v-model="safetySrvyInfo.ansrNo"></RadioButton>
                                <div class="radio_caption">전혀 아니다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="none" v-model="safetySrvyInfo.ansrNo"></RadioButton>
                                <div class="radio_caption">아니다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="none" v-model="safetySrvyInfo.ansrNo"></RadioButton>
                                <div class="radio_caption">보통이다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="none" v-model="safetySrvyInfo.ansrNo"></RadioButton>
                                <div class="radio_caption">그렇다</div>
                            </li>
                            <li>
                                <RadioButton name="list" value="none" v-model="safetySrvyInfo.ansrNo"></RadioButton>
                                <div class="radio_caption">매우 그렇다</div>
                            </li>
                        </ul>
                        <div class="radio_line"></div>
                    </div>
                </div>
                <a hef="#" class="btn_next_lg center">다음</a>
            </div>
        </div>
    </body>
</template>



<script>

import { SessionUtil } from '@/utils/sessionUtil.js'
import { WebUtil     } from '@/utils/webUtil.js'
import baseMixins      from '@/views/mixins/baseMixins.vue'

import RadioButton     from 'primevue/radiobutton'

export default {
    mixins    : [baseMixins],
    components: {RadioButton: RadioButton},
    data      : function() {
        return {
            userInfo: {
                userId     : '', // 아이디
                empNo      : '', // 사원_번호
                empNm      : '', // 사원_명
                orgId      : '', // 부서_아이디
                orgNm      : '', // 부서_명
                titleCd    : '', // 직책_코드
                titleNm    : '', // 직책_명
                withTerm   : '', // 근속_기간
                sex        : '', // 성별
                srvyStrtTm : '', // 설문_시작_시각
                srvyEndTm  : '', // 설문_종료_시각
            },
            safetySrvyInfo: {
            }
        }

    },
    methods: {
        init: function () {

            let $this = this;
            $this.initData();

        },
        initData: function () {

            let $this = this;

            let userInfo = SessionUtil.getUserInfo();

            if (WebUtil.isNotNull(userInfo)) { 
                $this.userInfo.userId   = userInfo.userId;   // 아이디
                $this.userInfo.empNo    = userInfo.empNo;    // 사원번호
                $this.userInfo.empNm    = userInfo.empNm;    // 사원명
                $this.userInfo.orgId    = userInfo.orgId;    // 부서아이디
                $this.userInfo.orgNm    = userInfo.orgNm;    // 부서명
                $this.userInfo.titleCd  = userInfo.titleCd;  // 직책코드
                $this.userInfo.titleNm  = userInfo.titleNm;  // 직책명
                $this.userInfo.withTerm = userInfo.withTerm; // 근속기간
                $this.userInfo.sex      = userInfo.sex;      // 성별
            }
        },
    },
    mounted: function () {
        let $this = this;
        $this.init();
    }
};
</script>