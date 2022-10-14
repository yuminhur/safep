<template>
    <slot name="header">
        <div class="top t1200">
            <router-link to="/home"><img :src="require('@/static/img/custom/logo.png')" class="logo"></router-link>
            <div class="right">
                <div class="user_info">
                    <img v-if="getUserId" :src="IMAGE_URL + getUserId" />
                    <div>
                        <span>{{getUserNm}}</span>
                        <router-link v-show="!getUserNm" to="/login" class="navi_home" style="color:#002452 !important">로그인</router-link>
                        <a><span v-show="getUserNm" @click="logout">로그아웃</span></a>
                    </div>
                </div>
            </div>
        </div>
        <nav>
            <div class="t1200">
                <ul class="menu">
                    <li v-if="isDevlop" @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">안전신호등</a>
                        <div class="sub_menu">
                            <router-link to="/sps/prps/prpsReg">제안등록</router-link>
                            <router-link to="/sps/stat/prpsStat">제안현황</router-link>
                            <router-link to="/sps/stat/factRprt">사업장리포트</router-link>
                            <router-link to="/sps/stat/teamRprt">팀리포트</router-link>
                            <router-link to="/sps/stat/evlStat">평가현황</router-link>
                            <router-link to="/sps/stnd/evlStndMng">평가기준관리</router-link>
                            <router-link to="/sps/stnd/safeGrdeMng">안전등급관리</router-link>
                            <router-link to="/sps/stnd/evlRwrdMng">평가점수및보상금관리</router-link>
                            <router-link to="/sps/stnd/evlChrgMng">담당자관리</router-link>
                        </div>
                    </li>
                    <li @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">근로자 안전특성 평가</a>
                        <div class="sub_menu">
                            <router-link to="/ses/srvy/srvyGuide/WORK_CHAR">평가하기</router-link>
                            <router-link to="/ses/srvy/workCharEvlRsltSrch">결과보기</router-link>
                            <router-link v-if="isOper" to="/ses/rprt/workCharEvlRprt">리포트</router-link>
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
                    <li v-if="isOper" @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">관리자</a>
                        <div class="sub_menu">
                            <router-link to="/ses/stnd/evlExecStat">평가 실시 현황 및 이력</router-link>
                            <router-link to="/ses/stnd/srvyMng">설문 관리</router-link>
                            <router-link to="/ses/stnd/qustTypeMng">질문 유형 관리</router-link>
                            <router-link to="/ses/stnd/examTypeMng">보기 유형 관리</router-link>
                            <router-link to="/ses/stnd/qustMng">질문 관리</router-link>
                            <router-link to="/ses/stnd/srvyTrgtMng">설문 대상 관리</router-link>
                            <router-link to="/ses/stnd/rsltSrchAuthMng">결과 조회 권한 관리</router-link>
                            <router-link to="/ses/stnd/jobStrsEvlRefMng">직무스트레스 참고치 관리</router-link>
                        </div>
                    </li>
                    <li v-if="isSys" @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">시스템</a>
                        <div class="sub_menu">
                            <router-link to="/sys/stnd/menuMng">메뉴 관리</router-link>
                            <router-link to="/sys/stnd/roleMng">역할 관리</router-link>
                            <router-link to="/sys/stnd/menuRoleMng">메뉴 역할 관리</router-link>
                            <router-link to="/sys/stnd/userRoleMng">사용자 역할 관리</router-link>
                            <router-link to="/sys/stnd/cmonCdMng">공통 코드 관리</router-link>
                            <router-link to="/sys/stnd/userMng">사용자 관리</router-link>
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
            $($(e.target).children('.sub_menu')[0]).stop().slideUp(3);
        },
        logout: function() {
            ComUtil.logout();
        }
    },
    computed: {
        getUserId() {
            return this.$store.getters.userId;
        },
        getUserNm() {
            return this.$store.getters.userNm;
        },
        isOper() {
            if ( this.$store.getters.roleCd === 'SYS' || this.$store.getters.roleCd === 'OPER' ) {
                return true;
            } else {
                return false;
            }
        },
        isSys() {
            if ( this.$store.getters.roleCd === 'SYS') {
                return true;
            } else {
                return false;
            }
        },
        isDevlop() {
            if ( this.$store.getters.userId === 'jaehyun.kim.ptn' || 
                 this.$store.getters.userId === 'chiwon.jang.ptn' || 
                 this.$store.getters.userId === 'hyesu.jung.ptn'  ||
                 this.$store.getters.userId === 'semi.han' )
            {
                return true;
            }
            else
            {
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