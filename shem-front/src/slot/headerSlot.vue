<template>
    <slot name="header">
        <div class="top w1200">
            <router-link to="/home"><img :src="require('@/static/img/custom/logo.png')" class="logo"></router-link>
            <div class="right">
                <div class="user_info">
                    <img :src="require('@/static/img/custom/profile.png')" />
                    <span>{{getUserNm}}</span>
                    <router-link v-show="!getUserNm" to="/login" class="navi_home">로그인</router-link>
                    <span v-show="getUserNm" @click="logout">로그아웃</span>
                </div>
                <span>DK SHE에 오신걸 환영합니다!</span>
            </div>
        </div>
        <nav>
            <div class="w1200">
                <ul class="menu">
                    <li><a href="#">안전신문고</a></li>
                    <li @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">직무스트레스 평가</a>
                        <div class="sub_menu">
                            <router-link to="/ses/srvy/srvyGuide/JOB_STRS">평가하기</router-link>
                            <router-link to="/ses/srvy/workCharEvlRsltSrch/JOB_STRS">결과보기</router-link>
                        </div>
                    </li>
                    <li @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
                        <a href="#">안전특성평가</a>
                        <div class="sub_menu">
                            <router-link to="/ses/srvy/srvyGuide/WORK_CHAR">평가하기</router-link>
                            <router-link to="/ses/srvy/workCharEvlRsltSrch/WORK_CHAR">결과보기</router-link>
                        </div>
                    </li>
                </ul>
            </div>
        </nav>
    </slot>
</template>

<script>

import { ComUtil } from '@/utils/commonUtil.js'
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
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
}
</script>