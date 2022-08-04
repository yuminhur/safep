<template>
    <slot name="header">
        <div class="top wrap1200">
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
            <div class="wrap1200">
                <ul class="menu">
                    <li><a href="#">안전신문고</a></li>
                    <li>
                        <router-link to="/ses/srvy/srvyGuide/JOB_STRS">직무스트레스 평가</router-link>
                        <div class="sub_menu">
                            <a href="#">평가하기</a>
                            <a href="#">결과보기</a>
                        </div>
                    </li>
                    <li>
                        <router-link to="/ses/srvy/srvyGuide/WORK_CHAR">안전특성평가</router-link>
                        <div class="sub_menu">
                            <a href="#">평가하기</a>
                            <a href="#">결과보기</a>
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
            $('.menu li').mouseenter(function(){
                $(this).children('.sub-menu').stop().slideDown()
            })

            $('.menu li').mouseleave(function(){
                $(this).children('.sub-menu').stop().slideUp()
            })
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
