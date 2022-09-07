<template>
    <slot name="header">
        <div class="top w1200">
            <router-link to="/home"><img :src="require('@/static/img/custom/logo.png')" class="logo"></router-link>
            <div class="right">
                <div class="user_info">
                    <img :src="require('@/static/img/custom/profile.png')" />
                    <span>{{getUserNm}}</span>
                    <router-link v-show="!getUserNm" to="/login" class="navi_home">로그인</router-link>
                    <a><span v-show="getUserNm" @click="logout">로그아웃</span></a>
                </div>
                <span>DK SHE에 오신걸 환영합니다!</span>
            </div>
        </div>
        <nav>
            <div class="w1200">
                <ul class="menu">
                    <li>
                        <a href="#">안전신문고</a>
                        <div class="sub_menu">
                            <router-link to="/ses/srvy/srvyGuide/JOB_STRS">제안하기</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">제안현황</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">사업장별제안진행통계</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">팀별제안진행통계</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">평가현황</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">평가기준관리</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">평가점수/보상금관리</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">평가담당자관리</router-link>
                        </div>
                    </li>
                    <li @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">직무스트레스 평가</a>
                        <div class="sub_menu">
                            <router-link to="/ses/srvy/srvyGuide/JOB_STRS">평가하기</router-link>
                            <router-link to="/ses/srvy/jobStrsEvlRsltSrch">결과보기</router-link>
                            <router-link v-if="isOper" to="/ses/rprt/jobStrsEvlRprt">리포트</router-link>
                        </div>
                    </li>
                    <li @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">안전특성평가</a>
                        <div class="sub_menu">
                            <router-link to="/ses/srvy/srvyGuide/WORK_CHAR">평가하기</router-link>
                            <router-link to="/ses/srvy/workCharEvlRsltSrch">결과보기</router-link>
                            <router-link v-if="isOper" to="/ses/rprt/workCharEvlRprt">리포트</router-link>
                        </div>
                    </li>
                    <li v-if="isOper" @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">기준관리</a>
                        <div class="sub_menu">
                            <router-link to="/ses/stnd/srvyMng">설문관리</router-link>
                            <router-link to="/ses/stnd/qustTypeMng">질문유형관리</router-link>
                            <router-link to="/ses/stnd/examTypeMng">보기유형관리</router-link>
                            <router-link to="/ses/stnd/qustMng">질문관리</router-link>
                            <router-link to="/ses/stnd/srvyTrgtMng">설문대상관리</router-link>
                            <router-link to="/ses/stnd/rsltSrchAuthMng">결과조회권한관리</router-link>
                            <router-link to="/ses/stnd/jobStrsEvlRefMng">참고치관리</router-link>
                        </div>
                    </li>
                </ul>
            </div>
        </nav>
    </slot>
</template>

<script>

import { ComUtil } from '@/utils/commonUtil.js'
import { SessionUtil } from '@/utils/sessionUtil.js'
import baseMixins from '@/views/mixins/baseMixins.vue'

export default {
    mixins: [baseMixins],
    data: function() {
        return {

        }
    },
    methods: {
        init: function() {
            let $this = this;
            
        },
        onMouseEnter: function(e) {
            $($(e.target).children('.sub_menu')[0]).stop().slideDown();
        },
        onMouseLeave: function(e) {
            $($(e.target).children('.sub_menu')[0]).stop().slideUp();
        },
        logout: function() {
            ComUtil.logout();
        }
    },
    computed: {
        getUserNm() {
            return this.$store.getters.userNm;
        },
        isOper() {
            if ( this.$store.getters.roleCd === 'SYS' || this.$store.getters.roleCd === 'OPER' ) {
                return true;
            } else {
                return false;
            }
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
}
</script>